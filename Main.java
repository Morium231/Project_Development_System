import java.util.Scanner;

public class Main {
    private static SoftwareCompany company = null;
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to Software Company Management System ===\n");

        while (true) {
            if (company == null) {
                showNoCompanyMenu();
            } else {
                showMainMenu();
            }
        }
    }

    // Menu when no company exists
    private static void showNoCompanyMenu() {
        System.out.println("No company exists yet.");
        System.out.println("1. Create New Company");
        System.out.println("2. Exit");
        System.out.print("Enter your choice: ");
        int choice = readInt();

        switch (choice) {
            case 1 -> createCompany();
            case 2 -> {
                System.out.println("Thank you! Goodbye!");
                System.exit(0);
            }
            default -> System.out.println("Invalid choice! Please try again.\n");
        }
    }

    // Create company from scratch
    private static void createCompany() {
        System.out.print("Enter Company Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Company name cannot be empty!\n");
            return;
        }
        company = new SoftwareCompany(name);
        System.out.println("Company \"" + name + "\" created successfully!\n");
    }

    // Main menu when company exists
    private static void showMainMenu() {
        System.out.println("=== " + company.getName() + " ===");
        System.out.println("1. Show Company Hierarchy");
        System.out.println("2. Show Manager Details");
        System.out.println("3. Add Project Manager");
        System.out.println("4. Add Developer under Manager");
        System.out.println("5. Remove Developer");
        System.out.println("6. Remove Project Manager (with all supervisees)");
        System.out.println("7. Remove Entire Company");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");

        int choice = readInt();
        System.out.println();

        switch (choice) {
            case 1 -> showCompanyHierarchy();
            case 2 -> showManagerDetails();
            case 3 -> addProjectManager();
            case 4 -> addDeveloper();
            case 5 -> removeDeveloper();
            case 6 -> removeProjectManager();
            case 7 -> removeEntireCompany();
            case 8 -> {
                System.out.println("Thank you for using the system. Goodbye!");
                System.exit(0);
            }
            default -> System.out.println("Invalid choice! Please try again.\n");
        }
    }

    private static void showCompanyHierarchy() {
        System.out.println("company_composite_hierarchy():");
        company.showHierarchy("");
        System.out.println();
    }

    private static void showManagerDetails() {
        var managers = company.getManagers();
        if (managers.isEmpty()) {
            System.out.println("No Project Managers available yet!\n");
            return;
        }

        System.out.println("Available Project Managers:");
        for (int i = 0; i < managers.size(); i++) {
            CompanyComponent mgr = managers.get(i);
            System.out.println(i + ": " + mgr.getName() + " (" + mgr.getProjectCode() + ")");
        }

        System.out.print("Enter Manager index to view details: ");
        int idx = readInt();

        if (idx >= 0 && idx < managers.size()) {
            System.out.println("\nmanager_component_details():");
            managers.get(idx).showDetails();
            System.out.println();
        } else {
            System.out.println("Invalid index!\n");
        }
    }

    private static void addProjectManager() {
        System.out.print("Enter Manager Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter Project Code: ");
        String code = sc.nextLine().trim();

        if (name.isEmpty() || code.isEmpty()) {
            System.out.println("Name and Project Code cannot be empty!\n");
            return;
        }

        company.add(new ProjectManager(name, code));
        System.out.println("Project Manager \"" + name + "\" added successfully!\n");
    }

    private static void addDeveloper() {
        var managers = company.getManagers();
        if (managers.isEmpty()) {
            System.out.println("No Project Manager exists! Please add a manager first.\n");
            return;
        }

        System.out.println("Available Project Managers:");
        for (int i = 0; i < managers.size(); i++) {
            CompanyComponent mgr = managers.get(i);
            System.out.println(i + ": " + mgr.getName() + " (" + mgr.getProjectCode() + ")");
        }

        System.out.print("Choose Manager index: ");
        int idx = readInt();
        if (idx < 0 || idx >= managers.size()) {
            System.out.println("Invalid manager index!\n");
            return;
        }

        System.out.print("Enter Developer Name: ");
        String devName = sc.nextLine().trim();
        System.out.print("Enter Project Code (must match manager): ");
        String projCode = sc.nextLine().trim();

        if (devName.isEmpty() || projCode.isEmpty()) {
            System.out.println("Developer name and project code cannot be empty!\n");
            return;
        }

        ProjectManager selected = (ProjectManager) managers.get(idx);
        selected.add(new Developer(devName, projCode));
        System.out.println("Developer \"" + devName + "\" added under " + selected.getName() + "!\n");
    }

    private static void removeProjectManager() {
        var managers = company.getManagers();
        if (managers.isEmpty()) {
            System.out.println("No Project Managers to remove!\n");
            return;
        }

        System.out.println("Available Project Managers:");
        for (int i = 0; i < managers.size(); i++) {
            System.out.println(i + ": " + managers.get(i).getName());
        }

        System.out.print("Enter index to remove: ");
        int idx = readInt();

        if (idx >= 0 && idx < managers.size()) {
            ProjectManager pm = (ProjectManager) managers.get(idx);
            pm.clearSuperviseesRecursively();
            company.remove(pm);
            System.out.println("Project Manager \"" + pm.getName() + "\" and all supervisees removed successfully!\n");
        } else {
            System.out.println("Invalid index!\n");
        }
    }

    private static void removeEntireCompany() {
        System.out.print("Are you sure you want to remove the entire company? (yes/no): ");
        String confirm = sc.nextLine().trim();

        if (confirm.equalsIgnoreCase("yes")) {
            company.clearAllRecursively();
            System.out.println("Entire company removed safely!\n");
            company = null;
        } else {
            System.out.println("Operation cancelled.\n");
        }
    }

    // Placeholder for Remove Developer (you can implement later)
    private static void removeDeveloper() {
        System.out.println("Remove Developer feature is ready for implementation.\n");
        // Full implementation possible — just ask if you want!
    }

    // Safe integer input
    private static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }
}