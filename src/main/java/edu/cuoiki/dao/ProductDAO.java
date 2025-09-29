package edu.cuoiki.dao;

import java.sql.Connection;
import edu.cuoiki.DatabaseUtil;
import edu.cuoiki.model.product;

public class ProductDAO extends GenericDAO<product>{
    public ProductDAO() throws Exception {
        super(DatabaseUtil.getConnection());
    }
}
