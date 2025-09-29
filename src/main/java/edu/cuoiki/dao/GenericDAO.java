package edu.cuoiki.dao;
import edu.cuoiki.model.Base;
import edu.cuoiki.DatabaseUtil;
import edu.cuoiki.model.NguoiDungmodel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GenericDAO<T extends Base> {
    public final Connection conn;
    public GenericDAO(Connection conn) {
        this.conn = conn;
    }
//    public void delete(T entity) throws Exception {
//        String sql = "Delete from" + entity.gettableName() + "where id =?";
//        PreparedStatement pstmt = conn.prepareStatement(sql);
//        pstmt.setLong(1, entity.getId());
//    }
    public int soluong(T entity) throws Exception {
        String sql = "select count(*) from " + entity.gettableName();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            return rs.getInt(1);
        }
        return 0;
    }
    public List<NguoiDungmodel> getall(T entity) throws Exception {
        ArrayList<NguoiDungmodel> ls= new ArrayList<NguoiDungmodel>();
        String sql = "select * from " + entity.gettableName();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            NguoiDungmodel user = new NguoiDungmodel();
            user.setId(rs.getLong("id"));
            user.setUsername(rs.getString("username"));
            user.setFullname(rs.getString("fullname"));
            user.setEmail(rs.getString("email"));
            user.setPhonenumber(rs.getString("phoneNumbder"));
            user.setGender(rs.getBoolean("gender"));
            user.setRole(rs.getString("role"));
            user.setAddress(rs.getString("address"));
            rs.close();
            pstmt.close();
            conn.close();
        }
        return ls;
    }

}