import java.util.List;

public class BulletList implements DocumentElement {
    private final List<String> items;

    public BulletList(List<String> items) {
        this.items = List.copyOf(items);
    }

    public List<String> getItems() {
        return items;
    }

    @Override
    public String accept(DocumentVisitor visitor) {
        return visitor.visit(this);
    }
}
