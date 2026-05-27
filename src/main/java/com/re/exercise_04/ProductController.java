package com.re.exercise_04;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    // Lớp Product giả lập (Thực tế nên tách ra file riêng)
    public static class Product {
        private String productId;
        private String name;
        private double price;

        public Product() {}

        public Product(String productId, String name, double price) {
            this.productId = productId;
            this.name = name;
            this.price = price;
        }

        // Getters & Setters bắt buộc để Jackson map JSON
        public String getProductId() { return productId; }
        public void setProductId(String productId) { this.productId = productId; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
    }

    // Giả lập Database bằng một List
    private List<Product> productList = new ArrayList<>(List.of(
            new Product("P001", "Laptop Dell", 1500.0),
            new Product("P002", "Chuột Logitech", 50.0)
    ));

    // 1. ENDPOINT CẬP NHẬT (PUT)
    @PutMapping("/products/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable("productId") String productId,
            @RequestBody Product updatedInfo) {

        // Tìm sản phẩm trong "Database"
        Optional<Product> existingProduct = productList.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();

        // Xử lý nghiệp vụ: Nếu productId không tồn tại -> Trả về lỗi 404 Not Found
        if (existingProduct.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Lỗi: Sản phẩm với ID '" + productId + "' không tồn tại trong hệ thống.");
        }

        // Nếu tồn tại: Cập nhật thông tin
        Product product = existingProduct.get();
        product.setName(updatedInfo.getName());
        product.setPrice(updatedInfo.getPrice());
        // (Trong thực tế sẽ gọi repository.save(product))

        return ResponseEntity.ok(product); // Trả về thông tin sản phẩm sau khi cập nhật (Status 200 OK)
    }

    // 2. ENDPOINT XÓA (DELETE)
    @DeleteMapping("/products/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable("productId") String productId) {

        Optional<Product> existingProduct = productList.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();

        // Xử lý nghiệp vụ: Nếu productId không tồn tại -> Trả về lỗi 404 Not Found
        if (existingProduct.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Lỗi: Không thể xóa! Sản phẩm với ID '" + productId + "' không tồn tại.");
        }

        // Nếu tồn tại: Tiến hành xóa
        productList.remove(existingProduct.get());

        // Xử lý nghiệp vụ: Sau khi xóa thành công -> Trả về thông báo xác nhận, không dùng body rỗng
        return ResponseEntity.ok("Thành công: Đã xóa sản phẩm '" + productId + "' khỏi hệ thống.");
    }
}
