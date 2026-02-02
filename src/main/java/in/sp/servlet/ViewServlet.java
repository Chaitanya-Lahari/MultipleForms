package in.sp.servlet;

import java.io.IOException;
import java.util.*;

import in.sp.jsp.StudentInformation;
import in.sp.jsp.User;
import in.sp.jsp.Education;
import in.sp.jsp.Address;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/view")
public class ViewServlet extends HttpServlet {
	 @Override
	 protected void doGet(HttpServletRequest req, HttpServletResponse res)
	            throws IOException, ServletException {
	        doPost(req, res);
	    }
   @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
	   List<User> users = new ArrayList<>();

        List<StudentInformation> list= new ArrayList<>();
        List<Education> list2=new ArrayList<>();
        List<Address> list3=new ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/JSP1", "root", "root");

            /* =======================
               1️⃣ FETCH STUDENTS
               ======================= */
            PreparedStatement ps3 =
                con.prepareStatement("SELECT s.id, s.name,s.email,s.password,"+
            "e.degree,e.college, "+
             "a.state,a.district,a.village " +
            "from Student s " +
             "join Education e on s.id=e.student_id "+
              "join Address a on s.id=a.student_id");
            
            
            ResultSet rs = ps3.executeQuery();
            while(rs.next()) {
            	User user=new User();
            	StudentInformation s=new StudentInformation();
            	Education e=new Education();
            	Address a=new Address();
            	s.setId(rs.getInt("id"));
            	s.setName(rs.getString("name"));
            	s.setEmail(rs.getString("email"));
            	s.setPassword(rs.getString("password"));
            	e.setDegree(rs.getString("degree"));
            	e.setCollege(rs.getString("college"));
            	a.setState(rs.getString("state"));
            	a.setDistrict(rs.getString("district"));
            	a.setVillage(rs.getString("village"));
            	
            	user.setStudent(s);
            	user.setEducation(e);
            	user.setAddress(a);
            	users.add(user);
            }
            
          con.close();
   } catch (Exception e) {
       e.printStackTrace();
   }
        req.setAttribute("users", users);
      
        req.getRequestDispatcher("view.jsp").forward(req, res);

   }
}
