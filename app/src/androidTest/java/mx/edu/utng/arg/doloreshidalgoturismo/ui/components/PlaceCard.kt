package mx.edu.utng.arg.doloreshidalgoturismo.ui.components




import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.EaseOutCubic
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import mx.edu.utng.arg.doloreshidalgoturismo.data.model.PlaceEntity
import mx.edu.utng.arg.doloreshidalgoturismo.utils.NavigationHelper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceCard(
    place: PlaceEntity,
    onClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // 🔹 Estado para controlar la animación
    var visible by remember { mutableStateOf(false) }

    // 🔹 Se activa la animación al entrar en composición
    LaunchedEffect(Unit) {
        visible = true
    }

    // 🔹 Contenedor animado
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(500)) +
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(500, easing = EaseOutCubic)
                ),
        modifier = modifier
    ) {
        Card(
            modifier = Modifier
                .width(280.dp)
                .clickable { onClick() },
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                // 🔸 Nombre del lugar y favorito
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = place.name,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = onFavoriteClick) {
                        Icon(
                            imageVector = if (place.isFavorite)
                                Icons.Default.Favorite
                            else
                                Icons.Default.FavoriteBorder,
                            contentDescription = "Favorito",
                            tint = if (place.isFavorite)
                                MaterialTheme.colorScheme.error
                            else
                                MaterialTheme.colorScheme.outline
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Text(text = place.category, style = MaterialTheme.typography.labelMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = place.description, style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(12.dp))

                // 🔸 Botones de acción
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Botones secundarios
                    Row {
                        val context = LocalContext.current

                        // Ver en Google Maps
                        IconButton(
                            onClick = { NavigationHelper.openGoogleMapsView(context, place) }
                        ) {
                            Icon(
                                Icons.Default.Place,
                                contentDescription = "Ver en Maps",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }

                        // Navegar
                        IconButton(
                            onClick = { NavigationHelper.openGoogleMapsNavigation(context, place) }
                        ) {
                            Icon(
                                Icons.Default.Search,
                                contentDescription = "Navegar",
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }

                        // Compartir
                        IconButton(
                            onClick = { NavigationHelper.sharePlaceLocation(context, place) }
                        ) {
                            Icon(
                                Icons.Default.Share,
                                contentDescription = "Compartir"
                            )
                        }
                    }

                    // Editar / Eliminar
                    Row {
                        IconButton(onClick = onEditClick) {
                            Icon(Icons.Default.Edit, contentDescription = "Editar")
                        }
                        IconButton(onClick = onDeleteClick) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Eliminar",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }
}
