import java.util.Scanner;

public class TextEncoderDecoder {

    // Method to encode a message by shifting letters forward by 'shift' positions
    public static String encode(String message, int shift) {
        StringBuilder encoded = new StringBuilder();

        for (char ch : message.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                // Shift uppercase characters, wrap around if past 'Z'
                encoded.append((char) (((ch - 'A' + shift) % 26) + 'A'));
            } else if (Character.isLowerCase(ch)) {
                // Shift lowercase characters, wrap around if past 'z'
                encoded.append((char) (((ch - 'a' + shift) % 26) + 'a'));
            } else {
                // Non-alphabetic characters remain unchanged
                encoded.append(ch);
            }
        }
        return encoded.toString();
    }

    // Method to decode a message by shifting letters backward by 'shift' positions
    public static String decode(String message, int shift) {
        StringBuilder decoded = new StringBuilder();

        for (char ch : message.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                // Shift uppercase characters backward, wrap around if before 'A'
                decoded.append((char) (((ch - 'A' - shift + 26) % 26) + 'A'));
            } else if (Character.isLowerCase(ch)) {
                // Shift lowercase characters backward, wrap around if before 'a'
                decoded.append((char) (((ch - 'a' - shift + 26) % 26) + 'a'));
            } else {
                // Non-alphabetic characters remain unchanged
                decoded.append(ch);
            }
        }
        return decoded.toString();
    }

    // Method to repeatedly prompt user for a valid shift number between 0 and 25
    public static int getShiftFromUser(Scanner sc) {
        int shift = -1;
        while (shift < 0 || shift > 25) {
            System.out.print("Enter shift number (0-25): ");
            try {
                shift = Integer.parseInt(sc.nextLine());
                if (shift < 0 || shift > 25) {
                    System.out.println("Shift must be between 0 and 25. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid integer.");
            }
        }
        return shift;
    }

    // Method to get multiple messages in one input, separated by semicolons ';'
    public static String[] getMultipleMessages(Scanner sc) {
        System.out.println("Enter one or more messages separated by a semicolon ';'");
        System.out.print("Messages: ");
        String all = sc.nextLine();
        // Split input string into messages by semicolons
        return all.split(";");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get initial shift value from the user
        int shift = getShiftFromUser(sc);

        boolean running = true;

        // Main menu loop to allow multiple operations until user exits
        while (running) {
            System.out.println("=== Text Encoder/Decoder Menu ===");
            System.out.println("1. Encode message(s)");
            System.out.println("2. Decode message(s)");
            System.out.println("3. Reset shift number");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    // Encode one or more messages entered by the user
                    String[] messagesToEncode = getMultipleMessages(sc);
                    for (String msg : messagesToEncode) {
                        msg = msg.trim();  // Remove leading/trailing whitespace
                        String encoded = encode(msg, shift);
                        System.out.println("Encoded: " + encoded);
                        // Also show decoded version to verify correctness
                        String decoded = decode(encoded, shift);
                        System.out.println("Decoded: " + decoded);
                    }
                    break;

                case "2":
                    // Decode one or more messages entered by the user
                    String[] messagesToDecode = getMultipleMessages(sc);
                    for (String msg : messagesToDecode) {
                        msg = msg.trim();  // Remove leading/trailing whitespace
                        String decoded = decode(msg, shift);
                        System.out.println("Decoded: " + decoded);
                    }
                    break;

                case "3":
                    // Allow user to reset/change the shift number mid-session
                    shift = getShiftFromUser(sc);
                    System.out.println("Shift number reset to: " + shift);
                    break;

                case "4":
                    // Exit the program by ending the loop
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    // Handle invalid menu inputs gracefully
                    System.out.println("Invalid option. Please try again.");
            }
            System.out.println(); // Print empty line for readability between operations
        }

        sc.close(); // Close Scanner resource before exiting
    }
}
