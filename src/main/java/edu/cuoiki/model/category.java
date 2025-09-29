package edu.cuoiki.model;
import edu.cuoiki.anotation.Table;
import edu.cuoiki.anotation.Column;
import edu.cuoiki.anotation.Id;
import java.io.Serializable;
import java.util.Date;
@Table(name="category")
public class category implements Serializable, Base {
    @Id
    Long id;

    String name;
    String description;
    String imageName;

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }



    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String gettableName() {
        return "category";
    }

    @Override
    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }

    public category() {
    }
}
