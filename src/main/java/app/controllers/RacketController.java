package app.controllers;

import app.models.Racket;
import app.models.Brand;
import app.services.RacketService;
import app.services.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/rackets")
public class RacketController {
    
    @Autowired
    private RacketService racketService;
    
    @Autowired
    private BrandService brandService;
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("rackets", racketService.findAll());
        return "rackets/list";
    }
    
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("racket", new Racket());
        model.addAttribute("brands", brandService.findAll());
        return "rackets/form";
    }
    
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("racket", racketService.findById(id));
        model.addAttribute("brands", brandService.findAll());
        return "rackets/form";
    }
    
    @PostMapping("/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam String name,
                       @RequestParam double weight,
                       @RequestParam BigDecimal price,
                       @RequestParam(required = false) Long brandId,
                       @RequestParam(required = false) Double tension,
                       @RequestParam(required = false) String racketType) {
        
        Brand brand = (brandId != null && brandId > 0) ? brandService.findById(brandId) : null;
        Racket racket;
        
        if (id != null && id > 0) {
            racket = racketService.findById(id);
            racket.setName(name);
            racket.setWeight(weight);
            racket.setPrice(price);
            racket.setBrand(brand);
            racket.setTension(tension);
            racket.setRacketType(racketType);
        } else {
            if ((tension == null || tension == 0) && (racketType == null || racketType.isEmpty())) {
                racket = new Racket(name, weight, price);
                racket.setBrand(brand);
            } else {
                racket = new Racket(name, weight, price, brand, tension, racketType);
            }
        }
        
        racketService.save(racket);
        return "redirect:/rackets";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        racketService.deleteById(id);
        return "redirect:/rackets";
    }
    
    @GetMapping("/info/{id}")
    @ResponseBody
    public String info(@PathVariable Long id) {
        Racket racket = racketService.findById(id);
        return racket != null ? racket.displayInfo() + "\n\n" + racket.checkCondition() : "Ракетка не найдена";
    }
    
    @GetMapping("/discount/{id}")
    @ResponseBody
    public String discount(@PathVariable Long id) {
        Racket racket = racketService.findById(id);
        if (racket != null) {
            racket.changePrice();
            racketService.save(racket);
            return "✅ Скидка 5% применена!\n\nНовая цена: " + racket.getPrice() + " руб.";
        }
        return "❌ Ракетка не найдена";
    }
    
    @GetMapping("/restring/{id}")
    @ResponseBody
    public String restring(@PathVariable Long id, @RequestParam(defaultValue = "25") double tension) {
        Racket racket = racketService.findById(id);
        return racket != null ? racket.restring(tension) : "Ракетка не найдена";
    }
    
    @GetMapping("/adjustHandle/{id}")
    @ResponseBody
    public String adjustHandle(@PathVariable Long id) {
        Racket racket = racketService.findById(id);
        return racket != null ? racket.adjustHandle() : "Ракетка не найдена";
    }
}