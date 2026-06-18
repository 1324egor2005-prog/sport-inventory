package app.models;

import java.math.BigDecimal;
import javax.persistence.*;

@Entity
@Table(name = "balls")
@PrimaryKeyJoinColumn(name = "id")
public class Ball extends SportInventory {
    
    private Double diameter;
    private String material;
    
    public Ball() {
        super();
    }
    
    public Ball(String name, double weight, BigDecimal price) {
        super.setName(name);
        super.setWeight(weight);
        super.setPrice(price);
        this.diameter = 22.0;
        this.material = "Кожа";
        super.setType("Ball");
    }
    
    public Ball(String name, double weight, BigDecimal price, Brand brand, Double diameter, String material) {
        super.setName(name);
        super.setWeight(weight);
        super.setPrice(price);
        super.setBrand(brand);
        this.diameter = diameter;
        this.material = material;
        super.setType("Ball");
    }
    
    public String displayInfo() {
        String brandName = (getBrand() != null) ? getBrand().getName() : "Не указан";
        return "--- МЯЧ: " + getName() + " ---\n" +
               "  Вес: " + getWeight() + " кг\n" +
               "  Цена: " + getPrice() + " руб.\n" +
               "  Диаметр: " + diameter + " см\n" +
               "  Материал: " + material + "\n" +
               "  Производитель: " + brandName;
    }
    
    public String checkCondition() {
        if (diameter != null && diameter > 20.0) {
            return getName() + ": мяч хорошо накачан";
        } else {
            return getName() + ": мяч спущен, нужна подкачка";
        }
    }
    
    public void changePrice() {
        setPrice(getPrice().multiply(new BigDecimal("0.95")));
    }
    
    public String bounce() {
        return getName() + ": мяч подброшен!";
    }
    
    public String checkRebound() {
        double rebound = (diameter != null ? diameter : 0) * 0.5;
        return getName() + ": высота отскока " + rebound + " см";
    }
    
    public Double getDiameter() { return diameter; }
    public void setDiameter(Double diameter) { this.diameter = diameter; }
    
    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }
}