package view;

import java.util.Arrays;
import java.util.Scanner;

/**
 * This class is meant to serve ITP 265 students as a help for getting input and error checking on input, but
 * may also be used as a general purpose class to store methods which may be needed across lots of projects.
 *
 * @author Laura Hu
 * @version Spring 2024, tea section
 */
public class BFF {
    private Scanner sc; //declare

    public BFF(){
        sc = new Scanner(System.in); // initialize
    }

    public void printRed(String s) {
        try {
            System.out.flush();
            Thread.sleep(100);
            System.err.println(s);
            System.err.flush();
            Thread.sleep(100);
        }
        catch(Exception e){
            //IGNORE
        }
    }

    /**
     * Prompt the user and read one line of text as a String
     * @param prompt: the question to ask the user
     * @return: a line of user input (including spaces, until they hit enter)
     */
    public String input(String prompt) {
        System.out.print(prompt + "\n>");
        return sc.nextLine();
    }

/*
     public String input(String prompt, String op1,String op2, String op3 ) {
        String word = input(prompt);
        //TODO: finish this method, checking for matching words
        // start with the 3 word version from Lights Out Homework and then generalize together
        while (! (word.equals(op1) || word.equals(op2) || word.equals(op3))){
            print(word + " was not one of the allowed options: " + op1 + ", " + op2
                    + ", or " + op3);
            word = input(prompt);
        }
        return word;
    }
    */

    private boolean isWordInArray(String word, String[] array){
        boolean found = false;
        int i = 0;

        while( (!found && i < array.length)){
            print("debug: looking at spot : " + i + " which holds " + array[i]);
            if(array[i].equalsIgnoreCase(word)){
                print("debug: found word in the array at spot: " + i);
                found = true;
            }
            i++;
        }
        return found;
       /*for(int i = 0; i < array.length || found == true; i++){
           if(array[i].equals(word)){
               print("debug: found word in the array at spot: " + i);
               found = true;

           }
       }
       return found;*/
    }

    /**
     * Prompt the user and read one line of text as a String, returns a String that matches
     * one allowed matching words passed in as parameters (case sensitive)
     * @param prompt: the question to ask the user
     * @param matches: Strings that match
     * @return: a one word  String that matches one of the allowed options (case-sensitive)
     */
    public String input(String prompt, String... matches) {
        String word = input(prompt);
        while (! (isWordInArray(word, matches))){
            print(word + " was not one of the allowed options: " + Arrays.toString(matches));
            word = input(prompt);
        }
        return word;
    }

    /**
     * Prompt the user and read an int, clearing whitespace or the enter after the number
     * @param prompt: the question to ask the user
     * @return: an int
     */
    public int inputInt(String prompt) {
        System.out.print(prompt + " > ");
        while(!sc.hasNextInt()){
            String garbage = sc.nextLine(); // grab the "bad data"
            System.out.println(garbage + " was not an int.");
            System.out.print(prompt + " > ");
        }
        //here, we know an int is waiting on System.in
        int num = sc.nextInt(); // grab the number
        String extra =  sc.nextLine();
        return num;
    }

    /**
     * Prompt the user and read an int between (inclusive) of both min and max,
     * clearing whitespace or the enter after the number
     * @param prompt: the question to ask the user
     * @return: an int between min and max
     */
    public int inputInt(String prompt, int min, int max) {
        int number = inputInt(prompt); //get a number (DRY)
        // check the number is in range
        while(! (number >= min && number <= max)){
            System.out.println(number + " is not in the allowed range, ["
                    + min + " - " + max + "]");
            number = inputInt(prompt);
        }

        return number;
    }


    /**
     * Prompt the user and read an int between (inclusive) of both min and max, or
     * allow a quitValue, clearing whitespace or the enter after the number entered
     *
     * @param prompt question to ask the user
     * @param min min value allowed (inclusive)
     * @param max max value allowed (inclusive)
     * @param quitValue value to indicate stop or quit
     * @return the valid int typed the user
     */
    public int inputInt(String prompt, int min, int max, int quitValue) {
        int number = inputInt(prompt); //get a number (DRY)
        // check the number is in range
        while(! (number == quitValue || (number >= min && number <= max))){
            System.out.println(number + " is not in the allowed range, ["
                    + min + " - " + max + "]");
            number = inputInt(prompt);
        }

        return number;
    }


    /**
     * Prompt the user and read a floating point number, clearing whitespace or the enter after the number
     * @param prompt: the question to ask the user
     * @return: a double value
     */
    public double inputDouble(String prompt) {
        System.out.print(prompt + " > ");
        while(!sc.hasNextDouble()){
            String garbage = sc.nextLine(); // grab the "bad data"
            System.out.println(garbage + " was not a double.");
            System.out.print(prompt + " > ");
        } //here, we know a double is waiting on System.in
        double num = sc.nextDouble(); // grab the number
        sc.nextLine(); //clear the inputStream
        return num;
    }

    /**
     * Prompt the user and read a floating point number between (inclusive) of min and max,
     * clearing whitespace or the enter after the number
     * @param prompt: the question to ask the user
     * @return: a double value
     */
    public double inputDouble(String prompt, double min, double max) {
        //get a number
        double number = inputDouble(prompt);
        // check the number is in range
        while(! (number >= min && number <= max)){
            System.out.println(number + " is not in the allowed range, ["
                    + min + " - " + max + "]");
            number = inputDouble(prompt);
        }

        return number;
    }

    /**
     * Prompt the user and read a boolean value, clearing whitespace or the enter after the number
     * @param prompt: the question to ask the user
     * @return: a boolean value
     */
    public boolean inputBoolean(String prompt) {
        System.out.print(prompt + " > ");
        while(!sc.hasNextBoolean()){
            String garbage = sc.nextLine(); // grab the "bad data"
            System.out.println(garbage + " was not a boolean Allowed values are:"
                    + "\"true\" or \"false\"");
            System.out.print(prompt + " > ");
        } //here, we know a boolean is waiting on System.in
        boolean answer = sc.nextBoolean(); // grab the cboolean
        sc.nextLine();
        return answer;
    }

    /**
     * Prompt the user enter yes or no (will match y/yes and n/no any case) and return true for yes and false for no.
     * @param prompt: the question to ask the user
     * @return: a boolean value
     */
    public boolean inputYesNo(String prompt) {
        String answer = input(prompt);
        while(!isValidYesNo(answer)){ //loop while input is invalid
            System.out.println(answer + " was NOT valid. please type yes/y/no/n:");
            answer = sc.nextLine(); // get next try of what the user types
        }  //  is definitely yes, y, no, n
        return isYes(answer);
    }

    private boolean isValidYesNo(String s){
        return isYes(s) || isNo(s);
    }

    private boolean isYes(String s){
        return s.equalsIgnoreCase("yes") || s.equalsIgnoreCase("y")  || s.equalsIgnoreCase("oui");
    }

    private boolean isNo(String s){
        return s.equalsIgnoreCase("no") || s.equalsIgnoreCase("n")  || s.equalsIgnoreCase("non");
    }

    /**
     * A shortcut to System.out.println
     * @param msg: the line to be output
     * @return: none
     */
    public void print(String msg){
        System.out.println(msg);
    }

    /**
     * A shortcut to System.out.println which will surround the message with some stars to make it stand out.
     * @param msg: the line to be output
     * @return: none
     */
    public void printFancy(String msg){
        System.out.println("********************************");
        System.out.println(msg);
        System.out.println("********************************");
    }

}

