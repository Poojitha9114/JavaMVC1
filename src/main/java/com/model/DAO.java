package com.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DAO {
	
	public static Connection myCon() {
		Connection con=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/nnrg", "root", "vine96");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}
	public static int insert(Data d) {
		int res=0;
		
		try {
			Connection con=DAO.myCon();
			PreparedStatement pst=con.prepareStatement("insert into javajee3 values(?,?,?,?,?,?)");
			pst.setLong(1, d.getUserId());
			pst.setString(2, d.getPassword());
			pst.setString(3, d.getFullName());
			pst.setString(4, d.getEmail());
			pst.setLong(5, d.getPhoneNo());
			pst.setString(6, d.getGender());
			
			res=pst.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return res;
	}
	

}