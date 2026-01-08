/* 
Name: 
1- Aleen Turki Abdulaziz Alfawzan-446202968
2- Laila Abdulaziz Hamad Alfawzan-446202105
Section:39755
Lab instructor: Awabed Aljibreen
*/

import java.util.Scanner;

public class phase___I {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
   
      // Variables to store important data
      String pin = "";         // will store the user's PIN
      String originKey = "";   // first part of the key
      String codeKey = "";     // second part of the key
      String sentence = "";    // current sentence entered by the user
             // -----------------------------
      // Step 1: Ask the user to set a valid 4-digit PIN (cannot start with 0)
      // -----------------------------
      boolean allDigits = false;   // allDigits: a flag to check whether the entered PIN contains only numeric digits (0-9)
                                  // It starts as false and will be set to true only if all characters in the PIN are digits
   
      do {
         System.out.println("Please set your 4-digit PIN (cannot start with 0):");
         pin = input.nextLine();
      
         // Check if PIN length is 4 and doesn't start with 0
         if (pin.length() == 4 && pin.charAt(0) != '0') {
         
            // Check that all characters are digits
            allDigits = true;  // assume it's valid until proven otherwise
            for (int i = 0; i < pin.length(); i++) {
               if (pin.charAt(i) < '0' || pin.charAt(i) > '9') {
                  allDigits = false;
                  break;  // no need to check further
               }
            }
         
            // If all characters are digits => success
            if (allDigits) {
               System.out.println("PIN set successfully!");
               break; // exit the loop
            } else {
               System.out.println("PIN must contain only digits. Try again.");
            }
         
         } else {
            System.out.println("Invalid PIN. Make sure it's 4 digits and doesn't start with 0.");
         }
      
      } while (!allDigits || pin.length() != 4 || pin.charAt(0) == '0');  // keep looping until a valid PIN is entered
      // -----------------------------
      // Step 2: Display the main menu repeatedly until the user chooses to exit
      // -----------------------------
      int choice;
      do {
         // Display the main menu 
         System.out.println("\n======= MAIN MENU =======");
         System.out.println("1. Set/Change the key");
         System.out.println("2. Display the key");
         System.out.println("3. Enter a sentence");
         System.out.println("4. Display the current sentence");
         System.out.println("5. Encrypt the sentence");
         System.out.println("6. Decrypt the sentence");
         System.out.println("7. Exit");
         System.out.println("=========================");
         System.out.print("Enter your choice (1-7): ");
         choice = input.nextInt();
         input.nextLine(); // to clear the leftover newline
      
         switch (choice) {
         
            // -----------------------------
            case 1:
    // Step 1: Ask the user to enter PIN to change the key
    System.out.print("Enter your PIN to change the key: ");
    String enteredPin = input.nextLine();

    // Step 2: Verify that the entered PIN matches the original PIN
    if (enteredPin.equals(pin)) {

        // Step 3: Ask the user to input both parts of the key
        System.out.print("Enter the original characters (Origin Key): ");
        originKey = input.nextLine();  // store the first part of the key

        System.out.print("Enter the code characters (Code Key): ");
        codeKey = input.nextLine();    // store the second part of the key

        // Step 4: Check if both parts have the same length
        if (originKey.length() != codeKey.length()) {
            System.out.println("Invalid key! Both parts must have the same length.");
        } else {

            // Step 5: Validate the key content (bi-directional check)
            boolean validKey = true; // flag to track if the key is valid

            // Check that every character in codeKey exists in originKey
            for (int i = 0; i < codeKey.length(); i++) {
                if (originKey.indexOf(codeKey.charAt(i)) == -1) {
                    validKey = false; // found a character in codeKey not in originKey
                    break;
                }
            }

            // Check that every character in originKey exists in codeKey
            if (validKey) { // only check if previous check passed
                for (int i = 0; i < originKey.length(); i++) {
                    if (codeKey.indexOf(originKey.charAt(i)) == -1) {
                        validKey = false; // found a character in originKey not in codeKey
                        break;
                    }
                }
            }

            // Step 6: Print the result
            if (validKey) {
                System.out.println("Key has been set successfully!"  );
            } else {
                System.out.println("Invalid key! Each character must appear in both parts.");
            }
        }

    } else {
        // Step 7: PIN entered incorrectly
        System.out.println("Incorrect PIN. Access denied.");
    }
    break;

         
            // -----------------------------
            case 2:
               // Display the key
               // Step 1: Ask the user to enter PIN for security
               System.out.print("Enter your PIN to display the key: ");
               enteredPin = input.nextLine();
            
               // Step 2: Check if entered PIN is correct
               if (!enteredPin.equals(pin)) {
                  System.out.println("Incorrect PIN. Access denied.");
                  break; // Return to menu
               }
            
               // Step 3: Check if the key has been set
               if (originKey.length() == 0 || codeKey.length() == 0) {
                  System.out.println("No key has been set yet!");
                  break; // Return to menu
               }
            
               // Step 4: Display the key
               System.out.println("Origin Key: " + originKey);
               System.out.println("Code Key  : " + codeKey);
               break;
         
            // -----------------------------
            case 3:
               // Enter a sentence
               System.out.print("Please enter a sentence: ");
               sentence = input.nextLine();
               break;
         
            // -----------------------------
            case 4:
               // Display the current sentence
               if (sentence.length() == 0) {
                  System.out.println("There is no sentence");
                  break;
               }
               System.out.println("The current sentence: " + sentence);
               break;
         
            // -----------------------------
            case 5:
               // Encrypt the sentence
               int x = originKey.length();
               int y = sentence.length();
            
               // Step 1: Check if key and sentence exist
               if (x == 0) {
                  System.out.println("No key has been set yet!");
                  break;
               }
               if (y == 0) {
                  System.out.println("There is no sentence");
                  break;
               }
            
               
               // Step 2: Perform encryption
               String encsentence = "";  // To store the encrypted version of the sentence
               int e = 0;                // Counter for the while loop
               char a;                   // Will hold the current character from the sentence
               int l;                    // Will store the index of the character in originKey
            
               // Loop through each character of the sentence
               while (e < y) {
                  a = sentence.charAt(e);    // Get the current character
                  l = originKey.indexOf(a); // find character in originKey
                  if (l != -1)
                     encsentence = encsentence + codeKey.charAt(l); // replace with codeKey character
                  else
                     encsentence = encsentence + a; // leave character unchanged
                  e++;       // Move to the next character
               }
            
               sentence = encsentence;
               System.out.println("The encrypted sentence = " + sentence);
               break;
         
            // -----------------------------
            case 6:
               // Decrypt the sentence
               x = originKey.length();
               y = sentence.length();
            
               // Step 1: Check if key and sentence exist
               if (x == 0) {
                  System.out.println("No key has been set yet!");
                  break;
               }
               if (y == 0) {
                  System.out.println("There is no sentence");
                  break;
               }
            
               
               String decsentence = "";   // To store the decrypted version of the sentence
               e = 0;
            
               while (e < y) {
                  a = sentence.charAt(e); // Get the current character from the encrypted text
                  l = codeKey.indexOf(a); // Find its position inside codeKey
                  if (l != -1)
                     decsentence = decsentence + originKey.charAt(l); // replace with originKey character
                  else
                     decsentence = decsentence + a; // leave character unchanged
                  e++;
               }
            
               sentence = decsentence;
               System.out.println("The decrypted sentence = " + sentence);
               break;
         
            // -----------------------------
            case 7:
               // Exit the system
               System.out.println("Thank you for using the system. Goodbye!");
               return; // this ends the program completely
         
            // -----------------------------
            default:
               // Handle invalid menu choice
               System.out.println("Invalid choice. Please enter a number between 1 and 7.");
         }
      
      } while (true); // end of menu loop
   }
}