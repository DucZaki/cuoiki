package edu.cuoiki.dao;

import edu.cuoiki.DatabaseUtil;
import edu.cuoiki.model.NguoiDungmodel;
import edu.cuoiki.model.category;
import edu.cuoiki.model.product;

import java.sql.Connection;

public class test {
    public static void main(String[] args) throws Exception {
        try {
            NguoiDungDAO nguoidung = new NguoiDungDAO();
            ProductDAO pr=new ProductDAO();
            CategoryDAO cat=new CategoryDAO();
            int soluong3 = cat.soluong(new category());
            int soluong2 = pr.soluong(new product());
            int soluong1 =nguoidung.soluong(new NguoiDungmodel());
            nguoidung.getall(new NguoiDungmodel());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
