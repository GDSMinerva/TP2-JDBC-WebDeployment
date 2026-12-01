
<%@ page import="java.sql.*" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>
</head>
<body>

    <h1>Student List</h1>

    <table border="1" cellpadding="10">
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Section</th>
            <th>Grade</th>
        </tr>

<%
    // PostgreSQL database configuration
    String URL = "jdbc:postgresql://localhost:5432/isimm_lab2";
    String USER = "postgres";
    String PASS = "password";

    try {
        // Load PostgreSQL driver
        Class.forName("org.postgresql.Driver");

        // Establish connection
        Connection con = DriverManager.getConnection(URL, USER, PASS);

        // Execute SQL query
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        // Display students
        while (rs.next()) {
%>

        <tr>
            <td><%= rs.getInt("id") %></td>
            <td><%= rs.getString("name") %></td>
            <td><%= rs.getString("section") %></td>
            <td><%= rs.getDouble("grade") %></td>
        </tr>

<%
        }

        // Close resources
        rs.close();
        st.close();
        con.close();

    } catch (Exception e) {
        out.println("<p>Error: " + e.getMessage() + "</p>");
    }
%>

    </table>

    <br>

    <a href="index.jsp">Back to Home</a>

</body>
</html>
