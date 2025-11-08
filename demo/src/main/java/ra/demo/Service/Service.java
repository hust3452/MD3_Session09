package ra.demo.Service;

import ra.demo.Model.Categories;

import java.util.List;

public interface Service {
    List<Categories> findAll();

    boolean create(Categories catalog);
}
