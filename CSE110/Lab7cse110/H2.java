// task 3
public class H2 {
    public static void main(String[] args) {
      
        String[] email_list = {"abc@gmail.com", "!@cv.bd",  "123cse@bracu.ac.bd"};
        int validCount = 0; // Variable to count valid emails
        
        for (int i = 0; i < email_list.length; i++) {
            String temp = email_list[i];
            boolean isValid = true;

            int atc = 0;  // To check if '@' exists
            int dotc = 0; // To check if '.' exists after '@'

            // Condition a) Check for '@' character
            for (int j = 0; j < temp.length(); j++) {
                if (temp.charAt(j) == '@') {
                    atc = 1;
                    break;
                }
            }
            if (atc == 0) {
                isValid = false;  // No '@' symbol found
            } else {
                int atIndex = -1;
                for (int j = 0; j < temp.length(); j++) {
                    if (temp.charAt(j) == '@') {
                        atIndex = j;
                        break;
                    }
                }

                // Condition b) There should be at least one character before and after '@', and it must start with a letter
                if (atIndex == 0 || atIndex == temp.length() - 1 || !(temp.charAt(0) >= 'a' && temp.charAt(0) <= 'z' || temp.charAt(0) >= 'A' && temp.charAt(0) <= 'Z')) {
                    isValid = false;
                } else {
                    // Condition c) There should be a '.' after the '@' character
                    for (int j = atIndex + 1; j < temp.length(); j++) {
                        if (temp.charAt(j) == '.') {
                            dotc = 1;
                            break;
                        }
                    }

                    if (dotc == 0) {
                        isValid = false; // No '.' found after '@'
                    } else {
                        // Condition d) There should be at least one character after the '.'
                        int dotIndex = 0;
                        for (int j = atIndex ; j < temp.length(); j++) {
                            if (temp.charAt(j) == '.') {
                                dotIndex = j;
                                break;
                            }
                        }
                        if (dotIndex == temp.length() - 1) {
                            isValid = false;
                        }
                    }
                }
            }

            // If the email passes all conditions, increment the count
            if (isValid) {
                validCount++;
            }
        }
        
        // Print the number of valid email addresses
        System.out.println(validCount);
    }
}
