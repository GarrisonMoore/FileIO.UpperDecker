/** For the Upper Decker assignment - By Garrison Moore
 * This program will generate the 'Book.txt' file from the "Words.txt" file (dictionary).
 * The program will also ask the user if they would like to remove spaces from the "Book.txt" file.
 */

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {

    // making an arraylist to store the possible words
    static ArrayList<String> possibleWords = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        System.out.println("Creating a random book from 10,000 words.");

        readFile();

        // Generate a random String of words, change characters and lines here.
        String book = generateRandomWords(80,16400 );

        // Write to the Book.txt file
        writeFile(book);

        // Method asks the user if they would like to remove spaces from the Book.txt file.
        removeSpaces();
    }

    /**
     * Method to generate a random String of words
     * @param characterPerLine - the number of characters per line
     * @param linesPerBook - the number of lines in the book
     * @return book.toString() - the book as a string
     * @throws IOException
     */
    public static String generateRandomWords(int characterPerLine, int linesPerBook) throws IOException {
        if (characterPerLine <= 0){
            throw new IllegalArgumentException("Number of characters per line must be strictly positive");
        }
        if (linesPerBook <= 0){
            throw new IllegalArgumentException("Number of lines in the book must be strictly positive");
        }

        Random random = new Random();
        // estimates the size of the book based on the number of characters and lines
        int estimatedSize = (characterPerLine + 1) * linesPerBook;
        // create a StringBuilder to store the book for efficiency
        StringBuilder book = new StringBuilder(estimatedSize);

        //for the num of lines in the book
        for (int lineNumber = 0; lineNumber < linesPerBook; lineNumber++){
            // for the num of characters in each line
            for (int characterNumber = 0; characterNumber < characterPerLine; characterNumber++){
                // pick a random word from the list of possible words
                int randomIndex = random.nextInt(possibleWords.size());
                String words = possibleWords.get(randomIndex);
                // append the word to the book
                book.append(words);
            }
            // append a new line character to the book
            book.append("\n");
        }
        // return the book as a string
        return book.toString();
    }

    /**
     * Method to write the list of words to the Book.txt file
     * @param contents - the list of words to be written to the file
     */
    public static void writeFile(String contents){
        System.out.println("Writing to destination: \u001b[1m Book.txt \u001b[0m" );
        // write to a file using a buffered writer and a try with resources
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Book.txt"))){
            // writing the list of words to the file
            writer.write(contents);

            // catching any errors that may occur during writing
        }catch(IOException exception){
            exception.printStackTrace();
            return;
        }
        System.out.println("\u001b[32m* Write completed with 0 errors * \u001b[0m");
    }

    /**
     * Method to read the Words.txt file and store the words in a list of possible words
     */
    public static void readFile(){
        // reading a file using a buffered reader and a try with resources
        try (BufferedReader reader = new BufferedReader(new FileReader("Words.txt"))){
            System.out.println("Reading source file: \u001b[1m Words.txt \u001b[0m");
            String line = reader.readLine();
            // read each line and add it to the list of possible words
            while (line != null){
                //System.out.println(line);
                line = reader.readLine();
                // add it to the list of possible words, with a space for readability
                possibleWords.add(line + " ");
            }
            // catching any errors that occur during reading
        }catch(IOException exception){
            System.out.println("\u001b[31m Error parsing file \u001b[0m");
            exception.printStackTrace();
            return;
        }
        System.out.println("\u001b[32m* Read completed with 0 errors * \u001b[0m");
    }

    /**
     * Method to remove spaces from the Book.txt file
     * @throws IOException
     */
    public static void removeSpaces() throws IOException {

        // Asking the user if they would like to remove spaces from the file
        Scanner scanner = new Scanner(System.in);
        System.out.println("Would you like to remove spaces from the file? (y/n)");
        String answer = scanner.nextLine();
        if (answer.equalsIgnoreCase("n")) {
            System.out.println("Process complete. Exiting...");
            System.exit(0);
        }else{
        }

        System.out.println("Removing spaces from file: \u001b[1m Book.txt \u001b[0m");

        // getting the content of the file
        Path source = Path.of("Book.txt");
        // turning the content into a string again
        String content = Files.readString(source);
        // creating a new string builder to store the list without spaces
        StringBuilder filtered = new StringBuilder(content.length());

        // looping through the content and removing all spaces with a character filter
        for (int i = 0; i < content.length(); i++) {
            // AI had a hand in presenting me this character filter option.
            char ch = content.charAt(i);
            // remove all spaces by appending the character to the filtered string
            if (ch != ' ') {
                filtered.append(ch);
            }
        }
        // Overwrite the original file
        Files.writeString(source, filtered.toString());
        System.out.println("\u001b[32m* Space removal completed with 0 errors * \u001b[0m");
    }
}
