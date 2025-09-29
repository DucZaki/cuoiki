package edu.cuoiki.model;
import edu.cuoiki.anotation.Table;
import edu.cuoiki.anotation.Column;
import edu.cuoiki.anotation.Id;
import java.io.Serializable;
import java.util.Date;
@Table(name="product_review")
public class product_review implements  Serializable {
    @Id
    @Column(name="id")
    Long id;
    Long userid;
    Long productid;
    byte ratingscore;
    String content;
    boolean isShow;
    Date createAt;
    Date updateAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(Date updateAt) {
        this.updateAt = updateAt;
    }

    public Date getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Date createAt) {
        this.createAt = createAt;
    }

    public boolean isShow() {
        return isShow;
    }

    public void setShow(boolean show) {
        isShow = show;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public byte getRatingscore() {
        return ratingscore;
    }

    public void setRatingscore(byte ratingscore) {
        this.ratingscore = ratingscore;
    }

    public Long getProductid() {
        return productid;
    }

    public void setProductid(Long productid) {
        this.productid = productid;
    }

    public Long getUserid() {
        return userid;
    }

    public void setUserid(Long userid) {
        this.userid = userid;
    }

    public product_review() {
    }
}
