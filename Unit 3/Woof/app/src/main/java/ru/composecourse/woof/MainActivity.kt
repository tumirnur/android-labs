package ru.composecourse.woof

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { WoofTheme { DogDirectory() } }
    }
}

private data class Dog(val image: Int, val name: String, val age: Int, val hobby: String)

private val dogs = listOf(
    Dog(R.drawable.koda, "Кода", 2, "Любит угощения на террасе."),
    Dog(R.drawable.lola, "Лола", 16, "Любит встречать хозяина звонким лаем."),
    Dog(R.drawable.frankie, "Фрэнки", 2, "Прячет носки, когда никто не смотрит."),
    Dog(R.drawable.nox, "Нокс", 8, "Рад знакомиться с другими животными."),
    Dog(R.drawable.faye, "Фэй", 8, "Обожает копать ямки в саду."),
    Dog(R.drawable.bella, "Белла", 14, "Бегает за пеной у моря."),
    Dog(R.drawable.moana, "Моана", 2, "Всегда рада вниманию семьи."),
    Dog(R.drawable.tzeitel, "Цейтл", 7, "Нежится на солнце."),
    Dog(R.drawable.leroy, "Лерой", 4, "Выбирает самые неожиданные места для сна.")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DogDirectory() {
    Scaffold(topBar = {
        TopAppBar(title = { Text("Знакомьтесь, Woof!", Modifier.semantics { heading() }) })
    }) { insets ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(insets),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(dogs, key = { it.image }) { dog -> DogCard(dog) }
        }
    }
}

@Composable
private fun DogCard(dog: Dog) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val state = stringResource(if (expanded) R.string.expanded else R.string.collapsed)
    val color by animateColorAsState(
        targetValue = if (expanded) MaterialTheme.colorScheme.primaryContainer
            else MaterialTheme.colorScheme.surfaceContainer,
        label = "Цвет карточки"
    )
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = color, contentColor = MaterialTheme.colorScheme.onSurface)
    ) {
        Column(
            modifier = Modifier
                .animateContentSize(spring(dampingRatio = Spring.DampingRatioNoBouncy))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Image(
                    painter = painterResource(dog.image),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(72.dp).clip(CircleShape)
                )
                Column {
                    Text(dog.name, style = MaterialTheme.typography.titleLarge)
                    Text(
                        stringResource(R.string.dog_age, dog.age),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            if (expanded) {
                Text(dog.hobby, style = MaterialTheme.typography.bodyLarge)
            }
            TextButton(
                onClick = { expanded = !expanded },
                modifier = Modifier.heightIn(min = 48.dp).semantics { stateDescription = state }
            ) {
                Text(stringResource(if (expanded) R.string.hide_dog else R.string.show_dog, dog.name))
            }
        }
    }
}

@Composable
private fun WoofTheme(content: @Composable () -> Unit) {
    val colors = if (isSystemInDarkTheme()) {
        darkColorScheme(primary = Color(0xFFBDDEAA), primaryContainer = Color(0xFF324B29))
    } else {
        lightColorScheme(primary = Color(0xFF315129), primaryContainer = Color(0xFFD8EACB))
    }
    val typography = Typography().let {
        it.copy(titleLarge = it.titleLarge.copy(fontWeight = FontWeight.SemiBold))
    }
    MaterialTheme(
        colorScheme = colors,
        typography = typography,
        shapes = Shapes(medium = RoundedCornerShape(22.dp)),
        content = content
    )
}

@Preview
@Composable
private fun WoofPreview() {
    WoofTheme { DogDirectory() }
}
