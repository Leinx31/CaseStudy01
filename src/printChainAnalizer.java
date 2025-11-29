import java.util.ArrayList;
import java.util.List;

public class printChainAnalizer {

    public static List<TokenPrint> tokenfy(String input) {
        List<TokenPrint> tokens = new ArrayList<>();
        int i = 0;
        int n = input.length();

        while (i < n) {
            char c = input.charAt(i);

            if (Character.isWhitespace(c)) {
                i++; continue;
            }

            if (c == '"') {
                int start = i;
                i++;
                boolean escaped = false;
                boolean closed = false;

                while (i < n) {
                    char actual = input.charAt(i);

                    if (escaped) {
                        escaped = false;
                        i++;
                        continue;
                    }

                    if (actual == '\\') {
                        escaped = true;
                        i++;
                        continue;
                    }

                    if (actual == '"') {
                        closed = true;
                        i++;
                        break;
                    }

                    i++;
                }

                if (!closed) {
                    throw new IllegalArgumentException("Part of chain not closed");
                }

                String value = input.substring(start, i);
                tokens.add(new TokenPrint(TokenPrint.LITERAL, value));
                continue;
            }

            if (c == '+') {
                tokens.add(new TokenPrint(TokenPrint.CONCAT, "+"));
                i++;
                continue;
            }

            if (c == '%') {
                if (i + 1 < n) {
                    char f = input.charAt(i + 1);
                    if (f == 's' || f == 'd' || f == 'f') {
                        String value = input.substring(i, i + 2);
                        tokens.add(new TokenPrint(TokenPrint.FORMAT, value));
                        i += 2;
                        continue;
                    }
                }
                throw new IllegalArgumentException("Invalid format" + i);
            }

            if (Character.isLetter(c) || c == '_') {
                int start = i;
                i++;
                while (i < n) {
                    char ch = input.charAt(i);
                    if (Character.isLetterOrDigit(ch) || ch == '_') {
                        i++;
                    } else {
                        break;
                    }
                }
                String valor = input.substring(start, i);
                tokens.add(new TokenPrint(TokenPrint.VARIABLE, valor));
                continue;
            }

            throw new IllegalArgumentException("char not valid '" + c + "' in position " + i);
        }

        return tokens;
    }

    public static boolean validate(List<TokenPrint> tokens, boolean stepByStep, boolean showAscii) {
        tokenPile pile = new tokenPile();
        boolean waitOperand = true;

        for (int i = 0; i < tokens.size(); i++) {
            TokenPrint t = tokens.get(i);

            if (waitOperand) {
                if (t.getType().equals(TokenPrint.LITERAL) ||
                        t.getType().equals(TokenPrint.VARIABLE) ||
                        t.getType().equals(TokenPrint.FORMAT)) {

                    pile.toApile(t);
                    waitOperand = false;

                    if (stepByStep) {
                        System.out.println("push(" + t + ") -> " + pile);
                        if (showAscii) pile.printAscii();
                    }
                } else {
                    System.out.println("anticipated variable in: " + i);
                    return false;
                }
            } else {
                if (t.getType().equals(TokenPrint.CONCAT)) {
                    pile.toApile(t);
                    waitOperand = true;

                    if (stepByStep) {
                        System.out.println("push(" + t + ") -> " + pile);
                        if (showAscii) pile.printAscii();
                    }
                } else {
                    System.out.println("missing + in " + i);
                    return false;
                }
            }
        }

        if (waitOperand) {
            System.out.println("chain ends with +, not possible");
            return false;
        }

        if (stepByStep) {
            System.out.println("valid estructure: " + pile);
            if (showAscii) pile.printAscii();
        }
        return true;
    }
}