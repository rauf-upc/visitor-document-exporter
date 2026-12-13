public class Paragraph implements DocumentElement {
    private final String text;

    public Paragraph(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public String accept(DocumentVisitor visitor) {
        return visitor.visit(this);
    }
}
