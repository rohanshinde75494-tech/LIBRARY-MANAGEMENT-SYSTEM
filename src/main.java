import java.util.*;

import LIBRARY.*;


public class main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        Library lib=new Library();        
        System.out.println("=========================LIBRARY MANAGEMENT SYSTEM=============================");
        System.out.println("1.Add Book");
        System.out.println("2.View All Book");
        System.out.println("3.Search Book");
        System.out.println("4.Delete Book");
        System.out.println("5.Register Student");
        System.out.println("6.View All Students");
        System.out.println("7.Issue Book");
        System.out.println("8.Return Book");
        System.out.println("9.View Issued Books ");
        System.out.println("10.Exit");
         
        do{
            System.out.println("=====================================================");
            System.out.println("=====================================================");
              System.out.print("Enter your Choice : ");
         n=sc.nextInt();

        switch(n){
            case 1 : System.out.println("You Selected Add Book");
            break;
            case 2 : System.out.println("View All Books Selected");
                     lib.viewAllBooks();
            break;
            case 3 : System.out.println("Search Book Selected ");
                     System.out.print("Enter Book id : ");
                     int sb=sc.nextInt();
                     lib.searchBook(sb);
            break;
            case 4 : System.out.println("Delete Book Selected ");
                     System.out.print("Enter Book Id : ");
                     int db=sc.nextInt();
                     lib.DeleteBook(db);
             break;
             case 5 : System.out.println("Register student selected : ");
             break;
             case 6 : System.out.println("View All Students Selected ");
                      lib.viewallstudents();
             break;
             case 7 : System.out.println("Issue Book Selected ");
             break;
             case 8 : System.out.println("Return Book Selected ");
             break;
             case 9 : System.out.println("View Issued Books ");
                      lib.issuedbooks();
            break;
            default : System.out.println("Enter Valid NO ");
            break;



        }
        
        if(n==1){
            System.out.print("Enter Book id : ");
            int bid=sc.nextInt();
            System.out.print("Enter Book Name : ");
            String bname=sc.next();
            System.out.print("Enter author name : ");
            String aname=sc.next();
            Book b=new Book(bid,bname,aname);
            lib.addBook(b);
            }
            if(n==5){
                System.out.print("Enter student ID : ");
                int sid =sc.nextInt();
                System.out.print("Enter Student Name : ");
                String sname = sc.next();
                System.out.print("Enter Student Email : ");
                String email =sc.next();
                Students s=new Students(sid,sname,email);
                lib.regstudent(s);
             }
             if(n==7){
                System.out.print("Enter Book ID : ");
                int bid=sc.nextInt();
                System.out.print("Enter Student ID : ");
                int sid = sc.nextInt();
                lib.issuebook(sid,bid);
             }
             if(n==8){
                System.out.print("Enter Book ID : ");
                int bid=sc.nextInt();
                System.out.print("Enter Student ID : ");
                int sid=sc.nextInt();
                lib.returnbook(sid,bid);
             }

        }
        while(n!=10);
        {
            sc.close();
            System.out.println("--------------EXIT SELECTED--------------");
        }




         

    }
}
