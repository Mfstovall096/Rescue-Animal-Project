import java.util.ArrayList;
import java.util.Scanner;

public class Driver {
    private static ArrayList<Dog> dogList = new ArrayList<Dog>();
    private static ArrayList<Monkey> monkeyList = new ArrayList<Monkey>();
    // Instance variables (if needed)

    public static void main(String[] args) {
        initializeDogList();
        initializeMonkeyList();

        Scanner scanner = new Scanner(System. in);
        String menuSelection = "";
        
        while (!menuSelection.equalsIgnoreCase("q")) {
        	displayMenu();
        	menuSelection = scanner.nextLine().trim();
        	
        	switch(menuSelection) {
        	case "1":
        		intakeNewDog(scanner);
        		break;
        	case "2":
        		intakeNewMonkey(scanner);
        		break;
        	case "3":
        		reserveAnimal(scanner);
        		break;
        	case "4":
        		printAnimals("dog");
        		break;
        	case "5":
        		printAnimals("monkey");
        		break;
        	case "6":
        		printAnimals("available");
        		break;
        	case "q":
        		System.out.println("Thank you for using the Rescue Animal System. Goodbye!");
        		break;
        	default:
        		System.out.println("\n[ERROR] Invalid option. Please enter 1, 2, 3, 4, 5, 6, or q.");
        		break;
        	}
        }
    }
    // This method prints the menu options
    public static void displayMenu() {
        System.out.println("\n\n");
        System.out.println("\t\t\t\tRescue Animal System Menu");
        System.out.println("[1] Intake a new dog");
        System.out.println("[2] Intake a new monkey");
        System.out.println("[3] Reserve an animal");
        System.out.println("[4] Print a list of all dogs");
        System.out.println("[5] Print a list of all monkeys");
        System.out.println("[6] Print a list of all animals that are not reserved");
        System.out.println("[q] Quit application");
        System.out.println();
        System.out.println("Enter a menu selection");
    }


    // Adds dogs to a list for testing
    public static void initializeDogList() {
        Dog dog1 = new Dog("Spot", "German Shepherd", "male", "1", "25.6", "05-12-2019", "United States", "intake", false, "United States");
        Dog dog2 = new Dog("Rex", "Great Dane", "male", "3", "35.2", "02-03-2020", "United States", "Phase I", false, "United States");
        Dog dog3 = new Dog("Bella", "Chihuahua", "female", "4", "25.6", "12-12-2019", "Canada", "in service", true, "Canada");

        dogList.add(dog1);
        dogList.add(dog2);
        dogList.add(dog3);
    }


    // Adds monkeys to a list for testing
    //Optional for testing
    public static void initializeMonkeyList() {
    	Monkey monkey1 = new Monkey("Abu", "Capuchin", "12.5", "15.2", "14.0",
    			"male", "2", "8.5", "04-10-2021", "United States", "Phase 1", false, "United States");
    	
    	Monkey monkey2 = new Monkey("Coco", "Macque", "8.2", "20.1", "18.5",
    			"female", "4", "12.3", "11-22-2020", "Canada", "in service", false, "Canada");
    	
    	monkeyList.add(monkey1);
    	monkeyList.add(monkey2);
    }

    // Complete the intakeNewDog method
    // The input validation to check that the dog is not already in the list
    // is done for you
    public static void intakeNewDog(Scanner scanner) {
        System.out.println("What is the dog's name?");
        String name = scanner.nextLine();
        for(Dog dog: dogList) {
            if(dog.getName().equalsIgnoreCase(name)) {
                System.out.println("\n\nThis dog is already in our system\n\n");
                return; //returns to menu
            }
        }

        System.out.println("What is the dog's breed?");
        String breed = scanner.nextLine();
        System.out.println("What is the dog's gender?");
        String gender = scanner.nextLine();
        System.out.println("What is the dog's age?");
        String age = scanner.nextLine();
        System.out.println("What is the dog's weight?");
        String weight = scanner.nextLine();
        System.out.println("What is the dog's acquisition date?");
        String acquisitionDate = scanner.nextLine();
        System.out.println("What is the dog's acquisition country?");
        String acquisitionCountry = scanner.nextLine();
        System.out.println("What is the dog's training status?");
        String trainingStatus = scanner.nextLine();
        System.out.println("Is the dog reserved? (true/false)");
        boolean reserved = scanner.nextBoolean();
        scanner.nextLine();
        System.out.println("What is the dog's in-service country?");
        String inServiceCountry = scanner.nextLine();
        
        Dog newDog = new Dog(name, breed, gender, age, weight, acquisitionDate, 
        					 acquisitionCountry, trainingStatus, reserved, inServiceCountry);
        dogList.add(newDog);
        System.out.println("Dog added successfully!");
    }
   
        // Complete intakeNewMonkey
	//Instantiate and add the new monkey to the appropriate list
        // For the project submission you must also  validate the input
	// to make sure the monkey doesn't already exist and the species type is allowed
        public static void intakeNewMonkey(Scanner scanner) {
            System.out.println("What is the monkey's name?");
            String name = scanner.nextLine();
            
            for (Monkey monkey : monkeyList) {
            	if (monkey.getName().equalsIgnoreCase(name)) {
            		System.out.println("\n\nThis monkey is already in our system\n\n");
            		return;
            	}
            }
            System.out.println("What is the monkey's species?");
            String species = scanner.nextLine();
            
            if (!(species.equalsIgnoreCase("Capuchin") || species.equalsIgnoreCase("Guenon") ||
            	  species.equalsIgnoreCase("Macaque") || species.equalsIgnoreCase("Marmorset") ||
            	  species.equalsIgnoreCase("Orangutan") || species.equalsIgnoreCase("Squirrel Monkey"))) {
            	System.out.println("\n\nThis species is not allowed.\n\n");
            	return;
            }
            
            System.out.println("What is the monkey's tail length?");
            String tailLength = scanner.nextLine();
            System.out.println("What is the monkey's height?");
            String height = scanner.nextLine();
            System.out.println("What is the monkey's body length?");
            String bodyLength = scanner.nextLine();
            System.out.println("What is the monkey's gender?");
            String gender = scanner.nextLine();
            System.out.println("What is the monkey's age?");
            String age = scanner.nextLine();
            System.out.println("What is the monkey's weight?");
            String weight = scanner.nextLine();
            System.out.println("What is the monkey's acquisition date?");
            String acquisitionDate = scanner.nextLine();
            System.out.println("What is the monkey's acquisition country?");
            String acquisitionCountry = scanner.nextLine();
            System.out.println("What is the monkey's training status?");
            String trainingStatus= scanner.nextLine();
            System.out.println("Is the monkey reserved? (true/false)");
            boolean reserved = scanner.nextBoolean();
            scanner.nextLine();
            System.out.println("What is the monkey's in-service country?");
            String inserviceCountry = scanner.nextLine();
            
            Monkey newMonkey = new Monkey(name, species, tailLength, height, bodyLength, gender, age,
            		                      weight, acquisitionDate, acquisitionCountry, trainingStatus,
            		                      reserved, inserviceCountry);
            monkeyList.add(newMonkey);
            System.out.println("Monkey added successfully!");
        }

        // Complete reserveAnimal
        // You will need to find the animal by animal type and in service country
        public static void reserveAnimal(Scanner scanner) {
            System.out.println("Enter animal type (dog/monkey):");
            String animalType = scanner.nextLine().trim();
            System.out.println("Enter service country:");
            String country = scanner.nextLine().trim();
            
            if(animalType.equalsIgnoreCase("dog")) {
            	for (Dog dog : dogList) {
            		if (dog.getInServiceCountry().equalsIgnoreCase(country) &&
            			!dog.getReserved() &&
            			dog.getTrainingStatus().equalsIgnoreCase("in service")) {
            			
            			dog.setReserved(true);
            			System.out.println(dog.getName() + " has been resevered!");
            			return;
            		}
            	}
            } else if (animalType.equalsIgnoreCase("monkey")) {
            	for (Monkey monkey : monkeyList) {
            		if (monkey.getInServiceCountry().equalsIgnoreCase(country) &&
            			!monkey.getReserved() &&
            			monkey.getTrainingStatus().equalsIgnoreCase("in service")) {
            			
            			monkey.setReserved(true);
            			System.out.println(monkey.getName() + " has been reserved!");
            			return;
            		}
            	}
            }
            System.out.println("No available " + animalType + " found in" + country);
        }
           

        // Complete printAnimals
        // Include the animal name, status, acquisition country and if the animal is reserved.
	// Remember that this method connects to three different menu items.
        // The printAnimals() method has three different outputs
        // based on the listType parameter
        // dog - prints the list of dogs
        // monkey - prints the list of monkeys
        // available - prints a combined list of all animals that are
        // fully trained ("in service") but not reserved 
	// Remember that you only have to fully implement ONE of these lists. 
	// The other lists can have a print statement saying "This option needs to be implemented".
	// To score "exemplary" you must correctly implement the "available" list.
        public static void printAnimals(String listType) {
        	if (listType.equalsIgnoreCase("dog")) {
        			System.out.println("\n--- Registered Dog ---");
        			for (Dog dog : dogList) {
        				System.out.println("Name: " + dog.getName() +
        								   " | Status: " + dog.getTrainingStatus() +
        								   " | Acquisition Country: " + dog.getAcquisitionLocation() +
        								   " | Reserved: " + dog.getReserved());
        			}
        	}
        	
        	else if (listType.equalsIgnoreCase("monkey")) {
        		System.out.println("\n--- Registered Monkeys ---");
        		for (Monkey monkey : monkeyList) {
        			System.out.println("Name: " + monkey.getName() +
        							   " | Status: " + monkey.getTrainingStatus() + 
        							   " | Acquisition County: " + monkey.getAcquisitionLocation() +
        							   " | Reserved: " + monkey.getReserved());
        		}
        	}
        	
        	else if (listType.equalsIgnoreCase("available")) {
        		System.out.println("\n--- Available Animals (Fully Trained & Unreserved) ---");
        		boolean animalFound = false;
        				
        				for (Dog dog : dogList) {
        					if (dog.getTrainingStatus().equalsIgnoreCase("in service") && !dog.getReserved()) {
        						System.out.println("Dog - Name: " + dog.getName() +
        								           " | Status: " + dog.getTrainingStatus() +
        								           " | Acquisition Country: " + dog.getAcquisitionLocation() +
        								           " | Reserved: " + dog.getReserved());
        						animalFound = true;
        					}
        				}
        				
        				for(Monkey monkey : monkeyList) {
        					if (monkey.getTrainingStatus().equalsIgnoreCase("in service") && !monkey.getReserved()) {
        						System.out.println("Monkey - Name: " + monkey.getName() +
        								           " | Status: " + monkey.getTrainingStatus() +
        								           " | Acquisition Country: " + monkey.getAcquisitionLocation() +
        								           " | Reserved: " + monkey.getReserved());
        						animalFound = true;
        					}
        				}
        				
        				if (!animalFound) {
        					System.out.println("No full trained, unreserved animals are currently available.");
        				}
        	}
        }
}