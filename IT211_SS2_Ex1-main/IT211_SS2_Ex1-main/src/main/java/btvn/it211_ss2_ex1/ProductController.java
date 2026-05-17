package btvn.it211_ss2_ex1;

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

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
    }

    // Endpoint lúc này sẽ là: GET /api/v1/products/hot-products
    @GetMapping("/hot-products")
    public List<Product> getHotProducts() {
        List<Product> products = new ArrayList<>();
        // Lưu ý: Giá trị 199.000 trong Java thực chất là 199.0.
        // Nếu là tiền Việt Nam, nên dùng 199000 hoặc 199000.0 để tránh sai số hiển thị.
        products.add(new Product("HP001", "Áo thun 'Code is Life'", 199000.0));
        products.add(new Product("HP002", "Móc khóa 'Bug Free'", 99000.0));

        // Trả về trực tiếp danh sách đối tượng.
        // Spring Boot (qua thư viện Jackson) sẽ tự động marshal List<Product> thành mảng JSON.
        return products;
    }
}
