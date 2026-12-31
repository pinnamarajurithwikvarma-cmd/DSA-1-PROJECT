
import java.io.*;
import java.util.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class DriveDiet {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<File> files = new ArrayList<>();
    static long comparisons = 0;
    static long startTime;

    // =====================================================
    // MODULE 1: COMPLEXITY & ALGORITHMIC THINKING
    // =====================================================

    // Measure execution time and count operations
    static void startTimer() {
        comparisons = 0;
        startTime = System.nanoTime();
    }

    static void showPerformance() {
        long endTime = System.nanoTime();   //-----> Tells execution time(nanoTime)


        System.out.println("\n--- Performance Analysis ---");
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");
    }

    // Calculate total storage: O(n)
    static long calculateStorage(ArrayList<File> list) {
        long total = 0;

        for (File f : list) {
            comparisons++;
            total += f.length();
        }

        return total;
    }

    // Find files larger than 10 MB: O(n)
    static void findLargeFiles(ArrayList<File> list) {     //----->finds large files and prints their names nd sizess

        System.out.println("\n--- Files Larger Than 10 MB ---");

        boolean found = false;

        for (File f : list) {
            comparisons++;

            if (f.length() > 10L * 1024 * 1024) {
                System.out.println(f.getName()
                        + " : " + formatSize(f.length()));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No large files found.");
        }
    }

    // Brute-force duplicate name search: O(n^2)
    static void bruteForceNameSearch(ArrayList<File> list) {  //------> Search operation(files with same name)

        System.out.println("\n--- Same Name Files (Brute Force) ---");

        boolean found = false;

        for (int i = 0; i < list.size(); i++) {

            for (int j = i + 1; j < list.size(); j++) {

                comparisons++;

                if (list.get(i).getName().equalsIgnoreCase(
                        list.get(j).getName())) {
          
                    System.out.println(list.get(i).getAbsolutePath()
                            + " <-> "
                            + list.get(j).getAbsolutePath());

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No same-name files found.");
        }
    }

    // Selection sort: O(n^2)
    static void sortFilesBySize(ArrayList<File> list) {       //----> Sorting method(sorts based on file sizes)

        for (int i = 0; i < list.size() - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < list.size(); j++) {

                comparisons++;

                if (list.get(j).length()
                        < list.get(minIndex).length()) {

                    minIndex = j;
                }
            }

            File temp = list.get(i);
            list.set(i, list.get(minIndex));
            list.set(minIndex, temp);
        }
    }

    // Display top 5 largest files
    static void showTopFive(ArrayList<File> list) {

        System.out.println("\n--- Top 5 Largest Files ---");

        int count = 0;

        for (int i = list.size() - 1;
             i >= 0 && count < 5; i--) {

            File f = list.get(i);

            System.out.println((count + 1) + ". "
                    + f.getName()
                    + " - " + formatSize(f.length()));

            count++;
        }

        if (count == 0) {
            System.out.println("No files available.");
        }
    }

    // =====================================================
    // MODULE 1 END
    // =====================================================


    // =====================================================
    // MODULE 2: RECURSION & RECURSIVE THINKING                                         
    // =====================================================

    // Recursively scan folders and subfolders
    static void scanFolder(File folder) {

        if (folder == null || !folder.exists()
                || !folder.canRead()) {
            return;
        }

        // Base case: current entry is a file
        if (folder.isFile()) {
            files.add(folder);
            return;
        }

        // Recursive case: visit child entries
        File[] children = folder.listFiles();

        if (children == null) {
            return;
        }

        for (File child : children) {
            scanFolder(child);
        }
    }

    // Recursive storage calculation
    static long recursiveStorage(ArrayList<File> list, int index) {

        // Base case
        if (index == list.size()) {
            return 0;
        }

        // Recursive case
        return list.get(index).length()
                + recursiveStorage(list, index + 1);
    }

    // Reverse a string using recursion
    static String reverseString(String str) {

        if (str.length() <= 1) {
            return str;
        }

        return reverseString(str.substring(1))
                + str.charAt(0);
    }

    // Check palindrome using recursion
    static boolean isPalindrome(String str, int left, int right) {

        if (left >= right) {
            return true;
        }

        if (Character.toLowerCase(str.charAt(left))
                != Character.toLowerCase(str.charAt(right))) {
            return false;
        }

        return isPalindrome(str, left + 1, right - 1);
    }

    // Recursive array sum
    static long recursiveArraySum(long[] arr, int index) {

        if (index == arr.length) {
            return 0;
        }

        return arr[index] + recursiveArraySum(arr, index + 1);
    }

    // Fibonacci using memoisation
    static long fibonacci(int n, long[] memo) {

        if (n <= 1) {
            return n;
        }

        if (memo[n] != -1) {
            return memo[n];
        }

        memo[n] = fibonacci(n - 1, memo)
                + fibonacci(n - 2, memo);

        return memo[n];
    }

    // =====================================================
    // MODULE 2 END
    // =====================================================


    // =====================================================
    // MODULE 3: ARRAYS, STRINGS & CORE PATTERNS
    // =====================================================

    // Detect duplicate files using HashMap and SHA-256
    static void findDuplicateFiles(ArrayList<File> list) {

        System.out.println("\n--- Duplicate File Detection ---");

        HashMap<String, String> hashMap = new HashMap<>();

        boolean found = false;

        for (File f : list) {

            try {

                String hash = calculateHash(f);

                if (hashMap.containsKey(hash)) {

                    System.out.println("Duplicate: "
                            + f.getAbsolutePath());

                    System.out.println("Original: "
                            + hashMap.get(hash));

                    found = true;

                } else {

                    hashMap.put(hash, f.getAbsolutePath());
                }

            } catch (Exception e) {

                System.out.println("Cannot read: " + f.getName());
            }
        }

        if (!found) {
            System.out.println("No duplicate files found.");
        }
    }

    // Generate SHA-256 hash
    static String calculateHash(File file)
            throws IOException, NoSuchAlgorithmException {

        MessageDigest digest = MessageDigest.getInstance("SHA-256");

        try (InputStream input = new FileInputStream(file)) {

            byte[] buffer = new byte[8192];
            int bytesRead;

            while ((bytesRead = input.read(buffer)) != -1) {
                digest.update(buffer, 0, bytesRead);
            }
        }

        byte[] hashBytes = digest.digest();

        StringBuilder result = new StringBuilder();

        for (byte b : hashBytes) {
            result.append(String.format("%02x", b & 0xff));
        }

        return result.toString();
    }

    // Two-pointer technique: O(n)
    // Files must be sorted by size
    static void twoPointerSearch(ArrayList<File> list, long target) {

        System.out.println("\n--- Two Pointer Search ---");

        int left = 0;
        int right = list.size() - 1;

        boolean found = false;

        while (left < right) {

            comparisons++;

            long sum = list.get(left).length()
                    + list.get(right).length();

            if (sum == target) {

                System.out.println("File 1: "
                        + list.get(left).getName());

                System.out.println("File 2: "
                        + list.get(right).getName());

                found = true;
                break;

            } else if (sum < target) {

                left++;

            } else {

                right--;
            }
        }

        if (!found) {
            System.out.println("No matching pair found.");
        }
    }

    // Sliding window: maximum size of 3 consecutive files
    // Time complexity: O(n)
    static void slidingWindow(ArrayList<File> list) {

        System.out.println("\n--- Sliding Window Analysis ---");

        int k = 3;

        if (list.size() < k) {
            System.out.println("Need at least 3 files.");
            return;
        }

        long windowSum = 0;

        // Calculate first window
        for (int i = 0; i < k; i++) {
            windowSum += list.get(i).length();
        }

        long maxSum = windowSum;
        int bestStart = 0;

        // Slide the window
        for (int i = k; i < list.size(); i++) {

            windowSum += list.get(i).length();
            windowSum -= list.get(i - k).length();

            if (windowSum > maxSum) {
                maxSum = windowSum;
                bestStart = i - k + 1;
            }
        }

        System.out.println("Three consecutive files "
                + "with maximum combined size:");

        for (int i = bestStart; i < bestStart + k; i++) {
            System.out.println(list.get(i).getName());
        }

        System.out.println("Combined Size: " + formatSize(maxSum));
    }

    // Prefix sum analysis
    static void prefixSumAnalysis(ArrayList<File> list) {

        System.out.println("\n--- Prefix Sum Analysis ---");

        long[] prefix = new long[list.size() + 1];

        for (int i = 0; i < list.size(); i++) {
            prefix[i + 1] = prefix[i] + list.get(i).length();
        }

        // Corrected condition: at least 3 files required
        if (list.size() >= 3) {

            long rangeSize = prefix[3] - prefix[1];

            System.out.println("Storage of sorted files "
                    + "at positions 2 to 3: "
                    + formatSize(rangeSize));

        } else {

            System.out.println("Not enough files for range analysis.");
        }
    }

    // Search file names using String methods
    static void searchFileName(ArrayList<File> list, String keyword) {

        System.out.println("\n--- File Name Search ---");

        boolean found = false;

        for (File f : list) {

            if (f.getName().toLowerCase()
                    .contains(keyword.toLowerCase())) {

                System.out.println(f.getName());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching file names.");
        }
    }

    // =====================================================
    // MODULE 3 END
    // =====================================================


    // =====================================================
    // COMMON UTILITY METHODS
    // =====================================================

    // Convert bytes into MB
    static String formatSize(long bytes) {

        double mb = bytes / (1024.0 * 1024.0);

        return String.format("%.2f MB", mb);
    }

    // Generate storage report
    static void generateReport(ArrayList<File> list) {

        try (PrintWriter writer = new PrintWriter(
                new FileWriter("DriveDiet_Report.txt"))) {

            writer.println("===== DRIVE DIET REPORT =====");

            writer.println("Total Files: " + list.size());

            writer.println("Total Storage: "
                    + formatSize(calculateStorage(list)));

            writer.println("\n--- File Details ---");

            for (File f : list) {

                writer.println(f.getAbsolutePath()
                        + " | " + formatSize(f.length()));
            }

            writer.println("\nReport Generated Successfully.");

            System.out.println("\nReport saved as DriveDiet_Report.txt");

        } catch (IOException e) {

            System.out.println("Error generating report: "
                    + e.getMessage());
        }
    }


    // =====================================================
    // -----------------MAIN METHOD-------------------------
    // =====================================================

    public static void main(String[] args) {  

        System.out.println("==================================");
        System.out.println("          DRIVE DIET");
        System.out.println("     CLOUD STORAGE CLEANER");
        System.out.println("==================================");

        System.out.print("\nEnter folder path: ");

        String path = sc.nextLine().trim();

        File folder = new File(path);

        if (!folder.exists() || !folder.isDirectory()) {

            System.out.println("Invalid folder path.");
            return;
        }

        System.out.println("\nScanning folder...");

        startTimer();

        // MODULE 2: Recursive folder scanning
        scanFolder(folder);

        System.out.println("Scanning completed!");

        System.out.println("Total Files Found: " + files.size());

        // MODULE 2: Recursive storage calculation
        long totalStorage = recursiveStorage(files, 0);

        System.out.println("Total Storage Used: "
                + formatSize(totalStorage));

        showPerformance();

        // FIX: Initialize choice to avoid compilation error
        int choice = 0;

        do {

            // Reset choice before reading input
            choice = 0;

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Find Large Files");
            System.out.println("2. Find Duplicate Files");
            System.out.println("3. Sort Files by Size");
            System.out.println("4. Show Top 5 Largest Files");
            System.out.println("5. Brute Force Same Name Search");
            System.out.println("6. Two Pointer Search");
            System.out.println("7. Sliding Window Analysis");
            System.out.println("8. Prefix Sum Analysis");
            System.out.println("9. Search File by Name");
            System.out.println("10. Recursive String Operations");
            System.out.println("11. Fibonacci using Memoisation");
            System.out.println("12. Generate Storage Report");
            System.out.println("13. Exit");

            System.out.print("\nEnter your choice: ");

            if (!sc.hasNextInt()) {

                System.out.println("Enter a valid number.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    startTimer();
                    findLargeFiles(files);
                    showPerformance();
                    break;

                case 2:

                    startTimer();
                    findDuplicateFiles(files);
                    showPerformance();
                    break;

                case 3:

                    startTimer();
                    sortFilesBySize(files);

                    System.out.println("Files sorted successfully.");

                    showPerformance();
                    break;

                case 4:

                    sortFilesBySize(files);
                    showTopFive(files);
                    break;

                case 5:

                    startTimer();
                    bruteForceNameSearch(files);
                    showPerformance();
                    break;

                case 6:

                    if (files.size() < 2) {
                        System.out.println("Need at least two files.");
                        break;
                    }

                    sortFilesBySize(files);

                    System.out.print("Enter target size in MB: ");

                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid size.");
                        sc.next();
                        break;
                    }

                    double targetMB = sc.nextDouble();
                    sc.nextLine();

                    if (targetMB < 0) {
                        System.out.println("Size cannot be negative.");
                        break;
                    }

                    long targetBytes = (long)
                            (targetMB * 1024 * 1024);

                    startTimer();
                    twoPointerSearch(files, targetBytes);
                    showPerformance();
                    break;

                case 7:

                    sortFilesBySize(files);
                    slidingWindow(files);
                    break;

                case 8:

                    sortFilesBySize(files);
                    prefixSumAnalysis(files);
                    break;

                case 9:

                    System.out.print("Enter file name keyword: ");

                    String keyword = sc.nextLine();

                    searchFileName(files, keyword);
                    break;

                case 10:

                    System.out.print("Enter a word: ");

                    String word = sc.nextLine();

                    System.out.println("Reversed: "
                            + reverseString(word));

                    System.out.println("Palindrome: "
                            + isPalindrome(word, 0, word.length() - 1));

                    break;

                case 11:

                    System.out.print("Enter Fibonacci position (0-90): ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid input.");
                        sc.next();
                        break;
                    }

                    int n = sc.nextInt();
                    sc.nextLine();

                    if (n < 0 || n > 90) {
                        System.out.println(
                                "Enter a value from 0 to 90.");
                        break;
                    }

                    long[] memo = new long[n + 1];

                    Arrays.fill(memo, -1);

                    System.out.println("Fibonacci value: "
                            + fibonacci(n, memo));

                    break;

                case 12:

                    generateReport(files);
                    break;

                case 13:

                    System.out.println(
                            "Thank you for using Drive Diet!");
                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 13);

        sc.close();
    }
}
