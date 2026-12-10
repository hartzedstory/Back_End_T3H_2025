package vn.com.antino.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import vn.com.antino.model.ProductionModel;
import vn.com.antino.service.ProductService;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private ProductService productionService;

    @GetMapping("/home")
    public String home(Model model) {
        List<ProductionModel> productionModels =productionService.getProduction();
        model.addAttribute("productionModels", productionModels);
        return "home";
    }
}
