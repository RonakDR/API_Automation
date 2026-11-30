package com.database.dao;

import com.database.DatabaseManager;
import com.db.model.CustomerDBModel;

import java.sql.*;

public class CustomerDao {

    private static final String CUSTOMER_QUERY= """
            select * from tr_customer where id=?
            """;

    public static CustomerDBModel getCustomerInfo(int custId) {
        ResultSet rs=null;
        CustomerDBModel customerDBModel = null;
        try {
            Connection con = DatabaseManager.getConnection();
            PreparedStatement stmt = con.prepareStatement(CUSTOMER_QUERY);
            stmt.setInt(1, custId);
            rs = stmt.executeQuery();
            while (rs.next()){
                customerDBModel=new CustomerDBModel(rs.getString("first_name"),
                        rs.getString("last_name"),rs.getString("mobile_number"),
                        rs.getString("mobile_number_alt"),rs.getString("email_id"),
                        rs.getString("email_id_alt"));
            }
        }catch(SQLException e){}

        return customerDBModel;
    }
}
