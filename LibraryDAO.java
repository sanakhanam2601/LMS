import java.sql.*;

public class LibraryDAO {
    public void addBook(Book b) throws SQLException {
        String sql = "INSERT INTO books VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, b.getBookId()); ps.setString(2, b.getBookName()); ps.setString(3, b.getAuthor()); ps.setInt(4, b.getAvailableCopies());
            ps.executeUpdate(); System.out.println("Book added.");
        }
    }
    public void viewBooks() throws SQLException {
        try (Connection con = DBConnection.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM books WHERE availableCopies > 0")) {
            System.out.println("\nAvailable Books:");
            while (rs.next()) System.out.println(rs.getInt("bookId") + " | " + rs.getString("bookName") + " | " + rs.getString("author") + " | Copies: " + rs.getInt("availableCopies"));
        }
    }
    public void searchBook(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("SELECT * FROM books WHERE bookId=?")) {
            ps.setInt(1,id); try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) System.out.println(rs.getInt("bookId") + " | " + rs.getString("bookName") + " | " + rs.getString("author") + " | Copies: " + rs.getInt("availableCopies"));
                else System.out.println("Book not found.");
            }
        }
    }
    public void registerMember(LibraryMember m) throws SQLException {
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("INSERT INTO members VALUES (?, ?, ?)")) {
            ps.setInt(1,m.getMemberId()); ps.setString(2,m.getMemberName()); ps.setString(3,m.getMemberType()); ps.executeUpdate();
            System.out.println(m.getMemberType()+" member registered. Borrow limit: "+m.calculateBorrowLimit());
        }
    }
    public void issueBook(int memberId, int bookId) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                String type;
                try (PreparedStatement ps=con.prepareStatement("SELECT memberType FROM members WHERE memberId=?")) { ps.setInt(1,memberId); try(ResultSet rs=ps.executeQuery()){ if(!rs.next()) {System.out.println("Member not found.");con.rollback();return;} type=rs.getString(1);} }
                int limit = type.equalsIgnoreCase("Faculty") ? 5 : 3;
                try (PreparedStatement ps=con.prepareStatement("SELECT COUNT(*) FROM issued_books WHERE memberId=?")) { ps.setInt(1,memberId); try(ResultSet rs=ps.executeQuery()){rs.next();if(rs.getInt(1)>=limit){System.out.println("Borrow limit reached.");con.rollback();return;}} }
                try (PreparedStatement ps=con.prepareStatement("UPDATE books SET availableCopies=availableCopies-1 WHERE bookId=? AND availableCopies>0")) {ps.setInt(1,bookId);if(ps.executeUpdate()==0){System.out.println("Book unavailable or not found.");con.rollback();return;}}
                try (PreparedStatement ps=con.prepareStatement("INSERT INTO issued_books(memberId,bookId) VALUES (?,?)")) {ps.setInt(1,memberId);ps.setInt(2,bookId);ps.executeUpdate();}
                con.commit(); System.out.println("Book issued successfully.");
            } catch(SQLException e){con.rollback();throw e;} finally {con.setAutoCommit(true);}
        }
    }
    public void returnBook(int memberId,int bookId) throws SQLException {
        try(Connection con=DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                int deleted;
                try(PreparedStatement ps=con.prepareStatement("DELETE FROM issued_books WHERE memberId=? AND bookId=?")){ps.setInt(1,memberId);ps.setInt(2,bookId);deleted=ps.executeUpdate();}
                if(deleted==0){System.out.println("No matching issued book found.");con.rollback();return;}
                try(PreparedStatement ps=con.prepareStatement("UPDATE books SET availableCopies=availableCopies+1 WHERE bookId=?")){ps.setInt(1,bookId);ps.executeUpdate();}
                con.commit();System.out.println("Book returned successfully.");
            }catch(SQLException e){con.rollback();throw e;}finally{con.setAutoCommit(true);}
        }
    }
}
