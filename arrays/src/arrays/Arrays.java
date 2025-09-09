/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arrays;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author MELENDRES_CPE
 */
public class Arrays {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        
        System.out.println("Enter numbers into the array (type 'done' when finished):");

        while (true) {
            System.out.print("Enter a number: ");
            String input = scanner.next();

            
            if (input.equalsIgnoreCase("done")) {
                break;
            }

            try {
                
                int num = Integer.parseInt(input);
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }

       
        System.out.println("Array contents: " + numbers);

        
        System.out.print("Enter a number to delete from the array: ");
        int deleteNumber = scanner.nextInt();

        
        if (numbers.contains(deleteNumber)) {
            numbers.remove(Integer.valueOf(deleteNumber));
            System.out.println(deleteNumber + " has been deleted.");
        } else {
            System.out.println("Number " + deleteNumber + " not found in the array.");
        }

       
        System.out.println("Modified array: " + numbers);

        
        if (numbers.size() > 0) {
            int max = numbers.get(0);
            int min = numbers.get(0);

            for (int num : numbers) {
                if (num > max) {
                    max = num;
                }
                if (num < min) {
                    min = num;
                }
            }

            System.out.println("Maximum value: " + max);
            System.out.println("Minimum value: " + min);
        } else {
            System.out.println("The array is empty, cannot find max/min.");
        }

        
        scanner.close();
    }
}