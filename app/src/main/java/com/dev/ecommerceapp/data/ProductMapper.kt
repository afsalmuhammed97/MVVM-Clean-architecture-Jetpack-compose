package com.dev.ecommerceapp.data

import com.dev.ecommerceapp.data.local.entity.CartItemEntity
import com.dev.ecommerceapp.data.remote.ProductDto
import com.dev.ecommerceapp.domain.model.CartItem
import com.dev.ecommerceapp.domain.model.Product

fun ProductDto.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        price = price,
        description = description,
        category = category,
        image = image
    )
}

fun List<ProductDto>.toDomain(): List<Product> {
    return map { it.toDomain() }
}

fun CartItemEntity.toDomain(): CartItem{
    return CartItem(
        productId = productId,
        title = title,
        price = price,
        image = image,
        quantity = quantity

    )
}

fun Product.toCartEntity(quantity:Int=1): CartItemEntity{
    return CartItemEntity(
        productId = id,
        title = title,
        price = price,
        image = image,
        quantity = quantity
    )
}

fun CartItem.toEntity():CartItemEntity{
    return CartItemEntity(
        productId = productId,
        title = title,
        price = price,
        image = image,
        quantity = quantity
    )
}

fun  List<CartItemEntity>.toDomain() :List<CartItem>{
    return  map { it.toDomain() }
}