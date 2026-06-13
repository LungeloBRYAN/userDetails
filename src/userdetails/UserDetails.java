package userdetails;

import java.util.regex.Pattern;

public class UserDetails {

    private String username;
    private String password;
    private String phoneNumber;
    private String firstName;
    private String lastName;

    // Constructor
    public UserDetails(String username, String password, String phoneNumber) {
        this.username    = username;
        this.password    = password;
        this.phoneNumber = phoneNumber;
    }

    // Checks username has underscore and is 5 or less characters
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Checks password has 8+ chars, capital letter, number and special character
    public boolean checkPasswordComplexity(String password) {
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
               password.matches(".*[0-9].*") &&
               password.matches(".*[!@#$%^&()].*");
    }

    // Checks phone number starts with + and has 11 digits after
    
    public boolean checkCellPhoneNumber(String phoneNumber) {
        return Pattern.matches("^\\+\\d{11}$", phoneNumber);
    }

    // Returns message about password check result
    public String checkPasswordMessage(String password) {
        if (checkPasswordComplexity(password)) {
            return "Password successfully captured.";
        } else {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
    }

    // Returns message about phone number check result
    public String checkCellPhoneMessage(String phoneNumber) {
        if (checkCellPhoneNumber(phoneNumber)) {
            return "Cell number successfully captured.";
        } else {
            return "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.";
        }
    }

    // Registers the user if all details are valid
    public String registerUser(String username, String password, String phoneNumber) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber(phoneNumber)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        this.username    = username;
        this.password    = password;
        this.phoneNumber = phoneNumber;
        return "User successfully registered.";
    }

    // Checks if the username and password match what was registered
    public boolean loginUser(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    // Returns welcome or error message based on login result
    public String returnLoginStatus(boolean success) {
        if (success) {
            return "Welcome " + firstName + " ," + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // Getters and Setters
    public String getUsername()    { return username;    }
    public String getPassword()    { return password;    }
    public String getPhoneNumber() { return phoneNumber; }
    public String getFirstName()   { return firstName;   }
    public String getLastName()    { return lastName;    }

    public void setUsername(String username)       { this.username    = username;    }
    public void setPassword(String password)       { this.password    = password;    }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setFirstName(String firstName)     { this.firstName   = firstName;   }
    public void setLastName(String lastName)       { this.lastName    = lastName;    }
}
