import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.receiptfinderapp.data.model.Ingredient
import com.example.receiptfinderapp.ui.screen.detail.DetailState
import com.example.receiptfinderapp.ui.screen.detail.DetailVM
import com.example.receiptfinderapp.x_component.XIcon
import androidx.core.net.toUri

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(navHostController: NavHostController) {

    /*
    * MARK - Properties
    * */
    val vm = hiltViewModel<DetailVM>()
    val viewState = vm.uiState.collectAsState()
    var selectedTab by remember { mutableIntStateOf(0) }
    var isFavorite by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            ) {
                // Recipe Image
                XIcon(
                    modifier = Modifier
                        .fillMaxSize(),
                    icon = viewState.value.meal.mealThumb ?: "NA",
                    contentScale = ContentScale.Crop
                )

                // Back Button
                IconButton(
                    onClick = { navHostController.navigateUp() },
                    modifier = Modifier
                        .padding(16.dp)
                        .size(40.dp)
                        .background(Color.White, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }

                // Favorite Button
                IconButton(
                    onClick = { isFavorite = !isFavorite },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(16.dp)
                        .size(40.dp)
                        .background(
                            if (isFavorite) Color.Red else Color.White,
                            CircleShape
                        )
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) Color.White else Color.Black
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = padding.calculateTopPadding())
        ) {
            // Title and Tags
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = viewState.value.meal.meal ?: "NA",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Chip(text = viewState.value.meal.category ?: "NA")
                }
            }

            // Tab Row
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.White,
                contentColor = Color(0xFFE53935)
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Ingredients") }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Instructions") }
                )
            }

            // Content
            when (selectedTab) {
                0 -> IngredientsContent(
                    data = viewState.value.meal.ingredients ?: emptyList()
                )

                1 -> InstructionsContent(
                    viewState = viewState.value
                )
            }
        }
    }
}

@Composable
fun Chip(text: String) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFF5F5F5),
        modifier = Modifier.height(32.dp)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            fontSize = 14.sp
        )
    }
}

@Composable
fun IngredientsContent(data: List<Ingredient>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        repeat(data.size) {
            val ingredient = data[it]
            IngredientItem(ingredient.ingredient ?: "NA", ingredient.measure ?: "NA")
        }
    }
}

@Composable
fun IngredientItem(name: String, amount: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = name,
            fontSize = 16.sp,
            color = Color.Black
        )
        Text(
            text = amount,
            fontSize = 16.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun InstructionsContent(
    viewState: DetailState
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = viewState.meal.instructions.toString().trimIndent(),
            fontSize = 16.sp,
            lineHeight = 24.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Video Tutorial",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            modifier = Modifier.clickable {
                navigateWithUrl(
                    url = viewState.meal.youtube,
                    context = context
                )
            },
            text = "Watch on YouTube",
            color = Color(0xFFE53935)
        )
        Text(
            text = "Read Original Source",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            modifier = Modifier.clickable {
                navigateWithUrl(context = context, url = viewState.meal.source)
            },
            text = "website",
            textDecoration = TextDecoration.Underline,
            color = Color(0xFFE53935)
        )
    }
}

fun navigateWithUrl(url: String? = null, context: Context) {
    if (url.isNullOrBlank()) {
        Toast.makeText(context, "Video URL not available", Toast.LENGTH_SHORT).show()
        return
    }
    val uri = url.toUri()
    val videoId = uri.getQueryParameter("v")

    val appIntent = if (videoId != null)
        Intent(Intent.ACTION_VIEW, "vnd.youtube:$videoId".toUri())
    else
        Intent(Intent.ACTION_VIEW, uri)

    val webIntent = Intent(Intent.ACTION_VIEW, uri)

    try {
        context.startActivity(appIntent)
    } catch (e: ActivityNotFoundException) {
        context.startActivity(webIntent)
    }
}
