package ru.composecourse.superheroes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { HeroesTheme { HeroesScreen() } }
    }
}

private data class Hero(val portrait: Int, val name: String, val power: String)

private val heroes = listOf(
    Hero(R.drawable.android_superhero1, "Nick the Night and Day", "Патрулирует город днём и ночью с реактивным ранцем."),
    Hero(R.drawable.android_superhero2, "Reality Protector", "Различает, где правда, а где иллюзия."),
    Hero(R.drawable.android_superhero3, "Andre the Giant", "Сливается со светом или тенью."),
    Hero(R.drawable.android_superhero4, "Benjamin the Brave", "Испытывает новые устройства в полевых условиях."),
    Hero(R.drawable.android_superhero5, "Magnificent Maru", "Парит над городом и помогает тем, кто попал в беду."),
    Hero(R.drawable.android_superhero6, "Dynamic Yasmine", "Меняет форму и заряжает команду энергией.")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HeroesScreen() {
    Scaffold(topBar = {
        TopAppBar(title = { Text(stringResource(R.string.app_name), Modifier.semantics { heading() }) })
    }) { insets ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(insets),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(heroes, key = { it.portrait }) { hero -> HeroCard(hero) }
        }
    }
}

@Composable
private fun HeroCard(hero: Hero) {
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(hero.portrait),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(72.dp)
                    .clip(MaterialTheme.shapes.small)
                    .background(MaterialTheme.colorScheme.primaryContainer)
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(hero.name, style = MaterialTheme.typography.titleLarge)
                Text(hero.power, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
private fun HeroesTheme(content: @Composable () -> Unit) {
    val colors = if (isSystemInDarkTheme()) {
        darkColorScheme(primary = Color(0xFFB6C7FF), primaryContainer = Color(0xFF304477))
    } else {
        lightColorScheme(primary = Color(0xFF3A5187), primaryContainer = Color(0xFFDAE2FF))
    }
    val cabin = FontFamily(Font(R.font.cabin_regular), Font(R.font.cabin_bold, FontWeight.Bold))
    val defaults = Typography()
    MaterialTheme(
        colorScheme = colors,
        typography = defaults.copy(
            titleLarge = defaults.titleLarge.copy(fontFamily = cabin, fontWeight = FontWeight.Bold),
            bodyMedium = defaults.bodyMedium.copy(fontFamily = cabin)
        ),
        shapes = Shapes(medium = RoundedCornerShape(18.dp)),
        content = content
    )
}

@Preview
@Composable
private fun HeroesPreview() {
    HeroesTheme { HeroesScreen() }
}
