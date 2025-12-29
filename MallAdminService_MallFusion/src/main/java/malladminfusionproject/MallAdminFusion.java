package malladminfusionproject;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mall_admin")
public class MallAdminFusion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int mallAdminId;

    private String name;
    private String role;
    private double salary;

    
    public MallAdminFusion() {
    }

    
    public MallAdminFusion(String name, String role, double salary) {
        this.name = name;
        this.role = role;
        this.salary = salary;
    }

    //Getters and Setters

    public int getMallAdminId() {
        return mallAdminId;
    }

    public void setMallAdminId(int mallAdminId) {
        this.mallAdminId = mallAdminId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
