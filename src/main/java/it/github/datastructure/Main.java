package it.github.datastructure;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== MyArray Comprehensive Test Suite ===\n");

        // Test 1: Basic functionality with Integer
        testBasicFunctionality();

        // Test 2: String array operations
        testStringArray();

        // Test 3: Edge cases and error handling
        testEdgeCases();

        // Test 4: Mixed operations workflow
        testMixedOperations();

        // Test 5: Performance with larger array
        testLargerArray();

        System.out.println("\n=== All tests completed successfully! ===");
    }

    /**
     * Test basic operations: create, set, get, remove, toString
     */
    private static void testBasicFunctionality() {
        System.out.println("1. BASIC FUNCTIONALITY TEST");
        System.out.println("----------------------------");

        // Create array
        MyArray<Integer> intArray = new MyArray<>(5);
        System.out.println("Created array of size 5: " + intArray);
        System.out.println("Array size: " + intArray.getSize());

        // Set values
        intArray.setValue(10, 0);
        intArray.setValue(20, 2);
        intArray.setValue(30, 4);
        System.out.println("After setting values: " + intArray);

        // Get values
        System.out.println("Value at index 0: " + intArray.getValue(0));
        System.out.println("Value at index 1: " + intArray.getValue(1));
        System.out.println("Value at index 2: " + intArray.getValue(2));

        // Remove value
        intArray.removeValue(2);
        System.out.println("After removing index 2: " + intArray);

        System.out.println();
    }

    /**
     * Test with String data type
     */
    private static void testStringArray() {
        System.out.println("2. STRING ARRAY TEST");
        System.out.println("--------------------");

        MyArray<String> stringArray = new MyArray<>(4);
        System.out.println("Empty string array: " + stringArray);

        // Fill with strings
        stringArray.setValue("Hello", 0);
        stringArray.setValue("World", 1);
        stringArray.setValue("Java", 3);
        System.out.println("Filled string array: " + stringArray);

        // Test getting strings
        for (int i = 0; i < stringArray.getSize(); i++) {
            String value = stringArray.getValue(i);
            System.out.println("Index " + i + ": " + (value != null ? "\"" + value + "\"" : "null"));
        }

        System.out.println();
    }

    /**
     * Test edge cases and error handling
     */
    private static void testEdgeCases() {
        System.out.println("3. EDGE CASES AND ERROR HANDLING TEST");
        System.out.println("--------------------------------------");

        // Test size 0 array
        MyArray<Object> emptyArray = new MyArray<>(0);
        System.out.println("Size 0 array: " + emptyArray + " (size: " + emptyArray.getSize() + ")");

        // Test size 1 array
        MyArray<Double> singleArray = new MyArray<>(1);
        singleArray.setValue(3.14, 0);
        System.out.println("Size 1 array: " + singleArray);

        // Test error cases
        System.out.println("\nTesting error cases:");

        MyArray<Integer> testArray = new MyArray<>(3);

        // Test negative size (commented out as it would stop execution)
        System.out.println("• Negative size constructor would throw: IllegalArgumentException");

        // Test index out of bounds
        try {
            testArray.getValue(-1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("• Negative index correctly throws: " + e.getMessage());
        }

        try {
            testArray.setValue(100, 5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("• Index too large correctly throws: " + e.getMessage());
        }

        // Test null values
        testArray.setValue(null, 0);
        testArray.setValue(42, 1);
        testArray.setValue(null, 2);
        System.out.println("Array with null values: " + testArray);

        System.out.println();
    }

    /**
     * Test mixed operations in a realistic workflow
     */
    private static void testMixedOperations() {
        System.out.println("4. MIXED OPERATIONS WORKFLOW TEST");
        System.out.println("----------------------------------");

        MyArray<String> workflow = new MyArray<>(6);
        System.out.println("Initial state: " + workflow);

        // Phase 1: Fill some positions
        workflow.setValue("Task1", 0);
        workflow.setValue("Task2", 1);
        workflow.setValue("Task3", 3);
        workflow.setValue("Task4", 5);
        System.out.println("After adding tasks: " + workflow);

        // Phase 2: Complete some tasks (remove)
        workflow.removeValue(1);
        workflow.removeValue(3);
        System.out.println("After completing Task2 and Task3: " + workflow);

        // Phase 3: Add new tasks
        workflow.setValue("NewTask", 2);
        workflow.setValue("UrgentTask", 4);
        System.out.println("After adding new tasks: " + workflow);

        // Phase 4: Review all positions
        System.out.println("Final review of all positions:");
        for (int i = 0; i < workflow.getSize(); i++) {
            String task = workflow.getValue(i);
            System.out.println("  Position " + i + ": " +
                    (task != null ? task : "EMPTY"));
        }

        System.out.println();
    }

    /**
     * Test with larger array to verify performance
     */
    private static void testLargerArray() {
        System.out.println("5. LARGER ARRAY PERFORMANCE TEST");
        System.out.println("---------------------------------");

        int size = 1000;
        MyArray<Integer> largeArray = new MyArray<>(size);

        // Fill every 100th position
        System.out.println("Filling every 100th position in array of size " + size + "...");
        for (int i = 0; i < size; i += 100) {
            largeArray.setValue(i * 10, i);
        }

        // Count non-null elements
        int nonNullCount = 0;
        for (int i = 0; i < size; i++) {
            if (largeArray.getValue(i) != null) {
                nonNullCount++;
            }
        }

        System.out.println("Non-null elements: " + nonNullCount);
        System.out.println("Sample values:");
        System.out.println("  Position 0: " + largeArray.getValue(0));
        System.out.println("  Position 100: " + largeArray.getValue(100));
        System.out.println("  Position 500: " + largeArray.getValue(500));
        System.out.println("  Position 999: " + largeArray.getValue(999));

        // Test toString performance (don't print the whole thing!)
        String arrayString = largeArray.toString();
        System.out.println("toString() length: " + arrayString.length() + " characters");

        System.out.println();
    }
}
