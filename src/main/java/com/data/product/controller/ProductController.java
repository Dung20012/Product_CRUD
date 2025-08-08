package com.data.product.controller;

import com.data.product.model.dto.ProductDTO;
import com.data.product.model.entity.Product;
import com.data.product.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private IProductService productService;

    // Hiển thị danh sách, tìm kiếm, phân trang
    @GetMapping
    public String showAll(@RequestParam(value = "page", defaultValue = "1") int page,
                          @RequestParam(value = "size", defaultValue = "3") int size,
                          @RequestParam(value = "keyword", required = false) String keyword,
                          Model model) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            model.addAttribute("product", productService.searchByName(keyword));
        }else {
            int totalProduct = productService.count();
            int totalPage = (int) Math.ceil((double) totalProduct / size);

            model.addAttribute("product", productService.findByPage(page, size));
            model.addAttribute("currentPage", page);
            model.addAttribute("totalPage", totalPage);
        }
        return "listProduct";
    }

    // Hiển thị form thêm mới
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("product", new Product());
        return "addProduct";
    }

    // Xử lý form thêm mới
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("product")ProductDTO dto,
                       BindingResult result) {
        if (result.hasErrors()) {
            return "addProduct";
        }
        // Map DTO -> Entity
        Product product = new Product();
        product.setProductName(dto.getProductName());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        product.setDescription(dto.getDescription());

        productService.save(product);
        return "redirect:/products";
    }

    // Hiển thị form update
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("product", productService.findById(id));
        return "editProduct";
    }

    // Xử lý form update
    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("product") ProductDTO dto,
                         BindingResult result) {
        if (result.hasErrors()) {
            return "editProduct";
        }
        // Map DTO -> Entity
        Product product = new Product();
        product.setId(dto.getId());
        product.setProductName(dto.getProductName());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        product.setDescription(dto.getDescription());

        productService.update(product);
        return "redirect:/products";
    }

    // Xóa
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        productService.delete(id);
        return "redirect:/products";
    }
}
