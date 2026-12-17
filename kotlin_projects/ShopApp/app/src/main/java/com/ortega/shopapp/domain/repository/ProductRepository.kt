package com.ortega.shopapp.domain.repository

import com.ortega.shopapp.data.remote.dto.PaginatedDto
import com.ortega.shopapp.data.remote.dto.RestockResponseDto
import com.ortega.shopapp.domain.model.Product
import com.ortega.shopapp.domain.model.ProductFilters
import com.ortega.shopapp.domain.model.ProductPayload

interface ProductRepository {
    suspend fun getProducts(filters: ProductFilters): Result<PaginatedDto<Product>>
    suspend fun getProduct(id: Int): Result<Product>
    suspend fun createProduct(payload: ProductPayload): Result<Product>
    suspend fun updateProduct(id: Int, payload: ProductPayload): Result<Product>
    suspend fun deleteProduct(id: Int): Result<Unit>
    suspend fun restock(id: Int, quantity: Int): Result<RestockResponseDto>
    suspend fun getStats(): Result<Map<String, Any>>
}
