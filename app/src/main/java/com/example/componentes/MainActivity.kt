package com.example.componentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import com.example.componentes.ui.theme.ComponentesTheme
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComponentesTheme {
            }
        }
    }
}

@Composable
fun LazyColumnExample() {
    // Card para dar estilo al contenedor
    Card(modifier = Modifier.padding(16.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("LazyColumn (lista perezosa)")
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(modifier = Modifier.height(150.dp)) {
                items((1..10).toList()) { i ->
                    Text("Elemento #$i", Modifier.padding(8.dp))
                    Divider()
                }
            }
        }
    }
}

@Composable
fun LazyRowExample() {
    Card(modifier = Modifier.padding(16.dp)) {
        androidx.compose.foundation.layout.Column(modifier = Modifier.padding(12.dp)) {
            Text("LazyRow (lista horizontal)")
            LazyRow(modifier = Modifier.padding(top = 8.dp)) {
                items((1..10).toList()) { i ->
                    Box(
                        modifier = Modifier
                            .padding(8.dp)
                            .size(60.dp)
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Item $i")
                    }
                }
            }
        }
    }
}

@Composable
fun SimpleGrid() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Fila 1
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            GridItem("1")
            GridItem("2")
            GridItem("3")
        }
        // Fila 2
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            GridItem("4")
            GridItem("5")
            GridItem("6")
        }
    }
}

@Composable
fun GridItem(text: String) {
    Box(
        modifier = Modifier
            .size(80.dp)
            .background(Color(0xFFBBDEFB), RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, color = Color.Black)
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldExample() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Scaffold Demo") }
            )
        },
        bottomBar = {
            BottomAppBar {
                Text("Barra inferior", modifier = Modifier.padding(16.dp))
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {}) {
                Text("+")
            }
        }
    ) { innerPadding ->
        Text(
            text = "Contenido principal",
            modifier = Modifier.padding(innerPadding).padding(16.dp)
        )
    }
}


@Composable
fun SurfaceExample() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .padding(16.dp),
        color = Color(0xFFFFF59D),
        shadowElevation = 8.dp,
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = "Este es un Surface",
            modifier = Modifier.padding(16.dp),
            color = Color.Black
        )
    }
}

@Composable
fun ChipExample() {
    var selected by remember { mutableStateOf(false) }

    Column {
        FilterChip(
            selected = selected,
            onClick = { selected = !selected },
            label = { Text("Chip de ejemplo") }
        )
        Spacer(modifier = Modifier.height(8.dp))
        AssistChip(
            onClick = { selected = !selected },
            label = { Text("AssistChip de ejemplo") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Localized description"
                )
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheetScaffoldExample() {
    val sheetState = rememberStandardBottomSheetState()
    val scaffoldState = rememberBottomSheetScaffoldState(sheetState)

    BottomSheetScaffold(
        sheetContent = {
            Text("Contenido secundario (Sheet)", modifier = Modifier.padding(16.dp))
        },
        sheetPeekHeight = 64.dp
    ) { innerPadding ->
        Text(
            "Contenido principal",
            modifier = Modifier.padding(innerPadding).padding(16.dp)
        )
    }
}

@Composable
fun FlowRowExample() {
    Card(modifier = Modifier.padding(12.dp)) {
        FlowRow(
            modifier = Modifier.padding(8.dp),
        ) {
            for (i in 1..10) {
                Text(
                    "Item $i",
                    modifier = Modifier
                        .background(Color.LightGray)
                        .padding(8.dp)
                )
            }
        }
    }
}

@Composable
fun FlowColumnExample() {
    Card(modifier = Modifier.padding(12.dp)) {
        FlowColumn(
            modifier = Modifier.padding(8.dp),
        ) {
            for (i in 1..8) {
                Text(
                    "Elemento $i",
                    modifier = Modifier
                        .background(Color.Cyan)
                        .padding(8.dp)
                )
            }
        }
    }
}


@Composable
fun AlertDialogExample() {
    var openDialog by remember { mutableStateOf(false) }

    Button(onClick = { openDialog = true }) {
        Text("Mostrar diálogo")
    }

    if (openDialog) {
        AlertDialog(
            onDismissRequest = { openDialog = false },
            confirmButton = {
                TextButton(onClick = { openDialog = false }) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(onClick = { openDialog = false }) {
                    Text("Cancelar")
                }
            },
            title = { Text("Título del diálogo") },
            text = { Text("Este es un AlertDialog de ejemplo en Compose.") }
        )
    }
}

@Composable
fun CardExample() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Card de ejemplo")
            Text("Un contenedor con sombra y borde redondeado.")
        }
    }
}

@Composable
fun CheckboxExample() {
    var checked by remember { mutableStateOf(true) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(8.dp)
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = { checked = it }
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(if (checked) "Seleccionado" else "No seleccionado")
    }
}

@Composable
fun FABExample() {
    FloatingActionButton(onClick = { /* Acción principal */ }) {
        Icon(Icons.Default.Add, contentDescription = "Agregar")
    }
}

@Composable
fun IconExample() {
    Row {
        Icon(Icons.Default.Home, contentDescription = "Inicio")
        Icon(Icons.Default.Favorite, contentDescription = "Favorito")
        Icon(Icons.Default.Settings, contentDescription = "Configuración")
    }
}

@Composable
fun ImageExample() {
    Image(
        painter = painterResource(id = R.drawable.ic_launcher_foreground), // imagen de tu proyecto
        contentDescription = "Ejemplo de imagen",
        modifier = Modifier.size(100.dp),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun ProgressExample() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Circular Progress")
        Spacer(Modifier.height(8.dp))
        CircularProgressIndicator()

        Spacer(Modifier.height(16.dp))

        Text("Linear Progress")
        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(progress = 0.6f) // 60% completado
    }
}

@Composable
fun RadioButtonExample() {
    var selected by remember { mutableStateOf("Opción 1") }

    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = selected == "Opción 1",
                onClick = { selected = "Opción 1" }
            )
            Text("Opción 1")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = selected == "Opción 2",
                onClick = { selected = "Opción 2" }
            )
            Text("Opción 2")
        }
    }
}

@Composable
fun SliderExample() {
    var value by remember { mutableStateOf(0.5f) } // rango de 0.0 a 1.0

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Valor: ${(value * 100).toInt()}%")
        Spacer(Modifier.height(8.dp))
        Slider(
            value = value,
            onValueChange = { value = it }
        )
    }
}

@Composable
fun SpacerExample() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Texto superior")
        Spacer(modifier = Modifier.height(20.dp)) // Espacio vertical
        Text("Texto inferior")
    }
}

@Composable
fun SwitchExample() {
    var checked by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("Activar opción")
        Switch(
            checked = checked,
            onCheckedChange = { checked = it }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarExample() {
    TopAppBar(
        title = { Text("Mi Aplicación") },
        navigationIcon = {
            IconButton(onClick = { }) {
                Icon(Icons.Default.Menu, contentDescription = "Menú")
            }
        },
        actions = {
            IconButton(onClick = { }) {
                Icon(Icons.Default.Search, contentDescription = "Buscar")
            }
        }
    )
}

@Composable
fun BottomNavigationExample() {
    var selectedItem by remember { mutableStateOf(0) }
    val items = listOf("Home", "Buscar", "Perfil")

    NavigationBar {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedItem == index,
                onClick = { selectedItem = index },
                icon = { Icon(Icons.Default.Home,
                    contentDescription = item) },
                label = { Text(item) }
            )
        }
    }
}

@Composable
fun DialogExample() {
    var showDialog by remember { mutableStateOf(true) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Título") },
            text = { Text("Este es un ejemplo de diálogo.") },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
fun DividerExample() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Sección 1")
        Divider(modifier = Modifier.padding(vertical = 8.dp))
        Text("Sección 2")
    }
}

@Composable
fun DropdownMenuExample() {
    var expanded by remember { mutableStateOf(false) }

    Box {
        Button(onClick = { expanded = true }) {
            Text("Mostrar menú")
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = { Text("Opción 1") },
                onClick = { expanded = false }
            )
            DropdownMenuItem(
                text = { Text("Opción 2") },
                onClick = { expanded = false }
            )
        }
    }
}

@Composable
fun LazyVerticalGridExample() {
    val itemsList = (1..10).toList()

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.padding(16.dp)
    ) {
        items(itemsList) { item ->
            Text("Item $item", modifier = Modifier.padding(8.dp))
        }
    }
}

@Composable
fun NavigationRailExample() {
    var selected by remember { mutableStateOf(0) }

    NavigationRail {
        NavigationRailItem(
            selected = selected == 0,
            onClick = { selected = 0 },
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            label = { Text("Home") }
        )
        NavigationRailItem(
            selected = selected == 1,
            onClick = { selected = 1 },
            icon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
            label = { Text("Buscar") }
        )
        NavigationRailItem(
            selected = selected == 2,
            onClick = { selected = 2 },
            icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
            label = { Text("Perfil") }
        )
    }
}

@Composable
fun OutlinedTextFieldExample() {
    var text by remember { mutableStateOf("") }

    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Nombre") }
    )
}

@Composable
fun SnackbarExample() {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Button(
            onClick = {
                scope.launch {
                    snackbarHostState.showSnackbar("Mensaje de ejemplo")
                }
            },
            modifier = Modifier.padding(padding)
        ) {
            Text("Mostrar Snackbar")
        }
    }
}

@Composable
fun TabRowExample() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Tab 1", "Tab 2", "Tab 3")

    TabRow(selectedTabIndex = selectedTab) {
        tabs.forEachIndexed { index, title ->
            Tab(
                selected = selectedTab == index,
                onClick = { selectedTab = index },
                text = { Text(title) }
            )
        }
    }
}

@Composable
fun StepperExample() {
    var count by remember { mutableStateOf(0) }

    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = { if (count > 0) count-- }) {
            Text("-")
        }
        Text("Valor: $count", style = MaterialTheme.typography.bodyLarge)
        Button(onClick = { count++ }) {
            Text("+")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RangeSliderExample() {
    var sliderPosition by remember { mutableStateOf(0f..100f) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Rango: ${sliderPosition.start.toInt()} - " +
                "${sliderPosition.endInclusive.toInt()}")
        RangeSlider(
            value = sliderPosition,
            onValueChange = { sliderPosition = it },
            valueRange = 0f..100f
        )
    }
}

@Composable
fun RadioGroupExample() {
    var selected by remember { mutableStateOf("Opción 1") }
    val options = listOf("Opción 1", "Opción 2", "Opción 3")

    Column(modifier = Modifier.padding(16.dp)) {
        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(4.dp)
            ) {
                RadioButton(
                    selected = (selected == option),
                    onClick = { selected = option }
                )
                Text(option)
            }
        }
        Text("Seleccionado: $selected")
    }
}

@Preview(showBackground = true)
@Composable
fun RadioGroupPreview() {
    RadioGroupExample()
}






