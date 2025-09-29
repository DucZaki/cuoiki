package edu.cuoiki.dao;

import edu.cuoiki.model.NguoiDungmodel;
import edu.cuoiki.DatabaseUtil;
import java.sql.Connection;

public class NguoiDungDAO extends GenericDAO<NguoiDungmodel> {

    public NguoiDungDAO() throws Exception {
        super(DatabaseUtil.getConnection());
    }
}
