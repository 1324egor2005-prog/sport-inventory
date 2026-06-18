package app.services;

import app.models.Ball;
import app.repos.BallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class BallService {
    
    @Autowired
    private BallRepository ballRepository;
    
    public List<Ball> findAll() {
        List<Ball> balls = new ArrayList<>();
        ballRepository.findAll().forEach(balls::add);
        return balls;
    }
    
    public Ball findById(Long id) {
        return ballRepository.findById(id).orElse(null);
    }
    
    public void save(Ball ball) {
        ballRepository.save(ball);
    }
    
    public void deleteById(Long id) {
        ballRepository.deleteById(id);
    }
}