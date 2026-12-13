import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentTest {
    private final Document document = new Document();
    private final DocumentVisitor html = new HtmlExporter();
    private final DocumentVisitor markdown = new MarkdownExporter();

    private void assertExports(String expectedHtml, String expectedMarkdown) {
        assertEquals(expectedHtml, document.export(html));
        assertEquals(expectedMarkdown, document.export(markdown));
    }

    @Test
    void exportsHeadingLevelsOneAndSix() {
        document.add(new Heading("Title", 1));
        document.add(new Heading("Detail", 6));
        assertExports("<h1>Title</h1>\n<h6>Detail</h6>", "# Title\n\n###### Detail");
    }

    @Test
    void exportsParagraphExactly() {
        document.add(new Paragraph("A short paragraph."));
        assertExports("<p>A short paragraph.</p>", "A short paragraph.");
    }

    @Test
    void placesImageUrlAndAltTextCorrectly() {
        document.add(new Image("tree.png", "A tree"));
        assertExports("<img src=\"tree.png\" alt=\"A tree\">", "![A tree](tree.png)");
    }

    @Test
    void indentsListItemsAndPreservesOrder() {
        document.add(new BulletList(List.of("One", "Two")));
        assertExports("<ul>\n  <li>One</li>\n  <li>Two</li>\n</ul>", "- One\n- Two");
    }

    @Test
    void exportsEmptyList() {
        document.add(new BulletList(List.of()));
        assertExports("<ul>\n</ul>", "");
    }

    @Test
    void omitsEmptyMarkdownListsAtEveryPosition() {
        BulletList empty = new BulletList(List.of());
        document.add(empty);
        document.add(new Paragraph("First"));
        document.add(empty);
        document.add(new Paragraph("Last"));
        document.add(empty);
        assertEquals("First\n\nLast", document.export(markdown));
    }

    @Test
    void exportsCompleteExampleInInsertionOrder() {
        document.add(new Heading("Design Patterns", 1));
        document.add(new Paragraph("Design patterns provide reusable solutions."));
        document.add(new Heading("Available patterns", 2));
        document.add(new BulletList(List.of("Observer", "Visitor", "Strategy")));
        document.add(new Image("diagram.png", "Class diagram"));

        String expectedHtml = String.join("\n",
                "<h1>Design Patterns</h1>",
                "<p>Design patterns provide reusable solutions.</p>",
                "<h2>Available patterns</h2>",
                "<ul>",
                "  <li>Observer</li>",
                "  <li>Visitor</li>",
                "  <li>Strategy</li>",
                "</ul>",
                "<img src=\"diagram.png\" alt=\"Class diagram\">");
        String expectedMarkdown = String.join("\n\n",
                "# Design Patterns",
                "Design patterns provide reusable solutions.",
                "## Available patterns",
                "- Observer\n- Visitor\n- Strategy",
                "![Class diagram](diagram.png)");
        assertExports(expectedHtml, expectedMarkdown);
    }

    @Test
    void exportsEmptyDocument() {
        assertExports("", "");
    }

    @Test
    void reusesExportersWithoutAccumulatingContent() {
        document.add(new Heading("Title", 1));
        assertEquals("<h1>Title</h1>", document.export(html));
        assertEquals("<h1>Title</h1>", document.export(html));
        assertEquals("# Title", document.export(markdown));
        assertEquals("# Title", document.export(markdown));
    }

    @Test
    void alternatingFormatsPreservesTheDocument() {
        document.add(new Paragraph("Patterns"));
        document.add(new BulletList(List.of("Visitor")));
        String expectedHtml = "<p>Patterns</p>\n<ul>\n  <li>Visitor</li>\n</ul>";
        assertEquals(expectedHtml, document.export(html));
        assertEquals("Patterns\n\n- Visitor", document.export(markdown));
        assertEquals(expectedHtml, document.export(html));
    }
}
