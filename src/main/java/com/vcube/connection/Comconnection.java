package com.vcube.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class Comconnection {
	static Connection con = null;

	public static Connection getconnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/slot", "root", "root");

		} catch (Exception e) {
			System.out.println(e);
		}
		return con;
	}
}
