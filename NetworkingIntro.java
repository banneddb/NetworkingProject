import java.util.Scanner;

public class NetworkingIntro {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String myName = name();
        String theirName = theirName(input);
        String theirCompany = theirCompany(input);
        String mySchool = school();
        System.out.print("Hi " + theirName + ", my name is " + myName + " and I am currently a Computer Science major at " + mySchool + 
        ". I'm reaching out because I was interested in your role at " + theirCompany + " , and I wanted to ask a few questions regarding your experience there.");
    }
    public static String name() {
        return "Behruz Omonullaev";
    }
    public static String theirName(Scanner input) {
        System.out.println("What is their name?");
        String theirName = input.nextLine();
        return theirName;
    }
    public static String theirCompany(Scanner input) {
        System.out.println("Where do they work?");
        String theirCompany = input.next();
        return theirCompany;
    }
    public static String school() {
       return "Temple University";
    }    
}