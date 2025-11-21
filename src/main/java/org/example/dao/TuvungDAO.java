package org.example.dao;


import org.example.model.Tuvung;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TuvungDAO {
    private Connection conn;

    public TuvungDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Tuvung> getAll() throws SQLException {
        List<Tuvung> list = new ArrayList<>();
        String sql = "SELECT * FROM tuvung";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Tuvung tv = new Tuvung(
                    rs.getInt("MaTu"),
                    rs.getString("Tu"),
                    rs.getString("LoaiTu"),
                    rs.getInt("MaNguoiTao"),
                    rs.getString("NgayTao")
            );
            list.add(tv);
        }
        rs.close();
        st.close();
        return list;
    }
}

