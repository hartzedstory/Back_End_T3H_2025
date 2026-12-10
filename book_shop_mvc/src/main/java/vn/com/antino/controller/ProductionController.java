package vn.com.antino.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import vn.com.antino.model.ProductionModel;
import vn.com.antino.service.ProductService;

import java.util.List;

@Controller
public class ProductionController {

    @Autowired
    private ProductService productService;

    public ProductionController(ProductService productService) {
        this.productService = productService;
    }

    @Autowired
    public void setProductService(ProductService productService) {
         this.productService = productService;
    }

    @GetMapping("/production-detail")
    public String productionDetail(
            @RequestParam("id") Integer id,
            Model model) {
        List<ProductionModel> productionModels = productService.getProduction();
        model.addAttribute("models", productionModels);
        return "production-detail";
    }
}
