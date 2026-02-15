import java.util.*;
public class app {

    public static void main(String[] args){
        Scanner scnr = new Scanner(System.in);
        float[] temperature = {60.9f,62.6f,61.3f,66.6f,70.5f,71.3f,72.2f,76.7f,76.2f,73.0f,62.8f,60.0f};

        float max = 0.0f;
        float min = 100.0f;
        float average = 0.0f;
        //Assigns the min and max for the list and calucates average
        for (int i = 0; i < 12; i++){
            if (temperature[i] > max){
                max = temperature[i];
            }
            if (temperature[i] < min){
                min = temperature[i];
            }
            average += temperature[i];
        }
        average = average /12.0f;

        String[] month = {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
        String userInput;
        System.out.println("Monthly Temperatures\n");

        System.out.println("Enter Month to view temperature or year to view all months.");
        System.out.print("Input : ");
        userInput = scnr.nextLine();

        //Converts to lower case
        userInput = userInput.toLowerCase();

        //Prints out all months and min + Max temp
        if(userInput.equals("year")){
            for (int i = 0; i < 12; i++){
                System.out.println(month[i] + ' ' + temperature[i] + "°F");
            }
            System.out.println("\nMax: " + max + "°F");
            System.out.println("Min: " + min + "°F");
            System.out.println("Average: " + average + "°F");
        }
        // Abreviates user input to 3 letters to match month list
        if (userInput.length() > 3) {
            userInput = userInput.substring(0, 3);
        }
        //Loops each month to check for matching month to print out temperature
        for (int i = 0; i < 12; i++){
            if (userInput.equals(month[i].toLowerCase())){
                System.out.println(month[i] + ' ' + temperature[i] + "°F");
            }
        }

        //Ask for user input on month or year
        scnr.close();
    }
}
