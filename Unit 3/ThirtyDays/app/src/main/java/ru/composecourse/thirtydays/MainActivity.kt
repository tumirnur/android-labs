package ru.composecourse.thirtydays

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { ThirtyDaysTheme { ThirtyDaysScreen() } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ThirtyDaysScreen() {
    Scaffold(topBar = { TopAppBar(title = { Text(stringResource(R.string.app_name)) }) }) { insets ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(insets),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            itemsIndexed(tips, key = { index, _ -> index + 1 }) { index, tip ->
                TipCard(index + 1, tip)
            }
        }
    }
}

@Composable
private fun TipCard(day: Int, tip: Tip) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("День $day / ${tip.topic.title}", style = MaterialTheme.typography.labelLarge)
            Text(
                tip.title,
                modifier = Modifier.semantics { heading() },
                style = MaterialTheme.typography.titleLarge
            )
            TopicIllustration(day, tip.topic)
            val state = stringResource(if (expanded) R.string.task_expanded else R.string.task_collapsed)
            TextButton(
                onClick = { expanded = !expanded },
                modifier = Modifier.semantics { stateDescription = state }
            ) {
                Text(stringResource(if (expanded) R.string.hide_task else R.string.open_task, day))
            }
            AnimatedVisibility(visible = expanded) {
                Text(tip.exercise, style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
private fun TopicIllustration(day: Int, topic: Topic) {
    val ink = MaterialTheme.colorScheme.onPrimaryContainer
    val background = MaterialTheme.colorScheme.primaryContainer
    Row(
        Modifier.fillMaxWidth()
            .background(background, RoundedCornerShape(12.dp))
            .padding(horizontal = 16.dp)
            .clearAndSetSemantics { },
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            topic.motif,
            color = ink,
            fontFamily = FontFamily.Monospace,
            style = MaterialTheme.typography.headlineSmall
        )
        Canvas(Modifier.weight(1f).height(64.dp)) {
            repeat(3) { row ->
                val y = size.height * (0.25f + row * 0.25f)
                val width = size.width * (0.4f + ((day + row * 3) % 7) * 0.08f)
                drawLine(
                    color = ink.copy(alpha = 0.35f + row * 0.17f),
                    start = Offset(0f, y),
                    end = Offset(width, y),
                    strokeWidth = 5.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }
    }
}

@Composable
private fun ThirtyDaysTheme(content: @Composable () -> Unit) {
    val colors = if (isSystemInDarkTheme()) {
        darkColorScheme(
            primary = Color(0xFFD8BCFF),
            primaryContainer = Color(0xFF493069),
            onPrimaryContainer = Color(0xFFF0DFFF)
        )
    } else {
        lightColorScheme(
            primary = Color(0xFF624289),
            primaryContainer = Color(0xFFEFDCFF),
            onPrimaryContainer = Color(0xFF281245)
        )
    }
    MaterialTheme(colorScheme = colors, content = content)
}

@Preview(showBackground = true)
@Composable
private fun ThirtyDaysPreview() {
    ThirtyDaysTheme { ThirtyDaysScreen() }
}
