package edu.cuoiki.dao;

import edu.cuoiki.DatabaseUtil;
import edu.cuoiki.model.orders;

import java.sql.Connection;

public class orderDAO extends GenericDAO<orders> {
    public orderDAO() throws Exception {
        super(DatabaseUtil.getConnection());
    }
}
