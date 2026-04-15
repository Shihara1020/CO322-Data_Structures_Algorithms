/**
 * CO322 Lab 03: Linear Data Structures and ADTs
 * Test Suite for Stack and Queue Implementations
 * 
 * This file provides comprehensive test cases for your implementations.
 * Complete the queue tests following the pattern shown for stack tests.
 */

public class DataStructureTest {
    
    // Test counter for tracking
    private static int testsRun = 0;
    private static int testsPassed = 0;
    
    /**
     * Test Stack implementation with comprehensive test cases
     * @param stack Stack implementation to test
     */
    public static void testStack(Stack<Integer> stack) {
        System.out.println("\n===========================================");
        System.out.println("Testing: " + stack.getClass().getSimpleName());
        System.out.println("===========================================");
        
        try {
            // Test 1: Empty stack check
            testsRun++;
            if (stack.isEmpty() && stack.size() == 0) {
                System.out.println("✓ Test 1 PASSED: New stack is empty");
                testsPassed++;
            } else {
                System.out.println("✗ Test 1 FAILED: New stack should be empty");
            }
            
            // Test 2: Push elements and check size
            testsRun++;
            stack.push(10);
            stack.push(20);
            stack.push(30);
            if (stack.size() == 3 && !stack.isEmpty()) {
                System.out.println("✓ Test 2 PASSED: Push and size operations work correctly");
                testsPassed++;
            } else {
                System.out.println("✗ Test 2 FAILED: Size should be 3 after pushing 3 elements");
            }
            
            // Test 3: Peek operation
            testsRun++;
            Integer topElement = stack.peek();
            if (topElement == 30 && stack.size() == 3) {
                System.out.println("✓ Test 3 PASSED: Peek returns correct element without removing it");
                testsPassed++;
            } else {
                System.out.println("✗ Test 3 FAILED: Peek should return 30 and not change size");
            }
            
            // Test 4: Pop operations
            testsRun++;
            Integer popped1 = stack.pop();
            Integer popped2 = stack.pop();
            if (popped1 == 30 && popped2 == 20 && stack.size() == 1) {
                System.out.println("✓ Test 4 PASSED: Pop operations work correctly (LIFO order)");
                testsPassed++;
            } else {
                System.out.println("✗ Test 4 FAILED: Should pop 30, then 20, with size = 1 remaining");
            }
            
            // Test 5: Empty after all pops
            testsRun++;
            stack.pop(); // Remove last element
            if (stack.isEmpty() && stack.size() == 0) {
                System.out.println("✓ Test 5 PASSED: Stack becomes empty after removing all elements");
                testsPassed++;
            } else {
                System.out.println("✗ Test 5 FAILED: Stack should be empty");
            }
            
            // Test 6: Exception handling for empty stack
            testsRun++;
            boolean exceptionCaught = false;
            try {
                stack.pop(); // Should throw exception
            } catch (Exception e) {
                exceptionCaught = true;
            }
            if (exceptionCaught) {
                System.out.println("✓ Test 6 PASSED: Exception thrown when popping from empty stack");
                testsPassed++;
            } else {
                System.out.println("✗ Test 6 FAILED: Should throw exception when popping from empty stack");
            }
            
        } catch (Exception e) {
            System.out.println("✗ EXCEPTION during testing: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Test the HotPotato application
     */
    public static void testHotPotato() {
        System.out.println("\n===========================================");
        System.out.println("Testing: HotPotato Game");
        System.out.println("===========================================");
        
        try {
            // Test case 1
            testsRun++;
            String[] players1 = {"Alice", "Bob", "Charlie", "David", "Eve"};
            String winner1 = HotPotato.findWinner(players1, 7);
            if (winner1 != null && !winner1.isEmpty()) {
                System.out.println("✓ Test 1 PASSED: Hot Potato game completed");
                System.out.println("  Winner with 7 passes: " + winner1);
                testsPassed++;
            } else {
                System.out.println("✗ Test 1 FAILED: findWinner returned null or empty");
            }
            
            // Test case 2
            testsRun++;
            String[] players2 = {"Tom", "Jerry"};
            String winner2 = HotPotato.findWinner(players2, 1);
            if (winner2 != null && !winner2.isEmpty()) {
                System.out.println("✓ Test 2 PASSED: Two-player game works");
                System.out.println("  Winner with 1 pass: " + winner2);
                testsPassed++;
            } else {
                System.out.println("✗ Test 2 FAILED: Should handle two players");
            }
            
        } catch (Exception e) {
            System.out.println("✗ EXCEPTION during HotPotato test: " + e.getMessage());
            System.out.println("  Make sure you've completed the HotPotato.findWinner() method!");
        }
    }
    
    /**
     * Test the BalancedParentheses application
     */
    public static void testBalancedParentheses() {
        System.out.println("\n===========================================");
        System.out.println("Testing: Balanced Parentheses");
        System.out.println("===========================================");
        
        try {
            testsRun++;
            boolean test1 = BalancedParentheses.isBalanced("()");
            boolean test2 = BalancedParentheses.isBalanced("{[()]}");
            boolean test3 = !BalancedParentheses.isBalanced("({)}");
            boolean test4 = !BalancedParentheses.isBalanced("(((");
            
            if (test1 && test2 && test3 && test4) {
                System.out.println("✓ PASSED: All balanced parentheses tests");
                System.out.println("  \"()\" -> balanced");
                System.out.println("  \"{[()]}\" -> balanced");
                System.out.println("  \"({)}\" -> not balanced");
                System.out.println("  \"(((\" -> not balanced");
                testsPassed++;
            } else {
                System.out.println("✗ FAILED: Some test cases incorrect");
                System.out.println("  \"()\" expected: true, got: " + test1);
                System.out.println("  \"{[()]}\" expected: true, got: " + test2);
                System.out.println("  \"({)}\" expected: false, got: " + !test3);
                System.out.println("  \"(((\" expected: false, got: " + !test4);
            }
            
        } catch (Exception e) {
            System.out.println("✗ EXCEPTION during BalancedParentheses test: " + e.getMessage());
            System.out.println("  Make sure you've completed the BalancedParentheses.isBalanced() method!");
        }
    }
    
    /**
     * Print test summary
     */
    private static void printSummary() {
        System.out.println("\n===========================================");
        System.out.println("TEST SUMMARY");
        System.out.println("===========================================");
        System.out.println("Tests Run: " + testsRun);
        System.out.println("Tests Passed: " + testsPassed);
        System.out.println("Tests Failed: " + (testsRun - testsPassed));
        System.out.println("Pass Rate: " + (testsRun > 0 ? (testsPassed * 100 / testsRun) : 0) + "%");
        System.out.println("===========================================\n");
    }
    
    /**
     * Main method - Run all tests
     */
    public static void main(String[] args) {
        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║  CO322 Lab 01: Data Structures Test Suite       ║");
        System.out.println("╚═══════════════════════════════════════════════════╝");
        
        // Test Stack implementations
        System.out.println("\n>>> TESTING STACK IMPLEMENTATIONS <<<");
        testStack(new LinkedStack<>());
        testStack(new ArrayStack<>());
        
        // Test Applications
        System.out.println("\n>>> TESTING APPLICATIONS <<<");
        testBalancedParentheses();
        testHotPotato();
        
        // Print summary
        printSummary();
    }
}
