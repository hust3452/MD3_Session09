package ra.demo.Repository;

import ra.demo.Model.Categories;

import java.util.List;

public interface CategoriesRepository {
    List<Categories> findAll();

    boolean save(Categories catalog);
}
