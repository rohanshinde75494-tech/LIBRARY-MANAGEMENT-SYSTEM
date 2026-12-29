package LIBRARY;

public class Students {
    private int sid;
    private String sname;
    private String email;
   private int issuedbooks=0;

   Students(int sid,String sname,String email){
    this.sid=sid;
    this.sname=sname;
    this.email=email;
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
