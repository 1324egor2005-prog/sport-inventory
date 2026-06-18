package app.controllers;

import app.models.Ball;
import app.models.Brand;
import app.services.BallService;
import app.services.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/balls")
public class BallController {
    
    @Autowired
    private BallService ballService;
    
    @Autowired
    private BrandService brandService;
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("balls", ballService.findAll());
        return "balls/list";
    }
    
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("ball", new Ball());
        model.addAttribute("brands", brandService.findAll());
        return "balls/form";
    }
    
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("ball", ballService.findById(id));
        model.addAttribute("brands", brandService.findAll());
        return "balls/form";
    }
    
    @PostMapping("/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam String name,
                       @RequestParam double weight,
                       @RequestParam BigDecimal price,
                       @RequestParam(required = false) Long brandId,
                       @RequestParam(required = false) Double diameter,
                       @RequestParam(required = false) String material) {
        
        Brand brand = (brandId != null && brandId > 0) ? brandService.findById(brandId) : null;
        Ball ball;
        
        if (id != null && id > 0) {
            ball = ballService.findById(id);
            ball.setName(name);
            ball.setWeight(weight);
            ball.setPrice(price);
            ball.setBrand(brand);
            ball.setDiameter(diameter);
            ball.setMaterial(material);
        } else {
            if ((diameter == null || diameter == 0) && (material == null || material.isEmpty())) {
                ball = new Ball(name, weight, price);
                ball.setBrand(brand);
            } else {
                ball = new Ball(name, weight, price, brand, diameter, material);
            }
        }
        
        ballService.save(ball);
        return "redirect:/balls";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        ballService.deleteById(id);
        return "redirect:/balls";
    }
    
    @GetMapping("/info/{id}")
    @ResponseBody
    public String info(@PathVariable Long id) {
        Ball ball = ballService.findById(id);
        return ball != null ? ball.displayInfo() + "\n\n" + ball.checkCondition() : "Мяч не найден";
    }
    
    @GetMapping("/discount/{id}")
    @ResponseBody
    public String discount(@PathVariable Long id) {
        Ball ball = ballService.findById(id);
        if (ball != null) {
            ball.changePrice();
            ballService.save(ball);
            return "✅ Скидка 5% применена!\n\nНовая цена: " + ball.getPrice() + " руб.";
        }
        return "❌ Мяч не найден";
    }
    
    @GetMapping("/bounce/{id}")
    @ResponseBody
    public String bounce(@PathVariable Long id) {
        Ball ball = ballService.findById(id);
        return ball != null ? ball.bounce() : "Мяч не найден";
    }
    
    @GetMapping("/checkRebound/{id}")
    @ResponseBody
    public String checkRebound(@PathVariable Long id) {
        Ball ball = ballService.findById(id);
        return ball != null ? ball.checkRebound() : "Мяч не найден";
    }
}