import java.io.*;
import java.util.ArrayList;

public class GradeAnalyzer {

    public static void main(String[] args) {
        String inputFile = "scores.txt";
        String outputFile = "report.txt";

        // Step 1: read scores from file
        ArrayList<Integer> scores = readScores(inputFile);

        // Check if the file was empty or had no valid scores
        if (scores.isEmpty()) {
            System.out.println("No valid scores found. Cannot generate report.");
            return;
        }

        // Step 2: calculate statistics
        double avg = calculateAverage(scores);

        // Find highest and lowest manually using loops
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        
        for (int score : scores) {
            if (score > highest) {
                highest = score;
            }
            if (score < lowest) {
                lowest = score;
            }
        }

        // Count Grade Bands
        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;
        for (int score : scores) {
            if (score >= 90) {
                countA++;
            } else if (score >= 80) {
                countB++;
            } else if (score >= 70) {
                countC++;
            } else if (score >= 60) {
                countD++;
            } else {
                countF++;
            }
        }

        // Step 3: write and print report
        writeReport(scores, avg, highest, lowest, outputFile, countA, countB, countC, countD, countF);
    }

    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        ArrayList<Integer> scores = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                
                // Skip blank lines
                if (line.isEmpty()) {
                    continue;
                }
                
                try {
                    int score = Integer.parseInt(line);
                    scores.add(score);
                } catch (NumberFormatException e) {
                    System.out.println("Warning: Skipping invalid line -> \"" + line + "\"");
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found -> " + filename);
        } catch (IOException e) {
            System.out.println("Error reading file -> " + e.getMessage());
        }
        
        return scores;
    }

    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        if (scores == null || scores.isEmpty()) {
            return 0.0;
        }
        
        double total = 0;
        for (int score : scores) {
            total += score;
        }
        return total / scores.size();
    }

    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                    double avg, int high, int low,
                                    String outputFile, int a, int b, int c, int d, int f) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            
            // Prepare the report strings
            String line1 = "=== Grade Analysis Report ===";
            String line2 = String.format("Total scores processed: %d%n", scores.size());
            String line3 = String.format("Average score: %.2f%n", avg);
            String line4 = String.format("Highest score: %d%n", high);
            String line5 = String.format("Lowest score: %d%n", low);
            String line6 = "Grade distribution:";
            String line7 = String.format("A (90-100): %d%n", a);
            String line8 = String.format("B (80-89): %d%n", b);
            String line9 = String.format("C (70-79): %d%n", c);
            String line10 = String.format("D (60-69): %d%n", d);
            String line11 = String.format("F (below 60): %d%n", f);

            // Write to file
            writer.write(line1 + "\n");
            writer.write(line2);
            writer.write(line3);
            writer.write(line4);
            writer.write(line5);
            writer.write(line6 + "\n");
            writer.write(line7);
            writer.write(line8);
            writer.write(line9);
            writer.write(line10);
            writer.write(line11);
            
            // Print to terminal
            System.out.println("\n" + line1);
            System.out.print(line2);
            System.out.print(line3);
            System.out.print(line4);
            System.out.print(line5);
            System.out.println(line6);
            System.out.print(line7);
            System.out.print(line8);
            System.out.print(line9);
            System.out.print(line10);
            System.out.print(line11);
            
            System.out.println("\nReport saved to " + outputFile);

        } catch (IOException e) {
            System.out.println("Error writing report to file: " + e.getMessage());
        }
    }
}
