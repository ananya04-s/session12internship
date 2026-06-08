package com.example.session12app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AnimatedCardScreen()
                }
            }
        }
    }
}

@Composable
fun MyTheme(content: @Composable () -> Unit) {

    val colors = lightColorScheme(
        primary = Color(0xFF1565C0),
        secondary = Color(0xFF00897B),
        background = Color(0xFFF8FAFB),
        surface = Color.White
    )

    val typography = Typography(
        titleLarge = androidx.compose.ui.text.TextStyle(
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        ),
        bodyMedium = androidx.compose.ui.text.TextStyle(
            fontSize = 14.sp
        )
    )

    val shapes = Shapes(
        medium = RoundedCornerShape(12.dp)
    )

    MaterialTheme(
        colorScheme = colors,
        typography = typography,
        shapes = shapes,
        content = content
    )
}

@Composable
fun AnimatedCardScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Animated Travel Card",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        AnimatedCard()
    }
}

@Composable
fun AnimatedCard() {

    var expanded by remember { mutableStateOf(false) }
    var favourite by remember { mutableStateOf(false) }

    // Card color animation
    val cardColor by animateColorAsState(
        if (expanded) MaterialTheme.colorScheme.primary
        else MaterialTheme.colorScheme.surface,
        label = "cardColor"
    )

    // Heart scale animation
    val scale by animateFloatAsState(
        targetValue = if (favourite) 1.4f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy
        ),
        label = "heartScale"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .animateContentSize(),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "Paris",
                    style = MaterialTheme.typography.titleLarge
                )

                IconButton(onClick = { favourite = !favourite }) {

                    Icon(
                        imageVector =
                            if (favourite) Icons.Filled.Favorite
                            else Icons.Outlined.FavoriteBorder,

                        contentDescription = "Favourite",
                        tint =
                            if (favourite) Color.Red
                            else Color.Gray,

                        modifier = Modifier.scale(scale)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + slideInVertically(),
                exit = fadeOut()
            ) {

                Column {

                    Text(
                        text = "Paris is one of the most beautiful travel destinations in the world.",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Best Season: April to June",
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}