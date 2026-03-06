package com.store.qa.utils;

import com.store.qa.models.Product;
import com.store.qa.models.Rating;

public class TestDataFactory {
    public static Product product_forTest_createProduct_shouldReturnCreatedProduct() {
        Product product = new Product();
        product.setTitle("Samsung Galaxy S8");
        product.setPrice(258.23);
        product.setDescription("A smartphone that pushes the boundaries of traditional smartphones with its seamless hardware design and a variety of new service offerings");
        product.setCategory("electronics");
        product.setImage("https://img.global.news.samsung.com/global/wp-content/uploads/2017/03/Galaxy-S8-Main-Press-Release_main_0_F.jpg");

        return product;
    }

    public static Product product_ForTest_getProductById_validId_shouldReturnProduct() {
        Product product = new Product();
        product.setId(1);
        product.setTitle("Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops");
        product.setPrice(109.95);
        product.setDescription("Your perfect pack for everyday use and walks in the forest. Stash your laptop (up to 15 inches) in the padded sleeve, your everyday");
        product.setCategory("men's clothing");
        product.setImage("https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png");
        product.setRating(new Rating(3.9, 120));
        return product;
    }
}
