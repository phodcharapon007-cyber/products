package th.ac.utc.products.controller;

import java.util.Optional;
import java.util.Comparator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import th.ac.utc.products.model.Product;
import th.ac.utc.products.service.ProductService;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductPageController {

    private final ProductService productService;

    // แสดงรายการสินค้าและเรียงลำดับ
    @GetMapping
    public String list(
            @RequestParam(defaultValue = "id") String sort,
            Model model) {

        List<Product> products = productService.findAll();

        switch (sort) {
            case "name":
                products = products.stream()
                        .sorted(Comparator.comparing(Product::getName))
                        .toList();
                break;

            case "price":
                products = products.stream()
                        .sorted(Comparator.comparingDouble(Product::getPrice))
                        .toList();
                break;

            default:
                products = products.stream()
                        .sorted(Comparator.comparing(Product::getId))
                        .toList();
                break;
        }

        model.addAttribute("title", "สินค้าทั้งหมด");
        model.addAttribute("products", products);
        model.addAttribute("sort", sort);

        return "products";
    }

    // แสดงรายละเอียดสินค้า
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {

        Optional<Product> product = productService.findById(id);

        if (product.isEmpty()) {
            model.addAttribute("id", id);
            return "not-found";
        }

        model.addAttribute("product", product.get());

        return "product-detail";
    }

    // ค้นหาสินค้า
    @GetMapping("/search")
    public String search(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(required = false) Double maxPrice,
            Model model) {

        model.addAttribute("title", "ผลการค้นหา: " + keyword);
        model.addAttribute("products",
                productService.search(keyword, maxPrice));
        model.addAttribute("keyword", keyword);
        model.addAttribute("maxPrice", maxPrice);

        return "products";
    }
}