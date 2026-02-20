package hibernate;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "order_item")
public class OrderItem implements Serializable{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "or_item_id")
    private int or_item_id;
    
    @ManyToOne
    @JoinColumn(name = "orders_order_id")
    private Orders orders;
    
    @Column(name = "or_item_qty")
    private int or_item_qty;
    
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    public OrderItem() {
    }

    public int getOr_item_id() {
        return or_item_id;
    }

    public void setOr_item_id(int or_item_id) {
        this.or_item_id = or_item_id;
    }

    public Orders getOrders() {
        return orders;
    }

    public void setOrders(Orders orders) {
        this.orders = orders;
    }

    public int getOr_item_qty() {
        return or_item_qty;
    }

    public void setOr_item_qty(int or_item_qty) {
        this.or_item_qty = or_item_qty;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
    
    
    
}
