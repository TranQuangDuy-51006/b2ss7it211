package org.example.session07_exercise02.service;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public void addProduct(String productName, double price) {
        System.out.println("DATABASE: Thêm thành công sản phẩm: " + productName + " - Giá: " + price);
    }
}
