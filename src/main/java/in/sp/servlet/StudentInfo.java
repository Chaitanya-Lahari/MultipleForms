package in.sp.servlet;

import jakarta.servlet.RequestDispatcher;

import jakarta.servlet.ServletException;


import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import in.sp.jsp.StudentInformation;
import in.sp.jsp.Education;
import in.sp.jsp.Address;

/**
 * Servlet implementation class StudentInfo
 */
@WebServlet("/student")
public class StudentInfo extends HttpServlet {

		 @Override
		    protected void doGet(HttpServletRequest req, HttpServletResponse res)
		            throws IOException, ServletException {
		        doPost(req, res);
		    }

		    @Override
		    protected void doPost(HttpServletRequest req, HttpServletResponse res)
		            throws IOException, ServletException {

		        res.setContentType("text/html");
		        PrintWriter out = res.getWriter();


	        
	       

	        StudentInformation s = new StudentInformation();
	        Education e=new Education();
	        Address a=new Address();
	        
	      
	        try {
				BeanUtils.populate(s, req.getParameterMap());
				BeanUtils.populate(e,req.getParameterMap());
				BeanUtils.populate(a, req.getParameterMap());
				  

			} catch (IllegalAccessException | InvocationTargetException e1) {
				
				e1.printStackTrace();
			}
	        String name=s.getName();
	        String email=s.getEmail();
	        String password=s.getPassword();
	        String degree=e.getDegree();
	        String college=e.getCollege();
	        String state=a.getState();
	        String district=a.getDistrict();
	        String village=a.getVillage();
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            Connection con =  DriverManager.getConnection("jdbc:mysql://localhost:3306/JSP1", "root", "root");

	            PreparedStatement ps = con.prepareStatement("insert into Student(name,email,password) values(?,?,?)", java.sql.Statement.RETURN_GENERATED_KEYS);
               
              
	            ps.setString(1, name);
	            ps.setString(2,email);
	            ps.setString(3, password);
	          
	           
	            int count=ps.executeUpdate();
	            ResultSet rs=ps.getGeneratedKeys();
	            int studentId=0;
                if(rs.next()) {
                	studentId=rs.getInt(1);
                }
                PreparedStatement ps1=con.prepareStatement("insert into Education(student_id,degree,college) values(?,?,?)");
                ps1.setInt(1,studentId);
                ps1.setString(2, degree);
	            ps1.setString(3,college);
	            PreparedStatement ps2=con.prepareStatement("insert into Address(student_id,state,district,village) values(?,?,?,?)");
	            ps2.setInt(1, studentId);
	            ps2.setString(2, state);
	            ps2.setString(3, district);
	            ps2.setString(4, village);
	            int count1=ps1.executeUpdate();
	            int count2=ps2.executeUpdate();
	           
           if(count >0 && count1>0 && count2 >0) {
        	   out.println("<h3 style='colo:red'>Succeeded</h3>");
           }else {
        	   out.println("<h3 style='color:red'> Not succeded </h3>");
           }
	}catch(Exception e1) {
		e1.printStackTrace();
		res.setContentType("text/html");
        out.print("<h3 style='color:red'>"+e1.getMessage()+"</h3>");
        RequestDispatcher rd = req.getRequestDispatcher("/Forms.jsp");
        rd.include(req, res);
	}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	
}
}
