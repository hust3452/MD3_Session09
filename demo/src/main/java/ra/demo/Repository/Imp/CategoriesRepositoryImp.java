package ra.demo.Repository.Imp;


import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ra.demo.Model.Categories;
import ra.demo.Repository.CategoriesRepository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;


@Repository
public class CategoriesRepositoryImp implements CategoriesRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Categories> findAll() {
        return entityManager.createQuery("select c from Categories c", Categories.class).getResultList();
    }

    @Override
    @Transactional
    public boolean save(Categories catalog) {
        try{
            entityManager.persist(catalog);
            return true;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
