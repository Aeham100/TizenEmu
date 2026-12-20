package com.tizenemu

import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import com.tizenemu.locale.AppLocaleController
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.tizenemu.vm.ImportedImage
import com.tizenemu.vm.TarGzImporter
import com.tizenemu.vm.Profile
import com.tizenemu.vm.VmConfig
import com.tizenemu.vm.VmConfigStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

class MainActivity : AppCompatActivity() {
    private var importedImage by mutableStateOf<ImportedImage?>(null)
    private var importing by mutableStateOf(false)
    private var importProgress by mutableLongStateOf(0L)
    private var importError by mutableStateOf<String?>(null)
    private var configurations by mutableStateOf<List<VmConfig>>(emptyList())
    private var currentLanguage by mutableStateOf<String?>(null)
    private val chooseImage = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let(::importArchive)
    }

    private fun importArchive(uri: Uri) {
        importing = true
        importError = null
        importProgress = 0L
        lifecycleScope.launch {
            try {
                importedImage = withContext(Dispatchers.IO) {
                    val name = contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
                        if (cursor.moveToFirst()) cursor.getString(0) else null
                    } ?: "tizen-image.tar.gz"
                    TarGzImporter(contentResolver, File(filesDir, "vms")).importArchive(uri, name) { bytes -> importProgress = bytes }
                }.also { result ->
                    getSharedPreferences("library", MODE_PRIVATE).edit()
                        .putString("lastImageDirectory", result.directory)
                        .putString("lastImageName", result.archiveName)
                        .apply()
                }
            } catch (e: Exception) {
                importError = e.message ?: "Image import failed."
            } finally {
                importing = false
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        AppLocaleController(this).applySavedChoice()
        super.onCreate(savedInstanceState)
        val configStore = VmConfigStore(this)
        configurations = configStore.list()
        currentLanguage = AppLocaleController(this).selectedTag()
        val preferences = getSharedPreferences("library", MODE_PRIVATE)
        val directory = preferences.getString("lastImageDirectory", null)?.let(::File)
        if (directory != null && directory.isDirectory) {
            runCatching {
                importedImage = ImportedImage.fromDirectory(directory, preferences.getString("lastImageName", "Tizen image") ?: "Tizen image")
            }
        }
        setContent {
            TizenTheme {
                TizenHome(
                    image = importedImage,
                    virtualMachines = configurations,
                    currentLanguage = currentLanguage,
                    systemLanguage = AppLocaleController(this).systemChoice().label,
                    languageChoices = AppLocaleController(this).languageOptions(),
                    importing = importing,
                    progressBytes = importProgress,
                    error = importError,
                    onLanguageChange = { tag ->
                        AppLocaleController(this).choose(tag)
                        currentLanguage = tag
                    },
                    onImport = { chooseImage.launch(arrayOf("application/gzip", "application/x-gzip", "application/octet-stream", "*/*")) },
                    onCreateVm = { name, profile, ram, cores ->
                        val source = importedImage
                        if (source != null) runCatching {
                            VmConfigStore(this).create(name, profile, source, ram, cores)
                            configurations = VmConfigStore(this).list()
                        }.onFailure { importError = it.message ?: "Could not save VM configuration." }
                    },
                    onStart = { launchVm() }
                )
            }
        }
    }

    private fun launchVm() {
        val binary = File(applicationInfo.nativeLibraryDir, "libqemu_aarch64.so")
        val message = if (!binary.exists()) {
            "This build does not include the Android QEMU runtime. The imported archive is stored but cannot boot here."
        } else {
            "The native runtime is present, but guest boot configuration and display integration are not complete in this build."
        }
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}

@Composable
private fun TizenTheme(content: @Composable () -> Unit) {
    val scheme = if (android.os.Build.VERSION.SDK_INT >= 31) {
        val ctx = androidx.compose.ui.platform.LocalContext.current
        if (isSystemInDarkTheme()) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
    } else if (isSystemInDarkTheme()) darkColorScheme(primary = Color(0xFF72D7D1), secondary = Color(0xFF81CFC9))
    else lightColorScheme(primary = Color(0xFF006A70), secondary = Color(0xFF006B68), tertiary = Color(0xFF38618A))
    MaterialTheme(colorScheme = scheme, content = content)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TizenHome(
    image: ImportedImage?, virtualMachines: List<VmConfig>, currentLanguage: String?, systemLanguage: String,
    languageChoices: List<AppLocaleController.LanguageChoice>, importing: Boolean, progressBytes: Long, error: String?,
    onImport: () -> Unit, onLanguageChange: (String?) -> Unit,
    onCreateVm: (String, Profile, Int, Int) -> Unit, onStart: () -> Unit
) {
    var selected by remember { mutableIntStateOf(0) }
    var showCreate by remember { mutableStateOf(false) }
    var showLanguagePicker by remember { mutableStateOf(false) }
    Scaffold(
        topBar = { TopAppBar(title = { Text("TizenEmu", style = MaterialTheme.typography.headlineSmall) }, actions = { IconButton(onClick = { selected = 2; showLanguagePicker = true }) { Icon(Icons.Rounded.Settings, "Settings") } }) },
        floatingActionButton = { ExtendedFloatingActionButton(onClick = { if (!importing) onImport() }, icon = { Icon(Icons.Rounded.Add, null) }, text = { Text(if (importing) "Importing image" else "Import Tizen image") }) },
        bottomBar = { NavigationBar { listOf("Library", "Files", "Settings").forEachIndexed { i, label -> NavigationBarItem(selected == i, { selected = i; if (i == 2) showLanguagePicker = true }, icon = { Icon(if (i == 1) Icons.Rounded.FolderOpen else Icons.Rounded.Computer, label) }, label = { Text(label) }) } } }
    ) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding).padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Spacer(Modifier.height(8.dp))
                Text("Your virtual devices", style = MaterialTheme.typography.headlineMedium)
                Text("Run Tizen images with QEMU software emulation.", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            item {
                ElevatedCard(shape = RoundedCornerShape(28.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Icon(Icons.Rounded.Computer, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(34.dp))
                        Text(if (image != null) image.archiveName else "No Tizen image yet", style = MaterialTheme.typography.titleLarge)
                        Text(
                            when {
                                image == null -> "Import a .tar.gz or .tgz archive. Files are extracted into private app storage; unsafe links and paths are rejected."
                                image.looksBootable -> "Archive extracted (${image.files.size} files). Kernel and root filesystem candidates were found, but this build cannot boot them yet."
                                else -> "Archive extracted (${image.files.size} files), but no obvious kernel and root filesystem pair was found. A successful import does not guarantee a bootable image."
                            }, color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (importing) {
                            LinearProgressIndicator(Modifier.fillMaxWidth())
                            Text("Extracted ${String.format("%,d", progressBytes)} bytes", style = MaterialTheme.typography.labelMedium)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedButton(onClick = onImport, enabled = !importing) { Text("Choose archive") }
                            Button(onClick = { showCreate = true }, enabled = image?.looksBootable == true && !importing) { Text("Configure VM") }
                        }
                    }
                }
            }
            if (virtualMachines.isNotEmpty()) {
                item { Text("Virtual machines", style = MaterialTheme.typography.titleLarge) }
                virtualMachines.forEach { vm ->
                    item(key = vm.id) {
                        ElevatedCard(shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(vm.name, style = MaterialTheme.typography.titleLarge)
                                Text("${vm.profile.name.lowercase().replaceFirstChar { it.uppercase() }} · ${vm.memoryMiB} MiB · ${vm.cpuCores} cores · Stopped", color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Button(onClick = onStart) { Text("Start") }
                            }
                        }
                    }
                }
            }
            if (error != null) item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
                    Text(error, Modifier.padding(16.dp), color = MaterialTheme.colorScheme.onErrorContainer)
                }
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                    Column(Modifier.padding(18.dp)) {
                        Text("Software emulation", style = MaterialTheme.typography.titleMedium)
                        Text("TCG translates guest instructions in software. Performance depends on your device and is typically slower than native execution.", modifier = Modifier.padding(top = 6.dp))
                    }
                }
            }
            item { Text("No ads, analytics, or tracking. Guest networking is planned through QEMU user-mode networking; the native runtime is not included in this build.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
        }
    }
    if (showLanguagePicker) {
        AlertDialog(
            onDismissRequest = { showLanguagePicker = false },
            title = { Text("App language") },
            text = {
                LazyColumn(Modifier.heightIn(max = 520.dp)) {
                    items(languageChoices.size) { index ->
                        val choice = languageChoices[index]
                        Row(
                            Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = currentLanguage == choice.tag,
                                onClick = { onLanguageChange(choice.tag); showLanguagePicker = false }
                            )
                            Column(Modifier.weight(1f).padding(vertical = 8.dp)) {
                                Text(choice.label, style = MaterialTheme.typography.bodyLarge)
                                if (choice.automatic) Text("System default: $systemLanguage", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showLanguagePicker = false }) { Text("Done") } }
        )
    }
    if (showCreate) {
        var name by remember(image?.directory) { mutableStateOf("Tizen ${if (virtualMachines.isEmpty()) 1 else virtualMachines.size + 1}") }
        var profile by remember { mutableStateOf(Profile.MOBILE) }
        var ram by remember { mutableFloatStateOf(1024f) }
        var cores by remember { mutableFloatStateOf(2f) }
        AlertDialog(
            onDismissRequest = { showCreate = false },
            title = { Text("Configure virtual device") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(value = name, onValueChange = { name = it.take(64) }, label = { Text("VM name") }, singleLine = true)
                    Text("Device profile", style = MaterialTheme.typography.titleSmall)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Profile.entries.forEach { choice ->
                            FilterChip(selected = profile == choice, onClick = { profile = choice }, label = { Text(choice.name.lowercase().replaceFirstChar { it.uppercase() }) })
                        }
                    }
                    Text("Memory: ${ram.toInt()} MiB")
                    Slider(value = ram, onValueChange = { ram = it }, valueRange = 512f..4096f, steps = 6)
                    Text("CPU cores: ${cores.toInt()}")
                    Slider(value = cores, onValueChange = { cores = it }, valueRange = 1f..8f, steps = 6)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (name.isNotBlank()) {
                        onCreateVm(name.trim(), profile, ram.toInt(), cores.toInt())
                        showCreate = false
                    }
                }, enabled = name.isNotBlank()) { Text("Save VM") }
            },
            dismissButton = { TextButton(onClick = { showCreate = false }) { Text("Cancel") } }
        )
    }
}
