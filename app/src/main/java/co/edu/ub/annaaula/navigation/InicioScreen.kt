package co.edu.ub.annaaula.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import co.edu.ub.annaaula.core.ui.BarraSuperior
import co.edu.ub.annaaula.core.ui.InfoModulo

/** Pantalla de inicio: los 7 módulos de la app. */
@Composable
fun InicioScreen(modulos: List<InfoModulo>, onModulo: (InfoModulo) -> Unit) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { BarraSuperior("Anna IA Aula") }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Gestión del aula", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Escuelas, docentes, estudiantes y tareas de los centros etnoeducativos, guardados en el servidor de Anna IA de la escuela (sin internet).")
                    }
                }
            }
            items(modulos, key = { it.ruta }) { modulo ->
                Card(
                    onClick = { onModulo(modulo) },
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(modulo.titulo, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                        Text(modulo.descripcion, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
