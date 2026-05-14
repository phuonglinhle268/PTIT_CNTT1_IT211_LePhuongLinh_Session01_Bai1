package org.example.java_web_service_session01_bai1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    static class Product {
        private String id;
        private String name;
        private double price;

        public Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }

    @GetMapping("/hot")
    public List<Product> getHotProducts() {

        List<Product> products = new ArrayList<>();

        products.add(new Product("HP001", "Áo thun 'Code is Life'", 199000));
        products.add(new Product("HP002", "Móc khóa 'Bug Free'", 99000));

        return products;
    }
}

//Phần 1 - Phân tích logic

//Nguyên nhân gốc rễ của vấn đề nằm ở dòng: return products.toString();
//Dù đã thêm dữ liệu vào List<Product>, nhưng phương thức toString() của List không tạo ra JSON hợp lệ.

//Khi gọi: products.toString()

//Java sẽ cố gắng chuyển danh sách thành chuỗi dạng text thông thường,
//hoặc nếu override toString() thì cũng chỉ là chuỗi text tự định nghĩa

//Đây không phải JSON chuẩn nên phía client không thể parse được dữ liệu.

//Vì sao lại xảy ra lỗi
//Trong Spring Boot:
//
//@RestController có khả năng tự động chuyển đổi object Java sang JSON
//Nhưng chỉ xảy ra khi bạn trả về object/list object trực tiếp
//Trong bài trả về String, nên Spring sẽ hiểu và gửi nguyên chuỗi đó về client thay vì JSON.

//Cách đúng là:
//Trả về List<Product> trực tiếp
//Để Spring Boot tự dùng Jackson convert sang JSON