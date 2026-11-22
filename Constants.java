//File Name Constants.java
public class Constants {
    // Data file
    public static final String FILE_NAME = "employees.txt";
    public static final String DELIMITER = ",";
    public static final String APPEND_DELIMITER = ", ";

    // Command-line options
    public static final String LIST = "l";
    public static final String SHOW_RANDOM = "s";
    public static final String ADD = "+";
    public static final String SEARCH = "?";
    public static final String COUNT = "c";
    public static final String UPDATE = "u";
    public static final String DELETE = "d";

    // Messages
    public static final String INVALID_ARGUMENT = "Invalid argument: ";
    public static final String USAGE = "Usage: java EmployeeManager <l|s|c|+name|?name|uname|dname>";
    public static final String LOADING_DATA = "Loading data ...";
    public static final String DATA_LOADED = "Data Loaded.";
    public static final String DATA_UPDATED = "Data Updated.";
    public static final String DATA_DELETED = "Data Deleted.";
    public static final String EMPLOYEE_FOUND = "Employee found!";
    public static final String EMPLOYEE_NOT_FOUND = "Employee not found!";
    public static final String WORDS_FOUND = " word(s) found";

    // Value written in place of an updated employee
    public static final String UPDATED_VALUE = "Updated";
}
