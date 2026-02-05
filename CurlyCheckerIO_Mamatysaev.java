/*Lab Assignment #5 of Mukhammed Mamatysaev
04/17/2024
CIT-244
PROBLEM STATEMENT:
In this assignment you will write a program which can read files with the .java extension. Your
program will parse the file and store any curly braces { and } into a Character array. Then, using a
stack you will implement an algorithm to determine if the program has an even amount of curly
brace pairs and display your results as seen on page 2

*/

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Stack;

public class CurlyCheckerIO_Mamatysaev {

    public static void main(String[] args) {
        
        System.out.println("-------First File-------");
        
        checkFile("SportsTeam1.java");

        System.out.println("\n-------Second File-------");
        
        checkFile("SportsTeam2.java");
    }

    public static void checkFile(String fileName) {
        
        System.out.println("File loaded.");
        Stack<Character> stack = new Stack<>();
        Character[] file = getArray(fileName);
        System.out.println("Finished reading file & creating array.");
        printArray(file);
        int end = findLastElement(file);
        boolean badClose = bChecker(file, stack, end);
        balanced(fileName, stack, badClose);
    }

    public static Character[] getArray(String fileName) {
        Character[] curlyArray = new Character[100]; 
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            int index = 0;
            while ((line = br.readLine()) != null) {
                for (char c : line.toCharArray()) {
                    if (c == '{' || c == '}') {
                        curlyArray[index++] = c;
                   
                    }
               
                }
            }
            
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return curlyArray;
    }

    public static int findLastElement(Character[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == null) {
                return i - 1;
            }
        }
        return -1;
    }

    public static boolean bChecker(Character[] arr, Stack<Character> stack, int end) {
        for (int i = 0; i <= end; i++) {
            char currentChar = arr[i];
            if (currentChar == '{') {
                
                stack.push(currentChar);
            } else if (currentChar == '}') {
                
                if (stack.isEmpty()) {
                    
                    return true; 
                }
                stack.pop();
            }
        }
        return false; 
    }

    public static void printArray(Character[] arr) {
        for (Character c : arr) {
            if (c != null) {
                System.out.print(c+",");

            }
        }
        System.out.println();
    }

    public static void balanced(String fileName, Stack<Character> stack, boolean badClose) {
        if (stack.isEmpty() && !badClose) {
            
            System.out.println(fileName + " is Balanced!");
        } else {
            
            System.out.println(fileName + " is Not Balanced. Compiler Error");
        }
    }
}
