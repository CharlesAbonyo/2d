import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int [][] main = new int [3][2];
        System.out.println("Enter 6 Elements");
        
        for (int m = 0; m < 3; m++) {
            for (int n =0; n < 2; n++) {
                System.out.print("Element at " + main[m][n]); 
                main[m][n] = input.nextInt();
            }
        }
        for (int m = 0; m < 3; m++) {
            for (int n = 0; n < 2; n++) {
                System.out.print(main[m][n] + "\t"); 
                
            }   
                System.out.println();
            }
        
         int [][] mainm = new int [3][2];
        System.out.println("Enter 6 Elements");
        
        for (int m = 0; m < 3; m++) {
            for (int n =0; n < 2; n++) {
                System.out.print("Element at " + mainm[m][n]); 
                mainm[m][n] = input.nextInt();
            }
        }
        for (int m = 0; m < 3; m++) {
            for (int n = 0; n < 2; n++) {
                System.out.print(mainm[m][n] + "\t"); 
                
            }   
                System.out.println();
            }
        
        
        
         input.close();
         
         System.out.println("\nThank You for Visiting and have a nice day");
        System.out.println("/@/@/@/@/@/@/@/@// ch@py //@/@/@/@/@/@/@/@/"); 
        }
        
    }