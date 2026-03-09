package br.unifor.sistemasolarapp.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.unifor.sistemasolarapp.data.PlanetDatabase

@Composable
fun PlanetList(innerPaddingValues: PaddingValues) {
    val planets = PlanetDatabase.getPlanets()

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .padding(innerPaddingValues)
    ) {
        item {
            Text(
                text = "\uD83C\uDF0F Planetas do sistema solar \uD83C\uDF15",
                fontSize = 20.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(top=16.dp)
                    .fillMaxWidth()
            )
        }

        items(planets) { planet ->
            PlanetCard(planet)
        }
    }
}