package hibernate;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "order_status")
public class OrderStatus implements Serializable{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "or_status_id")
    private int or_status_id;
    
    @Column(name = "status", length = 45, nullable = false)
    private String status;

    public OrderStatus() {
    }

    public int getOr_status_id() {
        return or_status_id;
    }

    public void setOr_status_id(int or_status_id) {
        this.or_status_id = or_status_id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    
}
