package ra.demo.Repository;

import org.springframework.transaction.annotation.Transactional;
import ra.demo.Model.Seed;

import java.util.List;

public interface SeedRepository {
    List<Seed> findAllSeed();

    List<Seed> findByPage(int page, int size, String searchName);

    Long countAllSeeds(String searchName);

    Seed findById(int seedId);

    @Transactional
    boolean save(Seed seed);

    @Transactional
    boolean update(Seed seed);

    @Transactional
    boolean delete(int seedId);
}
