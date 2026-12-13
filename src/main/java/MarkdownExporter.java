import java.util.StringJoiner;

public class MarkdownExporter implements DocumentVisitor {
    @Override
    public String visit(Heading heading) {
        return "#".repeat(heading.getLevel()) + " " + heading.getText();
    }

    @Override
    public String visit(Paragraph paragraph) {
        return paragraph.getText();
    }

    @Override
    public String visit(Image image) {
        return "![" + image.getAltText() + "](" + image.getUrl() + ")";
    }

    @Override
    public String visit(BulletList list) {
        StringJoiner lines = new StringJoiner("\n");
        for (String item : list.getItems()) {
            lines.add("- " + item);
        }
        return lines.toString();
    }

    @Override
    public String separator() {
        return "\n\n";
    }
}
