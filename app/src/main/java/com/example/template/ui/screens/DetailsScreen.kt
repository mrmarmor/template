package com.example.template.ui.screens

import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.template.data.model.Exercise

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(exercise: Exercise, onBack: () -> Unit) {
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = exercise.name, style = MaterialTheme.typography.titleMedium)
            Text(text = exercise.description, style = MaterialTheme.typography.bodySmall)
            if (exercise.video != null)
                Button(onClick = { Log.d("TAG", "video clicked") }) {
                    Text(text = "play video")
                }
            Spacer(modifier = Modifier.width(8.dp))
            AsyncImage(
                model = exercise.image ?: "",
                contentDescription = "exercise image",
                modifier = Modifier.fillMaxWidth().fillMaxHeight(),
                //error = painterResource(R.drawable.ic_image_placeholder) // placeholder
            )
        }
    }

    BackHandler {
        onBack()
    }
}

@Preview
@Composable
fun DetailsScreenPreview() {
    val exercise = Exercise("1", "push ups", "strength", "description1", null, null, false)
    DetailsScreen(exercise = exercise, onBack = {})
}