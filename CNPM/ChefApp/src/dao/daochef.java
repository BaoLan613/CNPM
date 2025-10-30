package dao;

import dbconnect.dbconnect;
import model.Chef;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class daochef {
    public List<Chef> getAll() {
        List<Chef> list = new ArrayList<>();
        String sql = "SELECT * FROM monan";
        try (Connection conn = dbconnect.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Chef(
                    rs.getInt("id"),
                    rs.getString("ten_mon"),
                    rs.getString("trang_thai"),
                    rs.getInt("so_luong"),
                    rs.getInt("so_ban"),                   
                    rs.getString("ghi_chu")                                    
                ));
                //list.add(ma);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
