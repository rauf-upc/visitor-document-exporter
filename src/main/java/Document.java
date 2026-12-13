import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class Document {
    private final List<DocumentElement> elements = new ArrayList<>();

    public void add(DocumentElement element) {
        elements.add(element);
    }

    public String export(DocumentVisitor visitor) {
        StringJoiner result = new StringJoiner(visitor.separator());
        for (DocumentElement element : elements) {
            String block = element.accept(visitor);
            if (!block.isEmpty()) {
                result.add(block);
            }
        }
        return result.toString();
    }
}
