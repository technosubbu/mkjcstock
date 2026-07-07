package com.mkjcstock.dao.connection.Manager.Manager_Code;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.mkjcstock.dao.base.BaseDAO;
import com.mkjcstock.dao.transaction.TransactionManager;

public class StudentDAO extends BaseDAO {

    public int saveStudent(String name, String classId) {

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = getConnection();

            TransactionManager.begin(con);

            String sql = "INSERT INTO student(name, class_id) VALUES (?, ?)";

            ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, classId);

            int result = ps.executeUpdate();

            TransactionManager.commit(con);
            return result;

        } catch (Exception e) {

            TransactionManager.rollback(con);
            e.printStackTrace();
            return 0;

        } finally {

            TransactionManager.end(con);

            try {
                if (ps != null) ps.close();
            } catch (Exception ignored) {}

            TransactionManager.closeConnection(con);
        }
    }
}