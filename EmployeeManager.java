//File Name EmployeeManager.java
import java.io.*;
import java.util.*;

public class EmployeeManager {
    public static void main(String[] args) {
        // Check arguments
        if (args.length != 1) {
            System.out.println(Constants.USAGE);
            return;
        }
        if (args[0].equals(Constants.LIST)) {
            System.out.println(Constants.LOADING_DATA);
            try {
                for (String employee : readFile().split(Constants.DELIMITER)) {
                    System.out.println(employee);
                }
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (args[0].equals(Constants.SHOW_RANDOM)) {
            System.out.println(Constants.LOADING_DATA);
            try {
                String line = readFile();
                System.out.println(line);
                String[] employees = line.split(Constants.DELIMITER);
                System.out.println(employees[new Random().nextInt(employees.length)]);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (args[0].startsWith(Constants.ADD)) {
            System.out.println(Constants.LOADING_DATA);
            try {
                writeFile(Constants.APPEND_DELIMITER + args[0].substring(1), true);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (args[0].startsWith(Constants.SEARCH)) {
            System.out.println(Constants.LOADING_DATA);
            try {
                String searchName = args[0].substring(1);
                if (Arrays.asList(readFile().split(Constants.DELIMITER)).contains(searchName)) {
                    System.out.println(Constants.EMPLOYEE_FOUND);
                } else {
                    System.out.println(Constants.EMPLOYEE_NOT_FOUND);
                }
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (args[0].equals(Constants.COUNT)) {
            System.out.println(Constants.LOADING_DATA);
            try {
                int wordCount = readFile().split(Constants.DELIMITER).length;
                System.out.println(wordCount + Constants.WORDS_FOUND);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (args[0].startsWith(Constants.UPDATE)) {
            System.out.println(Constants.LOADING_DATA);
            try {
                String[] employees = readFile().split(Constants.DELIMITER);
                String nameToUpdate = args[0].substring(1);
                for (int index = 0; index < employees.length; index++) {
                    if (employees[index].equals(nameToUpdate)) {
                        employees[index] = Constants.UPDATED_VALUE;
                    }
                }
                writeFile(String.join(Constants.DELIMITER, employees), false);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_UPDATED);
        } else if (args[0].startsWith(Constants.DELETE)) {
            System.out.println(Constants.LOADING_DATA);
            try {
                List<String> employeeList = new ArrayList<>(
                        Arrays.asList(readFile().split(Constants.DELIMITER)));
                employeeList.remove(args[0].substring(1));
                writeFile(String.join(Constants.DELIMITER, employeeList), false);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_DELETED);
        } else {
            System.out.println(Constants.INVALID_ARGUMENT + args[0]);
            System.out.println(Constants.USAGE);
        }
    }

    private static String readFile() throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(Constants.FILE_NAME)))) {
            return reader.readLine();
        }
    }

    private static void writeFile(String content, boolean append) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(Constants.FILE_NAME, append))) {
            writer.write(content);
        }
    }
}
