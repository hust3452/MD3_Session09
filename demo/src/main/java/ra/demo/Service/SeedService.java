package ra.demo.Service;

import ra.demo.Model.Seed;

import java.util.List;

public interface SeedService {
    List<Seed> findAllSeed();

    List<Seed> findByPage(int page, int size, String searchName);

    Seed findById(int seedId);

    boolean create(Seed seed);

    boolean update(Seed seed);

    boolean delete(int seedId);

    Long countAllSeeds(String searchName);
}
