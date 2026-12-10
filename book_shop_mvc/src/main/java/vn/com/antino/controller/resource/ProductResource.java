package vn.com.antino.controller.resource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.com.antino.model.ProductionModel;
import vn.com.antino.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductResource {

    private ProductService productService;

    public ProductResource(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping(value = "/production", produces = "application/json")
    public ResponseEntity<List<ProductionModel>> getAll() {
        List<ProductionModel> productionModels = productService.getProduction();
        ResponseEntity<List<ProductionModel>> response = new ResponseEntity<>(productionModels, HttpStatus.OK);
        return response;
    }
}
