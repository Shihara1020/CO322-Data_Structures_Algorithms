/**
 * Application: Check if parentheses, brackets, and braces are balanced
 * PRIORITY TASK - Complete this during lab session
 */
public class BalancedParentheses {
    
    /**
     * Check if parentheses are balanced in an expression
     * @param expression the string to check
     * @return true if balanced, false otherwise
     */
    public static boolean isBalanced(String expression) {
        Stack<Character> stack = new LinkedStack<>();


        // TODO: Complete this method
        // Algorithm:
        // 1. Loop through each character in expression
        for (int i=0; i<expression.length(); i++) {
            char c = expression.charAt(i);

            // 2. If character is opening bracket '(', '[', or '{'
            if (c == '(' || c == '{' || c == '[') {
                // Push it to stack
                stack.push(c);
            }
            // 3. If character is closing bracket ')', ']', or '}':
            else if (c == ')' || c == '}' || c == ']') {
                //  If stack is empty, return false (no matching opening)
                if (stack.isEmpty()) {
                    return false;
                }

                // Pop from stack and check if it matches using isMatchingPair()
                char top = stack.pop();
                if(!isMatchingPair(top, c)) {
                    // If doesn't match, return false
                    return false;
                }
            }
        }
        // 4. After loop: return true only if stack is empty
        return stack.isEmpty();
    }
    
    /**
     * Helper method to check if brackets match (PROVIDED)
     * @param open opening bracket
     * @param close closing bracket
     * @return true if they match, false otherwise
     */
    private static boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '[' && close == ']') ||
               (open == '{' && close == '}');
    }
    
    /**
     * Main method for testing
     */
    public static void main(String[] args) {
        // Test cases
        String[] testCases = {
            "()",           // true
            "{[()]}",       // true
            "({)}",         // false
            "((((",         // false
            "()[]{}",       // true
            "([)]",         // false
            "{[}]"          // false
        };
        
        System.out.println("Testing Balanced Parentheses:");
        for (String test : testCases) {
            boolean result = isBalanced(test);
            System.out.println("\"" + test + "\" -> " + result);
        }
    }
}
