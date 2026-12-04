import java.io.*;
import java.util.*;

public class Main {

    // Generic add method
    public static <T> T add(T first, T second) {

        // Integer addition
        if (first instanceof Integer && second instanceof Integer) {
            Integer a = (Integer) first;
            Integer b = (Integer) second;

            return (T) Integer.valueOf(a + b);
        }

        // Double addition
        if (first instanceof Double && second instanceof Double) {
            Double a = (Double) first;
            Double b = (Double) second;

            return (T) Double.valueOf(a + b);
        }

        // String / paragraph addition
        if (first instanceof String && second instanceof String) {
            String a = (String) first;
            String b = (String) second;

            return (T) (a + b);
        }

        // Array addition
        if (first instanceof int[] && second instanceof int[]) {

            int[] a = (int[]) first;
            int[] b = (int[]) second;

            int[] result = new int[a.length + b.length];

            for (int i = 0; i < a.length; i++) {
                result[i] = a[i];
            }

            for (int i = 0; i < b.length; i++) {
                result[a.length + i] = b[i];
            }

            return (T) result;
        }

        // File addition
        if (first instanceof FileObject &&
            second instanceof FileObject) {

            FileObject file1 = (FileObject) first;
            FileObject file2 = (FileObject) second;

            return (T) combineFiles(file1, file2);
        }

        throw new IllegalArgumentException(
            "These two data types cannot be added."
        );
    }


    // Combine two files
    public static FileObject combineFiles(
            FileObject file1,
            FileObject file2) {

        String outputName = "combined.txt";

        try {

            BufferedReader reader1 =
                new BufferedReader(
                    new FileReader(file1.getFile())
                );

            BufferedReader reader2 =
                new BufferedReader(
                    new FileReader(file2.getFile())
                );

            BufferedWriter writer =
                new BufferedWriter(
                    new FileWriter(outputName)
                );

            String line;

            // Copy first file
            while ((line = reader1.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }

            // Copy second file
            while ((line = reader2.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }

            reader1.close();
            reader2.close();
            writer.close();

            return new FileObject(outputName);

        } catch (IOException e) {

            System.out.println(
                "Error while combining files: "
                + e.getMessage()
            );

            return null;
        }
    }


    // Class representing a file
    static class FileObject {

        private File file;

        public FileObject(String path) {
            file = new File(path);
        }

        public File getFile() {
            return file;
        }

        public String toString() {
            return file.getAbsolutePath();
        }
    }


    // Convert user input into an integer array
    public static int[] createArray(String input) {

        input = input.replace("[", "")
                     .replace("]", "");

        String[] values = input.split(",");

        int[] result = new int[values.length];

        for (int i = 0; i < values.length; i++) {
            result[i] = Integer.parseInt(
                values[i].trim()
            );
        }

        return result;
    }


    // Main method
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("     REUSABLE ADDITION PROGRAM");
        System.out.println("==================================");

        System.out.println("\nChoose the type of data:");
        System.out.println("1. Integer");
        System.out.println("2. Double");
        System.out.println("3. String / Paragraph");
        System.out.println("4. Array");
        System.out.println("5. Files");

        System.out.print("\nEnter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();


        // Integer
        if (choice == 1) {

            System.out.print("Enter first number: ");
            int a = scanner.nextInt();

            System.out.print("Enter second number: ");
            int b = scanner.nextInt();

            int result = add(a, b);

            System.out.println("\nResult = " + result);
        }


        // Double
        else if (choice == 2) {

            System.out.print("Enter first number: ");
            double a = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double b = scanner.nextDouble();

            double result = add(a, b);

            System.out.println("\nResult = " + result);
        }


        // String / Paragraph
        else if (choice == 3) {

            System.out.print("Enter first string/paragraph: ");
            String first = scanner.nextLine();

            System.out.print("Enter second string/paragraph: ");
            String second = scanner.nextLine();

            String result = add(first, second);

            System.out.println("\nResult:");
            System.out.println(result);
        }


        // Array
        else if (choice == 4) {

            System.out.println(
                "Enter arrays in the format [1,2,3]"
            );

            System.out.print("Enter first array: ");
            String input1 = scanner.nextLine();

            System.out.print("Enter second array: ");
            String input2 = scanner.nextLine();

            int[] first = createArray(input1);
            int[] second = createArray(input2);

            int[] result = add(first, second);

            System.out.println("\nResult:");

            System.out.print("[ ");

            for (int number : result) {
                System.out.print(number + " ");
            }

            System.out.println("]");
        }


        // Files
        else if (choice == 5) {

            System.out.println(
                "\nEnter the complete path of the files."
            );

            System.out.print("Enter first file path: ");
            String path1 = scanner.nextLine();

            System.out.print("Enter second file path: ");
            String path2 = scanner.nextLine();

            FileObject file1 = new FileObject(path1);
            FileObject file2 = new FileObject(path2);

            if (!file1.getFile().exists()) {

                System.out.println(
                    "First file does not exist."
                );

            } else if (!file2.getFile().exists()) {

                System.out.println(
                    "Second file does not exist."
                );

            } else {

                FileObject result = add(file1, file2);

                if (result != null) {

                    System.out.println(
                        "\nFiles added successfully!"
                    );

                    System.out.println(
                        "Combined file created at:"
                    );

                    System.out.println(
                        result.getFile().getAbsolutePath()
                    );
                }
            }
        }


        // Invalid choice
        else {

            System.out.println("Invalid choice.");
        }

        scanner.close();
    }
}

