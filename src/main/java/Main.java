import java.util.List;

public class Main {
    public static void main(String[] args) {
        Document document = new Document();
        document.add(new Heading("Design Patterns", 1));
        document.add(new Paragraph("Design patterns provide reusable solutions."));
        document.add(new Heading("Available patterns", 2));
        document.add(new BulletList(List.of("Observer", "Visitor", "Strategy")));
        document.add(new Image("diagram.png", "Class diagram"));

        System.out.println("HTML");
        System.out.println(document.export(new HtmlExporter()));
        System.out.println();
        System.out.println("Markdown");
        System.out.println(document.export(new MarkdownExporter()));
    }
}
