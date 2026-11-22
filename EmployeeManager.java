//File Name EmployeeManager.java
import java.io.*;
import java.util.*;

/**
 * Command-line tool that manages a comma-separated list of employee names
 * stored in a single-line data file (see Constants.FILE_NAME).
 */
public class EmployeeManager {
    public static void main(String[] args) {
        // Exactly one argument (the command) is required
        if (args.length != 1) {
            System.out.println(Constants.USAGE);
            return;
        }
        String command = args[0];

        if (command.equals(Constants.LIST)) {
            // l: print every employee on its own line
            System.out.println(Constants.LOADING_DATA);
            try {
                for (String employee : readEmployeeData().split(Constants.DELIMITER)) {
                    System.out.println(employee);
                }
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (command.equals(Constants.SHOW_RANDOM)) {
            // s: print the raw data, then one randomly chosen employee
            System.out.println(Constants.LOADING_DATA);
            try {
                String employeeData = readEmployeeData();
                System.out.println(employeeData);
                String[] employees = employeeData.split(Constants.DELIMITER);
                System.out.println(employees[new Random().nextInt(employees.length)]);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (command.startsWith(Constants.ADD)) {
            // +name: append a new employee to the end of the file
            System.out.println(Constants.LOADING_DATA);
            try {
                writeEmployeeData(Constants.APPEND_DELIMITER + command.substring(1), true);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (command.startsWith(Constants.SEARCH)) {
            // ?name: report whether the employee exists
            System.out.println(Constants.LOADING_DATA);
            try {
                String searchName = command.substring(1);
                List<String> employees = Arrays.asList(readEmployeeData().split(Constants.DELIMITER));
                if (employees.contains(searchName)) {
                    System.out.println(Constants.EMPLOYEE_FOUND);
                } else {
                    System.out.println(Constants.EMPLOYEE_NOT_FOUND);
                }
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (command.equals(Constants.COUNT)) {
            // c: count the employees in the file
            System.out.println(Constants.LOADING_DATA);
            try {
                int employeeCount = readEmployeeData().split(Constants.DELIMITER).length;
                System.out.println(employeeCount + Constants.WORDS_FOUND);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (command.startsWith(Constants.UPDATE)) {
            // uname: replace every matching employee with Constants.UPDATED_VALUE
            System.out.println(Constants.LOADING_DATA);
            try {
                String[] employees = readEmployeeData().split(Constants.DELIMITER);
                String nameToUpdate = command.substring(1);
                for (int index = 0; index < employees.length; index++) {
                    if (employees[index].equals(nameToUpdate)) {
                        employees[index] = Constants.UPDATED_VALUE;
                    }
                }
                writeEmployeeData(String.join(Constants.DELIMITER, employees), false);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_UPDATED);
        } else if (command.startsWith(Constants.DELETE)) {
            // dname: remove the first matching employee
            System.out.println(Constants.LOADING_DATA);
            try {
                List<String> employees = new ArrayList<>(
                        Arrays.asList(readEmployeeData().split(Constants.DELIMITER)));
                employees.remove(command.substring(1));
                writeEmployeeData(String.join(Constants.DELIMITER, employees), false);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_DELETED);
        } else {
            // Unknown command
            System.out.println(Constants.INVALID_ARGUMENT + command);
            System.out.println(Constants.USAGE);
        }
    }

    /** Reads the single line of comma-separated employee names from the data file. */
    private static String readEmployeeData() throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(Constants.FILE_NAME)))) {
            return reader.readLine();
        }
    }

    /** Writes content to the data file, appending if append is true, otherwise overwriting it. */
    private static void writeEmployeeData(String content, boolean append) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(Constants.FILE_NAME, append))) {
            writer.write(content);
        }
    }
}
