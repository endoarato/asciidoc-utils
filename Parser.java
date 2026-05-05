import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Parser {

    public static void main(String[] args) {
        System.out.println("Hello from Parser");
        ArrayList<Line> lines = new ArrayList<>();
        try (Scanner sc = new Scanner(new File("./event-message.adoc"))) {
            int lineNum = 0;
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.startsWith("=")) {
                    lines.add(new Line(LineType.HEADING, ++lineNum, line));
                } else if (line.startsWith("[")) {
                    lines.add(new Line(LineType.ANNOTATION, ++lineNum, line));
                } else if (line.isBlank()) {
                    lines.add(new Line(LineType.EMPTY, ++lineNum, line));
                } else {
                    lines.add(new Line(LineType.PARAGRAPH, ++lineNum, line));
                }
            }
        } catch (IOException e) {
            System.err.println("Error");
        }

        for (Line line : lines) {
            System.out.printf(
                "Line: %d (%s) -> %s\n",
                line.getNumber(),
                line.getType(),
                line.getContent()
            );
        }
    }
}
