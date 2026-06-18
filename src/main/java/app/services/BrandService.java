package app.services;

import app.models.Brand;
import app.repos.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class BrandService {
    
    @Autowired
    private BrandRepository brandRepository;
    
    public List<Brand> findAll() {
        List<Brand> brands = new ArrayList<>();
        brandRepository.findAll().forEach(brands::add);
        return brands;
    }
    
    public Brand findById(Long id) {
        return brandRepository.findById(id).orElse(null);
    }
    
    public void save(Brand brand) {
        brandRepository.save(brand);
    }
    
    public void deleteById(Long id) {
        brandRepository.deleteById(id);
    }
}