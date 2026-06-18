package app.services;

import app.models.Racket;
import app.repos.RacketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class RacketService {
    
    @Autowired
    private RacketRepository racketRepository;
    
    public List<Racket> findAll() {
        List<Racket> rackets = new ArrayList<>();
        racketRepository.findAll().forEach(rackets::add);
        return rackets;
    }
    
    public Racket findById(Long id) {
        return racketRepository.findById(id).orElse(null);
    }
    
    public void save(Racket racket) {
        racketRepository.save(racket);
    }
    
    public void deleteById(Long id) {
        racketRepository.deleteById(id);
    }
}