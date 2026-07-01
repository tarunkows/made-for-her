package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.Product
import com.example.data.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface CatalogUiState {
    object Loading : CatalogUiState
    data class Success(val products: List<Product>) : CatalogUiState
    object Empty : CatalogUiState
}

class ProductViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ProductRepository

    // Search and Filter States
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory = _selectedCategory.asStateFlow()

    // Active Selected Product for Detail View Sheet
    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct = _selectedProduct.asStateFlow()

    init {
        val database = AppDatabase.getDatabase(application)
        repository = ProductRepository(database.productDao())
        
        // Initialize with elegant samples if database is empty
        viewModelScope.launch {
            repository.initializeIfEmpty()
        }
    }

    // Combine filter, search, and database flow reactively!
    val catalogUiState: StateFlow<CatalogUiState> = combine(
        _selectedCategory,
        _searchQuery,
        repository.allProducts // Fetch all and filter/search in memory for ultra-smooth responsiveness
    ) { category, query, dbProducts ->
        var filteredList = dbProducts

        // Filter by Category
        if (category != "All") {
            filteredList = filteredList.filter { it.category.equals(category, ignoreCase = true) }
        }

        // Filter by Search Query
        if (query.isNotBlank()) {
            filteredList = filteredList.filter {
                it.title.contains(query, ignoreCase = true) || 
                it.description.contains(query, ignoreCase = true)
            }
        }

        if (filteredList.isEmpty()) {
            CatalogUiState.Empty
        } else {
            CatalogUiState.Success(filteredList)
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CatalogUiState.Loading
    )

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectProduct(product: Product?) {
        _selectedProduct.value = product
    }

    fun addProduct(
        title: String,
        price: Double,
        description: String,
        category: String,
        instagramUrl: String,
        imageUrl: String = "",
        vectorBgType: Int = 0
    ) {
        viewModelScope.launch {
            // Clean up Instagram URL to make sure it's valid
            val formattedInsta = if (instagramUrl.isNotBlank() && !instagramUrl.startsWith("http")) {
                "https://$instagramUrl"
            } else if (instagramUrl.isBlank()) {
                "https://www.instagram.com"
            } else {
                instagramUrl
            }

            val newProduct = Product(
                title = title.trim(),
                price = price,
                description = description.trim(),
                category = category,
                instagramUrl = formattedInsta,
                imageUrl = imageUrl.trim(),
                vectorBgType = vectorBgType
            )
            repository.insertProduct(newProduct)
        }
    }

    fun deleteProduct(product: Product) {
        viewModelScope.launch {
            repository.deleteProduct(product)
            if (_selectedProduct.value?.id == product.id) {
                _selectedProduct.value = null
            }
        }
    }
}
