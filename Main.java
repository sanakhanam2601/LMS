import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); LibraryDAO dao = new LibraryDAO();
        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book\n2. View Available Books\n3. Search Book\n4. Register Student\n5. Register Faculty\n6. Issue Book\n7. Return Book\n8. Exit");
            System.out.print("Enter choice: "); int choice = sc.nextInt(); sc.nextLine();
            try {
                switch(choice) {
                    case 1: System.out.print("Book ID: ");int bid=sc.nextInt();sc.nextLine();System.out.print("Book name: ");String bn=sc.nextLine();System.out.print("Author: ");String au=sc.nextLine();System.out.print("Copies: ");int cp=sc.nextInt();sc.nextLine();dao.addBook(new Book(bid,bn,au,cp));break;
                    case 2: dao.viewBooks();break;
                    case 3: System.out.print("Book ID: ");dao.searchBook(sc.nextInt());sc.nextLine();break;
                    case 4: System.out.print("Member ID: ");int sid=sc.nextInt();sc.nextLine();System.out.print("Student name: ");String sn=sc.nextLine();dao.registerMember(new StudentMember(sid,sn));break;
                    case 5: System.out.print("Member ID: ");int fid=sc.nextInt();sc.nextLine();System.out.print("Faculty name: ");String fn=sc.nextLine();dao.registerMember(new FacultyMember(fid,fn));break;
                    case 6: System.out.print("Member ID: ");int im=sc.nextInt();System.out.print("Book ID: ");int ib=sc.nextInt();sc.nextLine();dao.issueBook(im,ib);break;
                    case 7: System.out.print("Member ID: ");int rm=sc.nextInt();System.out.print("Book ID: ");int rb=sc.nextInt();sc.nextLine();dao.returnBook(rm,rb);break;
                    case 8: System.out.println("Goodbye!");sc.close();return;
                    default: System.out.println("Invalid choice.");
                }
            } catch(SQLException e){System.out.println("Database error: "+e.getMessage());} catch(Exception e){System.out.println("Invalid input. Please try again.");sc.nextLine();}
        }
    }
}
