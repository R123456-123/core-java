//Java.lang.Throwable;
//try, catch, throw, throws, finally 

//Exception handling in Java is an effective mechanism for managing runtime errors to ensure the application’s regular flow is maintained. 
//By handling these exceptions, Java enables developers to create robust and fault-tolerant applications.

/*an exception is the unwanted or unexpected event that occurs during the execution of a program (runtime)
and disrupts the normal flow of the program's instruction. it occurs when someting unexpected things happen,
like accesssing an invalid index, dividing by zero, or trying to open a file that does not exist. */

// class Except {
//     public static void main(String[] args) {
//         int a = 10;
//         int b = 0;
// //A try-catch block in Java is a mechanism to handle exception. The try block contains code that might thrown an
// //exception and the catch block is used to handles the exceptions if it occurs.
//         try {
//             int res = a / b;
//             System.out.println("Answer: " + res);
//             //We can handle multiple type of exceptions in Java by using multiple catch blocks, each catching a different type of exception.
//         } catch(ArithmeticException e) {
//             System.out.println("Error: Division by zero is not allowed!");
//         }
//         //The finally Block is used to execute important code regardless of whether an exception occurs or not.
//         //finally block is always executes after the try-catch block. It is also used for resource cleanup.
//         finally {
//             System.out.println("Program is continue after handling Exception.");
//         }
//     }
// }

//Exception object (like int res = a / b) ---> handle -> no ->
// i.print out Exception description ii.print stack trace iii.terminates the program
// -> yes -> rest of the program will be executed

//All exception and error types are subclasses of the class Throwable, which
//is the base class of the hierarchy. One branch is headed by Exception. This
//class is used for exceptional conditions that user programs should catch.
//NullPointerException is an example of such an exception. Another branch,
//Error is used by the Java run-time system(JVM) to indicate errors having
//to do with the run-time environment itself(JRE). StackOverflowError is an example of such an error.

//Object -> Throwable -> Exception --> Error
//Exception -> User-defined --> Built-in -> Checked(cheacked at compile time) --> unchecked

//Methods to Print the Exception Information -> printStackTrace(), toString(), getMessage()

// Types of checked Exception
// Fully Checked Exception: A checked exception where all its child classes are also checked (e.g., IOException, InterruptedException).
// Partially Checked Exception: A checked exception where some of its child classes are unchecked (e.g., Exception).

import java.io.*;
class Geeks {
    public static void main(String[] args) throws IOException {
        String root = System.getProperty("user.dir");
        System.out.println("Current root directory: " + root);

        String path = root + "\\message.txt";
        System.out.println("File path: " + path);

        try {
            FileReader f = new FileReader(path);

            BufferedReader b = new BufferedReader(f);

            for (int counter = 0; counter < 3; counter++) 
               System.out.println(b.readLine());

            f.close();   
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("An I/O error occured: " + e.getMessage());
        }

        System.out.println("Hello ");
    }
}