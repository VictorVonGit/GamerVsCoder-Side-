
// Project1.java
// Description: This project quizzes the user with 7 questions and classifies them as a Coder/Gamer, or Both.

package P1;

import java.util.Random;
import java.util.Scanner;

public class Project1 {
	// Main class: Run a simple loop that runs if 'replay' is enabled.
	public static void main(String[] args) {
		try (
		// Import Scanner
		Scanner keyboard = new Scanner (System.in)) {
			// Listed Variables - Created using Object Array
			Object[][] properties = {
					{"Do you scroll the STEM tiktok or the ForYou tiktok page?\n    (STEM | FYP): ", 15.0, "stem", "fyp"},
					{"Do you have an NVIDIA RTX GPU?\n    (Yes | No): ", 20.0, "yes", "no"},
					{"Do you run local AI models on your CPU?\n    (Yes | No): ", 20.0, "yes", "no"},
					{"Do you listen to music with lyrics?\n    (Yes | No): ", 5.0, "yes", "no"},
					{"Are you taking any Computer Science courses?\n    (Yes | No): ", 20.0, "yes", "no"},
					{"MTN Dew or Monster?\n    (MTNDEW | MONSTER): ", 5.0, "mtndew", "monster"},
					{"Do you have 100+ WPM?\n    (Yes | No): ", 15.0, "yes", "no"}
			};
			
			// Determine maximum score that a user can attain
			// via looping through all question weights/point values
			Double maxScore = 0.0;
			for (int i = 0; i < properties.length; i++) {
				maxScore = maxScore + (Double)properties[i][1];
			}
			
			// Replay Value: Initialization
			boolean replay = true;
			
			// Loop if replay = true
			while (replay == true) {
				Double gamerScore = 0.0;
				Double coderScore = 0.0;
				
				// Initialize Randomness
				Random random = new Random();
				Double randomness = 0.0;
				
				System.out.println("\n**WELCOME TO GAMER VS CODER!**\n  " +
						"---- RULES ----\n    + ANSWER TRUTHFULLY TO GET ACCURATE RESULTS" +
						"\n    + FOR VALID QUESTIONS YOU MAY ANSWER WITH SIMPLE A LETTER (EX: Y/N)" +
						"\n    + HAVE FUN!\n");
				for (int i = 0; i < properties.length; i++) {
					// Initialize user response
					String response = "";
					do {
						// Loop Questions & Detect if user inputs correct word/input
						System.out.print(properties[i][0]);
						response = keyboard.nextLine().toLowerCase();
						if (response.equals(properties[i][2]) == false && response.equals(properties[i][3]) == false)
							System.err.println("\n        ERROR: Invalid Input | Try Again\n");
					} while (response.equals(properties[i][2]) == false && response.equals(properties[i][3]) == false);
					
					// Loop through questions and attribute the proper value to each Score
					switch (i) {
					case 0:
						if (response.equals("stem"))
							coderScore = coderScore + (Double)properties[i][1];
						else 
							gamerScore = gamerScore + (Double)properties[i][1];
						break;
					case 1:
						if (response.equals("yes"))
							gamerScore = gamerScore + (Double)properties[i][1];
						else 
							coderScore = coderScore + (Double)properties[i][1];
						break;
					case 2:
						if (response.equals("yes"))
							coderScore = coderScore + (Double)properties[i][1];
						else 
							gamerScore = gamerScore + (Double)properties[i][1];
						break;
					case 3:
						if (response.equals("yes"))
							gamerScore = gamerScore + (Double)properties[i][1];
						else 
							coderScore = coderScore + (Double)properties[i][1];
						break;
					case 4:
						if (response.equals("yes"))
							coderScore = coderScore + (Double)properties[i][1];
						else 
							gamerScore = gamerScore + (Double)properties[i][1];
						break;
						
					case 5:
						if (response.equals("mtndew"))
							gamerScore = gamerScore + (Double)properties[i][1];
						else 
							coderScore = coderScore + (Double)properties[i][1];
						break;
					case 6:
						if (response.equals("yes"))
							coderScore = coderScore + (Double)properties[i][1];
						else 
							gamerScore = gamerScore + (Double)properties[i][1];
						break;
					}
				}
				
				// Calculate Randomness
				System.out.print("\nHow confident are you in your answers?\n    (0-100): ");
				Double confidence = keyboard.nextDouble();
				keyboard.nextLine();
				Double uncertainty = 0.0;
				
				// Determine if confidence was rated out of bounds 0-100
				if (confidence > 100.0) {
					confidence = 100.0;
				}
				else if (confidence < 0) {
					confidence = 0.0;
				}
				uncertainty = 100 - confidence;
				
				// If within bounds and not negative, calculate randomness
				if (uncertainty > 0) {
					randomness = random.nextDouble(uncertainty/2);
					boolean randomNegative = random.nextBoolean();
					if (randomNegative == true)
						randomness = randomness - (randomness * 2);
				}
				
				System.out.println("\nCALCULATING...\n");
				
				// Calculate percent
				coderScore = coderScore/maxScore * 100;
				gamerScore = gamerScore/maxScore * 100;
				
				// Add randomness value IF between #5-#95 (To avoid getting numbers above 100%)
				if ( ((coderScore + randomness) < 100 && (coderScore + randomness) > 0) &&
						((gamerScore + randomness) < 100 && (gamerScore + randomness > 0)) ) {
					System.out.printf("You are %.2f%%", (coderScore + randomness));
					System.out.printf(" Coder, and %.2f%%", (gamerScore + randomness));
					System.out.println(" Gamer!");
				}
				else {
					System.out.println("You are " + (coderScore) + "% Coder, and " +
							(gamerScore) + "% Gamer!");
				}
				
				if (Math.abs(coderScore - gamerScore) > 5) { // Checks if you are within 5% between Coder/Gamer (Are you both???)
					if (coderScore > gamerScore)
						System.out.println("Looks like you are more of a Coder than a Gamer.\n");
					else if (coderScore < gamerScore)
						System.out.println("Looks like you are more of a Gamer than a Coder.\n");
				}
				else
					System.out.println("Looks like you are a bit of both! Nice!.\n");
				
				System.out.print("Would you like to start over?\n    (Yes | No): ");
				String startOver = keyboard.nextLine();
				startOver = startOver.toLowerCase();
				
				//Determines if the user wants to start over
				if (startOver.equals("yes") || startOver.equals("y"))
					replay = true;
				else
					replay = false;
			}
		}
	}
}