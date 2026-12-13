public class HtmlExporter implements DocumentVisitor {
    @Override
    public String visit(Heading heading) {
        String tag = "h" + heading.getLevel();
        return "<" + tag + ">" + heading.getText() + "</" + tag + ">";
    }

    @Override
    public String visit(Paragraph paragraph) {
        return "<p>" + paragraph.getText() + "</p>";
    }

    @Override
    public String visit(Image image) {
        return "<img src=\"" + image.getUrl() + "\" alt=\"" + image.getAltText() + "\">";
    }

    @Override
    public String visit(BulletList list) {
        StringBuilder html = new StringBuilder("<ul>\n");
        for (String item : list.getItems()) {
            html.append("  <li>").append(item).append("</li>\n");
        }
        return html.append("</ul>").toString();
    }

    @Override
    public String separator() {
        return "\n";
    }
}
