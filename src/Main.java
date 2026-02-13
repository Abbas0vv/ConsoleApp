static Scanner sc = new Scanner(System.in);
static List<Employee> employeeList = new ArrayList<>();
static Map<Integer, Employee> employeeMap = new HashMap<>();

void main() {

    while (true) {
        IO.println("\n--- MENU ---");
        IO.println("1k. Add employee");
        IO.println("2. Remove employee");
        IO.println("3. Show all employees");
        IO.println("4. Sort employees");
        IO.println("5. Search employee");
        IO.println("6. Salary analytics");
        IO.println("7. Exit");

        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> addEmployee();
            case 2 -> removeEmployee();
            case 3 -> showAllEmployees();
            case 4 -> sortEmployees();
            case 5 -> searchEmployee();
            case 6 -> salaryAnalytics();
            case 7 -> {
                IO.println("Program finished.");
                return;
            }
            default -> IO.println("Invalid option!");
        }
    }
}

static void addEmployee() {
    try {
        IO.print("ID: ");
        int id = sc.nextInt();

        if (employeeMap.containsKey(id)) {
            throw new RuntimeException("Employee with this ID already exists!");
        }

        IO.print("Name: ");
        String name = sc.nextLine();

        IO.print("Department: ");
        String department = sc.nextLine();

        IO.print("Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(id, name, department, salary);

        employeeList.add(emp);
        employeeMap.put(id, emp);

        IO.println("Employee added successfully.");
    } catch (Exception e) {
        IO.println("Error: " + e.getMessage());
    }
}

static void removeEmployee() {
    IO.print("Enter ID to remove: ");
    int id = sc.nextInt();

    if (!employeeMap.containsKey(id)) {
        IO.println("Employee not found.");
        return;
    }

    Employee emp = employeeMap.get(id);
    employeeList.remove(emp);
    employeeMap.remove(id);

    IO.println("Employee removed.");
}

static void showAllEmployees() {
    if (employeeList.isEmpty()) {
        IO.println("No employees.");
        return;
    }
    employeeList.forEach(System.out::println);
}

static void sortEmployees() {
    IO.println("1. By name");
    IO.println("2. By salary");
    IO.println("3. By department then name");

    int option = sc.nextInt();
    Comparator<Employee> comparator;

    switch (option) {
        case 1 -> comparator = Comparator.comparing(Employee::getName);
        case 2 -> comparator = Comparator.comparing(Employee::getSalary).reversed();
        case 3 -> comparator = Comparator.comparing(Employee::getDepartment)
                .thenComparing(Employee::getName);
        default -> {
            IO.println("Invalid option");
            return;
        }
    }

    employeeList.sort(comparator);
    IO.println("Sorted successfully.");
}

static void searchEmployee() {
    IO.println("1. Search by ID");
    IO.println("2. Search by name");
    int option = sc.nextInt();
    sc.nextLine();

    switch (option) {
        case 1 -> {
            IO.print("ID: ");
            int id = sc.nextInt();
            employeeList.stream()
                    .filter(e -> e.getId().equals(id))
                    .forEach(System.out::println);
        }
        case 2 -> {
            IO.print("Name (partial): ");
            String name = sc.nextLine().toLowerCase();
            employeeList.stream()
                    .filter(e -> e.getName().toLowerCase().contains(name))
                    .forEach(System.out::println);
        }
        default -> IO.println("Invalid option");
    }
}

static void salaryAnalytics() {
    if (employeeList.isEmpty()) {
        IO.println("No employees.");
        return;
    }

    double average = employeeList.stream()
            .mapToDouble(Employee::getSalary)
            .average()
            .orElse(0);

    double max = employeeList.stream()
            .mapToDouble(Employee::getSalary)
            .max()
            .orElse(0);

    List<Employee> top3 = employeeList.stream()
            .sorted(Comparator.comparing(Employee::getSalary).reversed())
            .limit(3)
            .toList();

    IO.println("Average salary: " + average);
    IO.println("Highest salary: " + max);
    IO.println("Top 3 salaries:");
    top3.forEach(System.out::println);
}
