package th.ac.utc.products.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import th.ac.utc.products.service.ProductService;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ProductService productService;

    @Value("${shop.name}")
    private String shopName;

    @GetMapping("/")
    public String home(Model model) {
        var allProducts = productService.findAll();

        model.addAttribute("shopName", shopName);
        model.addAttribute("productCount", allProducts.size());
        // เพิ่มบรรทัดนี้สำหรับภารกิจเสริม (เอาแค่ 3 ชิ้นแรก)
        model.addAttribute("products", allProducts.stream().limit(3).toList());

        return "home";
    }
}