package app.models;

import java.math.BigDecimal;
import javax.persistence.*;

@Entity
@Table(name = "rackets")
@PrimaryKeyJoinColumn(name = "id")
public class Racket extends SportInventory {
    
    private Double tension;
    private String racketType;
    
    public Racket() {
        super();
    }
    
    public Racket(String name, double weight, BigDecimal price) {
        super.setName(name);
        super.setWeight(weight);
        super.setPrice(price);
        this.tension = 22.0;
        this.racketType = "Стандартная";
        super.setType("Racket");
    }
    
    public Racket(String name, double weight, BigDecimal price, Brand brand, Double tension, String racketType) {
        super.setName(name);
        super.setWeight(weight);
        super.setPrice(price);
        super.setBrand(brand);
        this.tension = tension;
        this.racketType = racketType;
        super.setType("Racket");
    }
    
    public String displayInfo() {
        String brandName = (getBrand() != null) ? getBrand().getName() : "Не указан";
        return "--- РАКЕТКА: " + getName() + " ---\n" +
               "  Вес: " + getWeight() + " кг\n" +
               "  Цена: " + getPrice() + " руб.\n" +
               "  Натяжение: " + tension + " кг\n" +
               "  Тип: " + racketType + "\n" +
               "  Производитель: " + brandName;
    }
    
    public String checkCondition() {
        if (tension != null && tension >= 20.0) {
            return getName() + ": натяжение в норме";
        } else {
            return getName() + ": слабое натяжение, нужна перетяжка";
        }
    }
    
    public void changePrice() {
        setPrice(getPrice().multiply(new BigDecimal("0.95")));
    }
    
    public String restring(double newTension) {
        this.tension = newTension;
        return getName() + ": перетянута до " + tension + " кг";
    }
    
    public String adjustHandle() {
        return getName() + ": рукоятка отрегулирована";
    }
    
    public Double getTension() { return tension; }
    public void setTension(Double tension) { this.tension = tension; }
    
    public String getRacketType() { return racketType; }
    public void setRacketType(String racketType) { this.racketType = racketType; }
}