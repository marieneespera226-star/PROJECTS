// Java version of front.c (Section 4.2): a lexical analyzer
// for simple arithmetic expressions.
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class LexicalAnalyzer {
    // Character classes
    static final int LETTER = 0;
    static final int DIGIT = 1;
    static final int UNKNOWN = 99;
    static final int EOF = -1;

    // Token codes
    static final int INT_LIT = 10;
    static final int IDENT = 11;
    static final int ASSIGN_OP = 20;
    static final int ADD_OP = 21;
    static final int SUB_OP = 22;
    static final int MULT_OP = 23;
    static final int DIV_OP = 24;
    static final int LEFT_PAREN = 25;
    static final int RIGHT_PAREN = 26;

    private static final int MAX_LEXEME = 99;

    private final Reader in;
    private final StringBuilder lexeme = new StringBuilder();
    private int charClass;
    private int nextChar;
    private int nextToken;

    LexicalAnalyzer(Reader in) {
        this.in = in;
    }

    // lookup - finds the token for an operator or parenthesis
    private int lookup(int ch) {
        addChar();
        switch (ch) {
            case '(': nextToken = LEFT_PAREN;  break;
            case ')': nextToken = RIGHT_PAREN; break;
            case '+': nextToken = ADD_OP;      break;
            case '-': nextToken = SUB_OP;      break;
            case '*': nextToken = MULT_OP;     break;
            case '/': nextToken = DIV_OP;      break;
            default:  nextToken = EOF;         break;
        }
        return nextToken;
    }

    // addChar - adds nextChar to the lexeme
    private void addChar() {
        if (lexeme.length() < MAX_LEXEME) {
            lexeme.append((char) nextChar);
        } else {
            System.out.println("Error - lexeme is too long");
        }
    }

    // getChar - reads the next character and finds its class
    private void getChar() throws IOException {
        nextChar = in.read();
        if (nextChar == EOF) {
            charClass = EOF;
        } else if (isLetter(nextChar)) {
            charClass = LETTER;
        } else if (isDigit(nextChar)) {
            charClass = DIGIT;
        } else {
            charClass = UNKNOWN;
        }
    }

    // ASCII tests, matching C's isalpha and isdigit
    private static boolean isLetter(int c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    private static boolean isDigit(int c) {
        return c >= '0' && c <= '9';
    }

    // getNonBlank - skips whitespace
    private void getNonBlank() throws IOException {
        while (Character.isWhitespace(nextChar)) {
            getChar();
        }
    }

    // lex - gets the next token and prints it
    private int lex() throws IOException {
        lexeme.setLength(0);
        getNonBlank();

        switch (charClass) {
            case LETTER:    // identifiers
                addChar();
                getChar();
                while (charClass == LETTER || charClass == DIGIT) {
                    addChar();
                    getChar();
                }
                nextToken = IDENT;
                break;

            case DIGIT:     // integer literals
                addChar();
                getChar();
                while (charClass == DIGIT) {
                    addChar();
                    getChar();
                }
                nextToken = INT_LIT;
                break;

            case UNKNOWN:   // operators and parentheses
                lookup(nextChar);
                getChar();
                break;

            case EOF:
                nextToken = EOF;
                lexeme.append("EOF");
                break;
        }

        System.out.printf("Next token is: %d, Next lexeme is %s%n",
                nextToken, lexeme);
        return nextToken;
    }

    // run - processes the whole input
    void run() throws IOException {
        getChar();
        do {
            lex();
        } while (nextToken != EOF);
    }

    public static void main(String[] args) {
        Path file = Path.of(args.length > 0 ? args[0] : "front.in");
        try (BufferedReader reader =
                Files.newBufferedReader(file, StandardCharsets.ISO_8859_1)) {
            new LexicalAnalyzer(reader).run();
        } catch (IOException e) {
            System.out.println("ERROR - cannot open " + file);
        }
    }
}
