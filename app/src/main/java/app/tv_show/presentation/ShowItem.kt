package app.tv_show.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.tv_show.data.model.TvShowDto
import coil.compose.rememberAsyncImagePainter

@Composable
fun ShowItem(tvShowDto: TvShowDto) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            tvShowDto.show.image?.medium?.let {
                Image(
                    painter = rememberAsyncImagePainter(it),
                    contentDescription = tvShowDto.show.name,
                    modifier = Modifier
                        .size(80.dp)
                        .padding(8.dp)
                )
            }

            Column {
                Text(tvShowDto.show.name, style = MaterialTheme.typography.titleMedium)
                val cleanSummary = tvShowDto.show.summary
                    ?.replace(Regex("<.*?>"), "")
                    ?: "No description available"
                Text(
                    text = cleanSummary,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }

}