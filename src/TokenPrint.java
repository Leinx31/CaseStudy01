public class TokenPrint {
    public static final String VARIABLE = "VARIABLE"; // variabe
    public static final String LITERAL = "LITERAL"; // "Strong"
    public static final String CONCAT = "CONCAT"; //+
    public static final String FORMAT = "FORMAT";

    private String type;
    private String value;

    // Constructor
    public TokenPrint(String tipoObj, String valorObj) {
        type = tipoObj;
        value = valorObj;
    }

    public String getType() {
        return type;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return type + "(" + value + ")";
    }
}
