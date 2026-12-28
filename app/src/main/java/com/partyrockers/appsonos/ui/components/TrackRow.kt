package com.partyrockers.appsonos.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.partyrockers.appsonos.data.Playlist
import com.partyrockers.appsonos.data.Track

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TrackRow(
    track: Track,
    onClick: () -> Unit,
    playlists: List<Playlist>,
    onAddToPlaylist: (String) -> Unit,
    onCreatePlaylist: (String) -> Unit,
    onHide: () -> Unit,
    onDelete: () -> Unit
) {
    var menu by remember(track.id) { mutableStateOf(false) }
    var dialog by remember(track.id) { mutableStateOf("") }
    var name by remember(track.id) { mutableStateOf("") }
    Row(
        Modifier.fillMaxWidth().combinedClickable(onClick = onClick, onLongClick = { menu = true })
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(track.title, style = MaterialTheme.typography.bodyLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(track.artist + " · " + track.durationText, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Box {
            IconButton(onClick = { menu = true }) { Icon(Icons.Filled.MoreVert, "Opciones") }
            DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                DropdownMenuItem(text = { Text("Agregar a playlist") }, onClick = { menu = false; dialog = "playlist" })
                DropdownMenuItem(text = { Text("Crear playlist y agregar") }, onClick = { menu = false; name = ""; dialog = "create" })
                DropdownMenuItem(text = { Text("Ocultar de biblioteca") }, onClick = { menu = false; dialog = "hide" })
                DropdownMenuItem(text = { Text("Eliminar archivo") }, onClick = { menu = false; dialog = "delete" })
            }
        }
    }
    when (dialog) {
        "playlist" -> AlertDialog(onDismissRequest = { dialog = "" },
            title = { Text("Agregar a playlist") },
            text = {
                Column {
                    if (playlists.isEmpty()) Text("No hay playlists.")
                    playlists.forEach { playlist ->
                        TextButton(onClick = { onAddToPlaylist(playlist.id); dialog = "" }) { Text(playlist.name) }
                    }
                }
            }, confirmButton = { TextButton(onClick = { dialog = "" }) { Text("Cerrar") } })
        "create" -> AlertDialog(onDismissRequest = { dialog = "" }, title = { Text("Nueva playlist") },
            text = { OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") }, singleLine = true) },
            confirmButton = { TextButton(enabled = name.isNotBlank(), onClick = { onCreatePlaylist(name.trim()); dialog = "" }) { Text("Crear") } },
            dismissButton = { TextButton(onClick = { dialog = "" }) { Text("Cancelar") } })
        "hide", "delete" -> {
            val deleting = dialog == "delete"
            AlertDialog(onDismissRequest = { dialog = "" },
                title = { Text(if (deleting) "Eliminar archivo" else "Ocultar pista") },
                text = { Text(if (deleting) "¿Eliminar este archivo del dispositivo?" else "Se ocultará de la biblioteca sin borrar el archivo.") },
                confirmButton = { TextButton(onClick = { dialog = ""; if (deleting) onDelete() else onHide() }) { Text("Confirmar") } },
                dismissButton = { TextButton(onClick = { dialog = "" }) { Text("Cancelar") } })
        }
    }
}
