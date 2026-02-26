import java.util.*;
class Employee{
int id,sal;
String name,address;
Employee(int id,String name,int sal,String address){   
this.id=id;
this.name=name;
this.sal=sal;
this.address=address;
}
void display(){
System.out.println("id:"+id);
System.out.println("name:"+name);
System.out.println("salary:"+sal);
System.out.println("address:"+address);
}}
class teacher extends Employee{
String dept,sub;
teacher(int id,String name,int sal,String address,String dept,String sub){
super(id,name,sal,address);
this.dept=dept;
this.sub=sub;
}
void display(){
super.display();
System.out.println("department:"+dept);
System.out.println("subject:"+sub);
System.out.println();
}}
public class main{
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
System.out.println("enter number of techaer:");
int n=sc.nextInt();
sc.nextLine();
for(int i=0;i<n;i++){
 System.out.println("enter details");
 System.out.print("id:");
 int id=sc.nextInt();
 sc.nextLine();
 System.out.print("name:");
 String name=sc.nextLine();
 System.out.print("salary:");
 int sal=sc.nextInt();
 sc.nextLine();
  System.out.print("address:");
  String address=sc.nextLine();
   System.out.print("department:");
   String dept=sc.nextLine();
   System.out.print("subject:");
   String sub=sc.nextLine();
   teacher t=new teacher(id,name,sal,address,dept,sub);
   t.display();
   }}}
   
   
