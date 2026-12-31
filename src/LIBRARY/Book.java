package LIBRARY;

public class Book {
   private int bookid;
  private  String bookname;
   private String authorname;
  private  boolean isAvailable;
    Book(int bookid,String bookname,String authorname,boolean isAvailable){
        this.bookid=bookid;
        this.bookname=bookname;
        this.authorname=authorname;
        this.isAvailable=isAvailable;
    }

    public int getbookid(){
        return this.bookid;
    }
    public String getbookname(){
        return this.bookname;
    }
    public String getauthorname(){
        return this.authorname;
    }
    public boolean getisAvailable()
    {
        return isAvailable;
    }

    //====================================>>SETTER<<==================
    public void setbookname(String bookname)
    {
        this.bookname=bookname;
    }
    public void setauthorname(String authorname)
    {
         this.authorname=authorname;
    }
    public void setisAvailable( boolean isAvailable)
    {
         this.isAvailable=isAvailable;
    }

    public void displaybook(){
        System.out.println("BookId : "+this.bookid);
        System.out.println("Book Name : "+this.bookname);
        System.out.println("Author Name : "+this.authorname);
        if(isAvailable==true){
            System.out.println("Book Statue : Avaliable");
        }
        else{
            System.out.println("Book Status : Issued");
        }
        System.out.println("==============================================");
    }
}
