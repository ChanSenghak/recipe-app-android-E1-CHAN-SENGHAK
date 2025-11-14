package com.example.receiptfinderapp.ui.screen.detail

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.receiptfinderapp.R
import com.example.receiptfinderapp.data.model.Ingredient
import com.example.receiptfinderapp.ui.theme.eventPrimary
import com.example.receiptfinderapp.x_component.XIcon
import com.example.receiptfinderapp.x_component.XText
import androidx.core.net.toUri
import kotlinx.coroutines.launch

private val LARGE_PADDING = 24.dp
private val MEDIUM_PADDING = 16.dp
private val SMALL_PADDING = 8.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(navHostController: NavHostController) {

    val vm = hiltViewModel<DetailVM>()
    val viewState = vm.uiState.collectAsState()
    val meal = viewState.value.meal
    var isFavorite by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        contentWindowInsets = WindowInsets.Companion.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom)
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(350.dp)
            ) {
                XIcon(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(bottomStart = LARGE_PADDING, bottomEnd = LARGE_PADDING)),
                    icon = meal.mealThumb ?: "NA",
                    contentScale = ContentScale.Crop
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(MEDIUM_PADDING),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    FloatingButton(onClick = { navHostController.navigateUp() }, isFavorite = false, isBack = true)

                    FloatingButton(
                        onClick = { isFavorite = !isFavorite },
                        isFavorite = isFavorite,
                        isBack = false
                    )
                }

                ElevatedCard(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .offset(y = LARGE_PADDING)
                        .fillMaxWidth()
                        .padding(horizontal = LARGE_PADDING),
                    shape = RoundedCornerShape(MEDIUM_PADDING),
                    colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(MEDIUM_PADDING)
                    ) {
                        Text(
                            text = meal.meal ?: "Recipe Title",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.height(SMALL_PADDING))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(SMALL_PADDING)
                        ) {
                            meal.category?.let { Chip(text = it) }
                            meal.area?.let { Chip(text = it) }
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(
                        top = LARGE_PADDING + MEDIUM_PADDING,
                        start = LARGE_PADDING,
                        end = LARGE_PADDING,
                        bottom = 80.dp
                    )
            ) {

                Spacer(modifier = Modifier.height(MEDIUM_PADDING))
                XText(
                    text = "Ingredients",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(vertical = SMALL_PADDING)
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0)),
                    shape = RoundedCornerShape(MEDIUM_PADDING),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(MEDIUM_PADDING),
                        verticalArrangement = Arrangement.spacedBy(SMALL_PADDING)
                    ) {
                        meal.ingredients?.forEach { ingredient ->
                            IngredientItem(
                                name = ingredient.ingredient ?: "Unknown",
                                amount = ingredient.measure ?: ""
                            )
                            HorizontalDivider(color = Color(0xFFCCCCCC), thickness = 0.5.dp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(LARGE_PADDING))
                XText(
                    text = "Instructions",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(vertical = SMALL_PADDING)
                )

                Text(
                    text = meal.instructions.toString().trimIndent(),
                    fontSize = 16.sp,
                    lineHeight = 24.sp
                )

                Spacer(modifier = Modifier.height(LARGE_PADDING))

                ActionButton(
                    text = "Watch Video Tutorial",
                    onClick = {
                        meal.youtube.let { url ->
                            if (url.isNullOrBlank()) {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Video URL not available.")
                                }
                                return@ActionButton
                            }
                            try {
                                val intent = Intent(Intent.ACTION_VIEW, url.toUri())
                                intent.putExtra("force_fullscreen", true)
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Could not open link.")
                                }
                            }
                        }
                    },
                    color = Color.Red,
                    context = context
                )

                Spacer(modifier = Modifier.height(SMALL_PADDING))

                ActionButton(
                    text = "Read Original Source",
                    onClick = {
                        meal.source.let { url ->
                            if (url.isNullOrBlank()) {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Source URL not available.")
                                }
                                return@ActionButton
                            }
                            try {
                                val intent = Intent(Intent.ACTION_VIEW, url.toUri())
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Could not open link.")
                                }
                            }
                        }
                    },
                    color = MaterialTheme.colorScheme.primary,
                    context = context
                )
            }
        }
    }
}

@Composable
fun Chip(text: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFE0F7FA),
        contentColor = Color(0xFF006064),
        modifier = Modifier.height(32.dp)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun IngredientItem(name: String, amount: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(eventPrimary)
            )
            Spacer(modifier = Modifier.width(SMALL_PADDING))
            Text(
                text = name,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black
            )
        }
        Text(
            text = amount,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Gray
        )
    }
}

@Composable
fun FloatingButton(onClick: () -> Unit, isFavorite: Boolean, isBack: Boolean) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(44.dp)
            .background(
                if (isFavorite && !isBack) Color.Red else Color.White.copy(alpha = 0.8f),
                CircleShape
            )
    ) {
        Icon(
            imageVector =
                if (isBack) Icons.AutoMirrored.Filled.ArrowBack
                else if (isFavorite) Icons.Default.Favorite
                else Icons.Default.FavoriteBorder,
            contentDescription = null,
            tint =
                if (isBack) Color.Black
                else if (isFavorite) Color.White
                else Color.Black
        )
    }
}

@Composable
fun ActionButton(text: String, onClick: () -> Unit, color: Color, context: android.content.Context) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color)
    ) {
        Text(text = text, fontWeight = FontWeight.Bold)
    }
}
//screen