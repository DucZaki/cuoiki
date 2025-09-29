package edu.cuoiki.model;
import edu.cuoiki.anotation.Table;
import edu.cuoiki.anotation.Column;
import edu.cuoiki.anotation.Id;
import java.io.Serializable;
@Table(name ="user")
public class NguoiDungmodel implements Serializable,Base {
    @Id
    @Column(name="id")
    Long id;
    @Column(name="username")
    String username;
    @Column(name="password")
    String password;
    @Column(name="email")
    String email;
    @Column(name="fullname")
    String fullname;
    @Column(name="phonenumber")
    String phonenumber;
    @Column(name="gender")
    Boolean gender;   // true hoặc false
    @Column(name="address")
    String address;
    @Column(name="role")
    String role;

    @Override
    public String gettableName() {
        return "user";
    }

    @Override
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public NguoiDungmodel(Long id, String role, String address, boolean active, String phonenumber, String fullname, String email, String password, String username) {

        this.id = id;
        this.role = role;
        this.address = address;
        this.gender = active;
        this.phonenumber = phonenumber;
        this.fullname = fullname;
        this.email = email;
        this.password = password;
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname)
    {
        this.fullname = fullname;
    }
    public String getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

    public Boolean getGender() {
        return gender;
    }

    public void setGender(Boolean gender) {
        this.gender = gender;
    }
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public NguoiDungmodel() {
    }


}
