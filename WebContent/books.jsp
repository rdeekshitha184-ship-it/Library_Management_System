<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Library Management System</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; background-color: #f0f0f0; }
        h1 { color: #4a148c; text-align: center; }
        table { width: 100%; border-collapse: collapse; background: white; }
        th { background-color: #4a148c; color: white; padding: 10px; }
        td { padding: 10px; border: 1px solid #ddd; text-align: center; }
        tr:hover { background-color: #f5f5f5; }
        .form-box { background: white; padding: 20px; margin-bottom: 20px; border-radius: 8px; }
        input[type="text"], input[type="number"] { padding: 8px; margin: 5px; width: 200px; }
        input[type="submit"] { background-color: #4a148c; color: white; padding: 8px 20px; border: none; cursor: pointer; border-radius: 4px; }
        .delete-btn { background-color: red; color: white; padding: 5px 15px; border: none; cursor: pointer; border-radius: 4px; }
        .search-btn { background-color: green; color: white; padding: 8px 20px; border: none; cursor: pointer; border-radius: 4px; }
        .session-info { background: #e8f5e9; padding: 10px; margin-bottom: 10px; border-radius: 4px; }
    </style>
</head>
<body>
    <h1>📚 Library Management System</h1>

    <div class="session-info">
        <b>Last Visited:</b> <%= session.getAttribute("lastVisited") %>
    </div>

    <div class="form-box">
        <h3>➕ Add New Book</h3>
        <form method="post" action="books">
            <input type="hidden" name="action" value="add"/>
            <input type="text" name="title" placeholder="Book Title" required/>
            <input type="text" name="author" placeholder="Author Name" required/>
            <input type="number" name="price" placeholder="Price" required/>
            <input type="submit" value="Add Book"/>
        </form>
    </div>

    <div class="form-box">
        <h3>🔍 Search Book</h3>
        <form method="get" action="books">
            <input type="text" name="keyword" placeholder="Enter title or author"/>
            <input type="submit" value="Search" class="search-btn"/>
            <a href="books"><button type="button">Show All</button></a>
        </form>
    </div>

    <h3>📋 All Books</h3>
    <table>
        <tr>
            <th>ID</th><th>Title</th><th>Author</th><th>Price (₹)</th><th>Action</th>
        </tr>
        <%
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_db", "root", "root123");

            String deleteId = request.getParameter("deleteId");
            if(deleteId != null) {
                PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE id=?");
                ps.setInt(1, Integer.parseInt(deleteId));
                ps.executeUpdate();
            }

            String keyword = request.getParameter("keyword");
            String query = "SELECT * FROM books";
            if(keyword != null && !keyword.trim().isEmpty()) {
                query = "SELECT * FROM books WHERE title LIKE '%" + keyword.trim() + "%' OR author LIKE '%" + keyword.trim() + "%'";
            }

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            while(rs.next()) {
        %>
        <tr>
            <td><%= rs.getInt("id") %></td>
            <td><%= rs.getString("title") %></td>
            <td><%= rs.getString("author") %></td>
            <td><%= rs.getDouble("price") %></td>
            <td>
                <form method="get" action="books">
                    <input type="hidden" name="deleteId" value="<%= rs.getInt("id") %>"/>
                    <input type="submit" value="🗑 Delete" class="delete-btn"
                           onclick="return confirm('Delete this book?')"/>
                </form>
            </td>
        </tr>
        <%
            }
            con.close();
        } catch(Exception e) {
            out.println("Error: " + e.getMessage());
        }
        %>
    </table>
</body>
</html>