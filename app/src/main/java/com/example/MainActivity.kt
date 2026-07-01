package com.example

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Paid
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Star
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.Product
import com.example.ui.CatalogUiState
import com.example.ui.ProductViewModel
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.launch
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainJewelleryBoutiqueScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainJewelleryBoutiqueScreen(
    viewModel: ProductViewModel = viewModel()
) {
    val context = LocalContext.current
    val catalogState by viewModel.catalogUiState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val selectedProduct by viewModel.selectedProduct.collectAsState()

    var showAddSheet by remember { mutableStateOf(false) }
    var isSearchExpanded by remember { mutableStateOf(false) }

    // Categories
    val categories = listOf("All", "Rings", "Necklaces", "Earrings", "Bracelets", "Other")

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .background(Color(0xFF15121B)) // bg-[#15121B]
                    .drawBehind {
                        // border-t border-white/5
                        val strokeWidth = 1.dp.toPx()
                        drawLine(
                            color = Color(0x0DFFFFFF),
                            start = Offset(0f, 0f),
                            end = Offset(size.width, 0f),
                            strokeWidth = strokeWidth
                        )
                    }
                    .navigationBarsPadding(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Home tab (Active)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.clickable { /* Active state */ }
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFF2D2438)) // bg-[#2D2438]
                            .padding(horizontal = 20.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Home,
                            contentDescription = "Home",
                            tint = Color(0xFFD8B4FE), // text-[#D8B4FE]
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Home",
                        color = Color(0xFFD8B4FE),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Collection tab (Inactive)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .alpha(0.5f)
                        .clickable { /* Showcase catalog categories */ }
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Category,
                        contentDescription = "Collection",
                        tint = Color(0xFFF3E8FF),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Collection",
                        color = Color(0xFFF3E8FF),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Sales tab (Inactive)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.alpha(0.5f)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Paid,
                        contentDescription = "Sales",
                        tint = Color(0xFFF3E8FF),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Sales",
                        color = Color(0xFFF3E8FF),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Settings tab (Inactive)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.alpha(0.5f)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Settings,
                        contentDescription = "Settings",
                        tint = Color(0xFFF3E8FF),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Settings",
                        color = Color(0xFFF3E8FF),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddSheet = true },
                containerColor = Color(0xFFD8B4FE), // SophisticatedAccent
                contentColor = Color(0xFF2D2438),   // SophisticatedHighlightBg
                shape = RoundedCornerShape(24.dp),  // 3xl / rounded-3xl
                modifier = Modifier
                    .navigationBarsPadding()
                    .testTag("add_product_fab")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = "Add Product",
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "ADD NEW PIECE",
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.SansSerif,
                        letterSpacing = 1.5.sp,
                        fontSize = 13.sp
                    )
                }
            }
        }
    ) { innerPadding ->
        // Rich Amethyst Gradient Background Canvas Overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    // Sophisticated Dark background
                    val bgGradient = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF0D0B14),
                            Color(0xFF0D0B14)
                        )
                    )
                    drawRect(brush = bgGradient, size = size)

                    // Draw abstract elegant luxury auroras with low opacity
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x0D9D8BFA), Color.Transparent),
                            center = Offset(size.width * 0.2f, size.height * 0.15f),
                            radius = size.width * 0.8f
                        )
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x10D8B4FE), Color.Transparent),
                            center = Offset(size.width * 0.8f, size.height * 0.8f),
                            radius = size.width * 0.9f
                        )
                    )
                }
                .padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ) {
                // Header Area with bottom border-white/5%
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .drawBehind {
                            val strokeWidth = 1.dp.toPx()
                            drawLine(
                                color = Color(0x0DFFFFFF), // border-white/5
                                start = Offset(0f, size.height - strokeWidth/2),
                                end = Offset(size.width, size.height - strokeWidth/2),
                                strokeWidth = strokeWidth
                            )
                        }
                        .padding(horizontal = 20.dp, vertical = 18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "✦",
                                color = Color(0xFFD8B4FE), // SophisticatedAccent
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "MADE FOR HER",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 22.sp,
                                color = Color(0xFFF3E8FF), // SophisticatedText
                                letterSpacing = 4.sp,
                                modifier = Modifier.testTag("app_header_title")
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "✦",
                                color = Color(0xFFD8B4FE), // SophisticatedAccent
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "INSTAGRAM JEWELLERY CURATOR",
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Light,
                            fontSize = 9.sp,
                            color = Color(0xFFA78BFA).copy(alpha = 0.7f), // SophisticatedMidtone
                            letterSpacing = 2.5.sp,
                            modifier = Modifier.padding(start = 20.dp, top = 2.dp)
                        )
                    }

                    IconButton(
                        onClick = { isSearchExpanded = !isSearchExpanded },
                        modifier = Modifier.testTag("search_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (isSearchExpanded) Icons.Rounded.Close else Icons.Rounded.Search,
                            contentDescription = "Search Catalogue",
                            tint = Color(0xFFF3E8FF) // SophisticatedText
                        )
                    }
                }

                // Smoothly animated search bar
                AnimatedVisibility(
                    visible = isSearchExpanded,
                    enter = fadeIn() + slideInVertically(),
                    exit = fadeOut() + slideOutVertically()
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { viewModel.updateSearchQuery(it) },
                        placeholder = {
                            Text(
                                "Search jewel, amethyst, gold...",
                                color = Color(0x66F3E8FA),
                                fontSize = 14.sp
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = "Clear",
                                        tint = MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color(0xFFF3E8FF), // SophisticatedText
                            unfocusedTextColor = Color(0xFFF3E8FF),
                            focusedBorderColor = Color(0xFFD8B4FE), // SophisticatedAccent
                            unfocusedBorderColor = Color(0x1AFFFFFF), // border-white/10
                            focusedContainerColor = Color(0xFF1A1423), // SophisticatedCardBg
                            unfocusedContainerColor = Color(0xFF15121B)  // SophisticatedNavBg
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 6.dp)
                            .testTag("search_input_field")
                    )
                }

                // Filter Categories row
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(categories) { category ->
                        val isSelected = selectedCategory == category
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(
                                    if (isSelected) Color(0xFF2D2438) else Color(0xFF1A1423) // bg-[#2D2438] vs bg-[#1A1423]
                                )
                                .border(
                                    width = 1.dp,
                                    color = if (isSelected) Color(0xFFD8B4FE) else Color(0x0DFFFFFF), // border-white/5
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .clickable { viewModel.selectCategory(category) }
                                .padding(horizontal = 18.dp, vertical = 8.dp)
                                .testTag("category_pill_${category.lowercase()}")
                        ) {
                            Text(
                                text = category,
                                color = if (isSelected) Color(0xFFD8B4FE) else Color(0xB3F3E8FF),
                                fontSize = 13.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                fontFamily = FontFamily.SansSerif,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }
                }

                // Main Catalogue Viewport
                when (val state = catalogState) {
                    is CatalogUiState.Loading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "✦",
                                    color = MaterialTheme.colorScheme.tertiary,
                                    fontSize = 38.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    "Unveiling Catalogue...",
                                    color = Color(0x80F3E8FA),
                                    fontSize = 14.sp,
                                    fontFamily = FontFamily.Serif
                                )
                            }
                        }
                    }

                    is CatalogUiState.Empty -> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(36.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Info,
                                    contentDescription = null,
                                    tint = Color(0x33F3E8FA),
                                    modifier = Modifier.size(64.dp)
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = "No jewels match your selection",
                                    color = Color(0xB3F3E8FA),
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Serif,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Try clearing filters, searching for something else, or curate your first jewelry masterpiece using the button below!",
                                    color = Color(0x66F3E8FA),
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Center,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }

                    is CatalogUiState.Success -> {
                        val products = state.products
                        val featuredProduct = products.firstOrNull()

                        LazyColumn(
                            contentPadding = PaddingValues(
                                start = 20.dp,
                                end = 20.dp,
                                top = 4.dp,
                                bottom = 120.dp
                            ),
                            verticalArrangement = Arrangement.spacedBy(18.dp)
                        ) {
                            // Featured Piece Showcase Banner (Only if there's no search query & we are on "All")
                            if (searchQuery.isBlank() && selectedCategory == "All" && featuredProduct != null) {
                                item {
                                    Text(
                                        text = "TODAY'S SIGNATURE PIECE",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.tertiary,
                                        letterSpacing = 2.sp,
                                        fontFamily = FontFamily.SansSerif,
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )
                                    FeaturedProductCard(
                                        product = featuredProduct,
                                        onClick = { viewModel.selectProduct(featuredProduct) }
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = "THE COLLECTION",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0x80F3E8FA),
                                        letterSpacing = 2.sp,
                                        fontFamily = FontFamily.SansSerif,
                                        modifier = Modifier.padding(bottom = 2.dp)
                                    )
                                }
                            }

                            // Render two-column grid items inside our LazyColumn for smooth single scrolling context
                            val gridRows = products.chunked(2)
                            items(gridRows) { rowItems ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                                ) {
                                    rowItems.forEach { item ->
                                        Box(modifier = Modifier.weight(1f)) {
                                            JewelryGridCard(
                                                product = item,
                                                onClick = { viewModel.selectProduct(item) }
                                            )
                                        }
                                    }
                                    // If odd number of items, fill empty space elegantly
                                    if (rowItems.size < 2) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // 1. Detailed Product View Overlay Bottom Sheet
        selectedProduct?.let { product ->
            ModalBottomSheet(
                onDismissRequest = { viewModel.selectProduct(null) },
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                containerColor = Color(0xFF15121B), // bg-[#15121B]
                contentColor = Color(0xFFF3E8FF), // text-[#F3E8FF]
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
                dragHandle = {
                    Box(
                        modifier = Modifier
                            .padding(vertical = 12.dp)
                            .size(width = 44.dp, height = 4.dp)
                            .clip(CircleShape)
                            .background(Color(0x26F3E8FF))
                    )
                }
            ) {
                ProductDetailSheetContent(
                    product = product,
                    onClose = { viewModel.selectProduct(null) },
                    onDelete = {
                        viewModel.deleteProduct(product)
                        Toast.makeText(context, "Removed from Catalogue", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }

        // 2. Add New Product Bottom Sheet
        if (showAddSheet) {
            ModalBottomSheet(
                onDismissRequest = { showAddSheet = false },
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                containerColor = Color(0xFF15121B), // bg-[#15121B]
                contentColor = Color(0xFFF3E8FF), // text-[#F3E8FF]
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
                dragHandle = {
                    Box(
                        modifier = Modifier
                            .padding(vertical = 12.dp)
                            .size(width = 44.dp, height = 4.dp)
                            .clip(CircleShape)
                            .background(Color(0x26F3E8FF))
                    )
                }
            ) {
                AddProductSheetContent(
                    onClose = { showAddSheet = false },
                    onSave = { title, price, description, category, instagramUrl, vectorType ->
                        viewModel.addProduct(
                            title = title,
                            price = price,
                            description = description,
                            category = category,
                            instagramUrl = instagramUrl,
                            vectorBgType = vectorType
                        )
                        showAddSheet = false
                        Toast.makeText(context, "Added successfully!", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    }
}

// Renders the procedural luxury jewelry graphic depending on the selected Type
@Composable
fun ProceduralJewelryGraphic(
    vectorType: Int,
    categoryName: String,
    modifier: Modifier = Modifier,
    useInnerShadow: Boolean = false
) {
    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        val cx = width / 2f
        val cy = height / 2f

        // 1. Draw procedural background gradient based on type
        val brush = when (vectorType) {
            0 -> Brush.radialGradient(
                colors = listOf(Color(0xFF5D207A), Color(0xFF2C0B3D)),
                center = Offset(cx, cy),
                radius = width * 0.75f
            )
            1 -> Brush.radialGradient(
                colors = listOf(Color(0xFF4A148C), Color(0xFF1F033D)),
                center = Offset(cx, cy),
                radius = width * 0.75f
            )
            2 -> Brush.radialGradient(
                colors = listOf(Color(0xFF7A3E9D), Color(0xFF331347)),
                center = Offset(cx, cy),
                radius = width * 0.75f
            )
            3 -> Brush.radialGradient(
                colors = listOf(Color(0xFF311B92), Color(0xFF0F052E)),
                center = Offset(cx, cy),
                radius = width * 0.75f
            )
            4 -> Brush.radialGradient(
                colors = listOf(Color(0xFF6B114D), Color(0xFF2E021F)),
                center = Offset(cx, cy),
                radius = width * 0.75f
            )
            else -> Brush.radialGradient(
                colors = listOf(Color(0xFF512DA8), Color(0xFF1A0A3A)),
                center = Offset(cx, cy),
                radius = width * 0.75f
            )
        }
        drawRect(brush = brush)

        // Draw fine golden background geometric circles (Luxury Blueprint)
        drawCircle(
            color = Color(0x1AD4AF37),
            radius = width * 0.38f,
            center = Offset(cx, cy),
            style = Stroke(width = 1f)
        )
        drawCircle(
            color = Color(0x0DD4AF37),
            radius = width * 0.44f,
            center = Offset(cx, cy),
            style = Stroke(width = 1f)
        )

        // Draw rotating sparkling background axes for luxury depth
        rotate(degrees = 45f) {
            drawLine(
                color = Color(0x0AD4AF37),
                start = Offset(cx - width * 0.4f, cy),
                end = Offset(cx + width * 0.4f, cy),
                strokeWidth = 1f
            )
            drawLine(
                color = Color(0x0AD4AF37),
                start = Offset(cx, cy - height * 0.4f),
                end = Offset(cx, cy + height * 0.4f),
                strokeWidth = 1f
            )
        }

        // 2. Draw procedural gold jewel vector graphic according to Category / Type
        val goldColor = Color(0xFFD4AF37)
        val paleGold = Color(0xFFF3E5AB)
        val diamondColor = Color(0xFFE0F7FA)

        when (categoryName.replaceFirstChar { it.titlecase(Locale.ROOT) }) {
            "Rings" -> {
                // Main Ring Band
                drawCircle(
                    color = goldColor,
                    radius = width * 0.16f,
                    center = Offset(cx, cy + height * 0.08f),
                    style = Stroke(width = width * 0.035f)
                )
                // Inner ring band shine
                drawCircle(
                    color = paleGold,
                    radius = width * 0.16f,
                    center = Offset(cx, cy + height * 0.08f),
                    style = Stroke(width = width * 0.008f)
                )
                // Gemstone base mount
                val mountPath = Path().apply {
                    moveTo(cx - width * 0.08f, cy - height * 0.06f)
                    lineTo(cx + width * 0.08f, cy - height * 0.06f)
                    lineTo(cx + width * 0.04f, cy + height * 0.02f)
                    lineTo(cx - width * 0.04f, cy + height * 0.02f)
                    close()
                }
                drawPath(path = mountPath, color = goldColor)

                // Faceted Diamond cut polygon
                val diamondPath = Path().apply {
                    moveTo(cx, cy - height * 0.18f) // Top peak
                    lineTo(cx + width * 0.11f, cy - height * 0.09f) // Right point
                    lineTo(cx + width * 0.07f, cy - height * 0.05f) // Bottom right corner
                    lineTo(cx - width * 0.07f, cy - height * 0.05f) // Bottom left corner
                    lineTo(cx - width * 0.11f, cy - height * 0.09f) // Left point
                    close()
                }
                drawPath(path = diamondPath, color = diamondColor)

                // Diamond facet shine lines
                drawLine(
                    color = Color.White,
                    start = Offset(cx, cy - height * 0.18f),
                    end = Offset(cx, cy - height * 0.05f),
                    strokeWidth = 2f
                )
                drawLine(
                    color = Color.White,
                    start = Offset(cx - width * 0.11f, cy - height * 0.09f),
                    end = Offset(cx + width * 0.11f, cy - height * 0.09f),
                    strokeWidth = 1.5f
                )
                drawLine(
                    color = Color.White,
                    start = Offset(cx - width * 0.07f, cy - height * 0.05f),
                    end = Offset(cx, cy - height * 0.18f),
                    strokeWidth = 1f
                )
                drawLine(
                    color = Color.White,
                    start = Offset(cx + width * 0.07f, cy - height * 0.05f),
                    end = Offset(cx, cy - height * 0.18f),
                    strokeWidth = 1f
                )
            }

            "Necklaces" -> {
                // Necklace graceful chain loop
                val chainPath = Path().apply {
                    moveTo(cx - width * 0.28f, cy - height * 0.22f)
                    quadraticTo(
                        cx, cy + height * 0.18f,
                        cx + width * 0.28f, cy - height * 0.22f
                    )
                }
                drawPath(
                    path = chainPath,
                    color = goldColor,
                    style = Stroke(
                        width = width * 0.016f,
                        cap = StrokeCap.Round
                    )
                )

                // Miniature gold beads along the necklace chain path
                for (i in 1..7) {
                    val ratio = i / 8f
                    // Simple quadratic bezier approximation for bead placement
                    val bx = (1-ratio)*(1-ratio)*(cx - width * 0.28f) + 2*(1-ratio)*ratio*(cx) + ratio*ratio*(cx + width * 0.28f)
                    val by = (1-ratio)*(1-ratio)*(cy - height * 0.22f) + 2*(1-ratio)*ratio*(cy + height * 0.18f) + ratio*ratio*(cy - height * 0.22f)
                    drawCircle(color = paleGold, radius = width * 0.018f, center = Offset(bx, by))
                }

                // Hanging pendant connector
                drawRect(
                    color = goldColor,
                    topLeft = Offset(cx - width * 0.015f, cy + height * 0.08f),
                    size = Size(width * 0.03f, height * 0.04f)
                )

                // Large elegant teardrop gemstone pendant
                val pendantPath = Path().apply {
                    moveTo(cx, cy + height * 0.11f)
                    cubicTo(
                        cx - width * 0.10f, cy + height * 0.23f,
                        cx - width * 0.07f, cy + height * 0.32f,
                        cx, cy + height * 0.32f
                    )
                    cubicTo(
                        cx + width * 0.07f, cy + height * 0.32f,
                        cx + width * 0.10f, cy + height * 0.23f,
                        cx, cy + height * 0.11f
                    )
                    close()
                }
                drawPath(path = pendantPath, color = diamondColor)

                // Teardrop cut lines
                drawPath(
                    path = pendantPath,
                    color = goldColor,
                    style = Stroke(width = 2f)
                )
                drawLine(
                    color = Color.White,
                    start = Offset(cx, cy + height * 0.11f),
                    end = Offset(cx, cy + height * 0.32f),
                    strokeWidth = 1.5f
                )
                drawCircle(
                    color = goldColor,
                    radius = width * 0.012f,
                    center = Offset(cx, cy + height * 0.11f)
                )
            }

            "Earrings" -> {
                // Draw two hanging drop earrings left & right
                val dropOffsets = listOf(-width * 0.15f, width * 0.15f)

                dropOffsets.forEach { dx ->
                    val curX = cx + dx
                    val curY = cy - height * 0.15f

                    // Ear wire hooks
                    val wirePath = Path().apply {
                        moveTo(curX, curY)
                        cubicTo(
                            curX - width * 0.04f, curY - height * 0.08f,
                            curX + width * 0.04f, curY - height * 0.08f,
                            curX, curY + height * 0.04f
                        )
                    }
                    drawPath(path = wirePath, color = paleGold, style = Stroke(width = 3f))

                    // Floating dainty gold chains
                    drawLine(
                        color = goldColor,
                        start = Offset(curX, curY + height * 0.03f),
                        end = Offset(curX, curY + height * 0.18f),
                        strokeWidth = width * 0.012f
                    )

                    // Brilliant faceted diamond stud cluster at the bottom
                    drawCircle(
                        color = goldColor,
                        radius = width * 0.035f,
                        center = Offset(curX, curY + height * 0.19f)
                    )
                    drawCircle(
                        color = diamondColor,
                        radius = width * 0.024f,
                        center = Offset(curX, curY + height * 0.19f)
                    )

                    // Extra hanging micro-pearl drop
                    val quartzPath = Path().apply {
                        moveTo(curX, curY + height * 0.22f)
                        lineTo(curX + width * 0.03f, curY + height * 0.27f)
                        lineTo(curX, curY + height * 0.32f)
                        lineTo(curX - width * 0.03f, curY + height * 0.27f)
                        close()
                    }
                    drawPath(path = quartzPath, color = paleGold)
                }
            }

            "Bracelets" -> {
                // Intersecting/linked elegant gold chain links
                for (offsetY in listOf(-height * 0.08f, 0f, height * 0.08f)) {
                    val linkX = cx
                    val linkY = cy + offsetY

                    // Linked gold ellipses
                    drawRoundRect(
                        color = goldColor,
                        topLeft = Offset(linkX - width * 0.18f, linkY - height * 0.04f),
                        size = Size(width * 0.36f, height * 0.08f),
                        cornerRadius = CornerRadius(width * 0.04f, height * 0.04f),
                        style = Stroke(width = width * 0.025f)
                    )

                    // Diamond links clasp in middle
                    drawCircle(
                        color = diamondColor,
                        radius = width * 0.03f,
                        center = Offset(linkX, linkY),
                        style = Stroke(width = width * 0.008f)
                    )
                    drawCircle(
                        color = goldColor,
                        radius = width * 0.012f,
                        center = Offset(linkX, linkY)
                    )
                }
            }

            else -> { // Tiaras, Crowns, Custom gemstone graphics
                // Stylized royal crown outline
                val crownPath = Path().apply {
                    moveTo(cx - width * 0.26f, cy + height * 0.14f) // bottom left
                    lineTo(cx + width * 0.26f, cy + height * 0.14f) // bottom right
                    lineTo(cx + width * 0.24f, cy + height * 0.06f) // bottom-right base trim
                    lineTo(cx + width * 0.24f, cy - height * 0.06f) // right peak
                    lineTo(cx + width * 0.13f, cy + height * 0.04f) // right dip
                    lineTo(cx, cy - height * 0.16f)               // tall center peak
                    lineTo(cx - width * 0.13f, cy + height * 0.04f) // left dip
                    lineTo(cx - width * 0.24f, cy - height * 0.06f) // left peak
                    lineTo(cx - width * 0.24f, cy + height * 0.06f) // bottom-left base trim
                    close()
                }
                drawPath(path = crownPath, color = goldColor)

                // Crown base band accent
                drawRoundRect(
                    color = paleGold,
                    topLeft = Offset(cx - width * 0.25f, cy + height * 0.10f),
                    size = Size(width * 0.50f, height * 0.03f),
                    cornerRadius = CornerRadius(4f)
                )

                // Sparkling star/gem peaks
                drawCircle(color = diamondColor, radius = width * 0.022f, center = Offset(cx, cy - height * 0.18f))
                drawCircle(color = diamondColor, radius = width * 0.016f, center = Offset(cx - width * 0.24f, cy - height * 0.08f))
                drawCircle(color = diamondColor, radius = width * 0.016f, center = Offset(cx + width * 0.24f, cy - height * 0.08f))

                // Center emerald-cut gemstone inlay
                drawRoundRect(
                    color = diamondColor,
                    topLeft = Offset(cx - width * 0.04f, cy - height * 0.02f),
                    size = Size(width * 0.08f, height * 0.08f),
                    cornerRadius = CornerRadius(4f)
                )
                drawRoundRect(
                    color = goldColor,
                    topLeft = Offset(cx - width * 0.04f, cy - height * 0.02f),
                    size = Size(width * 0.08f, height * 0.08f),
                    cornerRadius = CornerRadius(4f),
                    style = Stroke(width = 2f)
                )
            }
        }

        // Draw overlay sparkle stars
        val starPath = Path().apply {
            moveTo(cx + width * 0.26f, cy - height * 0.25f)
            lineTo(cx + width * 0.28f, cy - height * 0.20f)
            lineTo(cx + width * 0.33f, cy - height * 0.18f)
            lineTo(cx + width * 0.28f, cy - height * 0.16f)
            lineTo(cx + width * 0.26f, cy - height * 0.11f)
            lineTo(cx + width * 0.24f, cy - height * 0.16f)
            lineTo(cx + width * 0.19f, cy - height * 0.18f)
            lineTo(cx + width * 0.24f, cy - height * 0.20f)
            close()
        }
        drawPath(path = starPath, color = Color.White)

        // Draw small extra sparkle star
        val starPathSmall = Path().apply {
            moveTo(cx - width * 0.31f, cy + height * 0.18f)
            lineTo(cx - width * 0.29f, cy + height * 0.21f)
            lineTo(cx - width * 0.26f, cy + height * 0.22f)
            lineTo(cx - width * 0.29f, cy + height * 0.23f)
            lineTo(cx - width * 0.31f, cy + height * 0.26f)
            lineTo(cx - width * 0.33f, cy + height * 0.23f)
            lineTo(cx - width * 0.36f, cy + height * 0.22f)
            lineTo(cx - width * 0.33f, cy + height * 0.21f)
            close()
        }
        drawPath(path = starPathSmall, color = Color(0xDDF3E5AB))
    }
}

// 1. Grid card display for catalog items
@Composable
fun JewelryGridCard(
    product: Product,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp)) // rounded-2xl
            .clickable(onClick = onClick)
            .testTag("product_card_${product.id}"),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1423)), // bg-[#1A1423]
        border = BorderStroke(1.dp, Color(0x0DFFFFFF)) // border border-white/5
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                // Procedural luxury artwork
                ProceduralJewelryGraphic(
                    vectorType = product.vectorBgType,
                    categoryName = product.category,
                    modifier = Modifier.fillMaxSize()
                )

                // Category mini badge
                Box(
                    modifier = Modifier
                        .padding(10.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFF2D2438)) // bg-[#2D2438]
                        .border(1.dp, Color(0x1AFFFFFF), RoundedCornerShape(10.dp)) // border border-white/10
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                        .align(Alignment.TopStart)
                ) {
                    Text(
                        text = product.category.uppercase(),
                        color = Color(0xFFD8B4FE), // text-[#D8B4FE]
                        fontSize = 8.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )
                }

                // Small elegant cost overlay
                Box(
                    modifier = Modifier
                        .padding(10.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xE60D0B14)) // bg-[#0D0B14]
                        .border(1.dp, Color(0x1AFFFFFF), RoundedCornerShape(10.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                        .align(Alignment.BottomEnd)
                ) {
                    Text(
                        text = String.format("₹%,.0f", product.price),
                        color = Color(0xFFD8B4FE), // text-[#D8B4FE]
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = FontFamily.SansSerif
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp)
            ) {
                Text(
                    text = product.title,
                    color = Color(0xFFF3E8FF), // text-[#F3E8FF]
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    fontFamily = FontFamily.Serif,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = product.description,
                    color = Color(0xFFA78BFA).copy(alpha = 0.8f), // text-[#A78BFA]
                    fontSize = 11.sp,
                    lineHeight = 15.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

// 2. Beautiful signature showcase piece banner
@Composable
fun FeaturedProductCard(
    product: Product,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp)) // rounded-3xl
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF2D2438), // bg-gradient-to-br from-[#2D2438] to-[#1A1423]
                        Color(0xFF1A1423)
                    )
                )
            )
            .border(1.dp, Color(0x1AFFFFFF), RoundedCornerShape(24.dp)) // border border-white/10
            .clickable(onClick = onClick)
            .testTag("featured_product_card"),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Procedural Graphic Left
            Box(
                modifier = Modifier
                    .weight(1.1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(topStart = 24.dp, bottomStart = 24.dp))
            ) {
                ProceduralJewelryGraphic(
                    vectorType = product.vectorBgType,
                    categoryName = product.category,
                    modifier = Modifier.fillMaxSize()
                )

                // Featured indicator badge
                Box(
                    modifier = Modifier
                        .padding(10.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF0D0B14))
                        .border(1.dp, Color(0x1AFFFFFF), RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "✦",
                            color = Color(0xFFD8B4FE),
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "HIGHLIGHT",
                            color = Color(0xFFF3E8FF),
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    }
                }
            }

            // Description Right
            Column(
                modifier = Modifier
                    .weight(1.2f)
                    .padding(16.dp)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "TODAY'S HIGHLIGHT",
                    color = Color(0xFFD8B4FE), // text-[#D8B4FE]
                    fontSize = 9.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = product.title,
                    color = Color.White,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 16.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = String.format("₹%,.0f • Rare Cut", product.price),
                    color = Color(0xFFA78BFA).copy(alpha = 0.8f), // text-[#A78BFA]
                    fontSize = 11.sp,
                    fontFamily = FontFamily.SansSerif
                )
                Spacer(modifier = Modifier.height(8.dp))
                // View Post button exactly matching class bg-white text-[#0D0B14] rounded-full
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White)
                        .clickable { onClick() }
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "VIEW POST",
                        color = Color(0xFF0D0B14), // text-[#0D0B14]
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )
                }
            }
        }
    }
}

// 3. Immersive Product Detail Sheet Content
@Composable
fun ProductDetailSheetContent(
    product: Product,
    onClose: () -> Unit,
    onDelete: () -> Unit
) {
    val context = LocalContext.current
    var showDeleteConfirm by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .padding(bottom = 36.dp)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // High-end procedural jewelry banner display
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .clip(RoundedCornerShape(24.dp))
                .border(1.dp, Color(0x33D4AF37), RoundedCornerShape(24.dp))
        ) {
            ProceduralJewelryGraphic(
                vectorType = product.vectorBgType,
                categoryName = product.category,
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Product Category Tag & Close button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0x337A3E9D))
                    .padding(horizontal = 10.dp, vertical = 5.dp)
            ) {
                Text(
                    text = product.category.uppercase(),
                    color = Color(0xFFE9D5FF),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp
                )
            }

            Text(
                text = String.format("₹%,.0f", product.price),
                color = Color(0xFFF3E5AB),
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                fontFamily = FontFamily.SansSerif
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Title
        Text(
            text = product.title,
            color = Color.White,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 22.sp,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Description
        Text(
            text = product.description,
            color = Color(0xCCF3E8FA),
            fontSize = 13.sp,
            lineHeight = 20.sp,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Action Buttons Row (Buy on Instagram, Contact on WhatsApp)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // View/Buy on Instagram
            Button(
                onClick = {
                    try {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(product.instagramUrl))
                        context.startActivity(intent)
                    } catch (e: Exception) {
                        Toast.makeText(context, "Could not open link", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .testTag("buy_on_instagram_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE1306C) // Instagram Pink/Red
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Link,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "View Instagram",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }

            // Inquire on WhatsApp
            Button(
                onClick = {
                    try {
                        // Let's create a customized prefilled text link
                        val msg = "Hi! I am absolutely in love with your jewellery piece: *${product.title}* (${product.category}) valued at ₹${String.format("%,.0f", product.price)} in your MADE FOR HER catalog app! Is it available to purchase?"
                        val encodedMsg = Uri.encode(msg)
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/?text=$encodedMsg"))
                        context.startActivity(intent)
                    } catch (e: Exception) {
                        Toast.makeText(context, "Could not launch WhatsApp", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .weight(1.2f)
                    .height(50.dp)
                    .border(1.dp, Color(0xFF25D366), RoundedCornerShape(12.dp))
                    .testTag("whatsapp_inquire_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0x1F25D366),
                    contentColor = Color(0xFF25D366)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.ChatBubble,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "WhatsApp Inquiry",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Curator options (Delete product)
        if (!showDeleteConfirm) {
            Button(
                onClick = { showDeleteConfirm = true },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color(0x80FF8A8A)
                ),
                modifier = Modifier.testTag("delete_piece_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Delete,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    "Remove this Piece from Showcase",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    fontFamily = FontFamily.SansSerif
                )
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0x1AFF5252))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "Permanently delete?",
                    color = Color(0xFFFF8A8A),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Row {
                    Button(
                        onClick = { showDeleteConfirm = false },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp),
                        modifier = Modifier.height(32.dp)
                    ) {
                        Text("Cancel", fontSize = 11.sp)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            onDelete()
                            onClose()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFF5252),
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp),
                        modifier = Modifier
                            .height(32.dp)
                            .testTag("confirm_delete_button")
                    ) {
                        Text("Delete", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

// 4. Add Product Custom bottom sheet content
@Composable
fun AddProductSheetContent(
    onClose: () -> Unit,
    onSave: (String, Double, String, String, String, Int) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var priceText by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Rings") }
    var instagramUrl by remember { mutableStateOf("") }
    var selectedVectorType by remember { mutableStateOf(0) }

    val categories = listOf("Rings", "Necklaces", "Earrings", "Bracelets", "Other")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .padding(bottom = 36.dp)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "CURATE NEW PIECE",
                color = MaterialTheme.colorScheme.tertiary,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp,
                letterSpacing = 2.sp
            )
            IconButton(onClick = onClose) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = "Close",
                    tint = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Item Title Field
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Product Title (e.g. Sapphire Dream Ring)") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("input_title"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = MaterialTheme.colorScheme.tertiary,
                unfocusedBorderColor = Color(0x33F3E8FA)
            )
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Price Field
            OutlinedTextField(
                value = priceText,
                onValueChange = { priceText = it },
                label = { Text("Price (₹)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier
                    .weight(1f)
                    .testTag("input_price"),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = MaterialTheme.colorScheme.tertiary,
                    unfocusedBorderColor = Color(0x33F3E8FA)
                )
            )

            // Category Picker Button State
            Box(
                modifier = Modifier
                    .weight(1.2f)
                    .align(Alignment.CenterVertically)
            ) {
                Column {
                    Text(
                        "Category",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.tertiary,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(categories) { cat ->
                            val active = category == cat
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(
                                        if (active) MaterialTheme.colorScheme.primary else Color(
                                            0x14FFFFFF
                                        )
                                    )
                                    .clickable { category = cat }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text(cat, fontSize = 11.sp, color = Color.White)
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Description Field
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Jewellery Description & Specs (e.g. 18k Rose Gold, 1.2 carat)") },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 80.dp)
                .testTag("input_description"),
            maxLines = 4,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = MaterialTheme.colorScheme.tertiary,
                unfocusedBorderColor = Color(0x33F3E8FA)
            )
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Instagram Link
        OutlinedTextField(
            value = instagramUrl,
            onValueChange = { instagramUrl = it },
            label = { Text("Instagram Post Link (e.g. instagram.com/p/...)") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("input_instagram"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = MaterialTheme.colorScheme.tertiary,
                unfocusedBorderColor = Color(0x33F3E8FA)
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Choose Procedural Velvet Shimmer Style (0 to 5)
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                "SELECT GEMSTONE AURA SHIMMER",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.tertiary,
                letterSpacing = 1.5.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                for (styleIdx in 0..5) {
                    val active = selectedVectorType == styleIdx
                    Box(
                        modifier = Modifier
                            .size(width = 46.dp, height = 46.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .border(
                                width = if (active) 2.dp else 1.dp,
                                color = if (active) MaterialTheme.colorScheme.tertiary else Color.Transparent,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clickable { selectedVectorType = styleIdx }
                    ) {
                        ProceduralJewelryGraphic(
                            vectorType = styleIdx,
                            categoryName = category,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Save Masterpiece Button
        Button(
            onClick = {
                val parsedPrice = priceText.toDoubleOrNull() ?: 0.0
                if (title.isNotBlank()) {
                    onSave(title, parsedPrice, description, category, instagramUrl, selectedVectorType)
                }
            },
            enabled = title.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("save_product_button"),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiary,
                contentColor = Color.Black,
                disabledContainerColor = Color(0x33D4AF37),
                disabledContentColor = Color(0x66FFFFFF)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "✨",
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                "Unveil Masterpiece to Catalogue",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}

// Uses standard Compose borders and gradients
