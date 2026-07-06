import java.util.Stack;

public class ParenthesisChecker {
    public static boolean isBalanced(String s) {
        if (s == null) return true;
        Stack<Character> st = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                st.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (st.isEmpty()) return false;
                char open = st.pop();
                if (!matches(open, c)) return false;
            }
        }
        return st.isEmpty();
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')')
            || (open == '[' && close == ']')
            || (open == '{' && close == '}');
    }

    public static void main(String[] args) {
        String[] tests = {
            "()",
            "([])",
            "([)]",
            "{[()]}",
            "",
            "(",
            "())",
            "a+(b*c)-{d/e}",
            "[(])"
        };

        for (String t : tests) {
            System.out.printf("%s -> %b%n", t, isBalanced(t));
        }

        if (args.length > 0) {
            String input = String.join(" ", args);
            System.out.printf("Input from args: %s -> %b%n", input, isBalanced(input));
        }
    }
}