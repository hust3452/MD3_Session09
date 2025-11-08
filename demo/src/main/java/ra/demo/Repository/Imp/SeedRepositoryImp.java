package ra.demo.Repository.Imp;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ra.demo.Model.Seed;
import ra.demo.Repository.SeedRepository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class SeedRepositoryImp implements SeedRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Seed> findAllSeed() {
        return entityManager.createQuery("SELECT s FROM Seed s", Seed.class).getResultList();
    }


    @Override
    public List<Seed> findByPage(int page, int size, String searchName){
        String hql;
        TypedQuery<Seed> query;

        //searchName
        if(searchName != null && !searchName.isEmpty()){
            hql = "FROM Seed s WHERE s.seedName LIKE :searchName";
            query = entityManager.createQuery(hql, Seed.class);
            query.setParameter("searchName" , "%"+searchName+"%");
        }else{
            hql = "FROM Seed s";
            query=entityManager.createQuery(hql, Seed.class);
        }

        // lay du lieu dau tien
        query.setFirstResult((page - 1) * size);
        //limit
        query.setMaxResults(size);
        return query.getResultList();
    }

    @Override
    public Long countAllSeeds(String searchName) {
        String hql;
        TypedQuery<Long> query;
        if (searchName != null && !searchName.isEmpty()) {
            hql = "SELECT COUNT(s) FROM Seed s WHERE s.seedName LIKE :searchName";
            query = entityManager.createQuery(hql, Long.class);
            query.setParameter("searchName", "%" + searchName + "%");
        } else {
            hql = "SELECT COUNT(s) FROM Seed s";
            query = entityManager.createQuery(hql, Long.class);
        }
        return query.getSingleResult();
    }

    @Override
    public Seed findById(int seedId){
      return entityManager.createQuery("from Seed WHERE seedId = :seedId", Seed.class)
              .setParameter("seedId", seedId).getSingleResult();
    }


    @Override
    @Transactional
    public boolean save(Seed seed){
        try{
            entityManager.persist(seed);
            return true;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public boolean update(Seed seed){
        try{
            entityManager.merge(seed);
            return true;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public boolean delete(int seedId){
        try{
            Seed seed = findById(seedId);
            entityManager.remove(seed);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

}
