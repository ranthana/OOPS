public class StringManupulation{
public static void main(String[]args)
{
String str="Hello,World";
int length=str.length();
System.out.println("lengthg:"+length);
String uppercase=str.toUpperCase();
System.out.println("Uppercase:"+uppercase);
String lowercase=str.toLowerCase();
System.out.println("lowercase:"+lowercase);
String replaced=str.replace('o','x');
System.out.println("replaced:"+replaced);
String substring=str.substring(7);
System.out.println("substring:"+substring);
boolean startsWith=str.startsWith("Hello");
System.out.println("starts with 'Hello':"+startsWith);
boolean endsWith=str.endsWith("World");
System.out.println("ends with 'World':"+endsWith);
String trimmed="Hello,World".trim();
System.out.println("trimmed:"+trimmed);
}}

