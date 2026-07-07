//service code

public int createStudent(Student s) {

    Connection con = null;

    try {
        con = db.getconnection();

        TransactionManager.begin(con);

        int result = studentDAO.saveStudent(con, s);

        TransactionManager.commit(con);

        return result;

    } catch (Exception e) {

        TransactionManager.rollback(con);
        return 0;

    } finally {

        TransactionManager.end(con);
        db.closeConnection(con);
    }
}

//dao code 
public int saveStudent(String name, String classId) {

    Connection con = null;
    PreparedStatement ps = null;

    try {
        con = getConnection();

        String sql = "INSERT INTO student(name, class_id) VALUES (?, ?)";

        ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, classId);

        return ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
        return 0;

    } finally {
        try { if (ps != null) ps.close(); } catch (Exception ignored) {}
        close(con);
    }
}