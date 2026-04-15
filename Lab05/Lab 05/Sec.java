import java.util.*;

public class Sec {

    public static int evaluatePostfix(String expression) {
        Stack<Double> stack = new Stack<>();
        String[] tokens = expression.split(" ");

        for (String token : tokens) {

            if (!token.equals("+") && !token.equals("-") &&
                !token.equals("*") && !token.equals("/")) {

                stack.push(Double.parseDouble(token));

            } else {
                double b = stack.pop();
                double a = stack.pop();

                if (token.equals("+")) {
                    stack.push(a + b);
                } 
                else if (token.equals("-")) {
                    stack.push(a - b);
                } 
                else if (token.equals("*")) {
                    stack.push(a * b);
                } 
                else if (token.equals("/")) {
                    stack.push(a / b); 
                }
            }
        }

        return stack.pop().intValue();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < N; i++) {
            String expression = sc.nextLine();
            System.out.println(evaluatePostfix(expression));
        }

        sc.close();
    }
}
