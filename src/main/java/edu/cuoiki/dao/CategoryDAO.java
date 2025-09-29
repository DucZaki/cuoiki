package edu.cuoiki.dao;

import edu.cuoiki.DatabaseUtil;
import edu.cuoiki.model.category;

import java.sql.Connection;

public class CategoryDAO extends GenericDAO<category>{
    public CategoryDAO() throws Exception {
        super(DatabaseUtil.getConnection());
    }
}
