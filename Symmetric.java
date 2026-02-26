import java.util.Scanner;
public class Symmetric{
int r,c;
int[][]arr;
void getMatrix(){
Scanner sc=new Scanner(System.in);
System.out.println("Ente number of rows:");
r=sc.nextInt();
System.out.println("enter number of coloumns:");
c=sc.nextInt();
arr=new int[r][c];
System.out.println("Enter matrix elements:");
for(int i=0;i<r;i++){
for(int j=0;j<c;j++){
arr[i][j]=sc.nextInt();
}
}
}
void checkSymmetric(){
if(r!=c){
System.out.println("Mterix is not symmetric");
return;
}
for(int i=0;i<r;i++){
for(int j=0;j<c;j++){
if(arr[i][j]!=arr[j][i]){
System.out.println("Matrix is not symmetric");
return;
}}}
System.out.println("matrix is symmetric");
}
public static void main(String[]args){
Symmetric obj=new Symmetric();
obj.getMatrix();
obj.checkSymmetric();
}}

