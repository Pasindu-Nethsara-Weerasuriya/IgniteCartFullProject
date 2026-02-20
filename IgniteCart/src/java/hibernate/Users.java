package hibernate;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity

@Table(name = "users")

public class Users implements Serializable{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "uid")
    private int uid;
    
    @Column(name = "fname",length = 50,nullable = false)
    private String fname;
    
    @Column(name = "lname",length = 50,nullable = false)
    private String lname;
    
    @Column(name = "email",length = 100,nullable = false)
    private String email;
    
    @Column(name = "password",length = 10,nullable = false)
    private String password;
    
    @Column(name = "mobile",length = 10,nullable = false)
    private String mobile;
    
    @Column(name = "joined_date",nullable = false)
    private Date joined_date;
    
    @Column(name = "verification_code",length = 25,nullable = false)
    private String verification_code;
    
    @ManyToOne
    @JoinColumn(name = "user_status_id")
    private UsersStatus usersStatus;

    public Users() {
    }

    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public Date getJoined_date() {
        return joined_date;
    }

    public void setJoined_date(Date joined_date) {
        this.joined_date = joined_date;
    }

    public String getVerification_code() {
        return verification_code;
    }

    public void setVerification_code(String verification_code) {
        this.verification_code = verification_code;
    }

    public UsersStatus getUsersStatus() {
        return usersStatus;
    }

    public void setUsersStatus(UsersStatus usersStatus) {
        this.usersStatus = usersStatus;
    }        
    
}
