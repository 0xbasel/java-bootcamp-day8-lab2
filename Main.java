import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // 1. Write a program to find all of the longest word in a given dictionary.
        String[] words = {"cat", "dog", "red", "is", "am"};

        int longestLength = Integer.MIN_VALUE;
        for (String word : words) {
            if (word.length() > longestLength) {
                longestLength = word.length();
            }
        }

        ArrayList<String> longestWords = new ArrayList<>();
        for (String word : words) {
            if (word.length() == longestLength) {
                longestWords.add(word);
            }
        }

        System.out.println("Longest words are: " + longestWords);

        // 2. Write a program that displays the number of occurrences of an element in the array.
        int[] numbers = {1, 1, 1, 3, 3, 5};

        while (true) {
            System.out.print("Enter a number to find it is occurrences or -1 to exit: ");
            int number = in.nextInt();

            if (number == -1) {
                break;
            }

            int count = 0;
            for (int n : numbers) {
                if (n == number) {
                    count++;
                }
            }

            System.out.println(number + " occurs " + count + " times");
        }

        // 3. Write a program to find the k largest elements in a given array. Elements in the array can be in any order.
        int[] arr = {1, 4, 17, 7, 25, 3, 100};

        System.out.println("Current array: " + Arrays.toString(arr));
        System.out.print("Enter the number of largest numbers to print: ");
        int k = in.nextInt();

        if (k < 1 || k > arr.length) {
            System.out.println("Please enter a number between 1 and " + arr.length);
        } else {
            // this will sort the array in place, so the last k elements are the largest
            Arrays.sort(arr);

            List<Integer> largestNumbers = new ArrayList<>();
            for (int i = arr.length - 1; i >= arr.length - k; i--) {
                largestNumbers.add(arr[i]);
            }

            System.out.println(k + " largest elements of the said array are: " + largestNumbers);
        }

        // 4. Create a method to reverse an array of integers. Implement the method without creating a new array.
        int[] originalArr = {5, 4, 3, 2, 1};
        reverseArray(originalArr);
        System.out.println("Array after reverse: " + Arrays.toString(originalArr));

        /*
         5. Write a menu driven Java program with following option:
            1. Accept elements of an array
            2. Display elements of an array
            3. Search the element within array
            4. Sort the array
            5. To Stop
         */
        int[] arrayOfNumbers = null;

        while (true) {
            System.out.println("""
                        Please enter an option:
                            1. Enter elements to the array
                            2. Display the elements of the array
                            3. Search an element within the array
                            4. Sort the array
                            5. To Stop""");
            int option = in.nextInt();

            if (option == 5) {
                break;
            }

            switch (option) {
                case 1:
                    System.out.print("Enter the size of the array: ");
                    int size = in.nextInt();

                    if (size < 1) {
                        System.out.println("The size should be greater than or equal 1");
                        break;
                    }

                    arrayOfNumbers = new int[size];

                    for (int i = 0; i < arrayOfNumbers.length; i++) {
                        System.out.print("Enter number #" + (i + 1) + ": ");
                        int number = in.nextInt();
                        arrayOfNumbers[i] = number;
                    }

                    System.out.println("You have populated the array with numbers.");
                    break;
                case 2:
                    if (arrayOfNumbers == null) {
                        System.out.println("Enter elements first.");
                        break;
                    }

                    System.out.println(Arrays.toString(arrayOfNumbers));
                    break;
                case 3:
                    if (arrayOfNumbers == null) {
                        System.out.println("Enter elements first.");
                        break;
                    }

                    System.out.print("Please enter a number to search: ");
                    int number = in.nextInt();

                    boolean found = false;
                    for (int i = 0; i < arrayOfNumbers.length; i++) {
                        if (number == arrayOfNumbers[i]) {
                            System.out.println("I found " + number + " at index " + i);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Sadly, there is no " + number + " in the array.");
                    }

                    break;
                case 4:
                    if (arrayOfNumbers == null) {
                        System.out.println("Enter elements first.");
                        break;
                    }

                    // this is a built-in method to sort the array in place
                    Arrays.sort(arrayOfNumbers);
                    System.out.println("Array has been sorted");
                    break;
                default:
                    System.out.println("Invalid option entered.");
            }
        }

        // 6. Create a method that generates a random number within a given range. Allow the user to specify the range and call the method to display random numbers.
        System.out.print("Enter the minimum value of the range: ");
        int min = in.nextInt();

        System.out.print("Enter the maximum value of the range: ");
        int max = in.nextInt();

        System.out.print("Enter the number of random numbers to generate: ");
        int count = in.nextInt();

        if (count <= 0 || min > max) {
            System.out.println("The count should be greater than zero OR min should be smaller than max");
        } else {
            ArrayList<Integer> randomNumbers = generateRandomNumbers(min, max, count);
            System.out.println("Numbers within the specified range: " + randomNumbers);
        }

        // 7. Write a program that checks the strength of a password.
        System.out.print("Enter a password: ");
        in.nextLine();
        String password = in.nextLine();

        checkPassword(password);

        // 8. Create a method that generates the Fibonacci sequence up to a specified number of terms.
        System.out.print("Enter the number of Fibonacci terms to generate: ");
        int size = in.nextInt();

        if (size < 2) {
            System.out.println("Please enter a size for Fibonacci sequence above or equal 2");
        } else {
            int[] fibonacciSequence = getFibonacciSequence(size);
            System.out.println("Fibonacci sequence with " + size + " terms: " + Arrays.toString(fibonacciSequence));
        }
    }

    // 4. Create a method to reverse an array of integers. Implement the method without creating a new array.
    public static void reverseArray(int[] arr) {
        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    // 6. Create a method that generates a random number within a given range.
    public static ArrayList<Integer> generateRandomNumbers(int min, int max, int count) {
        Random random = new Random();
        ArrayList<Integer> randomNumbers = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            randomNumbers.add(random.nextInt(min, max + 1));
        }
        return randomNumbers;
    }

    // 7. Write a program that checks the strength of a password.
    public static int checkLength(String password) {
        if (password.length() >= 8) {
            return 3;
        } else if (password.length() >= 6) {
            return 2;
        } else {
            return 0;
        }
    }

    public static int checkSpecialCharacters(String password) {
        for (char c : password.toCharArray()) {
            // if it is not a letter or digits and is not a whitespace then it is a special character
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
                return 2;
            }
        }
        return 0;
    }

    public static int checkUpperCaseLowerCase(String password) {
        boolean hasUpperCase = false;
        boolean hasLowerCase = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpperCase = true;
            }

            if (Character.isLowerCase(c)) {
                hasLowerCase = true;
            }

            if (hasUpperCase && hasLowerCase) {
                break;
            }
        }

        if (hasUpperCase && hasLowerCase) {
            return 3;
        } else {
            return 0;
        }
    }

    public static void checkPassword(String password) {
        int totalScore = checkLength(password) + checkSpecialCharacters(password) + checkUpperCaseLowerCase(password);
        if (totalScore >= 8) {
            System.out.println("Password is strong.");
        } else if (totalScore >= 5) {
            System.out.println("Password is moderately strong.");
        } else {
            System.out.println("Password is weak.");
        }
    }

    // 8. Create a method that generates the Fibonacci sequence up to a specified number of terms.
    public static int[] getFibonacciSequence(int size) {
        int[] fibonacci = new int[size];
        fibonacci[0] = 0;
        fibonacci[1] = 1;

        for (int i = 2; i < size; i++) {
            fibonacci[i] = fibonacci[i - 1] + fibonacci[i - 2];
        }

        return fibonacci;
    }
}
