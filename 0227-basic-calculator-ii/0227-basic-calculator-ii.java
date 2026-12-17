class Solution {
    public int precedence(char ch)
    {
        if(ch=='/' || ch == '*') return 2;
        if(ch=='+' || ch=='-') return 1;

        return -1;
    }

    public int calculate(int a, int b, char op) {

        if(op == '+') return a + b;
        if(op == '-') return a - b;
        if(op == '*') return a * b;
        if(op == '/') return a / b;
        if(op == '%') return a % b;
        if(op == '^') return (int)Math.pow(a, b);

        return 0;
    }

    public int calculate(String s) {
        Stack<Integer> values = new Stack<>();
        Stack<Character> operators = new Stack<>();

        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(Character.isWhitespace(ch))
            {
                continue;
            }

            if(Character.isDigit(ch))
            {
                int num = 0;

                while(i < s.length() && Character.isDigit(s.charAt(i))) {

                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                }
                i--;
                values.push(num);
            }
            else //->operators
            {
                while(!operators.isEmpty() && (precedence(operators.peek()) >= precedence(ch)))
                {

                    int b = values.pop();
                    int a = values.pop();

                    char op = operators.pop();

                    values.push(calculate(a, b, op));
                }
                operators.push(ch);
            }
        } 

        while(!operators.isEmpty()) 
        {
            int b = values.pop();
            int a = values.pop();

            char op = operators.pop();

            values.push(calculate(a, b, op));
        }

        return values.pop();
    }
}