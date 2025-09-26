package activitys;
import java.util.Scanner;
public class LabProject1 {
		    static String kkuId;
		    static String studentName;
		    static int numCourses;
		    static int[] marks;

		    public static void main(String[] args) {
		        Scanner input = new Scanner(System.in);
		        int choice;

		        do {
		            System.out.println("\nMenu:");
		            System.out.println("1. Enter Student Details");
		            System.out.println("2. Enter Marks");
		            System.out.println("3. Display Marks Info.");
		            System.out.println("4. Display Student Details");
		            System.out.println("5. Exit");
		            System.out.print("Enter your choice: ");
		            choice = input.nextInt();
		            input.nextLine(); // consume newline

		            switch (choice) {
		                case 1:
		                    enterStudentDetails(input);
		                    break;
		                case 2:
		                    if (numCourses > 0) {
		                        enterMarks(input);
		                        
		                    } 
		                    else {
		                        System.out.println("Please enter student details first.");
		                    }
		                    break;
		                case 3:
		                    if (marks != null) {
		                        displayMarksInfo();
		                    } else {
		                        System.out.println("Please enter marks first.");
		                    }
		                    break;
		                case 4:
		                    displayStudentDetails();
		                    break;
		                case 5:
		                    System.out.println("Exiting program...");
		                    break;
		                default:
		                    System.out.println("Invalid choice. Try again.");
		            }
		        } while (choice != 5);

		        input.close();
		    }

		    static void enterStudentDetails(Scanner scanner) {
		        System.out.print("Enter KKU ID (must start with 4 and be 9 digits): ");
		        kkuId = scanner.nextLine().trim();
		        if (!kkuId.matches("4\\d{8}")) {
		            System.out.println("Invalid KKU ID format.");
		            kkuId = null;
		            return;
		        }

		        System.out.print("Enter student name: ");
		        studentName = toTitleCase(scanner.nextLine().trim());

		        System.out.print("Enter number of last semester courses (max 5): ");
		        numCourses = scanner.nextInt();
		        scanner.nextLine(); // consume newline
		        if (numCourses < 1 || numCourses > 5) {
		            System.out.println("Invalid number of courses.");
		            numCourses = 0;
		        }
		    }

		    static void enterMarks(Scanner scanner) {
		        marks = new int[numCourses];
		        for (int i = 0; i < numCourses; i++) {
		            System.out.print("Enter mark for course " + (i + 1) + ": ");
		            int mark = scanner.nextInt();
		            if (mark < 0 || mark > 100) {
		                System.out.println("Invalid mark. Must be between 0 and 100.");
		                i--; // repeat this course
		            } else {
		                marks[i] = mark;
		            }
		        }
		    }

		    static void displayMarksInfo() {
		        System.out.println("\nMarks Info:");
		        int total = 0, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
		        for (int i = 0; i < marks.length; i++) {
		            System.out.println("Course " + (i + 1) + ": " + marks[i] + " - " + (marks[i] >= 50 ? "Pass" : "Fail"));
		            total += marks[i];
		            if (marks[i] > max) max = marks[i];
		            if (marks[i] < min) min = marks[i];
		        }
		        double average = (double) total / marks.length;
		        System.out.printf("Total: %d\nAverage: %.2f\nMax: %d\nMin: %d\n", total, average, max, min);
		    }

		    static void displayStudentDetails() {
		        if (kkuId == null || studentName == null || marks == null) {
		            System.out.println("Incomplete student data.");
		            return;
		        }
		        System.out.println("\nStudent Details:");
		        System.out.println("KKU ID: " + kkuId);
		        System.out.println("Name: " + studentName);
		        System.out.println("Number of Courses: " + numCourses);
		        System.out.println("Marks:");
		        for (int i = 0; i < marks.length; i++) {
		            System.out.println("Course " + (i + 1) + ": " + marks[i]);
		        }
		    }

		    static String toTitleCase(String input) {
		        String[] words = input.toLowerCase().split(" ");
		        StringBuilder titleCase = new StringBuilder();
		        for (String word : words) {
		            if (word.length() > 0)
		                titleCase.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");
		        }
		        return titleCase.toString().trim();
		    }	
		
	}
