package mx.edu.utng.arg.doloreshidalgoturismo


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import mx.edu.utng.arg.doloreshidalgoturismo.ui.screens.MapScreen
import mx.edu.utng.arg.doloreshidalgoturismo.ui.viewmodel.MapViewModel
import mx.edu.utng.arg.doloreshidalgoturismo.ui.theme.DoloreshidalgoTurismoTheme

/**
 * Actividad principal de la aplicación.
 * Es el punto de entrada de Jetpack Compose.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DoloresHidalgoTurismoApp()
        }
    }
}

/**
 * Función principal de la app.
 * Configura el tema y la pantalla principal.
 */
@Composable
fun DoloresHidalgoTurismoApp() {
    DoloreshidalgoTurismoTheme{
        Surface(
            modifier = Modifier,
            color = MaterialTheme.colorScheme.background
        ) {
            val mapViewModel: MapViewModel = viewModel()
            MapScreen(viewModel = mapViewModel)
        }
    }
}
