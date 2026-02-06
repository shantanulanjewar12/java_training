
package com.shantanu.view;

import java.util.*;
import com.shantanu.model.*;
import com.shantanu.service.EmployeeService;
import com.shantanu.util.ReportUtil;

public class EmployeeView {

	private EmployeeService service = new EmployeeService();
	private Scanner sc = new Scanner(System.in);

	public EmployeeView() {
		menu();
	}

	private void menu() {

		while (true) {

			System.out.println("\nEMPLOYEE MANAGEMENT SYSTEM");
			System.out.println("1.Add");
			System.out.println("2.Query");
			System.out.println("3.Update");
			System.out.println("4.Delete");
			System.out.println("5.Report");
			System.out.println("6.Exit");

			int ch = sc.nextInt();

			switch (ch) {

			case 1 -> add();
			case 2 -> query();
			case 3 -> update();
			case 4 -> delete();
			case 5 -> report();
			case 6 -> exit();
			}
		}
	}

	private void add() {

		int type;

		while (true) {

		    System.out.println("1. Developer");
		    System.out.println("2. Manager");
		    System.out.print("Select employee type: ");

		    if (!sc.hasNextInt()) {
		        System.out.println("Please enter numeric value only (1 or 2).");
		        sc.next();
		        continue;
		    }

		    type = sc.nextInt();

		    if (type == 1 || type == 2)
		        break;

		    System.out.println("Invalid choice. Enter 1 for Developer or 2 for Manager.");
		}


		int id=-1;
		int attempts = 0;

		while (attempts < 3) {

		    System.out.print("ID: ");

		    if (!sc.hasNextInt()) {
		        System.out.println("ID must be integer numeric.");
		        sc.next();
		        attempts++;
		        continue;
		    }

		    id = sc.nextInt();

		    if (id <= 0) {
		        System.out.println("ID must be greater than 0.");
		        attempts++;
		        continue;
		    }

		    if (service.getById(id) != null) {
		        System.out.println("Duplicate ID.");
		        attempts++;
		        continue;
		    }

		    break;
		}

		if (attempts == 3) {
		    System.out.println("Too many invalid attempts. Returning to menu.");
		    return;
		}

		sc.nextLine();


		String name;

		while (true) {
		    System.out.print("Name: ");
		    name = sc.nextLine().trim();

		    if (name.isEmpty()) {
		        System.out.println("Name cannot be blank.");
		        continue;
		    }

		    if (!name.matches("[a-zA-Z ]+")) {
		        System.out.println("Name must contain only alphabets.");
		        continue;
		    }

		    break;
		}


		String city;
		while (true) {
		    System.out.print("City: ");
		    city = sc.nextLine().trim();

		    if (city.isEmpty()) {
		        System.out.println("City cannot be blank.");
		        continue;
		    }

		    if (!city.matches("[a-zA-Z ]+")) {
		        System.out.println("City must contain only alphabets.");
		        continue;
		    }
		    break;
		}


		String state;
		while (true) {
		    System.out.print("State: ");
		    state = sc.nextLine().trim();

		    if (state.isEmpty()) {
		        System.out.println("State cannot be blank.");
		        continue;
		    }

		    if (!state.matches("[a-zA-Z ]+")) {
		        System.out.println("State must contain only alphabets.");
		        continue;
		    }
		    break;
		}

		// Ternary operator
		Employee emp = (type == 1) ? new Developer(id, name, city, state) : new Manager(id, name, city, state);

		service.add(emp);
		System.out.println("Employee Added Successfully !!");
	}

	private void query() {

	    System.out.println("\nQUERY OPTIONS");
	    System.out.println("1. View All");
	    System.out.println("2. Get By ID");
	    System.out.println("3. Get By Name");
	    System.out.println("4. Get By State");
	    System.out.println("5. Get By Employee Type");
	    System.out.print("Enter choice: ");

	    int ch;

	    System.out.print("Enter choice: ");

	    if (!sc.hasNextInt()) {
	        System.out.println("Please enter numeric choice.");
	        sc.next();
	        return;
	    }

	    ch = sc.nextInt();
	    sc.nextLine();


	    switch (ch) {

	        // ---------- VIEW ALL ----------
	        case 1 -> {
	            if (service.getAll().isEmpty()) {
	                System.out.println("No employees found.");
	            } else {
	                printHeader();
	                service.getAll().forEach(System.out::println);
	            }
	        }

	        // ---------- GET BY ID ----------
	        case 2 -> {

	            System.out.print("Enter ID: ");

	            if (!sc.hasNextInt()) {
	                System.out.println("ID must be numeric.");
	                sc.next();
	                return;
	            }

	            int id = sc.nextInt();

	            if (id <= 0) {
	                System.out.println("ID must be greater than 0.");
	                return;
	            }

	            Employee e = service.getById(id);

	            if (e == null)
	                System.out.println("Employee not found.");
	            else {
	                printHeader();
	                System.out.println(e);
	            }
	        }


	        // ---------- GET BY NAME ----------
	        case 3 -> {
	            System.out.print("Enter Name: ");
	            String name = sc.nextLine().trim();
	            
	            if (name.isEmpty()) {
	                System.out.println("Name cannot be blank.");
	                return;
	            }

	            var list = service.getByName(name);

	            if (list.isEmpty())
	                System.out.println("No employees found with this name.");
	            else {
	                printHeader();
	                list.forEach(System.out::println);
	            }
	        }

	        // ---------- GET BY STATE ----------
	        case 4 -> {
	            System.out.print("Enter State: ");
	            String state = sc.nextLine().trim();
	            
	            if (state.isEmpty()) {
	                System.out.println("State cannot be blank.");
	                return;
	            }

	            var list = service.getByState(state);

	            if (list.isEmpty())
	                System.out.println("No employees found in this state.");
	            else {
	                printHeader();
	                list.forEach(System.out::println);
	            }
	        }

	        // ---------- GET BY TYPE ----------
	        case 5 -> {
	            System.out.print("Enter Type (Developer/Manager): ");
	            String type = sc.nextLine();

	            var list = service.getByType(type);

	            if (list.isEmpty())
	                System.out.println("No employees found for this type.");
	            else {
	                printHeader();
	                list.forEach(System.out::println);
	            }
	        }

	        default -> System.out.println("Invalid Query Choice.");
	    }
	}


	private void update() {

		int id=-1;

		// ===== Validate ID =====
		int attempts = 0;

		while (attempts < 3) {

		    System.out.print("Enter Employee ID: ");

		    if (!sc.hasNextInt()) {
		        System.out.println("ID must be numeric.");
		        sc.next();
		        attempts++;
		        continue;
		    }

		    id = sc.nextInt();
		    sc.nextLine();

		    if (service.getById(id) == null) {
		        System.out.println("Employee not found.");
		        attempts++;
		    } else {
		        break;
		    }
		}

		if (attempts == 3) {
		    System.out.println("Too many invalid attempts. Returning to main menu.");
		    return;
		}

		Employee e = service.getById(id);

		System.out.println("\nOLD DATA:");
		System.out.println(e);

		// Create copy values
		String newName = e.getName();
		String newCity = e.getCity();
		String newState = e.getState();

		// NAME 
		System.out.print("New Name (Enter to keep same): ");
		String name = sc.nextLine().trim();
		if (!name.isBlank()) {
		    if (name.matches("[a-zA-Z ]+"))
		        newName = name;
		    else
		        System.out.println("Invalid name. Update skipped.");
		}

		// CITY 
		System.out.print("New City (Enter to keep same): ");
		String city = sc.nextLine();
		if (!city.isBlank()) {
		    if (city.matches("[a-zA-Z ]+"))
		        newCity = city;
		    else
		        System.out.println("Invalid city. Update skipped.");
		}

		//  STATE
		System.out.print("New State (Enter to keep same): ");
		String state = sc.nextLine();
		if (!state.isBlank()) {
		    if (state.matches("[a-zA-Z ]+"))
		        newState = state;
		    else
		        System.out.println("Invalid state. Update skipped.");
		}

		//  PREVIEW
		System.out.println("\nNEW DATA (Preview):");
		System.out.println(e.getId() + " | " + newName + " | " + newCity + " | " + newState + " | "
				+ e.getEmployeeType() + " | " + e.getSalary());

		
		//  CONFIRM 
		System.out.print("\nConfirm Update (Y/N): ");
		String confirm = sc.nextLine();

		if (confirm.equalsIgnoreCase("Y")) {

		    // ===== store OLD values =====
		    String oldName = e.getName();
		    String oldCity = e.getCity();
		    String oldState = e.getState();

		    // ===== apply update =====
		    e.setName(newName);
		    e.setCity(newCity);
		    e.setState(newState);

		    System.out.println("\nUPDATE SUCCESSFUL");

		    System.out.println("\nOLD DATA:");
		    printHeader();
		    System.out.println(e.getId() + " | " +
		            oldName + " | " +
		            oldCity + " | " +
		            oldState + " | " +
		            e.getEmployeeType() + " | " +
		            e.getSalary());

		    System.out.println("\nUPDATED DATA:");
		    printHeader();
		    System.out.println(e);

		} else {
		    System.out.println("Update Cancelled.");
		}


	}

	private void delete() {

		int id=-1;
		int attempts = 0;

		while (attempts < 3) {

		    System.out.print("Enter Employee ID: ");

		    if (!sc.hasNextInt()) {
		        System.out.println("ID must be numeric.");
		        sc.next();
		        attempts++;
		        continue;
		    }

		    id = sc.nextInt();

		    if (service.getById(id) == null) {
		        System.out.println("Employee not found.");
		        attempts++;
		    } else {
		        break;
		    }
		}

		if (attempts == 3) {
		    System.out.println("Too many invalid attempts. Returning to main menu.");
		    return;
		}


    Employee e = service.getById(id);

    System.out.println("\nEMPLOYEE TO BE DELETED:");
    printHeader();
    System.out.println(e);

    sc.nextLine();

    while (attempts < 3) {

        System.out.print("\nConfirm Deletion (Y/N): ");
        String confirm = sc.nextLine().trim();

        if (confirm.equalsIgnoreCase("Y")) {

            service.getAll().remove(e);

            System.out.println("\nTHIS RECORD IS DELETED SUCCESSFULLY:");
            printHeader();
            System.out.println(e);
            return;
        }
        else if (confirm.equalsIgnoreCase("N")) {

            System.out.println("Deletion Cancelled.");
            return;
        }
        else if (confirm.isEmpty()) {

            System.out.println("Please enter Y or N.");
        }
        else {

            System.out.println("Invalid input. Please enter Y or N.");
        }

        attempts++;
    }

    System.out.println("Too many invalid attempts. Returning to main menu.");

}


	private void report() {
		
		if (service.getAll().isEmpty()) {
		    System.out.println("No employees to generate report.");
		    return;
		}


	    int ch;

	    while (true) {

	        System.out.println("1. Excel");
	        System.out.println("2. PDF");
	        System.out.print("Enter choice: ");

	        if (!sc.hasNextInt()) {
	            System.out.println("Please enter numeric value only.");
	            sc.next();
	            continue;
	        }

	        ch = sc.nextInt();

	        if (ch == 1 || ch == 2)
	            break;

	        System.out.println("Invalid choice. Enter 1 for Excel or 2 for PDF.");
	    }

	    if (ch == 1)
	        ReportUtil.excelReport(service.getAll());
	    else
	        ReportUtil.pdfReport(service.getAll());
	}


	private void exit() {

		service.saveAll();
		System.out.println("Data Saved. Bye!");
		System.exit(0);
	}
	
	private void printHeader() {
	    System.out.println("\nID | NAME | CITY | STATE | TYPE | SALARY");
	    System.out.println("---------------------------------------");
	}

	
	
}
