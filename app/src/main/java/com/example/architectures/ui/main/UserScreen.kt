package com.example.architectures.ui.main
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.architectures.data.model.User

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreen(
    users: List<User>,
    isLoading: Boolean,
    onLoadClick: () -> Unit,
    onAddUserClick: (String) -> Unit
) {
    var textState by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = textState,
                onValueChange = { textState = it },
                label = { Text("Nombre") },
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                onAddUserClick(textState)
                textState = ""
            }) {
                Text("Añadir")
            }
        }

        Spacer(Modifier.height(16.dp))

        Button(onClick = onLoadClick) {
            Text("Cargar Usuarios (Local)")
        }

        Spacer(Modifier.height(16.dp))

        if (isLoading) {
            CircularProgressIndicator()
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items(users) { user ->
                    Text(
                        text = "${user.id}: ${user.name}",
                        fontSize = 20.sp,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}