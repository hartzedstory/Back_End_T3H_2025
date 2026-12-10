package vn.com.antino.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.com.antino.dao.ProductionDao;
import vn.com.antino.model.ProductionModel;
import vn.com.antino.service.ProductService;

import java.util.Collections;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductionDao productionDao;


    @Override
    public List<ProductionModel> getProduction() {
        return productionDao.getProduction();
    }
}
