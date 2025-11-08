package ra.demo.Service.Imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.demo.Model.Seed;
import ra.demo.Repository.SeedRepository;
import ra.demo.Service.SeedService;

import java.util.List;

@Service
public class SeedServiceImp implements SeedService {
    @Autowired
    private SeedRepository seedRepository;

    @Override
    public List<Seed> findAllSeed() {
        return seedRepository.findAllSeed();
    }

    @Override
    public List<Seed> findByPage(int page, int size, String searchName){
        return seedRepository.findByPage(page,size,searchName);
    }

    @Override
    public Seed findById(int seedId){
        return seedRepository.findById(seedId);
    }

    @Override
   public boolean create(Seed seed){
      return seedRepository.save(seed);
    }

    @Override
    public boolean update(Seed seed){
        return seedRepository.update(seed);
    }

    @Override
    public boolean delete(int seedId){
        return seedRepository.delete(seedId);
    }

    @Override
    public Long countAllSeeds(String searchName){
        return seedRepository.countAllSeeds(searchName);
    }
}
