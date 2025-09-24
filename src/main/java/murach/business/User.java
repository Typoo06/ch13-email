package murach.business;

import java.io.Serializable;
import javax.persistence.*;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity                 // KHÔNG đặt name="Users" để tránh nhầm với tên bảng
@Table(name = "Users", schema = "dbo") // đặt tên bảng rõ ràng
@Access(AccessType.FIELD)              // ép JPA đọc annotation trên field
public class User implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // SQL Server IDENTITY
    @Column(name = "UserId")
    private Long userId;       // dùng Long (wrapper) để có thể = null khi insert

    @Column(name = "Email", nullable = false)
    private String email;

    @Column(name = "FirstName")
    private String firstName;

    @Column(name = "LastName")
    private String lastName;

    public User() {}

    // KHÔNG có userId trong constructor
    public User(String email, String firstName, String lastName) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}