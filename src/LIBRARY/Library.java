package LIBRARY;
import java.util.*;

public class Library {
    

    List<Book> book=new ArrayList<>();
    List<Students> student=new ArrayList<>();

    public void addBook(Book b){
        book.add(b);
    }
      public void viewAllBooks(){
           if(book.isEmpty())
           {
            System.out.println("There are no books available in Library");
           }
        for(Book i : book){
            System.out.println(i);
        }
      }

      public void searchBook(int n){
       boolean found=true;
       for(Book i : book){
        if(i.getbookid()==n){
            System.out.println("the book is found having book ID : "+i.getbookid());
            found=false;
            break;
        }
   
       }
       if(found==true){
        System.out.println("The book is not found");
       }


      }
      public void DeleteBook(int n){
        
        Book fb=null;
        for(Book i : book){
            if(i.getbookid()==n){
                fb=i;
                break;
            }
        }
        if(fb!= null){
           book.remove(fb);
           System.out.println("The Book is Removed");
        }
        else{
            System.out.println("Book  NOT EXISTS !");
        }
        // for(Book i : book){
        //     if(i.getbookid()==n){
        //         book.remove(n);
        //     }
        // }
     }

     public void regstudent(Students s){

             for(Students p : student)
             {
                if(p.getsid()==s.getsid())
                {
                    System.out.println("Student is already regrsted !");
                    return;
                }
             }


        student.add(s);
        System.out.println("Student regestered Successfully !");
       
     }


     public void viewallstudents(){
        for(Students s : student){
            System.out.println(s);
            System.out.println("======================================");
        }
     }
          
      


}
