
public class tokenPile {
    private nodeToken top;

    public tokenPile() {
        top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void toApile(TokenPrint token) {
        nodeToken novo = new nodeToken(token);
        novo.next = top;
        top = novo;
    }

    public TokenPrint deApilate() {
        if (isEmpty()) throw new IllegalStateException("The pile is empty");
        TokenPrint value = top.data;
        top = top.next;
        return value;
    }

    public void clean() {
        top = null;
    }

    @Override
    public String toString() {
        String res = "[top -> ";
        nodeToken aux = top;
        while (aux != null) {
            res += aux.data;
            aux = aux.next;
            if (aux != null) res += " | ";
        }
        res += "]";
        return res;
    }

    public void printAscii() {
        System.out.println("Pile");
        if (isEmpty()) {
            System.out.println("Empty pile");
        } else {
            nodeToken aux = top;
            while (aux != null) {
                System.out.println("| " + aux.data + " |");
                aux = aux.next;
            }
        }
        System.out.println("-------");
    }
}