package mx.edu.utng.arg.doloreshidalgoturismo.ui.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import mx.edu.utng.arg.doloreshidalgoturismo.data.repository.PlaceRepository

/**
 * Fábrica de ViewModels para crear MapViewModel con parámetros personalizados.
 * Se usa cuando el ViewModel necesita un repositorio o dependencia externa.
 */
class MapViewModelFactory(
    private val repository: PlaceRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MapViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MapViewModel(repository) as T
        }
        throw IllegalArgumentException("Clase ViewModel desconocida: ${modelClass.name}")
    }
}
