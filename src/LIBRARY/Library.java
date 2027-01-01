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
            i.displaybook();
        }
      }

      public void searchBook(int n){
       // Book foundbook=null;
       boolean found=true;
       for(Book i : book){
        if(i.getbookid()==n){
            System.out.println("the book is found having book ID : "+i.getbookid());
            i.displaybook();
            found=false;
            //foundbook=i;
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
          if(student.isEmpty()){
            System.out.println("There is no student who Registered");
          }


        for(Students s : student){
            s.displaystudent();
            System.out.println("======================================");
        }
     }

     public void issuebook(int sid ,int bookid){
        Book foundbook=null;
        Students foundstudent=null;
        
           for(Students s : student)
            {
                if(s.getsid()==sid){
                   foundstudent =s;
                   break;
                }
            }  
            if(foundstudent==null) {
                System.out.println("Student is not Regestered yet ");
                return;
            }
            boolean presentbook=false;  
            for(Book b : book){
                if(b.getbookid()==bookid){
                    
                        foundbook=b;
                        break;
                }
            }
            if(foundbook==null){
                System.out.println("Book is not Available");
                return;
            }
            if(!foundbook.getisAvailable()){
                System.out.println("Book is Already Issued");
                return;
            }

            foundbook.setisAvailable(false);
            foundstudent.issuebook();

            System.out.println("The book issued successfully");
         }

     public void returnbook(int sid, int bookid){
         
        Book foundbook=null;
        Students foundstudent=null;
        for(Students s : student){
            if(s.getsid()==sid){
                foundstudent=s;
                break;
            }
        }
         if(foundstudent==null) {
                System.out.println("Student id is not found ");
                return;
         }
        for(Book b : book){
            if(b.getbookid()==bookid){
                foundbook=b;
                break;
            }
        }
            if(foundbook==null){
                System.out.println("Book id is not Available ");
                return;
            }
         
         if(foundbook.getisAvailable()){
                System.out.println("Book is Already Available");
                return;
         }
         foundbook.setisAvailable(true);
         foundstudent.returnbook();
       }  

       public void issuedbooks(){
     boolean found=false;
        for(Book b : book){
            
            if(!b.getisAvailable()){
            b.displaybook();
            found=true;
            }
        }
        if(!found){
            System.out.println("No book is Issued !");

        }
       }
}   



