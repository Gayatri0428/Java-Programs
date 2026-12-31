# Day 1 - Hello World

## Program

**Hello World in Java**

### Objective

Learn the basic structure of a Java program and print output to the console.

### Code

```java
public class Day01_HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        System.out.println("Welcome to my 365 Days of Java Journey!");
    }
}
```

### Concepts Covered

* Java program structure
* `class` declaration
* `main()` method
* `System.out.println()`
* Compiling and running a Java program

### Output

```
Hello, World!
Welcome to my 365 Days of Java Journey!
```

### Learning Summary

Today, I learned how to write, compile, and execute my first Java program. I also understood the purpose of the `main()` method and how Java prints output using `System.out.println()`.

---

**365 Days of Java Challenge** 🚀
**Day 1 Completed** ✅

# Day 2 - Variables and Data Types

## Program

**Variables and Data Types in Java**

### Objective

Understand how to declare variables and use different data types in Java.

### Code

```java
public class Day02_VariablesAndDataTypes {
    public static void main(String[] args) {

        int age = 19;
        double cgpa = 8.35;
        char grade = 'A';
        boolean isStudent = true;
        String name = "Gayatri";

        System.out.println("Name      : " + name);
        System.out.println("Age       : " + age);
        System.out.println("CGPA      : " + cgpa);
        System.out.println("Grade     : " + grade);
        System.out.println("Student   : " + isStudent);
    }
}
```

### Concepts Covered

* Variables
* Primitive Data Types

  * `int`
  * `double`
  * `char`
  * `boolean`
* Non-Primitive Data Type

  * `String`
* Printing variables using `System.out.println()`

### Output

```
Name      : Gayatri
Age       : 19
CGPA      : 8.35
Grade     : A
Student   : true
```

### Learning Summary

Today, I learned how to declare variables and use different data types in Java. I also practiced storing and displaying values using `System.out.println()`.

---

**365 Days of Java Challenge** 🚀
**Day 2 Completed** ✅



# Day 3 - Operators in Java

## Program

**Operators in Java**

### Objective

Learn how to perform arithmetic calculations, compare values, and use logical operations in Java.

### Code

```java
public class Day03_Operators {
    public static void main(String[] args) {

        int a = 15;
        int b = 4;

        // Arithmetic Operators
        System.out.println("Arithmetic Operators:");
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // Relational Operators
        System.out.println("\nRelational Operators:");
        System.out.println("a > b : " + (a > b));
        System.out.println("a < b : " + (a < b));
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));

        // Logical Operators
        boolean x = true;
        boolean y = false;

        System.out.println("\nLogical Operators:");
        System.out.println("x && y : " + (x && y));
        System.out.println("x || y : " + (x || y));
        System.out.println("!x : " + (!x));
    }
}
```

### Concepts Covered

* Arithmetic Operators (`+`, `-`, `*`, `/`, `%`)
* Relational Operators (`>`, `<`, `>=`, `<=`, `==`, `!=`)
* Logical Operators (`&&`, `||`, `!`)
* Expression Evaluation
* Boolean Values

### Output

```
Arithmetic Operators:
Addition: 19
Subtraction: 11
Multiplication: 60
Division: 3
Modulus: 3

Relational Operators:
a > b : true
a < b : false
a == b : false
a != b : true

Logical Operators:
x && y : false
x || y : true
!x : false
```

### Learning Summary

Today, I learned about Java operators and how they are used to perform calculations, compare values, and evaluate logical conditions. These operators are essential for writing programs that make decisions and process data efficiently.

---

**365 Days of Java Challenge** 🚀
**Day 3 Completed** ✅


# Day 4 - User Input Using Scanner

## Program

**Taking User Input in Java**

### Objective

Learn how to take dynamic input from the user using the `Scanner` class in Java.

### Code

```java
import java.util.*;

public class Day04_UserInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your CGPA: ");
        double cgpa = sc.nextDouble();

        System.out.println("\n--- Student Details ---");
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
        System.out.println("CGPA : " + cgpa);

        sc.close();
    }
}
```

## Sample Output

```text
Enter your name: Gayatri
Enter your age: 19
Enter your CGPA: 8.35

--- Student Details ---
Name : Gayatri
Age  : 19
CGPA : 8.35
```

## Concepts Covered

* `Scanner` class
* `nextLine()`
* `nextInt()`
* `nextDouble()`
* Taking dynamic input from the user
* Displaying user input
* Closing the `Scanner` object

## Learning Summary

Today, I learned how to take dynamic input from the user using the `Scanner` class in Java. I practiced reading String, integer, and decimal values using different Scanner methods.

---

**365 Days of Java Challenge** 🚀
**Day 4 Completed** ✅


# Day 5 - Conditional Statements

## Program

**Conditional Statements in Java**

### Objective

Learn how to use conditional statements to make decisions in a Java program based on different conditions.

### Code

```java
import java.util.*;

public class Day05_ConditionalStatements {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();

        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 60) {
            System.out.println("Grade: C");
        } else if (marks >= 40) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Result: Fail");
        }

        sc.close();
    }
}
```

## Concepts Covered

* `if` statement
* `else if` statement
* `else` statement
* Conditional expressions
* Comparison operators
* Decision-making in Java
* Dynamic input using `Scanner`

## Sample Output

```text
Enter your marks: 85
Grade: B
```

## Learning Summary

Today, I learned how to use conditional statements in Java to make decisions based on the user's marks. I practiced using `if`, `else if`, and `else` statements to determine the appropriate grade.

---

**365 Days of Java Challenge** 🚀
**Day 5 Completed** ✅


# Day 6 - Loops in Java

## Program

**Loops in Java**

### Objective

Learn how to execute a block of code repeatedly using different types of loops in Java.

### Code

```java
import java.util.*;

public class Day06_Loops {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("\nFor Loop:");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }

        System.out.println("\n\nWhile Loop:");
        int i = 1;
        while (i <= n) {
            System.out.print(i + " ");
            i++;
        }

        System.out.println("\n\nDo-While Loop:");
        int j = 1;
        do {
            System.out.print(j + " ");
            j++;
        } while (j <= n);

        sc.close();
    }
}
```

## Concepts Covered

* `for` loop
* `while` loop
* `do-while` loop
* Loop initialization
* Loop condition
* Increment operation
* Repeated execution
* Dynamic input using `Scanner`

## Sample Output

```text
Enter a number: 5

For Loop:
1 2 3 4 5

While Loop:
1 2 3 4 5

Do-While Loop:
1 2 3 4 5
```

## Learning Summary

Today, I learned about the different types of loops in Java. I practiced using `for`, `while`, and `do-while` loops to repeatedly execute a block of code based on a condition.

---

**365 Days of Java Challenge** 🚀
**Day 6 Completed** ✅


# Day 7 - Pattern Printing

## Program

**Pattern Printing Using Nested Loops in Java**

### Objective

Learn how to use nested `for` loops to print patterns in Java.

### Code

```java
import java.util.*;

public class Day07_PatternPrinting {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        sc.close();
    }
}
```

## Concepts Covered

* Nested `for` loops
* Outer loop for rows
* Inner loop for columns
* Pattern printing
* Dynamic input using `Scanner`
* Understanding loop execution

## Sample Output

```text
Enter the number of rows: 5

*
* *
* * *
* * * *
* * * * *
```

## Learning Summary

Today, I learned how to use nested loops in Java to print patterns. I understood how the outer loop controls the number of rows and the inner loop controls the number of elements printed in each row.

---

**365 Days of Java Challenge** 🚀
**Day 7 Completed** ✅
# Day 8 - Arrays in Java

## Program

**Array Input and Traversal in Java**

### Objective

Learn how to create an array, store multiple values, accept elements dynamically from the user, and traverse the array using loops.

### Code

```java
import java.util.*;

public class Day08_Arrays {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.println("\nArray Elements:");

        for (int i = 0; i < n; i++) {
            System.out.print(numbers[i] + " ");
        }

        sc.close();
    }
}
```

## Concepts Covered

* Array declaration
* Array initialization
* Dynamic array size
* Storing multiple values in an array
* Accessing array elements using indexes
* Array traversal using `for` loops
* Dynamic input using `Scanner`

## Sample Output

```text
Enter the number of elements: 5
Enter 5 elements:
10 20 30 40 50

Array Elements:
10 20 30 40 50
```

## Learning Summary

Today, I learned how to create and use arrays in Java. I practiced taking the array size and elements dynamically from the user and traversing the array using a `for` loop.

---

**365 Days of Java Challenge** 🚀
**Day 8 Completed** ✅


# Day 9 - Array Sum and Average

## Program

**Calculate the Sum and Average of Array Elements**

### Objective

Learn how to calculate the sum and average of elements in an array using a loop.

### Code

```java
import java.util.*;

public class Day09_ArraySumAndAverage {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];
        int sum = 0;

        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
            sum += numbers[i];
        }

        double average = (double) sum / n;

        System.out.println("\nSum: " + sum);
        System.out.println("Average: " + average);

        sc.close();
    }
}
```

## Concepts Covered

* Arrays
* Array traversal
* `for` loop
* Sum calculation
* Average calculation
* Type casting from `int` to `double`
* Dynamic input using `Scanner`

## Sample Output

```text
Enter the number of elements: 5
Enter 5 elements:
10 20 30 40 50

Sum: 150
Average: 30.0
```

## Learning Summary

Today, I learned how to calculate the sum and average of array elements. I used a `for` loop to traverse the array and added each element to calculate the total sum. I also learned how type casting helps calculate the average accurately.

---

**365 Days of Java Challenge** 🚀
**Day 9 Completed** ✅


# Day 10 - Largest and Smallest Element

## Program

**Find the Largest and Smallest Element in an Array**

### Objective

Learn how to find the maximum and minimum values in an array using a loop and conditional statements.

### Code

```java
import java.util.*;

public class Day10_LargestSmallest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        int largest = numbers[0];
        int smallest = numbers[0];

        for (int i = 1; i < n; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }

            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }

        System.out.println("\nLargest Element: " + largest);
        System.out.println("Smallest Element: " + smallest);

        sc.close();
    }
}
```

## Concepts Covered

* Arrays
* Array traversal
* Finding the maximum element
* Finding the minimum element
* `if` conditions
* Dynamic input using `Scanner`

## Sample Output

```text
Enter the number of elements: 5
Enter 5 elements:
25 10 45 5 30

Largest Element: 45
Smallest Element: 5
```

## Learning Summary

Today, I learned how to find the largest and smallest elements in an array. I initialized both values with the first array element and compared the remaining elements using conditional statements.

---

**365 Days of Java Challenge** 🚀
**Day 10 Completed** ✅


# Day 11 - Linear Search

## Program

**Search for an Element in an Array Using Linear Search**

### Objective

Learn how to search for a specific element in an array by checking each element one by one.

### Code

```java id="1y43j6"
import java.util.*;

public class Day11_SearchElement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.print("Enter the element to search: ");
        int target = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (numbers[i] == target) {
                System.out.println("Element found at index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }

        sc.close();
    }
}
```

## Concepts Covered

* Arrays
* Linear Search
* Array traversal
* `for` loop
* `if` condition
* Boolean variable
* `break` statement
* Dynamic input using `Scanner`

## Sample Output

```text id="9r6ry3"
Enter the number of elements: 5
Enter 5 elements:
10 20 30 40 50
Enter the element to search: 30

Element found at index: 2
```

## Learning Summary

Today, I learned how to perform a linear search in an array. The program checks each element one by one until the target element is found. I also learned how to use a boolean variable to track whether the element exists in the array.

---

**365 Days of Java Challenge** 🚀
**Day 11 Completed** ✅

# Day 12 - Reverse an Array

## Program

**Reverse the Elements of an Array**

### Objective

Learn how to traverse an array in reverse order and display its elements from the last index to the first index.

### Code

```java id="b7ud3j"
import java.util.*;

public class Day12_ReverseArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.println("\nArray in Reverse Order:");

        for (int i = n - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }

        sc.close();
    }
}
```

## Concepts Covered

* Arrays
* Array indexes
* Reverse traversal
* `for` loop
* Dynamic input using `Scanner`
* Accessing elements from the last index to the first index

## Sample Output

```text id="m0zv0r"
Enter the number of elements: 5
Enter 5 elements:
10 20 30 40 50

Array in Reverse Order:
50 40 30 20 10
```

## Learning Summary

Today, I learned how to reverse the order of elements in an array. Instead of traversing the array from index `0` to `n - 1`, I traversed it from the last index `n - 1` to the first index `0`.

---

**365 Days of Java Challenge** 🚀
**Day 12 Completed** ✅

# Day 13 - Array Palindrome

## Program

**Check Whether an Array Is a Palindrome**

### Objective

Learn how to check whether an array reads the same from left to right and right to left.

### Code

```java
import java.util.Scanner;

public class Day13_ArrayPalindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        boolean isPalindrome = true;

        for (int i = 0; i < n / 2; i++) {
            if (numbers[i] != numbers[n - 1 - i]) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("The array is a palindrome.");
        } else {
            System.out.println("The array is not a palindrome.");
        }

        sc.close();
    }
}
```

## Concepts Covered

* Arrays
* Array indexing
* Comparing elements from both ends
* `for` loop
* Boolean variables
* `break` statement
* Dynamic input using `Scanner`

## Sample Output

```text
Enter the number of elements: 5
Enter 5 elements:
1 2 3 2 1

The array is a palindrome.
```

## Learning Summary

Today, I learned how to check whether an array is a palindrome. I compared the first element with the last element, the second element with the second-last element, and continued until the middle of the array.

---

**365 Days of Java Challenge** 🚀
**Day 13 Completed** ✅

# Day 14 - Sorting an Array

## Program

**Sort an Array in Ascending Order Using Bubble Sort**

### Objective

Learn how to sort array elements in ascending order using the Bubble Sort algorithm.

### Code

```java
import java.util.*;

public class Day14_SortArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {

                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }

        System.out.println("\nArray in Ascending Order:");

        for (int number : numbers) {
            System.out.print(number + " ");
        }

        sc.close();
    }
}
```

## Concepts Covered

* Arrays
* Bubble Sort
* Nested loops
* Swapping elements
* Sorting in ascending order
* Enhanced `for` loop
* Dynamic input using `Scanner`

## Sample Output

```text
Enter the number of elements: 5
Enter 5 elements:
40 10 50 20 30

Array in Ascending Order:
10 20 30 40 50
```

## Learning Summary

Today, I learned how to sort an array in ascending order using the Bubble Sort algorithm. I understood how adjacent elements are compared and swapped repeatedly until the array is sorted.

---

**365 Days of Java Challenge** 🚀
**Day 14 Completed** ✅

# Day 15 - Binary Search

## Program

**Search for an Element Using Binary Search**

### Objective

Learn how to search for an element efficiently in a sorted array using the Binary Search algorithm.

### Code

```java
import java.util.*;

public class Day15_BinarySearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter " + n + " sorted elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.print("Enter the element to search: ");
        int target = sc.nextInt();

        int left = 0;
        int right = n - 1;
        int index = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (numbers[mid] == target) {
                index = mid;
                break;
            } else if (numbers[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }

        sc.close();
    }
}
```

## Concepts Covered

* Binary Search
* Sorted arrays
* `while` loop
* Finding the middle element
* Searching in the left and right halves
* Time complexity: **O(log n)**
* Dynamic input using `Scanner`

## Sample Output

```text
Enter the number of elements: 5
Enter 5 sorted elements:
10 20 30 40 50
Enter the element to search: 40

Element found at index: 3
```

## Learning Summary

Today, I learned how to implement Binary Search on a sorted array. Instead of checking every element one by one, Binary Search repeatedly divides the search range into half, making it more efficient than Linear Search for sorted data.

---

**365 Days of Java Challenge** 🚀
**Day 15 Completed** ✅


# Day 16 - String Basics

## Program

**Introduction to Strings in Java**

### Objective

Learn the fundamentals of strings in Java, including how to accept string input from the user and perform common string operations.

### Code

```java
import java.util.*;

public class Day16_StringBasics {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.println("\nString: " + text);
        System.out.println("Length: " + text.length());
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());
        System.out.println("First Character: " + text.charAt(0));
        System.out.println("Last Character: " + text.charAt(text.length() - 1));

        sc.close();
    }
}
```

## Concepts Covered

* String declaration
* User input using `Scanner`
* `length()` method
* `toUpperCase()` method
* `toLowerCase()` method
* `charAt()` method
* Accessing the first and last characters of a string

## Sample Output

```text
Enter a string: Java Programming

String: Java Programming
Length: 16
Uppercase: JAVA PROGRAMMING
Lowercase: java programming
First Character: J
Last Character: g
```

## Learning Summary

Today, I learned the basics of working with strings in Java. I practiced taking string input from the user and explored commonly used string methods such as `length()`, `toUpperCase()`, `toLowerCase()`, and `charAt()`. These methods are essential for performing string manipulation and solving text-based programming problems.

---

**365 Days of Java Challenge** 🚀
**Day 16 Completed** ✅

# Day 17 - Reverse a String

## Program

**Reverse a String Using a Loop**

### Objective

Learn how to reverse a string by traversing it from the last character to the first using a `for` loop.

### Code

```java
import java.util.*;

public class Day17_ReverseString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String reverse = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reverse += text.charAt(i);
        }

        System.out.println("Reversed String: " + reverse);

        sc.close();
    }
}
```

## Concepts Covered

* String input using `Scanner`
* `length()` method
* `charAt()` method
* `for` loop
* String concatenation
* Reversing a string character by character

## Sample Output

```text
Enter a string: Java Programming

Reversed String: gnimmargorP avaJ
```

## Learning Summary

Today, I learned how to reverse a string in Java using a `for` loop. I traversed the string from the last character to the first and built a new reversed string using the `charAt()` method and string concatenation. This is a fundamental string manipulation technique and a common programming interview question.

---

**365 Days of Java Challenge** 🚀
**Day 17 Completed** ✅
# Day 18 - Palindrome String

## Program

**Check Whether a String Is a Palindrome**

### Objective

Learn how to determine whether a string is a palindrome by reversing the string and comparing it with the original string.

### Code

```java id="x8d7mk"
import java.util.*;

public class Day18_PalindromeString {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String original = text.toLowerCase();
        String reverse = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            reverse += original.charAt(i);
        }

        if (original.equals(reverse)) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }

        sc.close();
    }
}
```

## Concepts Covered

* String input using `Scanner`
* `toLowerCase()` method
* `length()` method
* `charAt()` method
* `equals()` method
* String concatenation
* `for` loop
* Palindrome checking

## Sample Output

```text id="gwd2wj"
Enter a string: madam

The string is a palindrome.
```

```text id="0l4vju"
Enter a string: Java

The string is not a palindrome.
```

## Learning Summary

Today, I learned how to check whether a string is a palindrome in Java. I reversed the input string using a `for` loop and compared it with the original string using the `equals()` method. I also used `toLowerCase()` to make the comparison case-insensitive.

---

**365 Days of Java Challenge** 🚀
**Day 18 Completed** ✅

# Day 19 - Count Vowels and Consonants

## Program

**Count the Number of Vowels and Consonants in a String**

### Objective

Learn how to count the number of vowels and consonants in a string by traversing each character and checking whether it is a vowel, consonant, or a non-alphabetic character.

### Code

```java
import java.util.Scanner;

public class Day19_CountVowelsConsonants {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine().toLowerCase();

        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isLetter(ch)) {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Number of Vowels: " + vowels);
        System.out.println("Number of Consonants: " + consonants);

        sc.close();
    }
}
```

## Concepts Covered

* String input using `Scanner`
* `toLowerCase()` method
* `charAt()` method
* `Character.isLetter()` method
* `for` loop
* Nested `if-else` statements
* Counting vowels
* Counting consonants

## Sample Output

```text
Enter a string: Java Programming

Number of Vowels: 5
Number of Consonants: 10
```

## Learning Summary

Today, I learned how to count vowels and consonants in a string in Java. I used a `for` loop to traverse each character, `Character.isLetter()` to ignore spaces and special characters, and conditional statements to classify each alphabet as either a vowel or a consonant.

---

**365 Days of Java Challenge** 🚀
**Day 19 Completed** ✅

# Day 20 - String Comparison and Common String Methods

## Program

**Compare Strings and Explore Common String Methods in Java**

### Objective

Learn how to compare two strings and use frequently used String methods to manipulate and analyze text.

### Code

```java
import java.util.*;

public class Day20_StringComparison {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        // String Comparison
        System.out.println("\n=== String Comparison ===");
        System.out.println("equals(): " + str1.equals(str2));
        System.out.println("equalsIgnoreCase(): " + str1.equalsIgnoreCase(str2));
        System.out.println("compareTo(): " + str1.compareTo(str2));

        // Common String Methods
        System.out.println("\n=== Common String Methods ===");
        System.out.println("Length: " + str1.length());
        System.out.println("Uppercase: " + str1.toUpperCase());
        System.out.println("Lowercase: " + str1.toLowerCase());
        System.out.println("Contains \"Java\": " + str1.contains("Java"));
        System.out.println("Starts with \"J\": " + str1.startsWith("J"));
        System.out.println("Ends with \"a\": " + str1.endsWith("a"));

        sc.close();
    }
}
```

## Concepts Covered

* String comparison using `equals()`
* Case-insensitive comparison using `equalsIgnoreCase()`
* Lexicographical comparison using `compareTo()`
* `length()` method
* `toUpperCase()` method
* `toLowerCase()` method
* `contains()` method
* `startsWith()` method
* `endsWith()` method
* User input using `Scanner`

## Sample Output

```text
Enter first string: Java
Enter second string: java

=== String Comparison ===
equals(): false
equalsIgnoreCase(): true
compareTo(): -32

=== Common String Methods ===
Length: 4
Uppercase: JAVA
Lowercase: java
Contains "Java": true
Starts with "J": true
Ends with "a": true
```

## Learning Summary

Today, I learned how to compare strings in Java using `equals()`, `equalsIgnoreCase()`, and `compareTo()`. I also explored several commonly used String methods such as `length()`, `toUpperCase()`, `toLowerCase()`, `contains()`, `startsWith()`, and `endsWith()`. These methods are essential for string manipulation and are frequently used in Java applications.

---

**365 Days of Java Challenge** 🚀
**Day 20 Completed** ✅

# Day 21 - Count Words in a Sentence

## Program

**Count the Number of Words in a Sentence**

### Objective

Learn how to count the number of words in a sentence by splitting the input string based on whitespace.

### Code

```java
import java.util.*;

public class Day21_CountWords {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println("Number of Words: 0");
        } else {
            String[] words = sentence.split("\\s+");
            System.out.println("Number of Words: " + words.length);
        }

        sc.close();
    }
}
```

## Concepts Covered

* String input using `Scanner`
* `trim()` method
* `isEmpty()` method
* `split()` method
* Regular expression `\\s+`
* Arrays
* Counting words in a sentence

## Sample Output

```text
Enter a sentence: Java is a powerful programming language

Number of Words: 6
```

## Learning Summary

Today, I learned how to count the number of words in a sentence in Java. I used the `trim()` method to remove leading and trailing spaces, `split("\\s+")` to divide the sentence into words using one or more whitespace characters, and then counted the words using the length of the resulting array.

---

**365 Days of Java Challenge** 🚀
**Day 21 Completed** ✅

# Day 22 - Remove Spaces from a String

## Program

**Remove Spaces from a String**

### Objective

Learn how to remove all spaces from a string using the `replace()` method in Java.

### Code

```java
import java.util.*;

public class Day22_RemoveSpaces {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String result = text.replace(" ", "");

        System.out.println("String after removing spaces: " + result);

        sc.close();
    }
}
```

## Concepts Covered

* String input using `Scanner`
* `replace()` method
* String manipulation
* Removing whitespace
* User input handling

## Sample Output

```text
Enter a string: Java Programming Language

String after removing spaces: JavaProgrammingLanguage
```

## Learning Summary

Today, I learned how to remove spaces from a string in Java using the `replace()` method. This technique is useful for formatting text, cleaning user input, and preparing strings for further processing.

---

**365 Days of Java Challenge** 🚀
**Day 22 Completed** ✅
# Day 23 - Find Duplicate Characters in a String

## Program

**Find Duplicate Characters in a String**

### Objective

Learn how to identify duplicate characters in a string and count their occurrences using nested loops.

### Code

```java
import java.util.*;

public class Day23_DuplicateCharacters {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine().toLowerCase();

        char[] chars = text.toCharArray();

        System.out.println("Duplicate Characters:");

        for (int i = 0; i < chars.length; i++) {

            if (chars[i] == ' ') {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    count++;
                    chars[j] = '0';
                }
            }

            if (count > 1 && chars[i] != '0') {
                System.out.println(chars[i] + " : " + count);
            }
        }

        sc.close();
    }
}
```

## Concepts Covered

* String input using `Scanner`
* `toLowerCase()` method
* `toCharArray()` method
* Character arrays
* Nested `for` loops
* Duplicate character detection
* Counting character frequency
* Conditional statements

## Sample Output

```text
Enter a string: Programming

Duplicate Characters:
r : 2
g : 2
m : 2
```

## Learning Summary

Today, I learned how to find duplicate characters in a string using nested loops. I converted the string into a character array, compared each character with the remaining characters, counted duplicates, and displayed only the characters that appeared more than once.

---

**365 Days of Java Challenge** 🚀
**Day 23 Completed** ✅

# Day 24 - Check Anagram Strings

## Program

**Check Whether Two Strings Are Anagrams**

### Objective

Learn how to determine whether two strings are anagrams by removing spaces, converting them to lowercase, sorting their characters, and comparing the sorted arrays.

### Code

```java
import java.util.*;

public class Day24_AnagramCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine().replaceAll("\\s+", "").toLowerCase();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine().replaceAll("\\s+", "").toLowerCase();

        if (str1.length() != str2.length()) {
            System.out.println("The strings are not anagrams.");
        } else {

            char[] arr1 = str1.toCharArray();
            char[] arr2 = str2.toCharArray();

            Arrays.sort(arr1);
            Arrays.sort(arr2);

            if (Arrays.equals(arr1, arr2)) {
                System.out.println("The strings are anagrams.");
            } else {
                System.out.println("The strings are not anagrams.");
            }
        }

        sc.close();
    }
}
```

## Concepts Covered

* String input using `Scanner`
* `replaceAll()` method
* `toLowerCase()` method
* `toCharArray()` method
* Character arrays
* `Arrays.sort()`
* `Arrays.equals()`
* Conditional statements
* Anagram checking

## Sample Output

```text
Enter first string: listen
Enter second string: silent

The strings are anagrams.
```

```text
Enter first string: java
Enter second string: python

The strings are not anagrams.
```

## Learning Summary

Today, I learned how to check whether two strings are anagrams in Java. I removed spaces, converted both strings to lowercase, sorted their characters using `Arrays.sort()`, and compared the sorted arrays using `Arrays.equals()`. This approach is simple, efficient, and commonly used in string-based programming problems.

---

**365 Days of Java Challenge** 🚀
**Day 24 Completed** ✅

# Day 25 - StringBuilder and StringBuffer

## Program

**Working with StringBuilder and StringBuffer in Java**

### Objective

Learn how to use `StringBuilder` and `StringBuffer` for modifying strings efficiently. Unlike `String`, both are mutable, which means their contents can be changed without creating a new object for every modification.

### Code

```java
import java.util.*;

public class Day25_StringBuilderBuffer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        // StringBuilder
        StringBuilder builder = new StringBuilder(text);

        builder.append(" Java");
        builder.insert(0, "Hello ");
        builder.reverse();

        System.out.println("\nStringBuilder Result: " + builder);

        // StringBuffer
        StringBuffer buffer = new StringBuffer(text);

        buffer.append(" Programming");

        System.out.println("StringBuffer Result: " + buffer);

        sc.close();
    }
}
```

## Concepts Covered

* `StringBuilder`
* `StringBuffer`
* Mutable strings
* `append()` method
* `insert()` method
* `reverse()` method
* Dynamic input using `Scanner`
* Difference between `StringBuilder` and `StringBuffer`

## Sample Output

```text
Enter a string: World

StringBuilder Result: avaJ dlroW olleH
StringBuffer Result: World Programming
```

## StringBuilder vs StringBuffer

| Feature         | StringBuilder            | StringBuffer                |
| --------------- | ------------------------ | --------------------------- |
| Mutable         | Yes                      | Yes                         |
| Thread-safe     | No                       | Yes                         |
| Performance     | Faster                   | Slightly slower             |
| Synchronization | Not synchronized         | Synchronized                |
| Common Use      | Single-threaded programs | Multi-threaded environments |

## Learning Summary

Today, I learned about `StringBuilder` and `StringBuffer`, which are mutable alternatives to `String`. I practiced modifying strings using `append()`, `insert()`, and `reverse()`. I also learned that `StringBuilder` is generally faster, while `StringBuffer` provides thread safety through synchronization.

---

**365 Days of Java Challenge** 🚀
**Day 25 Completed** ✅


# Day 26 - Character Frequency

## Program

**Count the Frequency of Each Character in a String**

### Objective

Learn how to count how many times each character appears in a string using nested loops and a boolean array.

### Code

```java
import java.util.*;

public class Day26_CharacterFrequency {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine().toLowerCase();

        boolean[] counted = new boolean[text.length()];

        System.out.println("\nCharacter Frequency:");

        for (int i = 0; i < text.length(); i++) {

            if (text.charAt(i) == ' ' || counted[i]) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < text.length(); j++) {
                if (text.charAt(i) == text.charAt(j)) {
                    count++;
                    counted[j] = true;
                }
            }

            System.out.println(text.charAt(i) + " : " + count);
        }

        sc.close();
    }
}
```

## Concepts Covered

* Character frequency
* String traversal
* `charAt()` method
* Boolean arrays
* Nested `for` loops
* Counting character occurrences
* `continue` statement
* Case-insensitive string processing
* Ignoring spaces

## Sample Output

```text
Enter a string: Java Programming

Character Frequency:
j : 1
a : 2
v : 1
p : 1
r : 2
o : 1
g : 2
m : 2
i : 1
n : 1
```

## How It Works

1. The user enters a string.
2. The string is converted to lowercase.
3. Each character is checked one by one.
4. A nested loop counts how many times the character occurs.
5. The `counted` array prevents the same character from being displayed again.
6. Spaces are ignored.
7. The frequency of each character is displayed.

## Learning Summary

Today, I learned how to find the frequency of each character in a string. I practiced using nested loops, `charAt()`, and a boolean array to count and track characters efficiently.

---

**365 Days of Java Challenge** 🚀
**Day 26 Completed** ✅

# Day 27 - Remove Duplicate Characters

## Program

**Remove Duplicate Characters from a String**

### Objective

Learn how to remove duplicate characters from a string while keeping the first occurrence of each character.

### Code

```java id="b4nq8w"
import java.util.*;

public class Day27_RemoveDuplicateCharacters {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (result.indexOf(ch) == -1) {
                result += ch;
            }
        }

        System.out.println("String after removing duplicates: " + result);

        sc.close();
    }
}
```

## Concepts Covered

* String traversal
* `charAt()` method
* `indexOf()` method
* String concatenation
* `for` loop
* Duplicate character detection
* Removing duplicate characters
* Dynamic input using `Scanner`

## Sample Output

```text id="i5ev7u"
Enter a string: programming

String after removing duplicates: progamin
```

## How It Works

1. The user enters a string.
2. The program checks each character one by one.
3. `indexOf(ch)` checks whether the character already exists in the result.
4. If the character is not present, it is added to the result.
5. If it already exists, it is skipped.
6. The final string contains only the first occurrence of each character.

## Learning Summary

Today, I learned how to remove duplicate characters from a string while preserving their original order. I practiced using `charAt()`, `indexOf()`, loops, and string concatenation.

---

**365 Days of Java Challenge** 🚀
**Day 27 Completed** ✅

# Day 28 - Reverse Words in a Sentence

## Program

**Reverse the Order of Words in a Sentence**

### Objective

Learn how to reverse the order of words in a sentence using the `split()` method and reverse traversal of an array.

### Code

```java
import java.util.*;

public class Day28_ReverseWords {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println("No words entered.");
        } else {
            String[] words = sentence.split("\\s+");

            System.out.println("Sentence with words reversed:");

            for (int i = words.length - 1; i >= 0; i--) {
                System.out.print(words[i] + " ");
            }
        }

        sc.close();
    }
}
```

## Concepts Covered

* String input using `Scanner`
* `trim()` method
* `split()` method
* Arrays
* `for` loop
* Reverse traversal
* String manipulation
* Handling multiple spaces

## Sample Output

```text
Enter a sentence: Java is easy to learn

Sentence with words reversed:
learn to easy is Java
```

## How It Works

1. The user enters a sentence.
2. `trim()` removes spaces from the beginning and end.
3. `split("\\s+")` separates the sentence into individual words.
4. The words are stored in a String array.
5. The `for` loop starts from the last word.
6. Each word is printed until the first word is reached.

## Learning Summary

Today, I learned how to reverse the order of words in a sentence. I practiced using `split()` to convert a sentence into an array of words and then used reverse traversal to print the words from the last to the first.

---

**365 Days of Java Challenge** 🚀
**Day 28 Completed** ✅

# Day 29 - Word Frequency

## Program

**Count the Frequency of Each Word in a Sentence**

### Objective

Learn how to count how many times each word appears in a sentence using string methods, arrays, loops, and a boolean array.

### Code

```java
import java.util.Scanner;

public class Day29_WordFrequency {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().toLowerCase().trim();

        if (sentence.isEmpty()) {
            System.out.println("No words entered.");
            sc.close();
            return;
        }

        String[] words = sentence.split("\\s+");
        boolean[] counted = new boolean[words.length];

        System.out.println("\nWord Frequency:");

        for (int i = 0; i < words.length; i++) {

            if (counted[i]) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    count++;
                    counted[j] = true;
                }
            }

            System.out.println(words[i] + " : " + count);
        }

        sc.close();
    }
}
```

## Concepts Covered

* String input using `Scanner`
* `trim()` method
* `toLowerCase()` method
* `split("\\s+")` method
* String arrays
* `equals()` method
* Nested `for` loops
* Boolean arrays
* Counting word occurrences
* `continue` statement

## Sample Output

```text
Enter a sentence: Java is easy and Java is powerful

Word Frequency:
java : 2
is : 2
easy : 1
and : 1
powerful : 1
```

## How It Works

1. The user enters a sentence.
2. The sentence is converted to lowercase.
3. `split("\\s+")` separates the sentence into individual words.
4. The words are stored in a String array.
5. A boolean array keeps track of words that have already been counted.
6. Nested loops compare each word with the remaining words.
7. The frequency of each unique word is displayed.

## Learning Summary

Today, I learned how to count the frequency of each word in a sentence. I practiced using String methods, arrays, nested loops, and boolean arrays to identify and count repeated words.

---

**365 Days of Java Challenge** 🚀
**Day 29 Completed** ✅

# Day 30 - ArrayList Basics

## Program

**Introduction to ArrayList in Java**

### Objective

Learn how to create and use an `ArrayList` in Java. Unlike a normal array, an `ArrayList` can dynamically grow or shrink as elements are added or removed.

### Code

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day30_ArrayListBasics {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();

        System.out.print("Enter the number of names: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter " + n + " names:");

        for (int i = 0; i < n; i++) {
            names.add(sc.nextLine());
        }

        System.out.println("\nNames in the ArrayList:");

        for (String name : names) {
            System.out.println(name);
        }

        System.out.println("\nTotal Names: " + names.size());

        sc.close();
    }
}
```

## Concepts Covered

* `ArrayList`
* Creating an `ArrayList`
* `add()` method
* `size()` method    
* Enhanced `for` loop
* Dynamic collection size
* Taking dynamic input using `Scanner`

## Sample Output

```text
Enter the number of names: 4
Enter 4 names:
Gayatri
Sagar
Anu
Rahul

Names in the ArrayList:
Gayatri
Sagar
Anu
Rahul

Total Names: 4
```

## Array vs ArrayList

| Array                              | ArrayList                           |
| ---------------------------------- | ----------------------------------- |
| Fixed size                         | Dynamic size                        |
| Can store primitive types directly | Uses wrapper classes for primitives |
| Uses `length`                      | Uses `size()`                       |
| Less flexible                      | More flexible                       |
| Example: `int[] numbers`           | Example: `ArrayList<Integer>`       |

## How It Works

1. Create an `ArrayList` using `ArrayList<String>`.
2. Take the number of names from the user.
3. Use `add()` to insert each name.
4. Use an enhanced `for` loop to display the names.
5. Use `size()` to find the total number of elements.

## Learning Summary

Today, I learned the basics of `ArrayList` in Java. I learned how to create a dynamic list, add elements using `add()`, retrieve the number of elements using `size()`, and traverse the list using an enhanced `for` loop.

---

**365 Days of Java Challenge** 🚀
**Day 30 Completed** ✅
# Day 31 - ArrayList Operations

## Program

**Perform Basic Operations on an ArrayList**

### Objective

Learn how to perform common operations on an `ArrayList`, including adding, accessing, updating, searching, and removing elements.

### Code

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day31_ArrayListOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();

        System.out.print("Enter number of names: ");
        int n = sc.nextInt();
        sc.nextLine();

        // Add elements
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names.add(sc.nextLine());
        }

        System.out.println("\nOriginal ArrayList:");
        System.out.println(names);

        // Access an element
        System.out.println("\nFirst name: " + names.get(0));

        // Update an element
        System.out.print("\nEnter index to update: ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index >= 0 && index < names.size()) {
            System.out.print("Enter new name: ");
            String newName = sc.nextLine();

            names.set(index, newName);
        } else {
            System.out.println("Invalid index.");
        }

        // Search for a name
        System.out.print("\nEnter name to search: ");
        String searchName = sc.nextLine();

        if (names.contains(searchName)) {
            System.out.println(searchName + " is present.");
        } else {
            System.out.println(searchName + " is not present.");
        }

        // Remove an element
        System.out.print("\nEnter index to remove: ");
        int removeIndex = sc.nextInt();

        if (removeIndex >= 0 && removeIndex < names.size()) {
            names.remove(removeIndex);
        } else {
            System.out.println("Invalid index.");
        }

        System.out.println("\nFinal ArrayList:");
        System.out.println(names);

        sc.close();
    }
}
```

## Concepts Covered

* `ArrayList`
* `add()` method
* `get()` method
* `set()` method
* `remove()` method
* `contains()` method
* `size()` method
* Index-based operations
* Enhanced understanding of dynamic collections
* User input using `Scanner`

## Sample Output

```text
Enter number of names: 4
Enter name 1: Gayatri
Enter name 2: Anu
Enter name 3: Rahul
Enter name 4: Priya

Original ArrayList:
[Gayatri, Anu, Rahul, Priya]

First name: Gayatri

Enter index to update: 1
Enter new name: Sita

Enter name to search: Rahul
Rahul is present.

Enter index to remove: 2

Final ArrayList:
[Gayatri, Sita, Priya]
```

## ArrayList Methods

| Method       | Purpose                          |
| ------------ | -------------------------------- |
| `add()`      | Adds an element                  |
| `get()`      | Accesses an element              |
| `set()`      | Updates an element               |
| `remove()`   | Removes an element               |
| `contains()` | Checks whether an element exists |
| `size()`     | Returns the number of elements   |

## How It Works

1. Create an `ArrayList` to store names.
2. Take the number of names from the user.
3. Add names using `add()`.
4. Access the first name using `get()`.
5. Update a name using `set()`.
6. Search for a name using `contains()`.
7. Remove a name using `remove()`.
8. Display the final `ArrayList`.

## Learning Summary

Today, I learned how to perform basic operations on an `ArrayList`. I practiced adding, accessing, updating, searching, and removing elements. These operations are fundamental for working with collections in Java.

---

**365 Days of Java Challenge** 🚀
**Day 31 Completed** ✅
# Day 32 - Maximum and Minimum in ArrayList

## Program

**Find the Maximum and Minimum Elements in an ArrayList**

### Objective

Learn how to work with `ArrayList<Integer>` and find the largest and smallest elements using loops and conditional statements.

### Code

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day32_MaxMinArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        int max = numbers.get(0);
        int min = numbers.get(0);

        for (int number : numbers) {

            if (number > max) {
                max = number;
            }

            if (number < min) {
                min = number;
            }
        }

        System.out.println("\nArrayList: " + numbers);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);

        sc.close();
    }
}
```

## Concepts Covered

* `ArrayList<Integer>`
* `add()` method
* `get()` method
* Enhanced `for` loop
* Finding maximum value
* Finding minimum value
* Conditional statements
* Comparing elements
* Dynamic input using `Scanner`

## Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
25
10
45
5
30

ArrayList: [25, 10, 45, 5, 30]
Maximum: 45
Minimum: 5
```

## How It Works

1. Create an `ArrayList<Integer>` to store numbers.
2. Take the number of elements from the user.
3. Add each number to the `ArrayList`.
4. Initially consider the first element as both maximum and minimum.
5. Traverse the list using an enhanced `for` loop.
6. If an element is greater than `max`, update `max`.
7. If an element is smaller than `min`, update `min`.
8. Display the maximum and minimum values.

## Learning Summary

Today, I learned how to find the maximum and minimum values in an `ArrayList`. I practiced using `ArrayList<Integer>`, the enhanced `for` loop, `get()`, and conditional statements to compare elements.

---

**365 Days of Java Challenge** 🚀
**Day 32 Completed** ✅
# Day 33 - Sort an ArrayList

## Program

**Sort an ArrayList in Ascending Order**

### Objective

Learn how to sort the elements of an `ArrayList` in ascending order using the `Collections.sort()` method.

### Code

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Day33_SortArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("\nOriginal ArrayList: " + numbers);

        Collections.sort(numbers);

        System.out.println("Sorted ArrayList: " + numbers);

        sc.close();
    }
}
```

## Concepts Covered

* `ArrayList<Integer>`
* `Collections.sort()`
* Sorting elements
* `add()` method
* `Scanner`
* Enhanced understanding of Java Collections

## Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
40
10
30
50
20

Original ArrayList: [40, 10, 30, 50, 20]
Sorted ArrayList: [10, 20, 30, 40, 50]
```

## How It Works

1. Create an `ArrayList<Integer>`.
2. Take the number of elements from the user.
3. Add each number using the `add()` method.
4. Display the original `ArrayList`.
5. Use `Collections.sort(numbers)` to sort the elements.
6. Display the sorted `ArrayList`.

## Learning Summary

Today, I learned how to sort an `ArrayList` in ascending order using the `Collections.sort()` method. This is a useful operation when working with collections and organizing data.

---

**365 Days of Java Challenge** 🚀
**Day 33 Completed** ✅
# Day 34 - Descending Order ArrayList

## Program

**Sort an ArrayList in Descending Order**

### Objective

Learn how to sort the elements of an `ArrayList` in descending order using `Collections.sort()` and `Collections.reverseOrder()`.

### Code

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Day34_DescendingArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("\nOriginal ArrayList: " + numbers);

        Collections.sort(numbers, Collections.reverseOrder());

        System.out.println("Descending Order: " + numbers);

        sc.close();
    }
}
```

## Concepts Covered

* `ArrayList<Integer>`
* `Collections.sort()`
* `Collections.reverseOrder()`
* Descending-order sorting
* `add()` method
* User input using `Scanner`
* Java Collections

## Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
20
50
10
40
30

Original ArrayList: [20, 50, 10, 40, 30]
Descending Order: [50, 40, 30, 20, 10]
```

## How It Works

1. Create an `ArrayList<Integer>`.
2. Take the number of elements from the user.
3. Add each number to the list.
4. Display the original list.
5. Use `Collections.sort()` with `Collections.reverseOrder()` to sort the numbers from largest to smallest.
6. Display the sorted list.

### Important Method

```java
Collections.sort(numbers, Collections.reverseOrder());
```

* `Collections.sort()` → sorts the elements.
* `Collections.reverseOrder()` → changes the sorting order to descending.

## Learning Summary

Today, I learned how to sort an `ArrayList` in descending order. I practiced using `Collections.sort()` and `Collections.reverseOrder()` to arrange numbers from the largest value to the smallest value.

---

**365 Days of Java Challenge** 🚀
**Day 34 Completed** ✅
# Day 35 - Remove Duplicates from ArrayList

## Program

**Remove Duplicate Elements from an ArrayList**

### Objective

Learn how to remove duplicate elements from an `ArrayList` while preserving the original order of the elements.

### Code

```java id="7pqx2p"
import java.util.ArrayList;
import java.util.Scanner;

public class Day35_RemoveDuplicatesArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("\nOriginal ArrayList: " + numbers);

        ArrayList<Integer> uniqueNumbers = new ArrayList<>();

        for (int number : numbers) {
            if (!uniqueNumbers.contains(number)) {
                uniqueNumbers.add(number);
            }
        }

        System.out.println("ArrayList after removing duplicates: "
                + uniqueNumbers);

        sc.close();
    }
}
```

## Concepts Covered

* `ArrayList<Integer>`
* `add()` method
* `contains()` method
* Enhanced `for` loop
* Duplicate detection
* Creating a unique `ArrayList`
* Preserving original element order
* Dynamic input using `Scanner`

## Sample Output

```text id="8w5g0p"
Enter number of elements: 8
Enter 8 numbers:
10
20
10
30
20
40
30
50

Original ArrayList: [10, 20, 10, 30, 20, 40, 30, 50]
ArrayList after removing duplicates: [10, 20, 30, 40, 50]
```

## How It Works

1. Create an `ArrayList` to store the input numbers.
2. Take the elements from the user.
3. Create another `ArrayList` called `uniqueNumbers`.
4. Traverse the original list using an enhanced `for` loop.
5. Use `contains()` to check whether the number is already present.
6. If the number is not present, add it to `uniqueNumbers`.
7. Duplicate values are skipped.
8. Display the final list without duplicates.

### Important Code

```java id="y8j5r3"
if (!uniqueNumbers.contains(number)) {
    uniqueNumbers.add(number);
}
```

`contains()` checks whether an element already exists, while `add()` inserts a new unique element.

## Learning Summary

Today, I learned how to remove duplicate elements from an `ArrayList` without changing the original order. I practiced using `contains()`, `add()`, and the enhanced `for` loop.

---

**365 Days of Java Challenge** 🚀
**Day 35 Completed** ✅
# Day 36 - Second Largest Number in ArrayList

## Program

**Find the Second Largest Unique Number in an ArrayList**

### Objective

Learn how to find the largest and second largest unique numbers in an `ArrayList` without sorting the list.

### Code

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day36_SecondLargestArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Enter at least 2 elements.");
            sc.close();
            return;
        }

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        Integer largest = null;
        Integer secondLargest = null;

        for (int number : numbers) {

            if (largest == null || number > largest) {
                if (largest != null && number != largest) {
                    secondLargest = largest;
                }
                largest = number;
            }
            else if (number != largest &&
                     (secondLargest == null || number > secondLargest)) {
                secondLargest = number;
            }
        }

        System.out.println("\nArrayList: " + numbers);

        if (secondLargest == null) {
            System.out.println("There is no second largest unique number.");
        } else {
            System.out.println("Largest: " + largest);
            System.out.println("Second Largest: " + secondLargest);
        }

        sc.close();
    }
}
```

## Concepts Covered

* `ArrayList<Integer>`
* Enhanced `for` loop
* Finding the maximum value
* Finding the second largest value
* Handling duplicate values
* `Integer` wrapper class
* `null` checking
* Conditional statements
* Searching without sorting

## Sample Output

```text
Enter number of elements: 6
Enter 6 numbers:
25
50
10
50
30
40

ArrayList: [25, 50, 10, 50, 30, 40]
Largest: 50
Second Largest: 40
```

## How It Works

1. Create an `ArrayList<Integer>` to store the numbers.
2. Take the elements from the user.
3. Initialize `largest` and `secondLargest` as `null`.
4. Traverse the list using an enhanced `for` loop.
5. If a number is greater than the current largest, update the largest value.
6. The previous largest becomes the second largest.
7. If the number is between the largest and second largest, update `secondLargest`.
8. Duplicate values of the largest number are ignored.
9. Display the largest and second largest unique numbers.

## Important Logic

```java
if (largest == null || number > largest) {
    if (largest != null && number != largest) {
        secondLargest = largest;
    }
    largest = number;
}
```

This part updates the largest and second largest values whenever a larger number is found.

## Time Complexity

```text
O(n)
```

The list is traversed only once, so the algorithm takes linear time.

## Learning Summary

Today, I learned how to find the second largest unique number in an `ArrayList` without sorting the list. I practiced comparison logic, enhanced `for` loops, duplicate handling, and `null` checking.

---

**365 Days of Java Challenge** 🚀
**Day 36 Completed** ✅
# Day 37 - Second Smallest Number in ArrayList

## Program

**Find the Second Smallest Unique Number in an ArrayList**

### Objective

Learn how to find the smallest and second smallest unique numbers in an `ArrayList` without sorting the list.

### Code

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day37_SecondSmallestArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Enter at least 2 elements.");
            sc.close();
            return;
        }

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        Integer smallest = null;
        Integer secondSmallest = null;

        for (int number : numbers) {

            if (smallest == null || number < smallest) {

                if (smallest != null && number != smallest) {
                    secondSmallest = smallest;
                }

                smallest = number;

            } else if (number != smallest &&
                       (secondSmallest == null || number < secondSmallest)) {

                secondSmallest = number;
            }
        }

        System.out.println("\nArrayList: " + numbers);

        if (secondSmallest == null) {
            System.out.println("There is no second smallest unique number.");
        } else {
            System.out.println("Smallest: " + smallest);
            System.out.println("Second Smallest: " + secondSmallest);
        }

        sc.close();
    }
}
```

## Concepts Covered

* `ArrayList<Integer>`
* Enhanced `for` loop
* Finding the smallest value
* Finding the second smallest value
* Handling duplicate values
* `Integer` wrapper class
* `null` checking
* Conditional statements
* Searching without sorting

## Sample Output

```text
Enter number of elements: 6
Enter 6 numbers:
25
10
40
10
30
50

ArrayList: [25, 10, 40, 10, 30, 50]
Smallest: 10
Second Smallest: 25
```

## How It Works

1. Create an `ArrayList<Integer>` to store the numbers.
2. Take the elements from the user.
3. Initialize `smallest` and `secondSmallest` as `null`.
4. Traverse the list using an enhanced `for` loop.
5. If a number is smaller than the current `smallest`, update both values.
6. If a number is greater than `smallest` but smaller than `secondSmallest`, update `secondSmallest`.
7. Duplicate values of the smallest number are ignored.
8. Display the smallest and second smallest unique numbers.

## Time Complexity

```text
O(n)
```

The list is traversed only once, so the program has linear time complexity.

## Learning Summary

Today, I learned how to find the second smallest unique number in an `ArrayList` without sorting the list. I practiced comparison logic, enhanced `for` loops, duplicate handling, and `null` checking.

---

**365 Days of Java Challenge** 🚀
**Day 37 Completed** ✅

# Day 38 - Common Elements in Two ArrayLists

## Program

**Find Common Elements in Two ArrayLists**

## Objective

Learn how to compare two `ArrayList`s and find the elements that are present in both lists.

## Code

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day38_CommonElementsArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> common = new ArrayList<>();

        System.out.print("Enter number of elements for first list: ");
        int n1 = sc.nextInt();

        System.out.println("Enter elements for first list:");
        for (int i = 0; i < n1; i++) {
            list1.add(sc.nextInt());
        }

        System.out.print("Enter number of elements for second list: ");
        int n2 = sc.nextInt();

        System.out.println("Enter elements for second list:");
        for (int i = 0; i < n2; i++) {
            list2.add(sc.nextInt());
        }

        for (int number : list1) {
            if (list2.contains(number) && !common.contains(number)) {
                common.add(number);
            }
        }

        System.out.println("\nFirst ArrayList: " + list1);
        System.out.println("Second ArrayList: " + list2);
        System.out.println("Common Elements: " + common);

        sc.close();
    }
}
# Day 39 - Merge Two ArrayLists

## Program

**Merge Two ArrayLists into a Single ArrayList**

## Objective

Learn how to combine the elements of two `ArrayList`s into one `ArrayList` using the `addAll()` method.

## Code

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day39_MergeArrayLists {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> mergedList = new ArrayList<>();

        System.out.print("Enter number of elements for first list: ");
        int n1 = sc.nextInt();

        System.out.println("Enter elements for first list:");
        for (int i = 0; i < n1; i++) {
            list1.add(sc.nextInt());
        }

        System.out.print("Enter number of elements for second list: ");
        int n2 = sc.nextInt();

        System.out.println("Enter elements for second list:");
        for (int i = 0; i < n2; i++) {
            list2.add(sc.nextInt());
        }

        mergedList.addAll(list1);
        mergedList.addAll(list2);

        System.out.println("\nFirst ArrayList: " + list1);
        System.out.println("Second ArrayList: " + list2);
        System.out.println("Merged ArrayList: " + mergedList);

        sc.close();
    }
}
```

## Sample Output

```text
Enter number of elements for first list: 4
Enter elements for first list:
10
20
30
40

Enter number of elements for second list: 3
Enter elements for second list:
50
60
70

First ArrayList: [10, 20, 30, 40]
Second ArrayList: [50, 60, 70]
Merged ArrayList: [10, 20, 30, 40, 50, 60, 70]
```

## Concepts Covered

* `ArrayList`
* Multiple `ArrayList`s
* `add()` method
* `addAll()` method
* Enhanced `for` loop
* Merging collections
* Dynamic user input using `Scanner`

## How It Works

1. Create two `ArrayList<Integer>` objects.
2. Take elements for the first list from the user.
3. Take elements for the second list.
4. Create a third `ArrayList` called `mergedList`.
5. Use `addAll(list1)` to add all elements of the first list.
6. Use `addAll(list2)` to add all elements of the second list.
7. Display the merged list.

## Important Method

```java
mergedList.addAll(list1);
mergedList.addAll(list2);
```

The `addAll()` method adds all elements from one collection to another.

## Learning Summary

Today, I learned how to merge two `ArrayList`s into a single list. I practiced using `addAll()` to combine collections while maintaining the original order of their elements.

---

**365 Days of Java Challenge** 🚀

**Day 39 Completed** ✅
# Day 40 - Reverse an ArrayList

## Program

**Reverse the Elements of an ArrayList**

## Objective

Learn how to reverse the order of elements in an `ArrayList` using the `Collections.reverse()` method.

## Code

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Day40_ReverseArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("\nOriginal ArrayList: " + numbers);

        Collections.reverse(numbers);

        System.out.println("Reversed ArrayList: " + numbers);

        sc.close();
    }
}
```

## Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10
20
30
40
50

Original ArrayList: [10, 20, 30, 40, 50]
Reversed ArrayList: [50, 40, 30, 20, 10]
```

## Concepts Covered

* `ArrayList<Integer>`
* `Collections.reverse()`
* `add()` method
* `Scanner`
* Collection manipulation
* Reversing elements
* Dynamic user input

## How It Works

1. Create an `ArrayList<Integer>`.
2. Take the number of elements from the user.
3. Add the elements to the ArrayList using `add()`.
4. Display the original ArrayList.
5. Use `Collections.reverse(numbers)` to reverse the elements.
6. Display the reversed ArrayList.

## Important Method

```java
Collections.reverse(numbers);
```

The `Collections.reverse()` method reverses the order of elements in the given list.

### Example

```text
Before: [10, 20, 30, 40, 50]

After:  [50, 40, 30, 20, 10]
```

## Time Complexity

```text
O(n)
```

The elements are reversed in linear time.

## Learning Summary

Today, I learned how to reverse an `ArrayList` using `Collections.reverse()`. I practiced working with Java Collections and learned how to modify the order of elements in a list.

---

**365 Days of Java Challenge** 🚀

**Day 40 Completed** ✅

# Day 41 – Sum and Average of ArrayList

## 📌 Objective

The objective of this program is to find the **sum and average of numbers stored in an ArrayList** using Java.

## 📂 File Name

`Day41_SumAverageArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day41_SumAverageArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        double average = (double) sum / numbers.size();

        System.out.println("\nArrayList: " + numbers);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10
20
30
40
50

ArrayList: [10, 20, 30, 40, 50]
Sum: 150
Average: 30.0
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic user input
* Enhanced `for` loop
* `add()` method
* Sum calculation
* Average calculation
* Type casting

## ⚙️ How It Works

1. Create an `ArrayList<Integer>`.
2. Take the number of elements from the user.
3. Store the numbers in the ArrayList.
4. Use a `for-each` loop to calculate the sum.
5. Divide the sum by the number of elements to calculate the average.
6. Display the ArrayList, sum, and average.

### Important Logic

```java
sum += number;
```

Adds each number to the total sum.

```java
double average = (double) sum / numbers.size();
```

Calculates the average using floating-point division.

## ⏱️ Time Complexity

**O(n)** – The program visits every element once.

## 💾 Space Complexity

**O(n)** – The ArrayList stores `n` elements.

## 🎯 Learning Outcome

Today I learned how to:

* Store numbers using ArrayList
* Traverse an ArrayList
* Calculate the sum of elements
* Calculate the average of elements
* Work with dynamic user input

## 🚀 365 Days of Java Challenge

**Day 41 completed! ✅**

Continuing my journey of learning Java through daily coding practice.
# Day 42 – Count Even and Odd Numbers in ArrayList

## 📌 Objective

The objective of this program is to **count the number of even and odd numbers** present in an ArrayList.

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day42_CountEvenOddArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        int evenCount = 0;
        int oddCount = 0;

        for (int number : numbers) {
            if (number % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("\nArrayList: " + numbers);
        System.out.println("Even numbers count: " + evenCount);
        System.out.println("Odd numbers count: " + oddCount);

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 6
Enter 6 numbers:
10
15
20
25
30
35

ArrayList: [10, 15, 20, 25, 30, 35]
Even numbers count: 3
Odd numbers count: 3
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic input
* Enhanced `for` loop
* `if-else`
* Modulus operator `%`
* Counting elements

## ⚙️ How It Works

1. Create an ArrayList to store integers.
2. Take the number of elements from the user.
3. Add each number to the ArrayList.
4. Traverse the ArrayList using a `for-each` loop.
5. Check `number % 2 == 0`.
6. If true, increase the even count.
7. Otherwise, increase the odd count.
8. Display both counts.

### 🔑 Important Logic

```java
if (number % 2 == 0) {
    evenCount++;
} else {
    oddCount++;
}
```

The `%` operator gives the remainder after division by 2.

* Remainder `0` → Even
* Remainder `1` → Odd

## ⏱️ Time Complexity

**O(n)** – Each element is checked once.

## 💾 Space Complexity

**O(n)** – The ArrayList stores `n` numbers.

## 🎯 Learning Outcome

Today I learned how to:

* Store numbers in an ArrayList.
* Traverse an ArrayList.
* Check whether a number is even or odd.
* Count elements based on a condition.
* Use the modulus operator in Java.

## 🚀 365 Days of Java Challenge

**Day 42 completed! ✅**

# Day 43 – Find Frequency of an Element in ArrayList

## 📌 Objective

The objective of this program is to find **how many times a particular element occurs in an ArrayList**.

## 📂 File Name

`Day43_FrequencyArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day43_FrequencyArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.print("Enter the number to find frequency: ");
        int target = sc.nextInt();

        int count = 0;

        for (int number : numbers) {
            if (number == target) {
                count++;
            }
        }

        System.out.println("\nArrayList: " + numbers);
        System.out.println("Frequency of " + target + ": " + count);

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 7
Enter 7 numbers:
10
20
10
30
10
40
20

Enter the number to find frequency: 10

ArrayList: [10, 20, 10, 30, 10, 40, 20]
Frequency of 10: 3
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic user input
* Enhanced `for` loop
* `if` condition
* Frequency counting
* Comparison operator `==`

## ⚙️ How It Works

1. Create an `ArrayList<Integer>`.
2. Take the number of elements from the user.
3. Store the elements in the ArrayList.
4. Ask the user for the target number.
5. Traverse the ArrayList using a `for-each` loop.
6. Compare each element with the target.
7. Increase `count` whenever a match is found.
8. Display the frequency.

### 🔑 Important Logic

```java
if (number == target) {
    count++;
}
```

Whenever an element is equal to the target number, the counter increases by 1.

## ⏱️ Time Complexity

**O(n)** – The ArrayList is traversed once.

## 💾 Space Complexity

**O(n)** – The ArrayList stores `n` elements.

## 🎯 Learning Outcome

Today I learned how to:

* Store elements in an ArrayList.
* Search for a particular element.
* Count how many times an element occurs.
* Use a `for-each` loop.
* Work with dynamic user input.

## 🚀 365 Days of Java Challenge

**Day 43 completed! ✅**

# Day 44 – Find Largest Element in ArrayList

## 📌 Objective

The objective of this program is to find the **largest element** present in an ArrayList using Java.

## 📂 File Name

`Day44_LargestArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day44_LargestArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        int largest = numbers.get(0);

        for (int number : numbers) {
            if (number > largest) {
                largest = number;
            }
        }

        System.out.println("\nArrayList: " + numbers);
        System.out.println("Largest element: " + largest);

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
25
10
45
30
15

ArrayList: [25, 10, 45, 30, 15]
Largest element: 45
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic user input
* `get()` method
* Enhanced `for` loop
* `if` condition
* Comparison operators

## ⚙️ How It Works

1. Create an `ArrayList<Integer>`.
2. Take the number of elements from the user.
3. Store all numbers in the ArrayList.
4. Assume the first element is the largest.
5. Compare every element with the current largest value.
6. If a larger value is found, update `largest`.
7. Display the largest element.

### 🔑 Important Logic

```java
int largest = numbers.get(0);
```

The first element is initially considered the largest.

```java
if (number > largest) {
    largest = number;
}
```

If the current number is greater than `largest`, it becomes the new largest value.

## ⏱️ Time Complexity

**O(n)** – Every element is checked once.

## 💾 Space Complexity

**O(n)** – The ArrayList stores `n` elements.

## 🎯 Learning Outcome

Today I learned how to:

* Store numbers in an ArrayList.
* Access an element using `get()`.
* Traverse an ArrayList.
* Compare elements.
* Find the largest element.

## 🚀 365 Days of Java Challenge

**Day 44 completed! ✅**\
# Day 45 – Find Smallest Element in ArrayList

## 📌 Objective

The objective of this program is to find the **smallest element** present in an ArrayList using Java.

## 📂 File Name

`Day45_SmallestArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day45_SmallestArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        int smallest = numbers.get(0);

        for (int number : numbers) {
            if (number < smallest) {
                smallest = number;
            }
        }

        System.out.println("\nArrayList: " + numbers);
        System.out.println("Smallest element: " + smallest);

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
25
10
45
30
15

ArrayList: [25, 10, 45, 30, 15]
Smallest element: 10
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic user input
* `add()` method
* `get()` method
* Enhanced `for` loop
* `if` condition
* Comparison operators

## ⚙️ How It Works

1. Create an `ArrayList<Integer>` to store numbers.
2. Take the number of elements from the user.
3. Add the numbers to the ArrayList.
4. Assume the first element is the smallest.
5. Compare each element with the current smallest value.
6. If a smaller value is found, update `smallest`.
7. Display the smallest element.

### 🔑 Important Logic

```java
int smallest = numbers.get(0);
```

The first element is initially considered the smallest.

```java
if (number < smallest) {
    smallest = number;
}
```

If the current number is smaller than `smallest`, it becomes the new smallest value.

## ⏱️ Time Complexity

**O(n)** – Every element is checked once.

## 💾 Space Complexity

**O(n)** – The ArrayList stores `n` elements.

## 🎯 Learning Outcome

Today I learned how to:

* Store numbers in an ArrayList.
* Access an element using `get()`.
* Traverse an ArrayList using a `for-each` loop.
* Compare elements.
* Find the smallest element in an ArrayList.

## 🚀 365 Days of Java Challenge

**Day 45 completed! ✅**
# Day 47 – Average of Even and Odd Numbers in ArrayList

## 📌 Objective

The objective of this program is to calculate the **average of even numbers and the average of odd numbers** stored in an ArrayList.

## 📂 File Name

`Day47_AverageEvenOddArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day47_AverageEvenOddArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        int evenSum = 0;
        int oddSum = 0;
        int evenCount = 0;
        int oddCount = 0;

        for (int number : numbers) {
            if (number % 2 == 0) {
                evenSum += number;
                evenCount++;
            } else {
                oddSum += number;
                oddCount++;
            }
        }

        System.out.println("\nArrayList: " + numbers);

        if (evenCount > 0) {
            double evenAverage = (double) evenSum / evenCount;
            System.out.println("Average of even numbers: " + evenAverage);
        } else {
            System.out.println("No even numbers found.");
        }

        if (oddCount > 0) {
            double oddAverage = (double) oddSum / oddCount;
            System.out.println("Average of odd numbers: " + oddAverage);
        } else {
            System.out.println("No odd numbers found.");
        }

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 6
Enter 6 numbers:
10
15
20
25
30
35

ArrayList: [10, 15, 20, 25, 30, 35]
Average of even numbers: 20.0
Average of odd numbers: 25.0
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic user input
* Enhanced `for` loop
* `if-else`
* Modulus operator `%`
* Sum calculation
* Counting elements
* Average calculation
* Type casting

## ⚙️ How It Works

1. Create an `ArrayList<Integer>` to store numbers.
2. Take the number of elements from the user.
3. Add the numbers to the ArrayList.
4. Create variables to store:

   * Sum of even numbers
   * Sum of odd numbers
   * Count of even numbers
   * Count of odd numbers
5. Traverse the ArrayList using a `for-each` loop.
6. Check whether each number is even or odd.
7. Calculate the sum and count separately.
8. Divide the sum by the count to find the average.
9. Display the averages.

## 🔑 Important Logic

### Checking Even and Odd Numbers

```java
if (number % 2 == 0) {
    evenSum += number;
    evenCount++;
} else {
    oddSum += number;
    oddCount++;
}
```

The `%` operator gives the remainder after division by 2.

* Remainder `0` → Even
* Otherwise → Odd

### Calculating Average

```java
double evenAverage = (double) evenSum / evenCount;
```

```java
double oddAverage = (double) oddSum / oddCount;
```

Type casting to `double` ensures that the result can contain decimal values.

## 📊 Example Calculation

For:

```text
[10, 15, 20, 25, 30, 35]
```

### Even Numbers

```text
10, 20, 30

Sum = 60
Count = 3
Average = 60 / 3 = 20.0
```

### Odd Numbers

```text
15, 25, 35

Sum = 75
Count = 3
Average = 75 / 3 = 25.0
```

## ⏱️ Time Complexity

**O(n)** – Each element is checked once.

## 💾 Space Complexity

**O(n)** – The ArrayList stores `n` elements.

## 🎯 Learning Outcome

Today I learned how to:

* Store numbers in an ArrayList.
* Separate even and odd numbers.
* Calculate sums and counts.
* Calculate averages.
* Use type casting with `double`.
* Handle cases where no even or odd numbers are present.

## 🚀 365 Days of Java Challenge

**Day 47 completed! ✅*

# Day 48 – Find Duplicate Elements in ArrayList

## 📌 Objective

The objective of this program is to find the **duplicate elements** present in an ArrayList using Java.

## 📂 File Name

`Day48_DuplicateElementsArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day48_DuplicateElementsArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();
        ArrayList<Integer> duplicates = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        for (int i = 0; i < numbers.size(); i++) {

            for (int j = i + 1; j < numbers.size(); j++) {

                if (numbers.get(i).equals(numbers.get(j))
                        && !duplicates.contains(numbers.get(i))) {

                    duplicates.add(numbers.get(i));
                }
            }
        }

        System.out.println("\nArrayList: " + numbers);

        if (duplicates.isEmpty()) {
            System.out.println("No duplicate elements found.");
        } else {
            System.out.println("Duplicate elements: " + duplicates);
        }

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 7
Enter 7 numbers:
10
20
10
30
40
20
50

ArrayList: [10, 20, 10, 30, 40, 20, 50]
Duplicate elements: [10, 20]
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic user input
* Nested `for` loops
* `get()` method
* `equals()` method
* `contains()` method
* Duplicate element detection
* `isEmpty()` method

## ⚙️ How It Works

1. Create an ArrayList named `numbers` to store the input values.
2. Create another ArrayList named `duplicates` to store duplicate values.
3. Take the number of elements from the user.
4. Add all values to the `numbers` ArrayList.
5. Use two `for` loops to compare elements.
6. If two elements are equal, check whether the duplicate is already stored.
7. Add the duplicate only once.
8. Display the duplicate elements.

## 🔑 Important Logic

```java
if (numbers.get(i).equals(numbers.get(j))
        && !duplicates.contains(numbers.get(i))) {

    duplicates.add(numbers.get(i));
}
```

### Explanation

* `numbers.get(i)` → Gets the current element.
* `numbers.get(j)` → Gets another element for comparison.
* `.equals()` → Checks whether both values are equal.
* `!duplicates.contains()` → Prevents the same duplicate from being added again.
* `duplicates.add()` → Stores the duplicate element.

## 📊 Example

For the ArrayList:

```text
[10, 20, 10, 30, 40, 20, 50]
```

The duplicate elements are:

```text
10, 20
```

So the output is:

```text
Duplicate elements: [10, 20]
```

## ⏱️ Time Complexity

**O(n²)** – Two nested loops are used to compare the elements.

The `contains()` operation can also take additional time.

## 💾 Space Complexity

**O(n)** – Additional space is used for storing duplicate elements.

## 🎯 Learning Outcome

Today I learned how to:

* Find duplicate elements in an ArrayList.
* Compare ArrayList elements.
* Use nested loops.
* Use `equals()` for comparison.
* Use `contains()` to avoid repeated duplicates.
* Store unique duplicate values in another ArrayList.

## 🚀 365 Days of Java Challenge

**Day 48 completed! ✅**
# Day 49 – Remove Duplicate Elements from ArrayList

## 📌 Objective

The objective of this program is to **remove duplicate elements from an ArrayList** and create a new ArrayList containing only unique elements.

## 📂 File Name

`Day49_RemoveDuplicatesArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day49_RemoveDuplicatesArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();
        ArrayList<Integer> uniqueNumbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        for (int number : numbers) {
            if (!uniqueNumbers.contains(number)) {
                uniqueNumbers.add(number);
            }
        }

        System.out.println("\nOriginal ArrayList: " + numbers);
        System.out.println("After removing duplicates: " + uniqueNumbers);

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 7
Enter 7 numbers:
10
20
10
30
20
40
10

Original ArrayList: [10, 20, 10, 30, 20, 40, 10]
After removing duplicates: [10, 20, 30, 40]
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic user input
* Enhanced `for` loop
* `contains()` method
* `add()` method
* Duplicate removal
* Unique elements

## ⚙️ How It Works

1. Create an ArrayList named `numbers` to store the input values.
2. Create another ArrayList named `uniqueNumbers`.
3. Take the number of elements from the user.
4. Store all numbers in the original ArrayList.
5. Traverse the original ArrayList using a `for-each` loop.
6. Check whether the current number already exists in `uniqueNumbers`.
7. If it does not exist, add it to `uniqueNumbers`.
8. Display both the original and duplicate-free ArrayLists.

## 🔑 Important Logic

```java
if (!uniqueNumbers.contains(number)) {
    uniqueNumbers.add(number);
}
```

### Explanation

* `contains(number)` checks whether the number already exists.
* `!` means **not**.
* If the number is not already present, it is added.
* Therefore, every number appears only once in the final ArrayList.

## 📊 Example

Original ArrayList:

```text
[10, 20, 10, 30, 20, 40, 10]
```

After removing duplicates:

```text
[10, 20, 30, 40]
```

The order of the first occurrence of each number is preserved.

## ⏱️ Time Complexity

**O(n²)** in the worst case because `contains()` may scan the `uniqueNumbers` list for every element.

## 💾 Space Complexity

**O(n)** for storing the unique elements.

## 🎯 Learning Outcome

Today I learned how to:

* Identify duplicate elements.
* Remove duplicates from an ArrayList.
* Use the `contains()` method.
* Create a separate ArrayList for unique elements.
* Preserve the order of first occurrence.

## 🚀 365 Days of Java Challenge

**Day 49 completed! ✅**
# Day 50 – Find Second Largest Element in ArrayList

## 📌 Objective

The objective of this program is to find the **second largest unique element** in an ArrayList using Java.

## 📂 File Name

`Day50_SecondLargestArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day50_SecondLargestArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Enter at least 2 elements.");
            sc.close();
            return;
        }

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        Integer largest = null;
        Integer secondLargest = null;

        for (int number : numbers) {

            if (largest == null || number > largest) {
                secondLargest = largest;
                largest = number;
            }
            else if (number != largest &&
                     (secondLargest == null || number > secondLargest)) {
                secondLargest = number;
            }
        }

        System.out.println("\nArrayList: " + numbers);

        if (secondLargest == null) {
            System.out.println("No second largest unique element found.");
        } else {
            System.out.println("Second largest element: " + secondLargest);
        }

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 6
Enter 6 numbers:
10
40
20
50
30
40

ArrayList: [10, 40, 20, 50, 30, 40]
Second largest element: 40
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic user input
* Enhanced `for` loop
* `if-else`
* Comparison operators
* Finding largest and second largest values
* Handling duplicate values
* `Integer` wrapper class

## ⚙️ How It Works

1. Create an `ArrayList<Integer>` to store the numbers.
2. Take the number of elements from the user.
3. Store all numbers in the ArrayList.
4. Create two variables:

   * `largest`
   * `secondLargest`
5. Traverse the ArrayList.
6. If a number is greater than the current largest value:

   * Move the current largest to `secondLargest`.
   * Make the current number the new largest.
7. Otherwise, check whether the number can become the second largest.
8. Ignore duplicate values of the largest number.
9. Display the second largest unique element.

## 🔑 Important Logic

```java
if (largest == null || number > largest) {
    secondLargest = largest;
    largest = number;
}
```

When a new largest number is found, the previous largest becomes the second largest.

```java
else if (number != largest &&
         (secondLargest == null || number > secondLargest)) {
    secondLargest = number;
}
```

This condition ensures that:

* The number is not equal to the largest.
* The number is greater than the current second largest.

## 📊 Example

Given:

```text
[10, 40, 20, 50, 30, 40]
```

Largest:

```text
50
```

Second largest unique element:

```text
40
```

Therefore:

```text
Second largest element: 40
```

## ⚠️ Special Case

If all elements are the same:

```text
[20, 20, 20, 20]
```

There is no second largest **unique** element.

The program displays:

```text
No second largest unique element found.
```

## ⏱️ Time Complexity

**O(n)** – The ArrayList is traversed only once.

## 💾 Space Complexity

**O(n)** – The ArrayList stores `n` elements.

## 🎯 Learning Outcome

Today I learned how to:

* Find the largest element.
* Find the second largest unique element.
* Traverse an ArrayList.
* Handle duplicate values.
* Use conditional statements effectively.
* Solve the problem without sorting the ArrayList.

## 🚀 365 Days of Java Challenge

**Day 50 completed! 🎉**
# Day 51 – Find Second Smallest Element in ArrayList

## 📌 Objective

The objective of this program is to find the **second smallest unique element** in an ArrayList using Java.

## 📂 File Name

`Day51_SecondSmallestArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day51_SecondSmallestArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Enter at least 2 elements.");
            sc.close();
            return;
        }

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        Integer smallest = null;
        Integer secondSmallest = null;

        for (int number : numbers) {

            if (smallest == null || number < smallest) {
                secondSmallest = smallest;
                smallest = number;
            }
            else if (number != smallest &&
                     (secondSmallest == null || number < secondSmallest)) {
                secondSmallest = number;
            }
        }

        System.out.println("\nArrayList: " + numbers);

        if (secondSmallest == null) {
            System.out.println("No second smallest unique element found.");
        } else {
            System.out.println("Second smallest element: " + secondSmallest);
        }

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 6
Enter 6 numbers:
50
20
10
40
30
20

ArrayList: [50, 20, 10, 40, 30, 20]
Second smallest element: 20
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic user input
* Enhanced `for` loop
* `if-else`
* Comparison operators
* Finding smallest and second smallest values
* Handling duplicate values
* `Integer` wrapper class

## ⚙️ How It Works

1. Create an `ArrayList<Integer>` to store the numbers.
2. Take the number of elements from the user.
3. Add the numbers to the ArrayList.
4. Create two variables:

   * `smallest`
   * `secondSmallest`
5. Traverse the ArrayList using a `for-each` loop.
6. If a number is smaller than the current smallest value:

   * Move the current smallest to `secondSmallest`.
   * Make the current number the new smallest.
7. Otherwise, check whether the number can become the second smallest.
8. Ignore duplicate values of the smallest number.
9. Display the second smallest unique element.

## 🔑 Important Logic

```java
if (smallest == null || number < smallest) {
    secondSmallest = smallest;
    smallest = number;
}
```

When a new smallest number is found, the previous smallest becomes the second smallest.

```java
else if (number != smallest &&
         (secondSmallest == null || number < secondSmallest)) {
    secondSmallest = number;
}
```

This condition ensures that:

* The number is not equal to the smallest.
* The number is smaller than the current second smallest.
* Duplicate smallest values are ignored.

## 📊 Example

Given:

```text
[50, 20, 10, 40, 30, 20]
```

Smallest element:

```text
10
```

Second smallest unique element:

```text
20
```

Therefore:

```text
Second smallest element: 20
```

## ⚠️ Special Case

If all elements are the same:

```text
[20, 20, 20, 20]
```

There is no second smallest **unique** element.

The program displays:

```text
No second smallest unique element found.
```

## ⏱️ Time Complexity

**O(n)** – The ArrayList is traversed only once.

## 💾 Space Complexity

**O(n)** – The ArrayList stores `n` elements.

## 🎯 Learning Outcome

Today I learned how to:

* Find the smallest element.
* Find the second smallest unique element.
* Traverse an ArrayList.
* Handle duplicate values.
* Use conditional statements.
* Solve the problem without sorting the ArrayList.

## 🚀 365 Days of Java Challenge

**Day 51 completed! ✅**
# Day 52 – Search for an Element in ArrayList 🔎

## 📌 Objective

The objective of this program is to **search for a specific element in an ArrayList** and display its index position if the element is found.

## 📂 File Name

`Day52_SearchElementArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day52_SearchElementArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.print("Enter the element to search: ");
        int target = sc.nextInt();

        int position = -1;

        for (int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) == target) {
                position = i;
                break;
            }
        }

        System.out.println("\nArrayList: " + numbers);

        if (position != -1) {
            System.out.println("Element " + target + " found at index: " + position);
        } else {
            System.out.println("Element " + target + " not found.");
        }

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10
20
30
40
50
Enter the element to search: 30

ArrayList: [10, 20, 30, 40, 50]
Element 30 found at index: 2
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* User input
* `add()` method
* `get()` method
* `size()` method
* `for` loop
* Conditional statements
* Linear search

## ⚙️ How It Works

1. Create an `ArrayList<Integer>`.
2. Ask the user for the number of elements.
3. Store the elements in the ArrayList.
4. Ask the user for the element to search.
5. Traverse the ArrayList using a `for` loop.
6. Compare each element with the target.
7. If found, store its index.
8. Display whether the element was found or not.

## ⭐ Important Logic

```java
if (numbers.get(i) == target) {
    position = i;
    break;
}
```

* `numbers.get(i)` gets the element at index `i`.
* `target` is the element we want to find.
* If both are equal, the element is found.
* `break` stops the loop after finding the first occurrence.

## ⏱️ Time Complexity

**O(n)**

The program may need to check every element in the ArrayList.

## 💾 Space Complexity

**O(n)** for storing the elements in the ArrayList.

Auxiliary space used for searching is **O(1)**.

## 🎯 Learning Outcome

After completing this program, I learned how to:

* Search elements in an ArrayList.
* Access ArrayList elements using indexes.
* Use loops for searching.
* Handle user input dynamically.
* Find the position of an element.

## 🚀 365 Days of Java Challenge

**Day 52 / 365**
# Day 53 – Find All Occurrences of an Element in ArrayList 🔎

## 📌 Objective

The objective of this program is to **find all occurrences of a specific element in an ArrayList** and display all the index positions where the element is present.

## 📂 File Name

`Day53_AllOccurrencesArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day53_AllOccurrencesArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.print("Enter the element to search: ");
        int target = sc.nextInt();

        ArrayList<Integer> positions = new ArrayList<>();

        for (int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) == target) {
                positions.add(i);
            }
        }

        System.out.println("\nArrayList: " + numbers);

        if (positions.isEmpty()) {
            System.out.println("Element " + target + " not found.");
        } else {
            System.out.println("Element " + target + " found at indexes: " + positions);
            System.out.println("Total occurrences: " + positions.size());
        }

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 7
Enter 7 numbers:
10
20
30
20
40
20
50
Enter the element to search: 20

ArrayList: [10, 20, 30, 20, 40, 20, 50]
Element 20 found at indexes: [1, 3, 5]
Total occurrences: 3
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* User input
* `add()` method
* `get()` method
* `size()` method
* `isEmpty()` method
* `for` loop
* Conditional statements
* Linear search

## ⚙️ How It Works

1. Create an `ArrayList<Integer>` to store numbers.
2. Take the number of elements from the user.
3. Add all elements to the ArrayList.
4. Ask the user for the element to search.
5. Traverse the entire ArrayList using a `for` loop.
6. Compare every element with the target.
7. If the element matches, store its index in another ArrayList.
8. Display all the indexes where the element occurs.
9. Display the total number of occurrences.

## ⭐ Important Logic

```java
if (numbers.get(i) == target) {
    positions.add(i);
}
```

The important difference from **Day 52** is that we **do not use `break`**.

In Day 52, the loop stopped after finding the first occurrence.

Here, the loop continues until the end so that **all occurrences** can be found.

## 🔍 Example

For:

```text
ArrayList: [10, 20, 30, 20, 40, 20, 50]
Target: 20
```

The element `20` appears at:

```text
Index 1
Index 3
Index 5
```

Therefore:

```text
Indexes: [1, 3, 5]
Total occurrences: 3
```

## ⏱️ Time Complexity

**O(n)**

The program checks every element in the ArrayList.

## 💾 Space Complexity

**O(n)** in the worst case because the `positions` ArrayList may store the index of every element if all elements match the target.

## 🎯 Learning Outcome

After completing this program, I learned how to:

* Search for multiple occurrences of an element.
* Find all index positions of an element.
* Traverse an ArrayList completely.
* Store matching indexes in another ArrayList.
* Count the total occurrences of an element.

## 🚀 365 Days of Java Challenge

**Day 53 / 365**
# Day 54 – Replace an Element in ArrayList 🔄

## 📌 Objective

The objective of this program is to **replace an existing element in an ArrayList** at a specific index using the `set()` method.

## 📂 File Name

`Day54_ReplaceElementArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day54_ReplaceElementArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("ArrayList before replacement: " + numbers);

        System.out.print("Enter the index to replace: ");
        int index = sc.nextInt();

        if (index >= 0 && index < numbers.size()) {

            System.out.print("Enter the new element: ");
            int newElement = sc.nextInt();

            numbers.set(index, newElement);

            System.out.println("ArrayList after replacement: " + numbers);

        } else {
            System.out.println("Invalid index.");
        }

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10
20
30
40
50
ArrayList before replacement: [10, 20, 30, 40, 50]
Enter the index to replace: 2
Enter the new element: 100
ArrayList after replacement: [10, 20, 100, 40, 50]
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* User input
* `add()` method
* `set()` method
* `size()` method
* `for` loop
* Conditional statements
* Index validation

## ⚙️ How It Works

1. Create an `ArrayList<Integer>`.
2. Take the number of elements from the user.
3. Store the elements in the ArrayList.
4. Display the original ArrayList.
5. Ask the user for the index to replace.
6. Check whether the index is valid.
7. Ask for the new element.
8. Use the `set()` method to replace the old element.
9. Display the updated ArrayList.

## ⭐ Important Logic

```java
numbers.set(index, newElement);
```

The `set()` method replaces the element at the specified index.

For example:

```text
Before:
[10, 20, 30, 40, 50]

Index:
  0   1   2   3   4

set(2, 100)

After:
[10, 20, 100, 40, 50]
```

The element `30` at index `2` is replaced with `100`.

## 🔐 Index Validation

```java
if (index >= 0 && index < numbers.size())
```

This condition makes sure that the entered index exists in the ArrayList.

For example, if the ArrayList contains 5 elements, valid indexes are:

```text
0, 1, 2, 3, 4
```

An index such as `5` is invalid.

## ⏱️ Time Complexity

**O(1)** for replacing an element using `set()`.

## 💾 Space Complexity

**O(n)** for storing the elements in the ArrayList.

## 🎯 Learning Outcome

After completing this program, I learned how to:

* Replace elements in an ArrayList.
* Use the `set()` method.
* Work with ArrayList indexes.
* Validate an index before accessing it.
* Modify existing ArrayList data.

## 🚀 365 Days of Java Challenge

**Day 54 / 365**
# Day 55 – Insert an Element at a Specific Index in ArrayList 📌

## 📌 Objective

The objective of this program is to **insert a new element at a specific index in an ArrayList** using the `add(index, element)` method.

## 📂 File Name

`Day55_InsertElementArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day55_InsertElementArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("ArrayList before insertion: " + numbers);

        System.out.print("Enter the index to insert: ");
        int index = sc.nextInt();

        if (index >= 0 && index <= numbers.size()) {

            System.out.print("Enter the new element: ");
            int newElement = sc.nextInt();

            numbers.add(index, newElement);

            System.out.println("ArrayList after insertion: " + numbers);

        } else {
            System.out.println("Invalid index.");
        }

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10
20
30
40
50
ArrayList before insertion: [10, 20, 30, 40, 50]
Enter the index to insert: 2
Enter the new element: 100
ArrayList after insertion: [10, 20, 100, 30, 40, 50]
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* User input
* `add()` method
* `add(index, element)` method
* `size()` method
* `for` loop
* Conditional statements
* Index validation

## ⚙️ How It Works

1. Create an `ArrayList<Integer>`.
2. Take the number of elements from the user.
3. Add all elements to the ArrayList.
4. Display the original ArrayList.
5. Ask the user for the index where the new element should be inserted.
6. Check whether the index is valid.
7. Take the new element from the user.
8. Use `add(index, element)` to insert the element.
9. Display the updated ArrayList.

## ⭐ Important Logic

```java
numbers.add(index, newElement);
```

The `add(index, element)` method **inserts** a new element at the specified index.

The existing elements from that index onward are shifted to the right.

### Example

```text
Before:
[10, 20, 30, 40, 50]

Insert 100 at index 2:

After:
[10, 20, 100, 30, 40, 50]
```

The original `30` at index `2` moves to index `3`.

## 🔐 Index Validation

```java
if (index >= 0 && index <= numbers.size())
```

For an ArrayList containing 5 elements, valid insertion indexes are:

```text
0, 1, 2, 3, 4, 5
```

Notice that `5` is also valid for **insertion**, because an element can be added at the end.

## 🔄 Difference Between `set()` and `add()`

| Method                | Purpose                      | Size Changes? |
| --------------------- | ---------------------------- | ------------- |
| `set(index, element)` | Replaces an existing element | No            |
| `add(index, element)` | Inserts a new element        | Yes           |

### Example

```java
numbers.set(2, 100);
```

Result:

```text
[10, 20, 100, 40, 50]
```

Whereas:

```java
numbers.add(2, 100);
```

Result:

```text
[10, 20, 100, 30, 40, 50]
```

## ⏱️ Time Complexity

**O(n)** in the worst case because existing elements may need to be shifted.

## 💾 Space Complexity

**O(n)** for storing the ArrayList elements.

## 🎯 Learning Outcome

After completing this program, I learned how to:

* Insert elements into an ArrayList.
* Use `add(index, element)`.
* Work with ArrayList indexes.
* Validate insertion indexes.
* Understand the difference between `add()` and `set()`.
* Understand how elements shift during insertion.
* # Day 56 – Remove an Element from ArrayList 🗑️

## 📌 Objective

The objective of this program is to **remove an element from an ArrayList at a specific index** using the `remove(index)` method.

## 📂 File Name

`Day56_RemoveElementArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day56_RemoveElementArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("ArrayList before removal: " + numbers);

        System.out.print("Enter the index to remove: ");
        int index = sc.nextInt();

        if (index >= 0 && index < numbers.size()) {

            int removedElement = numbers.remove(index);

            System.out.println("Removed element: " + removedElement);
            System.out.println("ArrayList after removal: " + numbers);

        } else {
            System.out.println("Invalid index.");
        }

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10
20
30
40
50
ArrayList before removal: [10, 20, 30, 40, 50]
Enter the index to remove: 2
Removed element: 30
ArrayList after removal: [10, 20, 40, 50]
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* User input
* `add()` method
* `remove()` method
* `size()` method
* `for` loop
* Conditional statements
* Index validation

## ⚙️ How It Works

1. Create an `ArrayList<Integer>`.
2. Take the number of elements from the user.
3. Store the elements in the ArrayList.
4. Display the original ArrayList.
5. Ask the user for the index to remove.
6. Check whether the index is valid.
7. Use `remove(index)` to remove the element.
8. Store the removed element in a variable.
9. Display the removed element.
10. Display the updated ArrayList.

## ⭐ Important Logic

```java
int removedElement = numbers.remove(index);
```

The `remove(index)` method:

* Removes the element at the specified index.
* Returns the removed element.
* Shifts the remaining elements to the left.
* Decreases the size of the ArrayList by 1.

### Example

```text
Before:
[10, 20, 30, 40, 50]

Index:
  0   1   2   3   4

remove(2)

Removed element:
30

After:
[10, 20, 40, 50]
```

## 🔐 Index Validation

```java
if (index >= 0 && index < numbers.size())
```

This ensures that the entered index exists in the ArrayList.

For an ArrayList containing 5 elements, the valid indexes are:

```text
0, 1, 2, 3, 4
```

## 🔄 Difference Between `remove()` and `set()`

| Method                | Purpose             | Size Changes? |
| --------------------- | ------------------- | ------------- |
| `set(index, element)` | Replaces an element | No            |
| `add(index, element)` | Inserts an element  | Yes           |
| `remove(index)`       | Removes an element  | Yes           |

## ⏱️ Time Complexity

**O(n)** in the worst case because the elements after the removed index may need to be shifted.

## 💾 Space Complexity

**O(n)** for storing the ArrayList elements.

## 🎯 Learning Outcome

After completing this program, I learned how to:

* Remove an element from an ArrayList.
* Use the `remove(index)` method.
* Validate an ArrayList index.
* Store and display the removed element.
* Understand how elements shift after removal.
* Understand the difference between `add()`, `set()`, and `remove()`.
* # Day 57 – Remove an Element by Value from ArrayList 🗑️

## 📌 Objective

The objective of this program is to remove a specific element from an ArrayList using its **value** instead of its index.

## 📂 File Name

`Day57_RemoveElementByValueArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day57_RemoveElementByValueArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("ArrayList before removal: " + numbers);

        System.out.print("Enter the element to remove: ");
        int target = sc.nextInt();

        if (numbers.remove(Integer.valueOf(target))) {
            System.out.println("Element " + target + " removed successfully.");
        } else {
            System.out.println("Element " + target + " not found.");
        }

        System.out.println("ArrayList after removal: " + numbers);

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 6
Enter 6 numbers:
10
20
30
40
50
60
ArrayList before removal: [10, 20, 30, 40, 50, 60]
Enter the element to remove: 30
Element 30 removed successfully.
ArrayList after removal: [10, 20, 40, 50, 60]
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic user input
* `add()` method
* `remove()` method
* `Integer.valueOf()` method
* Conditional statements
* `for` loop
* Boolean return values

## ⚙️ How It Works

1. Create an `ArrayList<Integer>` to store numbers.
2. Ask the user how many elements to enter.
3. Read and store all the elements.
4. Display the original ArrayList.
5. Ask the user which value to remove.
6. Use `Integer.valueOf(target)` to specify removal by value.
7. If the value exists, remove its first occurrence and display a success message.
8. If the value does not exist, display a not-found message.
9. Display the updated ArrayList.

## ⭐ Important Logic

```java
if (numbers.remove(Integer.valueOf(target))) {
    System.out.println("Element " + target + " removed successfully.");
} else {
    System.out.println("Element " + target + " not found.");
}
```

The `remove()` method returns:

* `true` if the specified value is found and removed.
* `false` if the value is not found.

**Important:** This program removes only the first occurrence of the specified value.

## 🔄 Difference Between Removing by Index and by Value

| Code                                   | Purpose                                         |
| -------------------------------------- | ----------------------------------------------- |
| `numbers.remove(2);`                   | Removes the element at index `2`.               |
| `numbers.remove(Integer.valueOf(30));` | Removes the first occurrence of the value `30`. |

Using `Integer.valueOf()` is important because `ArrayList<Integer>` has overloaded `remove()` methods for an index and an object.

## ⏱️ Time Complexity

**O(n)** in the worst case because Java may need to search the ArrayList for the value and shift elements after removal.

## 💾 Space Complexity

**O(n)** for storing the elements in the ArrayList.

## 🎯 Learning Outcome

After completing this program, I learned how to:

* Remove an element using its value.
* Understand the difference between index-based and value-based removal.
* Use `Integer.valueOf()` with an ArrayList.
* Check whether an element was successfully removed.
* Handle elements that are not present in the list.

## 🚀 365 Days of Java Challenge

**Day 57 / 365**
# Day 58 – Check if an Element Exists in ArrayList 🔍

## 📌 Objective

The objective of this program is to **check whether a specific element is present in an ArrayList** using the `contains()` method.

## 📂 File Name

`Day58_CheckElementArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day58_CheckElementArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("ArrayList: " + numbers);

        System.out.print("Enter the element to check: ");
        int target = sc.nextInt();

        if (numbers.contains(target)) {
            System.out.println("Element " + target + " is present in the ArrayList.");
        } else {
            System.out.println("Element " + target + " is not present in the ArrayList.");
        }

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10
20
30
40
50
ArrayList: [10, 20, 30, 40, 50]
Enter the element to check: 30
Element 30 is present in the ArrayList.
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic user input
* `add()` method
* `contains()` method
* `for` loop
* Conditional statements
* Boolean values

## ⚙️ How It Works

1. Create an `ArrayList<Integer>`.
2. Ask the user for the number of elements.
3. Store the elements in the ArrayList.
4. Display the ArrayList.
5. Ask the user for the element to check.
6. Use the `contains()` method to check whether the element exists.
7. If `contains()` returns `true`, display that the element is present.
8. Otherwise, display that the element is not present.

## ⭐ Important Logic

```java
if (numbers.contains(target)) {
    System.out.println("Element " + target + " is present in the ArrayList.");
}
```

The `contains()` method returns a boolean value:

```text
true  → Element exists
false → Element does not exist
```

### Example

```java
numbers.contains(30);
```

For:

```text
[10, 20, 30, 40, 50]
```

The result is:

```text
true
```

## 🔄 Difference Between `contains()` and `indexOf()`

| Method              | Purpose                             | Return Value     |
| ------------------- | ----------------------------------- | ---------------- |
| `contains(element)` | Checks whether an element exists    | `true` / `false` |
| `indexOf(element)`  | Finds the first index of an element | Index / `-1`     |

Example:

```java
numbers.contains(30);
```

Output:

```text
true
```

```java
numbers.indexOf(30);
```

Output:

```text
2
```

## ⏱️ Time Complexity

**O(n)** in the worst case because the ArrayList may need to be searched from beginning to end.

## 💾 Space Complexity

**O(n)** for storing the elements in the ArrayList.

The `contains()` operation itself uses **O(1)** auxiliary space.

## 🎯 Learning Outcome

After completing this program, I learned how to:

* Check whether an element exists in an ArrayList.
* Use the `contains()` method.
* Work with boolean results.
* Use conditional statements with collection methods.
* Understand the difference between `contains()` and `indexOf()`.

## 🚀 365 Days of Java Challenge

**Day 58 / 365**
# Day 59 – Find First Index of an Element in ArrayList 🔎

## 📌 Objective

The objective of this program is to **find the first index of a specific element in an ArrayList** using the `indexOf()` method.

## 📂 File Name

`Day59_FindIndexArrayList.java`

## 💻 Program

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day59_FindIndexArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("ArrayList: " + numbers);

        System.out.print("Enter the element to find: ");
        int target = sc.nextInt();

        int index = numbers.indexOf(target);

        if (index != -1) {
            System.out.println("First occurrence of " + target + " is at index: " + index);
        } else {
            System.out.println("Element " + target + " not found.");
        }

        sc.close();
    }
}
```

## 🖥️ Sample Output

```text
Enter number of elements: 7
Enter 7 numbers:
10
20
30
20
40
50
20
ArrayList: [10, 20, 30, 20, 40, 50, 20]
Enter the element to find: 20
First occurrence of 20 is at index: 1
```

## 🧠 Concepts Used

* ArrayList
* Scanner
* Dynamic user input
* `add()` method
* `indexOf()` method
* `size()` method
* `for` loop
* Conditional statements

## ⚙️ How It Works

1. Create an `ArrayList<Integer>`.
2. Ask the user for the number of elements.
3. Store the elements in the ArrayList.
4. Display the ArrayList.
5. Ask the user for the element to find.
6. Use the `indexOf()` method to search for the element.
7. If the element exists, display its first index.
8. If the element does not exist, `indexOf()` returns `-1`.

## ⭐ Important Logic

```java
int index = numbers.indexOf(target);
```

The `indexOf()` method returns the **index of the first occurrence** of the specified element.

For example:

```text
ArrayList: [10, 20, 30, 20, 40, 50, 20]
```

For:

```java
numbers.indexOf(20);
```

The result is:

```text
1
```

Although `20` also occurs at indexes `3` and `6`, `indexOf()` returns only the **first occurrence**.

## 🔍 When Element Is Not Found

If the element is not present:

```java
numbers.indexOf(100);
```

The result is:

```text
-1
```

Therefore, we use:

```java
if (index != -1)
```

to check whether the element was found.

## 🔄 Difference Between `contains()` and `indexOf()`

| Method              | Purpose                       | Return Value     |
| ------------------- | ----------------------------- | ---------------- |
| `contains(element)` | Checks whether element exists | `true` / `false` |
| `indexOf(element)`  | Finds first occurrence        | Index / `-1`     |

Example:

```java
numbers.contains(20);
```

Output:

```text
true
```

```java
numbers.indexOf(20);
```

Output:

```text
1
```

## ⏱️ Time Complexity

**O(n)** in the worst case because the ArrayList may need to be searched completely.

## 💾 Space Complexity

**O(n)** for storing the elements in the ArrayList.

The `indexOf()` operation itself uses **O(1)** auxiliary space.

## 🎯 Learning Outcome

After completing this program, I learned how to:

* Find the first occurrence of an element.
* Use the `indexOf()` method.
* Understand the `-1` return value.
* Work with ArrayList indexes.
* Understand the difference between `contains()` and `indexOf()`.

## 🚀 365 Days of Java Challenge

**Day 59 / 365**
# Day 60 - Find Last Index of an Element in ArrayList

## 📌 Objective
Write a Java program to find the **last occurrence (index)** of a given element in an `ArrayList` using the `lastIndexOf()` method.

## 💻 File Name
`Day60_LastIndexArrayList.java`

## 🧑‍💻 Java Code

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day60_LastIndexArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("ArrayList: " + numbers);

        System.out.print("Enter the element to find: ");
        int target = sc.nextInt();

        int index = numbers.lastIndexOf(target);

        if (index != -1) {
            System.out.println(
                "Last occurrence of " + target +
                " is at index: " + index
            );
        } else {
            System.out.println("Element " + target + " not found.");
        }

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter number of elements: 7
Enter 7 numbers:
10
20
30
20
40
50
20
ArrayList: [10, 20, 30, 20, 40, 50, 20]
Enter the element to find: 20
Last occurrence of 20 is at index: 6
```

## 🔍 How It Works

1. Import `ArrayList` and `Scanner`.
2. Create an empty `ArrayList` to store integers.
3. Read the number of elements from the user.
4. Use a `for` loop to add the elements to the list.
5. Read the target element to search for.
6. Use `lastIndexOf(target)` to find its last occurrence.
7. If the returned index is not `-1`, print the index.
8. Otherwise, display that the element was not found.

## 📝 Simple Line-by-Line Dry Run

**Input ArrayList:**

`[10, 20, 30, 20, 40, 50, 20]`

**Target element:** `20`

| Index | Element |
|---:|---:|
| 0 | 10 |
| 1 | 20 |
| 2 | 30 |
| 3 | 20 |
| 4 | 40 |
| 5 | 50 |
| 6 | 20 |

**Step 1:** The program stores all seven numbers in the `ArrayList`.

**Step 2:** The user enters `20` as the target element.

**Step 3:** The statement executes:

```java
int index = numbers.lastIndexOf(target);
```

Java searches for the last occurrence of `20` and returns index `6`.

**Step 4:** The condition is checked:

```java
if (index != -1)
```

Since `6 != -1` is true, the program prints the last occurrence's index.

**Final Output:**

```text
Last occurrence of 20 is at index: 6
```

## ⭐ Important Logic

```java
int index = numbers.lastIndexOf(target);
```

- `lastIndexOf()` returns the index of the last occurrence.
- If the element appears multiple times, it returns the last matching index.
- If the element is absent, it returns `-1`.
- ArrayList indexes start from `0`.

## 🔄 Difference Between `indexOf()` and `lastIndexOf()`

| Method | Purpose |
|---|---|
| `indexOf()` | Returns the first occurrence's index |
| `lastIndexOf()` | Returns the last occurrence's index |

For example, in `[10, 20, 30, 20]`, `indexOf(20)` returns `1`, while `lastIndexOf(20)` returns `3`.

## 🧠 Concepts Learned

- Java `ArrayList`
- User input using `Scanner`
- `lastIndexOf()` method
- Conditional statements
- ArrayList indexing
- Searching for duplicate elements

## ⏱️ Time and Space Complexity

- **Time Complexity:** O(n) — in the worst case, Java checks the list's elements to find the last occurrence.
- **Space Complexity:** O(n) — the list stores `n` elements.

## 🎯 Learning Outcome

Learned how to find the last occurrence of an element in an `ArrayList` using Java's built-in `lastIndexOf()` method.

## 📅 Challenge Progress

**Day 60 / 365 — 365 Days of Java Challenge**
# Day 61 - Count Elements Greater Than a Given Number

## 📌 Objective

Write a Java program to count how many elements in an `ArrayList` are greater than a given number entered by the user.

## 💻 File Name

`Day61_CountGreaterElements.java`

## 🧑‍💻 Java Code

```java
import java.util.ArrayList;
import java.util.Scanner;

public class Day61_CountGreaterElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.print("Enter the target number: ");
        int target = sc.nextInt();

        int count = 0;

        for (int num : numbers) {
            if (num > target) {
                count++;
            }
        }

        System.out.println("ArrayList: " + numbers);
        System.out.println(
            "Count of elements greater than " + target + ": " + count
        );

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10 25 30 15 40
Enter the target number: 20
ArrayList: [10, 25, 30, 15, 40]
Count of elements greater than 20: 3
```

## 🔍 How It Works

1. Import `ArrayList` and `Scanner`.
2. Create an empty `ArrayList` to store integers.
3. Read the number of elements from the user.
4. Use a `for` loop to add the numbers to the list.
5. Read the target number.
6. Initialize `count = 0`.
7. Visit each element using an enhanced `for` loop.
8. If an element is greater than the target, increase `count`.
9. Display the final count.

## 📝 Simple Line-by-Line Dry Run

**ArrayList:** `[10, 25, 30, 15, 40]`

**Target:** `20`

Initially:

```java
int count = 0;
```

The count starts at zero.

| Step | Element (`num`) | Condition (`num > 20`) | Count |
|---|---:|---|---:|
| 1 | 10 | False | 0 |
| 2 | 25 | True | 1 |
| 3 | 30 | True | 2 |
| 4 | 15 | False | 2 |
| 5 | 40 | True | 3 |

**Final result:** Three elements (`25`, `30`, and `40`) are greater than `20`.

Output:

```text
Count of elements greater than 20: 3
```

## ⭐ Important Logic

```java
for (int num : numbers) {
    if (num > target) {
        count++;
    }
}
```

- `for (int num : numbers)` visits every element in the ArrayList.
- `if (num > target)` checks whether the current element is greater than the target.
- `count++` increases the count by one whenever the condition is true.

## 🧠 Concepts Learned

- Java `ArrayList`
- User input using `Scanner`
- Enhanced `for` loop
- `if` condition
- Counter variable
- Comparison operators

## ⏱️ Time and Space Complexity

- **Time Complexity:** O(n), because each element is checked once.
- **Space Complexity:** O(n), because the ArrayList stores `n` elements.

## 🎯 Learning Outcome

Learned how to traverse an ArrayList, compare each element with a target number, and count elements that satisfy a condition.

## 📅 Challenge Progress

**Day 61 / 365 — 365 Days of Java Challenge**
# Day 62 - Find the Third Largest Element in an ArrayList

## 📌 Objective

Write a Java program to find the **third-largest distinct element** in an `ArrayList`.

Duplicate elements are counted only once.

## 💻 File Name

`Day62_ThirdLargestArrayList.java`

## 🧑‍💻 Java Code

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Day62_ThirdLargestArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n < 3) {
            System.out.println("Enter at least 3 elements.");
            sc.close();
            return;
        }

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        Collections.sort(numbers, Collections.reverseOrder());

        int distinctCount = 0;
        int previous = 0;
        boolean first = true;
        boolean found = false;

        for (int num : numbers) {
            if (first || num != previous) {
                distinctCount++;
                previous = num;
                first = false;
            }

            if (distinctCount == 3) {
                System.out.println("Third largest element: " + num);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println(
                "Third largest distinct element does not exist."
            );
        }

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter number of elements: 6
Enter 6 numbers:
10 40 20 50 30 40
Third largest element: 30
```

## 🔍 How It Works

1. Import `ArrayList`, `Collections`, and `Scanner`.
2. Read the number of elements.
3. Read the integers and store them in the ArrayList.
4. Sort the list in descending order using `Collections.sort()` and `Collections.reverseOrder()`.
5. Traverse the sorted list.
6. Count only distinct values, skipping duplicates.
7. When the distinct count reaches three, print that element.
8. If fewer than three distinct values exist, display a message.

## 📝 Simple Line-by-Line Dry Run

**Input:**

`[10, 40, 20, 50, 30, 40]`

**Step 1: Sort in descending order**

```text
[50, 40, 40, 30, 20, 10]
```

**Step 2: Initialize the variables**

```java
int distinctCount = 0;
int previous = 0;
boolean first = true;
boolean found = false;
```

- `distinctCount` tracks distinct values.
- `previous` stores the last counted value.
- `first` identifies the first element.
- `found` indicates whether the third-largest distinct value was found.

**Step 3: Traverse the sorted list**

| Element | Action | Distinct count |
|---:|---|---:|
| 50 | Count first distinct value | 1 |
| 40 | Count second distinct value | 2 |
| 40 | Duplicate, so skip | 2 |
| 30 | Count third distinct value | 3 |

**Step 4: Check the condition**

```java
if (distinctCount == 3)
```

The condition becomes true when the program reaches `30`.

**Step 5: Print the result**

```text
Third largest element: 30
```

## ⭐ Important Logic

```java
if (first || num != previous) {
    distinctCount++;
    previous = num;
    first = false;
}
```

This condition counts a number only when it is different from the previous counted number.

## 🧠 Concepts Learned

- Java `ArrayList`
- Sorting in descending order
- `Collections.reverseOrder()`
- Enhanced `for` loop
- Boolean variables
- Finding distinct elements
- Conditional statements

## ⏱️ Time and Space Complexity

- **Time Complexity:** O(n log n), because sorting takes O(n log n).
- **Space Complexity:** O(n) for storing the ArrayList; sorting may use additional implementation-dependent space.

## 🎯 Learning Outcome

Learned how to sort an ArrayList in descending order and find the third-largest distinct element while handling duplicates.

## 📅 Challenge Progress

**Day 62 / 365 — 365 Days of Java Challenge**
# Day 63 - Rotate an ArrayList to the Left

## 📌 Objective

Write a Java program to rotate the elements of an `ArrayList` to the left by a given number of positions.

## 💻 File Name

`Day63_LeftRotateArrayList.java`

## 🧑‍💻 Java Code

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Day63_LeftRotateArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter at least one element.");
            sc.close();
            return;
        }

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.print("Enter rotation positions: ");
        int k = sc.nextInt();

        k = ((k % n) + n) % n;

        Collections.rotate(numbers, -k);

        System.out.println("Rotated ArrayList: " + numbers);

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10 20 30 40 50
Enter rotation positions: 2
Rotated ArrayList: [30, 40, 50, 10, 20]
```

## 🔍 How It Works

1. Import `ArrayList`, `Collections`, and `Scanner`.
2. Read the number of elements.
3. Store the elements in an ArrayList.
4. Read the number of left-rotation positions.
5. Normalize the rotation count so it falls between `0` and `n - 1`.
6. Use `Collections.rotate(numbers, -k)` to rotate the list to the left.
7. Display the rotated list.

## 📝 Simple Line-by-Line Dry Run

**Original ArrayList:**

`[10, 20, 30, 40, 50]`

**Rotation positions:** `2`

### Step 1: Normalize the rotation count

```java
k = ((k % n) + n) % n;
```

Here, `k = 2` and `n = 5`.

`k = ((2 % 5) + 5) % 5 = 2`

Therefore, the rotation count remains `2`.

### Step 2: Rotate the ArrayList

```java
Collections.rotate(numbers, -k);
```

Since `k = 2`, Java executes `Collections.rotate(numbers, -2)`.

| Step | Operation | ArrayList |
|---|---|---|
| Initial | Original list | `[10, 20, 30, 40, 50]` |
| 1 | Move `10` to the end | `[20, 30, 40, 50, 10]` |
| 2 | Move `20` to the end | `[30, 40, 50, 10, 20]` |

### Final Output

```text
Rotated ArrayList: [30, 40, 50, 10, 20]
```

## ⭐ Important Logic

```java
Collections.rotate(numbers, -k);
```

- A negative rotation distance rotates elements to the left.
- A positive rotation distance rotates elements to the right.
- Rotating by the list size returns the list to its original order.

## 🧠 Concepts Learned

- Java `ArrayList`
- `Collections.rotate()`
- Left rotation
- Modulo operator (`%`)
- User input using `Scanner`
- List manipulation

## ⏱️ Time and Space Complexity

- **Time Complexity:** `O(n)` for rotating the list.
- **Auxiliary Space Complexity:** `O(1)` for the rotation operation, excluding the input list.

## 🎯 Learning Outcome

Learned how to rotate an ArrayList to the left using Java's built-in `Collections.rotate()` method.

## 📅 Challenge Progress

**Day 63 / 365 — 365 Days of Java Challenge**
# Day 64 - Rotate an ArrayList to the Right

## 📌 Objective

Write a Java program to rotate the elements of an `ArrayList` to the right by a given number of positions.

## 💻 File Name

`Day64_RightRotateArrayList.java`

## 🧑‍💻 Java Code

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Day64_RightRotateArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter at least one element.");
            sc.close();
            return;
        }

        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.print("Enter rotation positions: ");
        int k = sc.nextInt();

        k = ((k % n) + n) % n;

        Collections.rotate(numbers, k);

        System.out.println("Rotated ArrayList: " + numbers);

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10 20 30 40 50
Enter rotation positions: 2
Rotated ArrayList: [40, 50, 10, 20, 30]
```

## 🔍 How It Works

1. Import `ArrayList`, `Collections`, and `Scanner`.
2. Read the number of elements from the user.
3. Store the numbers in an ArrayList.
4. Read the number of right-rotation positions.
5. Normalize the rotation count using the modulo operator.
6. Use `Collections.rotate(numbers, k)` to rotate the list to the right.
7. Print the rotated ArrayList.

## 📝 Simple Line-by-Line Dry Run

**Original ArrayList:** `[10, 20, 30, 40, 50]`

**Rotation positions:** `2`

### Step 1: Normalize the rotation count

```java
k = ((k % n) + n) % n;
```

Here, `k = 2` and `n = 5`.

`k = ((2 % 5) + 5) % 5 = 2`

The rotation count remains `2`.

### Step 2: Rotate the ArrayList

```java
Collections.rotate(numbers, k);
```

Java executes `Collections.rotate(numbers, 2)`.

| Step | Operation | ArrayList |
|---|---|---|
| Initial | Original list | `[10, 20, 30, 40, 50]` |
| 1 | Move `50` to the beginning | `[50, 10, 20, 30, 40]` |
| 2 | Move `40` to the beginning | `[40, 50, 10, 20, 30]` |

### Final Output

```text
Rotated ArrayList: [40, 50, 10, 20, 30]
```

## ⭐ Important Logic

```java
Collections.rotate(numbers, k);
```

- A positive rotation distance rotates elements to the right.
- A negative rotation distance rotates elements to the left.
- Rotating by the list size returns the list to its original order.

## 🧠 Concepts Learned

- Java `ArrayList`
- `Collections.rotate()`
- Right rotation
- Modulo operator (`%`)
- Enhanced `for` loop concepts
- User input using `Scanner`

## ⏱️ Time and Space Complexity

- **Time Complexity:** `O(n)` for rotating the list.
- **Auxiliary Space Complexity:** `O(1)` for the rotation operation, excluding the input list.

## 🎯 Learning Outcome

Learned how to rotate an ArrayList to the right using Java's built-in `Collections.rotate()` method.

## 📅 Challenge Progress

**Day 64 / 365 — 365 Days of Java Challenge**
# Day 65 - Swap Two Elements in an ArrayList

## 📌 Objective
Write a Java program to swap two elements in an `ArrayList` using the `Collections.swap()` method.

## 💻 File Name
`Day65_SwapElementsArrayList.java`

## 🧑‍💻 Java Code

```java
import java.util.*;

public class Day65_SwapElementsArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter at least one element.");
            sc.close();
            return;
        }

        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        System.out.print("Enter two indexes to swap: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a >= 0 && a < n && b >= 0 && b < n) {
            Collections.swap(list, a, b);
            System.out.println("After swapping: " + list);
        } else {
            System.out.println("Invalid indexes!");
        }

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10 20 30 40 50
Enter two indexes to swap: 1 3
After swapping: [10, 40, 30, 20, 50]
```

## 🔍 How It Works

1. Import the required Java utility classes.
2. Create an empty `ArrayList`.
3. Read the number of elements.
4. Add the input numbers to the list.
5. Read the two indexes to swap.
6. Check whether both indexes are valid.
7. Use `Collections.swap()` to exchange the elements.
8. Display the updated ArrayList.

## 📝 Simple Line-by-Line Dry Run

**Original ArrayList:** `[10, 20, 30, 40, 50]`

**Indexes entered:** `1` and `3`

ArrayList indexes start from `0`.

| Index | Original Element | Element After Swapping |
|---:|---:|---:|
| 0 | 10 | 10 |
| 1 | 20 | 40 |
| 2 | 30 | 30 |
| 3 | 40 | 20 |
| 4 | 50 | 50 |

### Step 1: Read the indexes

```java
int a = sc.nextInt();
int b = sc.nextInt();
```

The user enters `1` and `3`.

### Step 2: Validate the indexes

```java
if (a >= 0 && a < n && b >= 0 && b < n)
```

Both indexes are within the valid range, so the condition is true.

### Step 3: Swap the elements

```java
Collections.swap(list, a, b);
```

The elements at indexes `1` and `3` are exchanged.

- Index `1`: `20` becomes `40`.
- Index `3`: `40` becomes `20`.

### Final Output

```text
After swapping: [10, 40, 30, 20, 50]
```

## ⭐ Important Logic

```java
Collections.swap(list, a, b);
```

- `list` is the ArrayList.
- `a` is the first index.
- `b` is the second index.
- `Collections.swap()` exchanges the elements at those positions.

## 🧠 Concepts Learned

- Java `ArrayList`
- `Collections.swap()`
- ArrayList indexing
- User input using `Scanner`
- Conditional statements
- Index validation

## ⏱️ Time and Space Complexity

- **Time Complexity:** `O(1)` for swapping two elements in an ArrayList.
- **Auxiliary Space Complexity:** `O(1)` for the swap operation, excluding the list used to store the input.

## 🎯 Learning Outcome

Learned how to swap two elements in an ArrayList using Java's built-in `Collections.swap()` method.

## 📅 Challenge Progress

**Day 65 / 365 — 365 Days of Java Challenge**
# Day 66 - Copy One ArrayList into Another

## 📌 Objective

Write a Java program to copy all elements from one `ArrayList` into another using Java.

## 💻 File Name

`Day66_CopyArrayList.java`

## 🧑‍💻 Java Code

```java
import java.util.*;

public class Day66_CopyArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list1 = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++)
            list1.add(sc.nextInt());

        ArrayList<Integer> list2 = new ArrayList<>(list1);

        System.out.println("Original ArrayList: " + list1);
        System.out.println("Copied ArrayList: " + list2);

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10 20 30 40 50
Original ArrayList: [10, 20, 30, 40, 50]
Copied ArrayList: [10, 20, 30, 40, 50]
```

## 🔍 How It Works

1. Import the required Java utility classes.
2. Create an empty `ArrayList` named `list1`.
3. Read the number of elements from the user.
4. Add the input numbers to `list1`.
5. Create `list2` using `new ArrayList<>(list1)`.
6. Display the original and copied lists.

## 📝 Simple Line-by-Line Dry Run

**Input elements:** `10 20 30 40 50`

### Step 1: Create the first ArrayList

```java
ArrayList<Integer> list1 = new ArrayList<>();
```

Initially, `list1` is empty.

**Result:** `[]`

### Step 2: Add the input elements

```java
for (int i = 0; i < n; i++)
    list1.add(sc.nextInt());
```

The user enters five numbers.

**Result:** `[10, 20, 30, 40, 50]`

### Step 3: Copy the ArrayList

```java
ArrayList<Integer> list2 = new ArrayList<>(list1);
```

Java creates a new ArrayList containing the elements of `list1`.

**Result:**
- `list1` = `[10, 20, 30, 40, 50]`
- `list2` = `[10, 20, 30, 40, 50]`

### Step 4: Print both lists

```java
System.out.println("Original ArrayList: " + list1);
System.out.println("Copied ArrayList: " + list2);
```

**Final Output:**

```text
Original ArrayList: [10, 20, 30, 40, 50]
Copied ArrayList: [10, 20, 30, 40, 50]
```

## ⭐ Important Logic

```java
ArrayList<Integer> list2 = new ArrayList<>(list1);
```

- `list1` is the original list.
- `list2` is a new list containing the same elements.
- Adding or removing elements in one list does not change the other list's structure.
- This is a **shallow copy**; if the lists contain mutable objects, those objects are shared between the lists.

## 🧠 Concepts Learned

- Java `ArrayList`
- Copying collections
- `ArrayList` constructors
- User input using `Scanner`
- Enhanced understanding of reference types

## ⏱️ Time and Space Complexity

- **Time Complexity:** `O(n)` because all elements are copied.
- **Auxiliary Space Complexity:** `O(n)` for the new ArrayList.

## 🎯 Learning Outcome

Learned how to copy an ArrayList into another using the `ArrayList` copy constructor.

## 📅 Challenge Progress

**Day 66 / 365 — 365 Days of Java Challenge**
# Day 67 - Convert an ArrayList to an Array

## 📌 Objective

Write a Java program to convert an `ArrayList` into a normal Java array using the `toArray()` method.

## 💻 File Name

`Day67_ArrayListToArray.java`

## 🧑‍💻 Java Code

```java
import java.util.*;

public class Day67_ArrayListToArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        Integer[] arr = list.toArray(new Integer[0]);

        System.out.println("ArrayList: " + list);
        System.out.println("Array: " + Arrays.toString(arr));

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter number of elements: 5
Enter 5 numbers:
10 20 30 40 50
ArrayList: [10, 20, 30, 40, 50]
Array: [10, 20, 30, 40, 50]
```

## 🔍 How It Works

1. Import the required Java utility classes.
2. Create an empty `ArrayList` named `list`.
3. Read the number of elements from the user.
4. Use a `for` loop to add the numbers to the ArrayList.
5. Convert the ArrayList into an `Integer` array using `toArray()`.
6. Display the ArrayList and the converted array.

## 📝 Simple Line-by-Line Dry Run

**Input elements:** `10 20 30 40 50`

### Step 1: Create an ArrayList

```java
ArrayList<Integer> list = new ArrayList<>();
```

Initially, the list is empty.

**Result:** `[]`

### Step 2: Add elements

```java
for (int i = 0; i < n; i++) {
    list.add(sc.nextInt());
}
```

The user enters five numbers.

**Result:** `[10, 20, 30, 40, 50]`

### Step 3: Convert the ArrayList into an array

```java
Integer[] arr = list.toArray(new Integer[0]);
```

The `toArray()` method creates an array containing the elements of the ArrayList.

**Result:**

```text
arr = [10, 20, 30, 40, 50]
```

### Step 4: Display the array

```java
System.out.println("Array: " + Arrays.toString(arr));
```

`Arrays.toString()` converts the array contents into a readable string.

**Final Output:**

```text
Array: [10, 20, 30, 40, 50]
```

## ⭐ Important Logic

```java
Integer[] arr = list.toArray(new Integer[0]);
```

- `toArray()` converts the ArrayList into an array.
- `Integer[]` represents an array of integer objects.
- `Arrays.toString(arr)` prints the array elements in a readable format.

**Remember:** `ArrayList` can grow or shrink dynamically, while an array has a fixed length after creation.

## 🧠 Concepts Learned

- Java `ArrayList`
- Java arrays
- `toArray()` method
- `Arrays.toString()` method
- User input using `Scanner`
- Collections and arrays

## ⏱️ Time and Space Complexity

- **Time Complexity:** `O(n)` because all elements are copied into the array.
- **Auxiliary Space Complexity:** `O(n)` for the resulting array.

## 🎯 Learning Outcome

Learned how to convert an ArrayList into a normal Java array using the `toArray()` method.

## 📅 Challenge Progress

**Day 67 / 365 — 365 Days of Java Challenge**
# Day 68: HashMap Basics in Java

## 📌 Aim
To learn how to create and use a `HashMap` in Java to store student IDs and names and search for a student using their ID.

## 🧠 What is a HashMap?
A `HashMap` is a Java collection that stores data as **key-value pairs**.

- **Key:** A unique identifier, such as a student ID.
- **Value:** The data associated with the key, such as a student name.
- Duplicate keys are not stored separately; adding an existing key updates its value.
- A `HashMap` does not guarantee the order of its entries.

## 💻 Program

**Filename:** `Day68_HashMapBasics.java`

```java
import java.util.*;

public class Day68_HashMapBasics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> students = new HashMap<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            students.put(id, name);
        }

        System.out.println("Student Details: " + students);

        System.out.print("Enter ID to search: ");
        int searchId = sc.nextInt();

        if (students.containsKey(searchId)) {
            System.out.println("Student Name: " + students.get(searchId));
        } else {
            System.out.println("Student not found.");
        }

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter number of students: 3
Enter student ID: 101
Enter student name: Ravi
Enter student ID: 102
Enter student name: Gayathri
Enter student ID: 103
Enter student name: Sita
Student Details: {101=Ravi, 102=Gayathri, 103=Sita}
Enter ID to search: 102
Student Name: Gayathri
```

**Note:** The order of student details may vary because `HashMap` does not guarantee insertion order.

## 🔍 Dry Run

Suppose the user enters three students.

| Step | Operation | HashMap Contents |
|---|---|---|
| 1 | Create an empty HashMap | `{}` |
| 2 | Add ID 101 with Ravi | `{101=Ravi}` |
| 3 | Add ID 102 with Gayathri | `{101=Ravi, 102=Gayathri}` |
| 4 | Add ID 103 with Sita | `{101=Ravi, 102=Gayathri, 103=Sita}` |
| 5 | Search for ID 102 | Key found |
| 6 | Retrieve the name | `Gayathri` |

**Final Output:**
```text
Student Name: Gayathri
```

## 🔑 Important HashMap Methods

| Method | Purpose |
|---|---|
| `put(key, value)` | Adds or updates a key-value pair |
| `get(key)` | Returns the value for a key |
| `containsKey(key)` | Checks whether a key exists |
| `remove(key)` | Removes an entry |
| `size()` | Returns the number of entries |

## ⏱️ Time and Space Complexity

- **Insertion:** O(1) average
- **Searching by key:** O(1) average
- **Space Complexity:** O(n), where `n` is the number of students

*Note: HashMap operations can take longer in certain collision scenarios.*

## ✅ Key Learnings

- Understood the concept of key-value pairs.
- Learned how to create and use a `HashMap`.
- Practiced adding student records using `put()`.
- Learned to search for a student using `containsKey()` and `get()`.
- Understood basic time and space complexity.

## 🚀 Challenge Completed

**Day 68 of my 365 Days of Java Challenge!**
# Day 70: Check Whether Two Strings Are Anagrams in Java

## 📌 Aim
To write a Java program to check whether two strings are anagrams.

## 🧠 What Is an Anagram?
An anagram is a word formed by rearranging the letters of another word. Both strings must contain the same characters with the same frequencies.

**Examples:**
- `listen` and `silent` — Anagrams
- `hello` and `world` — Not anagrams
- `race` and `care` — Anagrams

## 💻 Java Program

**Filename:** `Day70_CheckAnagrams.java`

Save only the Java code below in your `.java` file. Do not copy the Markdown code markers.

```java
import java.util.*;

public class Day70_CheckAnagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine().replaceAll("\\s+", "").toLowerCase();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine().replaceAll("\\s+", "").toLowerCase();

        if (s1.length() != s2.length()) {
            System.out.println("Strings are not anagrams.");
        } else {
            char[] a = s1.toCharArray();
            char[] b = s2.toCharArray();

            Arrays.sort(a);
            Arrays.sort(b);

            if (Arrays.equals(a, b)) {
                System.out.println("Strings are anagrams.");
            } else {
                System.out.println("Strings are not anagrams.");
            }
        }

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter first string: listen
Enter second string: silent
Strings are anagrams.
```

### Another Test Case

```text
Enter first string: hello
Enter second string: world
Strings are not anagrams.
```

## 🔍 Dry Run

**Input:**
- First string: `listen`
- Second string: `silent`

| Step | Operation | Result |
|---|---|---|
| 1 | Convert both strings to lowercase | `listen`, `silent` |
| 2 | Check their lengths | Both have 6 characters |
| 3 | Convert strings into character arrays | `['l','i','s','t','e','n']`, `['s','i','l','e','n','t']` |
| 4 | Sort both arrays | `eilnst`, `eilnst` |
| 5 | Compare the arrays | Equal |
| 6 | Print the result | Strings are anagrams. |

## ⚙️ How the Program Works

1. Read two strings from the user.
2. Remove whitespace and convert the strings to lowercase.
3. Check whether their lengths are equal.
4. Convert both strings into character arrays.
5. Sort both arrays using `Arrays.sort()`.
6. Compare the arrays using `Arrays.equals()`.
7. Display whether the strings are anagrams.

## 🔑 Important Methods

| Method | Purpose |
|---|---|
| `nextLine()` | Reads a complete line of input |
| `replaceAll("\\s+", "")` | Removes whitespace |
| `toLowerCase()` | Converts letters to lowercase |
| `toCharArray()` | Converts a string into a character array |
| `Arrays.sort()` | Sorts the array |
| `Arrays.equals()` | Compares two arrays |

## ⏱️ Time and Space Complexity

- **Time Complexity:** O(n log n), because sorting takes O(n log n).
- **Space Complexity:** O(n), because character arrays are created.

Here, `n` is the length of the strings.

## ✅ Key Learnings

- Learned how to check whether two strings are anagrams.
- Practiced string manipulation.
- Learned to sort character arrays.
- Used `Arrays.equals()` to compare arrays.
- Understood time and space complexity.

## 🚀 Challenge Completed!

**Day 70 of my 365 Days of Java Challenge!**
# Day 72: Reverse Each Word in a Sentence Using Java

## 📌 Aim
To write a Java program that reverses each word in a sentence without changing the order of the words.

## 🧠 Concept
The program uses `StringBuilder` to reverse each word individually.

**Example:**

Input:
`Java is easy`

Output:
`avaJ si ysae`

## 💻 Java Program

**Filename:** `Day72_ReverseEachWord.java`

```java
import java.util.*;

public class Day72_ReverseEachWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        for (String word : words) {
            System.out.print(new StringBuilder(word).reverse() + " ");
        }

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter a sentence: Java is easy
avaJ si ysae
```

## 🔍 Dry Run

**Input:** `Java is easy`

| Step | Original Word | Reversed Word |
|---|---|---|
| 1 | Java | avaJ |
| 2 | is | si |
| 3 | easy | ysae |

**Final Output:**
`avaJ si ysae`

## ⚙️ How the Program Works

1. Read a sentence from the user using `Scanner`.
2. Split the sentence into individual words using `split(" ")`.
3. Iterate through each word using an enhanced `for` loop.
4. Reverse each word using `StringBuilder(word).reverse()`.
5. Print each reversed word.

## 🔑 Important Methods

| Method | Purpose |
|---|---|
| `nextLine()` | Reads the complete sentence |
| `split(" ")` | Splits the sentence into words |
| `StringBuilder()` | Creates a mutable sequence of characters |
| `reverse()` | Reverses the characters |
| Enhanced `for` loop | Processes each word |

## ⏱️ Time and Space Complexity

- **Time Complexity:** O(n), where `n` is the total number of characters.
- **Space Complexity:** O(n), for storing the words and reversed strings.

## ✅ Key Learnings

- Learned how to split a sentence into words.
- Practiced using `StringBuilder`.
- Learned to reverse each word independently.
- Understood time and space complexity.

## 🚀 Challenge Completed!

**Day 72 of my 365 Days of Java Challenge!**
# Day 73: Find the First Non-Repeating Character in a String Using Java

## 📌 Aim
To write a Java program to find the first character that appears only once in a given string.

## 🧠 What Is a Non-Repeating Character?

A non-repeating character is a character that appears only once in a string.

**Example:**

Input: `programming`

Output: `p`

## 💻 Java Program

**Filename:** `Day73_FirstNonRepeatingCharacter.java`

```java
import java.util.*;

public class Day73_FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (str.indexOf(ch) == str.lastIndexOf(ch)) {
                System.out.println("First non-repeating character: " + ch);
                sc.close();
                return;
            }
        }

        System.out.println("No non-repeating character found.");

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter a string: programming
First non-repeating character: p
```

## 🔍 Dry Run

**Input:** `programming`

| Character | First Index | Last Index | Result |
|---|---:|---:|---|
| p | 0 | 0 | Non-repeating |
| r | 1 | 4 | Repeating |
| o | 2 | 2 | Non-repeating |

The program checks characters from left to right and stops when it finds `p`.

**Final Output:** `p`

## ⚙️ How the Program Works

1. Read a string from the user.
2. Convert the string into lowercase.
3. Use a `for` loop to visit each character.
4. Use `charAt(i)` to get the current character.
5. Use `indexOf(ch)` to find its first occurrence.
6. Use `lastIndexOf(ch)` to find its last occurrence.
7. If both positions are equal, the character appears only once.
8. Print the first non-repeating character.

## 🔑 Important Java Methods

| Method | Purpose |
|---|---|
| `nextLine()` | Reads a complete string |
| `toLowerCase()` | Converts the string to lowercase |
| `length()` | Returns the string length |
| `charAt(i)` | Returns the character at a position |
| `indexOf(ch)` | Finds the first occurrence |
| `lastIndexOf(ch)` | Finds the last occurrence |

## ⏱️ Time and Space Complexity

- **Time Complexity:** O(n²) in the worst case.
- **Auxiliary Space Complexity:** O(1).

Here, `n` represents the length of the string.

## ✅ Key Learnings

- Learned how to find non-repeating characters.
- Practiced string traversal using a `for` loop.
- Understood `indexOf()` and `lastIndexOf()`.
- Learned how to stop a loop using `return`.
- Understood time and space complexity.

## 🚀 Challenge Completed!

**Day 73 of my 365 Days of Java Challenge!**
# Day 74: Find Duplicate Characters in a String Using HashMap

## 📌 Aim
To write a Java program to find and display all duplicate characters in a given string using HashMap.

## 🧠 What Are Duplicate Characters?

Duplicate characters are characters that appear more than once in a string.

**Example:**

Input: `programming`

Output:
- r = 2
- g = 2
- m = 2

## 💻 Java Program

**Filename:** `Day74_DuplicateCharacters.java`

```java
import java.util.*;

public class Day74_DuplicateCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            if (ch != ' ') {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        System.out.println("Duplicate characters:");

        boolean found = false;

        for (char ch : map.keySet()) {
            if (map.get(ch) > 1) {
                System.out.println(ch + " = " + map.get(ch));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No duplicate characters found.");
        }

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter a string: programming
Duplicate characters:
r = 2
g = 2
m = 2
```

**Note:** The order of duplicate characters may vary because HashMap does not guarantee insertion order.

## 🔍 Dry Run

**Input:** `programming`

| Character | Frequency | Status |
|---|---:|---|
| p | 1 | Unique |
| r | 2 | Duplicate |
| o | 1 | Unique |
| g | 2 | Duplicate |
| a | 1 | Unique |
| m | 2 | Duplicate |
| i | 1 | Unique |
| n | 1 | Unique |

**Final Result:**

```text
r = 2
g = 2
m = 2
```

## ⚙️ How the Program Works

1. Read a string from the user.
2. Convert the string into lowercase.
3. Create a HashMap to store characters and their frequencies.
4. Convert the string into a character array using `toCharArray()`.
5. Count each character using `getOrDefault()`.
6. Store the character and its frequency in the HashMap.
7. Check whether the frequency is greater than 1.
8. Display all duplicate characters.

## 🔑 Important Java Methods

| Method | Purpose |
|---|---|
| `toLowerCase()` | Converts the string into lowercase |
| `toCharArray()` | Converts a string into a character array |
| `put()` | Inserts or updates a key-value pair |
| `getOrDefault()` | Returns the existing value or a default value |
| `keySet()` | Returns all keys from the HashMap |
| `get()` | Retrieves the value associated with a key |

## ⏱️ Time and Space Complexity

- **Time Complexity:** O(n) average.
- **Space Complexity:** O(k), where k is the number of distinct characters.

Here:
- `n` = Total number of characters.
- `k` = Number of distinct characters.

## ✅ Key Learnings

- Learned how to identify duplicate characters.
- Practiced using HashMap.
- Understood character frequency counting.
- Learned the `getOrDefault()` method.
- Improved understanding of Java Collections.

## 🚀 Challenge Completed!

**Day 74 of my 365 Days of Java Challenge!**
# Day 75: Find the Most Frequent Character in a String Using HashMap

## 📌 Aim
To write a Java program to find the character that appears the maximum number of times in a given string using HashMap.

## 🧠 What Is the Most Frequent Character?

The most frequent character is the character that appears the highest number of times in a string.

**Example:**

Input: `programming`

Frequencies:
- p = 1
- r = 2
- o = 1
- g = 2
- a = 1
- m = 2
- i = 1
- n = 1

Maximum frequency = 2

Possible answers: `r`, `g`, or `m`.

## 💻 Java Program

**Filename:** `Day75_MostFrequentCharacter.java`

```java
import java.util.*;

public class Day75_MostFrequentCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            if (ch != ' ') {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        char maxChar = '\0';
        int maxCount = 0;

        for (char ch : map.keySet()) {
            if (map.get(ch) > maxCount) {
                maxCount = map.get(ch);
                maxChar = ch;
            }
        }

        if (maxCount > 0) {
            System.out.println("Most frequent character: " + maxChar);
            System.out.println("Frequency: " + maxCount);
        } else {
            System.out.println("No characters found.");
        }

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter a string: programming
Most frequent character: g
Frequency: 2
```

**Note:** The characters `r`, `g`, and `m` all occur twice. Since HashMap does not guarantee iteration order, any one of these tied characters may be displayed.

## 🔍 Dry Run

**Input:** `programming`

| Character | Frequency |
|---|---:|
| p | 1 |
| r | 2 |
| o | 1 |
| g | 2 |
| a | 1 |
| m | 2 |
| i | 1 |
| n | 1 |

**Maximum Frequency:** 2

**Possible Most Frequent Characters:** `r`, `g`, `m`.

## ⚙️ How the Program Works

1. Read a string from the user.
2. Convert the string into lowercase.
3. Create a HashMap to store characters and their frequencies.
4. Convert the string into a character array using `toCharArray()`.
5. Count each character using `getOrDefault()`.
6. Find the maximum frequency using a loop.
7. Store the character with the highest frequency.
8. Display the most frequent character and its frequency.

## 🔑 Important Java Methods

| Method | Purpose |
|---|---|
| `nextLine()` | Reads a complete string |
| `toLowerCase()` | Converts the string into lowercase |
| `toCharArray()` | Converts a string into a character array |
| `put()` | Inserts or updates a key-value pair |
| `getOrDefault()` | Returns the existing value or a default value |
| `keySet()` | Returns all keys from the HashMap |
| `get()` | Retrieves the value associated with a key |

## ⏱️ Time and Space Complexity

- **Time Complexity:** O(n) average.
- **Space Complexity:** O(k).

Where:
- `n` = Total number of characters.
- `k` = Number of distinct characters.

## ✅ Key Learnings

- Learned how to find the most frequent character.
- Practiced using HashMap.
- Understood character frequency counting.
- Learned how to find the maximum value.
- Improved understanding of Java Collections.

## 🚀 Challenge Completed!

**Day 75 of my 365 Days of Java Challenge!**
# Day 76: Sort Characters in a String by Frequency Using Java

## 📌 Aim
To write a Java program to sort characters in a string according to their frequency of occurrence using HashMap and ArrayList.

## 🧠 Concept

Sorting characters by frequency means arranging characters based on how many times they appear in a string.

- Characters with higher frequency appear first.
- If two characters have the same frequency, they are arranged alphabetically.

**Example:**

Input: `programming`

Output:
```text
g = 2
m = 2
r = 2
a = 1
i = 1
n = 1
o = 1
p = 1
```

## 💻 Java Program

**Filename:** `Day76_SortCharactersByFrequency.java`

```java
import java.util.*;

public class Day76_SortCharactersByFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            if (ch != ' ') {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        List<Character> chars = new ArrayList<>(map.keySet());

        chars.sort((a, b) -> {
            int result = map.get(b) - map.get(a);
            return result != 0 ? result : Character.compare(a, b);
        });

        System.out.println("Characters sorted by frequency:");

        for (char ch : chars) {
            System.out.println(ch + " = " + map.get(ch));
        }

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter a string: programming
Characters sorted by frequency:
g = 2
m = 2
r = 2
a = 1
i = 1
n = 1
o = 1
p = 1
```

## 🔍 Dry Run

**Input:** `programming`

### Step 1: Count character frequencies

| Character | Frequency |
|---|---:|
| p | 1 |
| r | 2 |
| o | 1 |
| g | 2 |
| a | 1 |
| m | 2 |
| i | 1 |
| n | 1 |

### Step 2: Sort by frequency

| Character | Frequency | Position |
|---|---:|---|
| g | 2 | 1 |
| m | 2 | 2 |
| r | 2 | 3 |
| a | 1 | 4 |
| i | 1 | 5 |
| n | 1 | 6 |
| o | 1 | 7 |
| p | 1 | 8 |

### Step 3: Final Output

```text
g = 2
m = 2
r = 2
a = 1
i = 1
n = 1
o = 1
p = 1
```

## ⚙️ How the Program Works

1. Read a string from the user.
2. Convert the string into lowercase.
3. Create a HashMap to store characters and their frequencies.
4. Use `toCharArray()` to access each character.
5. Count each character using `getOrDefault()`.
6. Store unique characters in an ArrayList.
7. Sort characters by descending frequency.
8. If frequencies are equal, arrange characters alphabetically.
9. Display the sorted characters and their frequencies.

## 🔑 Important Java Methods

| Method | Purpose |
|---|---|
| `toLowerCase()` | Converts the string into lowercase |
| `toCharArray()` | Converts a string into a character array |
| `getOrDefault()` | Returns the existing value or a default value |
| `keySet()` | Returns all keys from HashMap |
| `ArrayList` | Stores unique characters |
| `sort()` | Sorts the characters |
| `Character.compare()` | Compares two characters alphabetically |

## ⏱️ Time and Space Complexity

Let:
- `n` = Total number of characters.
- `k` = Number of distinct characters.

**Time Complexity:** O(n + k log k)

- Frequency counting: O(n) average.
- Sorting: O(k log k).

**Space Complexity:** O(k)

The HashMap and ArrayList store the distinct characters.

## ✅ Key Learnings

- Learned how to count character frequencies.
- Practiced using HashMap and ArrayList.
- Understood sorting using a custom comparator.
- Learned descending frequency sorting.
- Practiced alphabetical sorting when frequencies are equal.
- Improved understanding of Java Collections.

## 🚀 Challenge Completed!

**Day 76 of my 365 Days of Java Challenge!**
# Day 77: Find the First Repeated Character in a String Using Java

## 📌 Aim
To write a Java program to find the first repeated character in a string using `HashSet`.

## 🧠 What Is a Repeated Character?

A repeated character is a character that appears more than once in a string.

This program traverses the string from left to right and identifies the first character that appears again.

**Example:**

Input: `programming`

Output: `r`

## 💻 Java Program

**Filename:** `Day77_FirstRepeatedCharacter.java`

```java
import java.util.*;

public class Day77_FirstRepeatedCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        HashSet<Character> set = new HashSet<>();

        for (char ch : str.toCharArray()) {
            if (ch == ' ') {
                continue;
            }

            if (set.contains(ch)) {
                System.out.println("First repeated character: " + ch);
                sc.close();
                return;
            }

            set.add(ch);
        }

        System.out.println("No repeated character found.");

        sc.close();
    }
}
```

## ▶️ Sample Output

```text
Enter a string: programming
First repeated character: r
```

### Another Test Case

```text
Enter a string: abcde
No repeated character found.
```

## 🔍 Dry Run

**Input:** `programming`

| Step | Character | HashSet Before | Action |
|---|---|---|---|
| 1 | p | `{}` | Add p |
| 2 | r | `{p}` | Add r |
| 3 | o | `{p, r}` | Add o |
| 4 | g | `{p, r, o}` | Add g |
| 5 | r | `{p, r, o, g}` | Already exists — stop |

**Final Output:**

```text
First repeated character: r
```

## ⚙️ How the Program Works

1. Read a string from the user.
2. Convert the string to lowercase using `toLowerCase()`.
3. Create a `HashSet` to store visited characters.
4. Convert the string into a character array using `toCharArray()`.
5. Traverse the characters one by one.
6. Check whether the character already exists using `contains()`.
7. If it exists, print the first repeated character and stop.
8. Otherwise, add the character to the set using `add()`.

## 🔑 Important Java Methods

| Method | Purpose |
|---|---|
| `nextLine()` | Reads a complete line of input |
| `toLowerCase()` | Converts the string to lowercase |
| `toCharArray()` | Converts a string into a character array |
| `contains()` | Checks if an element exists in the HashSet |
| `add()` | Adds an element to the HashSet |

## ⏱️ Time and Space Complexity

Let `n` be the length of the string and `k` be the number of distinct characters.

- **Time Complexity:** O(n) average
- **Space Complexity:** O(k)

The HashSet provides average O(1) lookup and insertion.

## ✅ Key Learnings

- Learned how to find the first repeated character.
- Understood the concept of `HashSet`.
- Practiced traversing strings using enhanced `for` loops.
- Learned how to check duplicates using `contains()`.
- Understood how to use `add()` in HashSet.
- Improved understanding of time and space complexity.

## 🚀 Challenge Completed!

**Day 77 of my 365 Days of Java Challenge!**
# Day 78 - Remove Duplicate Characters from a String

## Program

**Remove Duplicate Characters from a String in Java**

### Objective

Write a Java program to remove duplicate characters from a string while preserving the original order of characters. Each character should appear only once in the final string.

### Code

```java
import java.util.*;

public class Day78_RemoveDuplicateCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        StringBuilder result = new StringBuilder();
        HashSet<Character> set = new HashSet<>();

        for (char ch : str.toCharArray()) {
            if (set.add(ch)) {
                result.append(ch);
            }
        }

        System.out.println("String after removing duplicates: " + result);

        sc.close();
    }
}
```

### Sample Output

```text
Enter a string: programming
String after removing duplicates: progamin
```

### Another Example

```text
Enter a string: banana
String after removing duplicates: ban
```

### How It Works

- `Scanner` takes the string input from the user.
- `HashSet` stores the characters that have already been encountered.
- `StringBuilder` stores the unique characters in their original order.
- `toCharArray()` converts the string into a character array.
- `set.add(ch)` returns `true` if the character is new and `false` if it already exists.
- Only new characters are appended to the result.
- Finally, the program prints the string without duplicates.

### Dry Run

Input: `programming`

| Character | Already Exists? | Result |
|---|---|---|
| p | No | p |
| r | No | pr |
| o | No | pro |
| g | No | prog |
| r | Yes | prog |
| a | No | proga |
| m | No | progam |
| m | Yes | progam |
| i | No | progami |
| n | No | progamin |
| g | Yes | progamin |

**Final Output:** `progamin`

### Time and Space Complexity

- **Time Complexity:** O(n) average
- **Space Complexity:** O(n)

### Key Learnings

- Removing duplicate characters from strings.
- Using `HashSet` for efficient duplicate detection.
- Using `StringBuilder` to construct strings efficiently.
- Preserving the original order of characters.

### Challenge Completed

Day 78 of my **365 Days of Java Challenge**.
# Day 79 - Count the Number of Words in a String

## Program

**Count the Number of Words in a String using Java**

### Objective

Write a Java program to count the total number of words in a sentence entered by the user. The program handles extra spaces and empty input.

### Code

```java
import java.util.Scanner;

public class Day79_CountWordsInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine().trim();

        int count = 0;

        if (!str.isEmpty()) {
            String[] words = str.split("\\s+");
            count = words.length;
        }

        System.out.println("Total number of words: " + count);

        sc.close();
    }
}
```

### Sample Output

```text
Enter a sentence: Java is easy to learn
Total number of words: 5
```

### Another Example

```text
Enter a sentence: I love programming
Total number of words: 3
```

### How It Works

- `Scanner` reads the sentence from the user.
- `trim()` removes leading and trailing spaces.
- `isEmpty()` checks whether the input is empty.
- `split("\\s+")` splits the sentence into words using one or more whitespace characters.
- `words.length` returns the total number of words.
- Finally, the program displays the word count.

### Dry Run

Input: `Java is easy to learn`

| Word | Count |
|---|---:|
| Java | 1 |
| is | 2 |
| easy | 3 |
| to | 4 |
| learn | 5 |

**Final Output:** `5 words`

### Time and Space Complexity

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

### Key Learnings

- Counting words in a sentence using Java.
- String manipulation using `trim()` and `split()`.
- Handling extra spaces in user input.
- Using string arrays and `length` to count words.

### Challenge Completed

Day 79 of my **365 Days of Java Challenge**.
# Day 80 - Count Vowels and Consonants in a String

## Program

**Count Vowels and Consonants in a String using Java**

### Objective

Write a Java program to count the total number of vowels and consonants in a string entered by the user.

### Code

```java
import java.util.Scanner;

public class Day80_CountVowelsAndConsonants {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        int vowels = 0, consonants = 0;

        for (char ch : str.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                if ("aeiou".indexOf(ch) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);

        sc.close();
    }
}
```

### Sample Output

```text
Enter a string: Hello World
Vowels: 3
Consonants: 7
```

### Another Example

```text
Enter a string: Java Programming
Vowels: 5
Consonants: 10
```

### How It Works

- `Scanner` reads the string from the user.
- `toLowerCase()` converts all characters into lowercase.
- `toCharArray()` converts the string into a character array.
- The program checks whether each character is an alphabet letter.
- `indexOf()` checks whether the character is a vowel.
- If it is a vowel, the vowel count increases.
- Otherwise, the consonant count increases.
- Finally, both counts are displayed.

### Dry Run

Input: `Hello`

| Character | Type | Vowels | Consonants |
|---|---|---:|---:|
| H | Consonant | 0 | 1 |
| e | Vowel | 1 | 1 |
| l | Consonant | 1 | 2 |
| l | Consonant | 1 | 3 |
| o | Vowel | 2 | 3 |

**Final Output:**
- Vowels = 2
- Consonants = 3

### Time and Space Complexity

- **Time Complexity:** O(n)
- **Space Complexity:** O(n), due to the character array.

### Key Learnings

- Counting vowels and consonants in Java.
- String manipulation using `toLowerCase()`.
- Converting strings into character arrays.
- Using `indexOf()` to identify vowels.
- Applying loops and conditional statements.

### Challenge Completed

Day 80 of my **365 Days of Java Challenge**.
# Day 81 - Check Whether a String Is a Palindrome

## Program

**Check Whether a String Is a Palindrome Using Java**

### Objective

Write a Java program to check whether a given string is a palindrome or not.

A palindrome is a word that reads the same forward and backward.

**Examples:** madam, level, radar, malayalam.

### Code

```java
import java.util.Scanner;

public class Day81_StringPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        String reverse = new StringBuilder(str).reverse().toString();

        if (str.equals(reverse)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }

        sc.close();
    }
}
```

### Sample Output

```text
Enter a string: madam
Palindrome
```

### Another Example

```text
Enter a string: hello
Not a Palindrome
```

### How It Works

- `Scanner` reads the string from the user.
- `toLowerCase()` converts the string into lowercase.
- `StringBuilder` creates a mutable string.
- `reverse()` reverses the given string.
- `toString()` converts the reversed result into a string.
- `equals()` compares the original string with the reversed string.
- If both are equal, the string is a palindrome; otherwise, it is not.

### Dry Run

Input: `madam`

| Original Character | Reverse Character |
|---|---|
| m | m |
| a | a |
| d | d |
| a | a |
| m | m |

Original String: `madam`

Reversed String: `madam`

Comparison: `madam.equals(madam)` → `true`

**Final Output:** `Palindrome`

### Time and Space Complexity

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

### Key Learnings

- Understanding palindrome strings.
- Reversing strings using `StringBuilder`.
- Using the `reverse()` method.
- Comparing strings using `equals()`.
- Applying conditional statements.

### Challenge Completed

Day 81 of my **365 Days of Java Challenge**.
# Day 82 - Reverse a String Without Using Built-in reverse() Method

## Program

**Reverse a String Without Using Built-in reverse() Method in Java**

### Objective

Write a Java program to reverse a given string without using the built-in `reverse()` method.

### Code

```java
import java.util.Scanner;

public class Day82_ReverseStringWithoutReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }

        System.out.println("Reversed string: " + reversed);

        sc.close();
    }
}
```

### Sample Output

```text
Enter a string: Java
Reversed string: avaJ
```

### Another Example

```text
Enter a string: Hello
Reversed string: olleH
```

### How It Works

- `Scanner` reads the string from the user.
- `length()` returns the total number of characters.
- The `for` loop starts from the last character.
- `charAt(i)` accesses each character using its index.
- Each character is appended to the `reversed` string.
- The loop continues until the first character is reached.
- Finally, the reversed string is displayed.

### Dry Run

Input: `JAVA`

| Iteration | Character | Reversed |
|---|---|---|
| 1 | A | A |
| 2 | V | AV |
| 3 | A | AVA |
| 4 | J | AVAJ |

**Final Output:** `AVAJ`

### Algorithm

1. Start the program.
2. Read a string from the user.
3. Initialize an empty string named `reversed`.
4. Start a loop from the last index.
5. Extract each character using `charAt(i)`.
6. Append each character to the reversed string.
7. Display the reversed string.
8. Stop the program.

### Time and Space Complexity

- **Time Complexity:** O(n²), because repeated string concatenation creates new strings.
- **Space Complexity:** O(n).

### Key Learnings

- Reversing a string using a loop.
- Accessing characters using `charAt()`.
- Understanding string indexing.
- Working with `length()`.
- Reversing strings without using the built-in `reverse()` method.

### Challenge Completed

Day 82 of my **365 Days of Java Challenge**.
# Day 83 - Find the Length of a String Without Using length() Method

## Program

**Find the Length of a String Without Using the length() Method in Java**

### Objective

Write a Java program to find the total number of characters in a string without using the built-in `length()` method.

### Code

```java
import java.util.Scanner;

public class Day83_FindStringLength {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int count = 0;

        for (char ch : str.toCharArray()) {
            count++;
        }

        System.out.println("Length of the string: " + count);

        sc.close();
    }
}
```

### Sample Output

```text
Enter a string: Java
Length of the string: 4
```

### Another Example

```text
Enter a string: Hello World
Length of the string: 11
```

### How It Works

- `Scanner` reads the string from the user.
- `toCharArray()` converts the string into a character array.
- A for-each loop visits every character.
- The `count` variable increases by one for each character.
- Finally, the program displays the total character count.

### Dry Run

Input: `JAVA`

| Character | Count |
|---|---:|
| J | 1 |
| A | 2 |
| V | 3 |
| A | 4 |

**Final Output:** `4`

### Algorithm

1. Start the program.
2. Read a string from the user.
3. Initialize `count = 0`.
4. Convert the string into a character array.
5. Traverse each character using a for-each loop.
6. Increment the count for every character.
7. Display the total number of characters.
8. Stop the program.

### Time and Space Complexity

- **Time Complexity:** O(n)
- **Space Complexity:** O(n), for the character array.

### Key Learnings

- Finding string length without using `length()`.
- Converting strings into character arrays.
- Using for-each loops.
- Understanding counter variables.
- Counting spaces as characters.

### Challenge Completed

Day 83 of my **365 Days of Java Challenge**.
# Day 84 - Count the Frequency of Each Character in a String

## Program

**Count the Frequency of Each Character in a String Using Java**

### Objective

Write a Java program to count how many times each character appears in a given string using `LinkedHashMap`.

### Code

```java
import java.util.*;

public class Day84_CharacterFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        HashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
            if (ch != ' ') {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        System.out.println("Character Frequencies:");

        for (char ch : map.keySet()) {
            System.out.println(ch + " : " + map.get(ch));
        }

        sc.close();
    }
}
```

### Sample Output

```text
Enter a string: programming

Character Frequencies:
p : 1
r : 2
o : 1
g : 2
a : 1
m : 2
i : 1
n : 1
```

### Another Example

```text
Enter a string: banana

Character Frequencies:
b : 1
a : 3
n : 2
```

### How It Works

- `Scanner` reads the string from the user.
- `toLowerCase()` converts all characters into lowercase.
- `LinkedHashMap` stores each character and its frequency while preserving insertion order.
- `toCharArray()` converts the string into a character array.
- `getOrDefault(ch, 0)` gets the existing frequency or returns zero if the character is new.
- `put()` updates the character frequency.
- `keySet()` retrieves all unique characters.
- Finally, the program displays each character with its frequency.

### Dry Run

Input: `banana`

| Character | Frequency |
|---|---:|
| b | 1 |
| a | 3 |
| n | 2 |

**Final Result:**

```text
b : 1
a : 3
n : 2
```

### Algorithm

1. Start the program.
2. Read a string from the user.
3. Convert the string into lowercase.
4. Create a `LinkedHashMap` to store characters and frequencies.
5. Traverse each character in the string.
6. Ignore spaces.
7. Update the frequency using `getOrDefault()`.
8. Display each character and its frequency.
9. Stop the program.

### Time and Space Complexity

- **Time Complexity:** O(n) average
- **Space Complexity:** O(k), where k is the number of distinct characters.

### Key Learnings

- Counting character frequencies in Java.
- Using `LinkedHashMap` to preserve insertion order.
- Understanding `getOrDefault()` and `put()`.
- Iterating through map keys using `keySet()`.
- Removing spaces from frequency counting.

### Challenge Completed

Day 84 of my **365 Days of Java Challenge**.

# Day 85 - Find the First Non-Repeating Character in a String

## Program

**Find the First Non-Repeating Character Using HashMap in Java**

### Objective

Write a Java program to find the first character in a string that appears only once using `LinkedHashMap`.

### Code

```java
import java.util.*;

public class Day85_FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
            if (ch != ' ') {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        boolean found = false;

        for (char ch : map.keySet()) {
            if (map.get(ch) == 1) {
                System.out.println("First non-repeating character: " + ch);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating character found.");
        }

        sc.close();
    }
}
```

### Sample Output

```text
Enter a string: programming
First non-repeating character: p
```

### Another Example

```text
Enter a string: aabbcc
No non-repeating character found.
```

### How It Works

- `Scanner` reads the string from the user.
- `toLowerCase()` converts the string into lowercase.
- `LinkedHashMap` stores each character and its frequency in insertion order.
- `toCharArray()` converts the string into a character array.
- `getOrDefault()` retrieves the existing frequency or returns zero.
- `put()` updates the frequency of each character.
- `keySet()` retrieves all unique characters.
- The program checks which character has a frequency of 1.
- The first matching character is displayed.

### Dry Run

Input: `programming`

| Character | Frequency |
|---|---:|
| p | 1 |
| r | 2 |
| o | 1 |
| g | 2 |
| a | 1 |
| m | 2 |
| i | 1 |
| n | 1 |

The first character with frequency 1 is `p`.

**Final Output:** `p`

### Algorithm

1. Start the program.
2. Read a string from the user.
3. Convert the string into lowercase.
4. Create a `LinkedHashMap`.
5. Traverse each character in the string.
6. Count the frequency of every character.
7. Ignore spaces.
8. Traverse the map in insertion order.
9. Find the first character whose frequency is 1.
10. Display the result.
11. If no such character exists, display an appropriate message.

### Time and Space Complexity

- **Time Complexity:** O(n) average
- **Space Complexity:** O(k), where k is the number of distinct characters.

### Key Learnings

- Finding the first non-repeating character.
- Understanding character frequency counting.
- Using `LinkedHashMap` to maintain insertion order.
- Applying `getOrDefault()` and `keySet()`.
- Using Boolean variables and conditional statements.

### Challenge Completed

Day 85 of my **365 Days of Java Challenge**.
# Day 86 - Find the First Repeating Character in a String

## Program

**Find the First Repeating Character Using HashSet in Java**

### Objective

Write a Java program to find the first character that appears more than once in a given string using `HashSet`.

### Code

```java
import java.util.*;

public class Day86_FirstRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        HashSet<Character> set = new HashSet<>();

        for (char ch : str.toCharArray()) {
            if (ch == ' ') {
                continue;
            }

            if (!set.add(ch)) {
                System.out.println("First repeating character: " + ch);
                sc.close();
                return;
            }
        }

        System.out.println("No repeating character found.");

        sc.close();
    }
}
```

### Sample Output

```text
Enter a string: programming
First repeating character: r
```

### Another Example

```text
Enter a string: abcde
No repeating character found.
```

### How It Works

- `Scanner` reads the string from the user.
- `toLowerCase()` converts the string into lowercase.
- `HashSet` stores the characters that have already been visited.
- `toCharArray()` converts the string into a character array.
- `set.add(ch)` returns `true` if the character is new.
- If `set.add(ch)` returns `false`, the character already exists in the set.
- The program prints the first repeating character and stops.
- If no repeated character exists, it displays an appropriate message.

### Dry Run

Input: `programming`

| Character | Already Exists? | Result |
|---|---|---|
| p | No | Add p |
| r | No | Add r |
| o | No | Add o |
| g | No | Add g |
| r | Yes | Repeating character found |

**Final Output:** `r`

### Algorithm

1. Start the program.
2. Read a string from the user.
3. Convert the string into lowercase.
4. Create an empty `HashSet`.
5. Traverse each character in the string.
6. Ignore spaces.
7. Check whether the character is already present using `add()`.
8. If the character already exists, print it and stop.
9. Otherwise, continue checking the remaining characters.
10. If no repeated character is found, display a message.
11. Stop the program.

### Time and Space Complexity

- **Time Complexity:** O(n) average
- **Space Complexity:** O(k), where k is the number of distinct characters.

### Key Learnings

- Finding the first repeating character in a string.
- Using `HashSet` for duplicate detection.
- Understanding the `add()` method.
- Working with character arrays.
- Applying loops and conditional statements.

### Challenge Completed

Day 86 of my **365 Days of Java Challenge**.
# Day 87 - Check Whether Two Strings Are Anagrams Using HashMap

## Program

**Check Whether Two Strings Are Anagrams Using HashMap in Java**

### Objective

Write a Java program to check whether two strings are anagrams using `HashMap`.

Anagrams are two strings that contain the same characters with the same frequency but in a different order.

**Example:** `listen` and `silent`.

### Code

```java
import java.util.*;

public class Day87_CheckAnagramsUsingHashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine().toLowerCase().replace(" ", "");

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine().toLowerCase().replace(" ", "");

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s1.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (char ch : s2.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) - 1);
        }

        boolean anagram = true;

        for (int count : map.values()) {
            if (count != 0) {
                anagram = false;
                break;
            }
        }

        if (anagram) {
            System.out.println("Strings are Anagrams.");
        } else {
            System.out.println("Strings are Not Anagrams.");
        }

        sc.close();
    }
}
```

### Sample Output

```text
Enter first string: listen
Enter second string: silent
Strings are Anagrams.
```

### Another Example

```text
Enter first string: hello
Enter second string: world
Strings are Not Anagrams.
```

### How It Works

- `Scanner` reads two strings from the user.
- `toLowerCase()` converts both strings into lowercase.
- `replace(" ", "")` removes spaces.
- `HashMap` stores the frequency of each character.
- The first loop increases the character frequency.
- The second loop decreases the character frequency.
- `getOrDefault()` retrieves the current frequency or returns zero.
- `values()` retrieves all frequency differences.
- If every frequency difference is zero, the strings are anagrams.

### Dry Run

Input:
- First string: `listen`
- Second string: `silent`

| Character | First String Count | Second String Count | Difference |
|---|---:|---:|---:|
| l | 1 | 1 | 0 |
| i | 1 | 1 | 0 |
| s | 1 | 1 | 0 |
| t | 1 | 1 | 0 |
| e | 1 | 1 | 0 |
| n | 1 | 1 | 0 |

All character frequency differences are zero.

**Final Output:** `Strings are Anagrams.`

### Algorithm

1. Start the program.
2. Read two strings from the user.
3. Convert both strings into lowercase.
4. Remove spaces from both strings.
5. Create a `HashMap` to store character frequencies.
6. Increase the frequency of each character in the first string.
7. Decrease the frequency of each character in the second string.
8. Check whether all frequency values are zero.
9. If all values are zero, print "Strings are Anagrams."
10. Otherwise, print "Strings are Not Anagrams."
11. Stop the program.

### Time and Space Complexity

- **Time Complexity:** O(n + m) average
- **Space Complexity:** O(k)

Where:
- n = length of the first string.
- m = length of the second string.
- k = number of distinct characters.

### Key Learnings

- Understanding anagram strings.
- Using `HashMap` for character frequency counting.
- Applying `getOrDefault()` to update frequencies.
- Using `values()` to check frequency differences.
- Comparing two strings efficiently.

### Challenge Completed

Day 87 of my **365 Days of Java Challenge**.
# Day 88 - Check Whether a String Contains Only Digits

## Program

**Check Whether a String Contains Only Digits Using Java**

### Objective

Write a Java program to check whether a given string contains only numeric digits (0–9) using a loop and conditional statements.

### Code

```java
import java.util.Scanner;

public class Day88_CheckOnlyDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        boolean isDigit = !str.isEmpty();

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) < '0' || str.charAt(i) > '9') {
                isDigit = false;
                break;
            }
        }

        if (isDigit) {
            System.out.println("String contains only digits.");
        } else {
            System.out.println("String does not contain only digits.");
        }

        sc.close();
    }
}
```

### Sample Output

```text
Enter a string: 123456
String contains only digits.
```

### Another Example

```text
Enter a string: Java123
String does not contain only digits.
```

### How It Works

- `Scanner` reads the string from the user.
- `isEmpty()` checks whether the input is empty.
- `length()` returns the number of characters.
- `charAt(i)` accesses each character.
- The program checks whether every character is between `'0'` and `'9'`.
- If any character is not a digit, `isDigit` becomes false.
- `break` stops the loop immediately.
- Finally, the program displays the result.

### Dry Run

Input: `12345`

| Character | Digit Check | Result |
|---|---|---|
| 1 | Yes | Continue |
| 2 | Yes | Continue |
| 3 | Yes | Continue |
| 4 | Yes | Continue |
| 5 | Yes | Continue |

**Final Output:** `String contains only digits.`

### Algorithm

1. Start the program.
2. Read a string from the user.
3. Initialize a Boolean variable `isDigit`.
4. Traverse each character using a for loop.
5. Check whether the character is between 0 and 9.
6. If any character is not a digit, set `isDigit` to false.
7. Stop the loop using `break`.
8. Display whether the string contains only digits.
9. Stop the program.

### Time and Space Complexity

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

Where n is the length of the input string.

### Key Learnings

- Checking numeric characters in Java.
- Using `charAt()` to access individual characters.
- Understanding Boolean variables.
- Applying conditional statements.
- Using `break` to stop a loop.
- Validating user input.

### Challenge Completed

Day 88 of my **365 Days of Java Challenge**.
# Day 89 – Count Letters, Digits and Special Characters in Java 🚀

## 📌 Objective
To write a Java program to count the number of letters, digits, and special characters in a given string.

## 💻 Program
**File Name:** `day89_CountDigitsLettersSpecialCharacters.java`

## 🧠 Concepts Used
- String handling
- Character class methods
- `Character.isLetter()`
- `Character.isDigit()`
- For loop
- If-else conditional statements
- Scanner class for user input

## ⚙️ Algorithm
1. Import the Scanner class.
2. Read a string from the user.
3. Initialize three counters: letters, digits, and special characters.
4. Traverse each character using a for loop.
5. Check whether the character is a letter using `Character.isLetter()`.
6. Check whether the character is a digit using `Character.isDigit()`.
7. If neither condition is true, increment the special character counter.
8. Display the total count of letters, digits, and special characters.

## 📥 Sample Input
```text
Enter a string: Gayathri123@Java!
```

## 📤 Sample Output
```text
Letters: 11
Digits: 3
Special Characters: 2
```

## 🔍 Explanation
For the input `Gayathri123@Java!`:
- Letters = 11
- Digits = 3
- Special Characters = 2 (`@` and `!`)

## 📚 What I Learned
- Learned how to traverse a string character by character.
- Understood the use of Java Character class methods.
- Practiced counting different character types.
- Improved string manipulation and logical thinking skills.

## 🎯 Daily Progress
Successfully completed **Day 89** of my 365 Days of Java Challenge!
# Day 90 – Check Whether Two Strings Are Rotations of Each Other 🚀

## 📌 Objective
To write a Java program to check whether one string is a rotation of another string.

## 💻 Program
**File Name:** `day90_CheckStringRotation.java`

## 🧠 Concepts Used
- String handling
- Scanner class
- String concatenation
- `length()` method
- `contains()` method
- If-else conditional statements

## ⚙️ Algorithm
1. Import the Scanner class.
2. Read two strings from the user.
3. Check whether both strings have equal lengths.
4. Concatenate the first string with itself.
5. Check whether the second string is present in the concatenated string using `contains()`.
6. If both conditions are true, print that the strings are rotations.
7. Otherwise, print that the strings are not rotations.

## 📥 Sample Input
```text
Enter first string: ABCD
Enter second string: CDAB
```

## 📤 Sample Output
```text
Strings are rotations
```

## 🔍 Explanation
- First String = `ABCD`
- Second String = `CDAB`
- Concatenated String = `ABCDABCD`
- Since `CDAB` is present in `ABCDABCD`, both strings are rotations of each other.

## 📚 What I Learned
- Learned how to check string rotations.
- Understood string concatenation.
- Practiced using the `contains()` method.
- Improved logical thinking and string manipulation skills.

## 🎯 Daily Progress
Successfully completed **Day 90** of my 365 Days of Java Challenge!
# Day 91 – First Non-Repeating Character in a String 🚀

## 📌 Objective
To write a Java program to find the first character that appears only once in a given string.

## 💻 Program
**File Name:** `day91_FirstNonRepeatingCharacter.java`

## 🧠 Concepts Used
- String handling
- Scanner class
- Nested for loops
- Character comparison
- If-else statements
- Boolean variables
- String `length()` and `charAt()` methods

## ⚙️ Algorithm
1. Import the Scanner class.
2. Read a string from the user.
3. Initialize a boolean variable `found` as false.
4. Use an outer for loop to access each character.
5. Use an inner for loop to count the frequency of each character.
6. If the frequency is equal to 1, print that character.
7. Set `found` to true and stop the loop.
8. If no non-repeating character is found, display an appropriate message.

## 📥 Sample Input
```text
Enter a string: programming
```

## 📤 Sample Output
```text
First non-repeating character: p
```

## 🔍 Explanation
For the input `programming`:
- `p` appears once.
- `r` appears twice.
- `o` appears once.
- The first non-repeating character is `p`.

## ⏱️ Time Complexity
**O(n²)** – Due to the use of nested for loops.

## 📚 What I Learned
- Learned how to find the first non-repeating character.
- Understood character frequency counting.
- Practiced nested loops and character comparison.
- Improved string manipulation and problem-solving skills.

## 🎯 Daily Progress
Successfully completed **Day 91** of my 365 Days of Java Challenge!
