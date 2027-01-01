package LIBRARY;

public class Students {
    private int sid;
    private String sname;
    private String email;
   private int issuedbooks=0;

 public   Students(int sid,String sname,String email){
    this.sid=sid;
    this.sname=sname;
    this.email=email;
   }

   public void displaystudent(){
          
        System.out.println("Student Id : "+this.sid);
        System.out.println("Studdent Name : "+this.sname);
        System.out.println("Student Email : "+this.email);
        System.out.println("Book Issues : "+this.issuedbooks);  

   }
       public int getsid(){
        return this.sid;
       }
       public String getsname(){
        return this.sname;
       }
       public String getemail()
       {
        return this.email;
       }
       public int getissuedbooks()
       {
        return this.issuedbooks;
       }

       public void issuebook(){
        issuedbooks+=1;
       }
       public void returnbook(){
               issuedbooks-=1;
       }

}
