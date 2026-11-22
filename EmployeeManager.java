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
                String line = readFile();
                String[] employees = line.split(Constants.DELIMITER);
                for (String employee : employees) {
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
                Random random = new Random();
                int randomIndex = random.nextInt(employees.length);
                System.out.println(employees[randomIndex]);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (args[0].contains(Constants.ADD)) {
            System.out.println(Constants.LOADING_DATA);
            try {
                String newEmployee = args[0].substring(1);
                writeFile(Constants.APPEND_DELIMITER + newEmployee, true);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (args[0].contains(Constants.SEARCH)) {
            System.out.println(Constants.LOADING_DATA);
            try {
                String line = readFile();
                String[] employees = line.split(Constants.DELIMITER);
                boolean found = false;
                String searchName = args[0].substring(1);
                for (int index = 0; index < employees.length && !found; index++) {
                    if (employees[index].equals(searchName)) {
                        System.out.println(Constants.EMPLOYEE_FOUND);
                        found = true;
                    }
                }
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (args[0].contains(Constants.COUNT)) {
            System.out.println(Constants.LOADING_DATA);
            try {
                String line = readFile();
                char[] characters = line.toCharArray();
                boolean inWord = false;
                int wordCount = 0;
                for (char character : characters) {
                    if (character == ' ') {
                        if (!inWord) {
                            wordCount++;
                            inWord = true;
                        } else {
                            inWord = false;
                        }
                    }
                }
                System.out.println(wordCount + Constants.WORDS_FOUND + characters.length);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_LOADED);
        } else if (args[0].contains(Constants.UPDATE)) {
            System.out.println(Constants.LOADING_DATA);
            try {
                String line = readFile();
                String[] employees = line.split(Constants.DELIMITER);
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
        } else if (args[0].contains(Constants.DELETE)) {
            System.out.println(Constants.LOADING_DATA);
            try {
                String line = readFile();
                String[] employees = line.split(Constants.DELIMITER);
                String nameToDelete = args[0].substring(1);
                List<String> employeeList = new ArrayList<>(Arrays.asList(employees));
                employeeList.remove(nameToDelete);
                writeFile(String.join(Constants.DELIMITER, employeeList), false);
            } catch (Exception exception) {
            }
            System.out.println(Constants.DATA_DELETED);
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
