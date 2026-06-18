package app.controllers;

import app.models.Brand;
import app.models.SportInventory;
import app.services.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/brands")
public class BrandController {
    
    @Autowired
    private BrandService brandService;
    
    @GetMapping
    public String list(Model model) {
        model.addAttribute("brands", brandService.findAll());
        return "brands/list";
    }
    
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("brand", new Brand());
        return "brands/form";
    }
    
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("brand", brandService.findById(id));
        return "brands/form";
    }
    
    @PostMapping("/save")
    public String save(@ModelAttribute Brand brand) {
        brandService.save(brand);
        return "redirect:/brands";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        brandService.deleteById(id);
        return "redirect:/brands";
    }
    
    @GetMapping("/view/{id}")
    public String viewBrand(@PathVariable Long id, Model model) {
        Brand brand = brandService.findById(id);
        if (brand == null) {
            return "redirect:/brands";
        }
        
        List<SportInventory> items = brand.getItems();
        
        model.addAttribute("brand", brand);
        model.addAttribute("items", items);
        model.addAttribute("totalItems", items.size());
        
        return "brands/view";
    }
}