public interface DocumentVisitor {
    String visit(Heading heading);
    String visit(Paragraph paragraph);
    String visit(Image image);
    String visit(BulletList list);
    String separator();
}
