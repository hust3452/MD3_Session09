package ra.demo.Service.Imp;

import org.springframework.beans.factory.annotation.Autowired;
import ra.demo.Model.Categories;
import ra.demo.Repository.CategoriesRepository;
import ra.demo.Service.Service;

import java.util.List;

@org.springframework.stereotype.Service


public class ServiceImp implements Service {
    @Autowired
    private CategoriesRepository categoriesRepository;

    @Override
    public List<Categories> findAll() {
        return categoriesRepository.findAll();
    }

    @Override
    public boolean create(Categories catalog) {
        return categoriesRepository.save(catalog);
    }
}
