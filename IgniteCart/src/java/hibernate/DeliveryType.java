package hibernate;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "delivery_type")
public class DeliveryType implements Serializable{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "delivery_type_id")
    private int delivery_type_id;
    
    @Column(name = "name", length = 20, nullable = false)
    private String name;
    
    @Column(name = "price", nullable = false)
    private double price;

    public DeliveryType() {
    }

    public int getDelivery_type_id() {
        return delivery_type_id;
    }

    public void setDelivery_type_id(int delivery_type_id) {
        this.delivery_type_id = delivery_type_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
 
    
    
}
