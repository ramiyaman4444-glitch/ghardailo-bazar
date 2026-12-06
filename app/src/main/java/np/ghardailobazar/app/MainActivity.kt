package np.ghardailobazar.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class GroceryItem(
    val id: Int,
    val name: String,
    val shopName: String,
    val priceNpr: Int,
    val unit: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GhardailoBazarTheme {
                GhardailoBazarHomeScreen()
            }
        }
    }
}

@Composable
fun GhardailoBazarTheme(content: @Composable () -> Unit) {
    val colorScheme = lightColorScheme(
        primary = Color(0xFF1B5E20),
        onPrimary = Color.White,
        primaryContainer = Color(0xFFC8E6C9),
        onPrimaryContainer = Color(0xFF0A2E0D),
        secondary = Color(0xFF2E7D32),
        background = Color(0xFFF7FBF7),
        surface = Color.White,
        onBackground = Color(0xFF111912),
        onSurface = Color(0xFF111912)
    )
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GhardailoBazarHomeScreen() {
    val items = remember {
        listOf(
            GroceryItem(1, "ताजा गोलभेँडा", "तुलसीपुर किसान पसल", 80, "१ के.जी."),
            GroceryItem(2, "मन्सुली चामल", "दाङ खाद्यान्न भण्डार", 2150, "२५ के.जी."),
            GroceryItem(3, "तोरीको तेल", "राप्ती आयल सप्लायर्स", 340, "१ लिटर"),
            GroceryItem(4, "हरियो सागसब्जी प्याक", "तुलसीपुर तरकारी केन्द्र", 150, "१ सेट"),
            GroceryItem(5, "कालो दाल", "बजार किराना पसल", 190, "१ के.जी.")
        )
    }
    var cartCount by remember { mutableIntStateOf(0) }
    var totalNpr by remember { mutableIntStateOf(0) }
    var orderPlacedMessage by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "घरदैलो बजार",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Text(
                            text = "तुलसीपुर, दाङ • बजारको सामान, अब घरदैलोमै",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            Surface(
                tonalElevation = 4.dp,
                shadowElevation = 8.dp,
                color = Color.White
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "झोलामा: $cartCount सामान",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "जम्मा: रु. $totalNpr",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Button(
                        onClick = {
                            if (cartCount > 0) {
                                orderPlacedMessage = "तपाईंको रु. $totalNpr को अर्डर तुलसीपुर डेलिभरीका लागि दर्ता भयो!"
                                cartCount = 0
                                totalNpr = 0
                            }
                        },
                        enabled = cartCount > 0,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("अर्डर गर्नुहोस्")
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
                .padding(horizontal = 12.dp)
        ) {
            if (orderPlacedMessage != null) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = orderPlacedMessage!!,
                            modifier = Modifier.weight(1f),
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontSize = 13.sp
                        )
                        TextButton(onClick = { orderPlacedMessage = null }) {
                            Text("ठीक छ")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(items, key = { it.id }) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.name,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                                Text(
                                    text = "${item.shopName} • ${item.unit}",
                                    fontSize = 13.sp,
                                    color = Color.Gray
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "रु. ${item.priceNpr}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Button(
                                onClick = {
                                    cartCount += 1
                                    totalNpr += item.priceNpr
                                    orderPlacedMessage = null
                                },
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("थप्नुहोस्")
                            }
                        }
                    }
                }
            }
        }
    }
}
