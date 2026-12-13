# Visitor Pattern Document Exporter

The same ordered document can be exported as an HTML fragment or Markdown. Each call to `Document.export` returns a new string. Only `Main` prints the results.

## Run the example and tests

Use JDK 11 or later and Maven 3.9. Run these commands from the project directory.

```sh
mvn clean test
java -cp target/classes Main
```

The [JUnit 5 tests](src/test/java/DocumentTest.java) compare the returned strings directly, including list indentation, LF separators and the absence of a final newline. The example assumes valid heading levels from 1 to 6 and simple values that fit on one line and need no escaping.

## Visitor participants and double dispatch

`Document` holds an ordered list of elements. Each concrete element implements `DocumentElement` and passes itself to a `DocumentVisitor`. The two concrete visitors, `HtmlExporter` and `MarkdownExporter`, supply the formatting rules and the separator between blocks. Each export uses a local joiner, so the same visitor can be reused.

For example, when the document reaches an image, Java dispatches `element.accept(visitor)` to `Image.accept`. Inside that method, the compiler selects the `visit(Image)` overload because `this` has type `Image`. Java then dispatches the call to the actual visitor. The HTML visitor returns an image tag and the Markdown visitor returns image syntax. Together, these two calls implement double dispatch.

A new operation such as export to plain text can implement `DocumentVisitor` and define its own block separator and four visit methods. The existing document, elements and exporters already work through these interfaces. Adding an element type such as a table requires a new class implementing `DocumentElement`, a `visit(Table)` overload on the visitor interface and an implementation in every concrete visitor.

## UML class diagram

```mermaid
classDiagram
    direction TB
    class Document {
        -List~DocumentElement~ elements
        +add(DocumentElement element) void
        +export(DocumentVisitor visitor) String
    }
    class DocumentElement {
        <<interface>>
        +accept(DocumentVisitor visitor) String
    }
    class Heading {
        -String text
        -int level
        +Heading(String text, int level)
        +getText() String
        +getLevel() int
        +accept(DocumentVisitor visitor) String
    }
    class Paragraph {
        -String text
        +Paragraph(String text)
        +getText() String
        +accept(DocumentVisitor visitor) String
    }
    class Image {
        -String url
        -String altText
        +Image(String url, String altText)
        +getUrl() String
        +getAltText() String
        +accept(DocumentVisitor visitor) String
    }
    class BulletList {
        -List~String~ items
        +BulletList(List~String~ items)
        +getItems() List~String~
        +accept(DocumentVisitor visitor) String
    }
    class DocumentVisitor {
        <<interface>>
        +visit(Heading heading) String
        +visit(Paragraph paragraph) String
        +visit(Image image) String
        +visit(BulletList list) String
        +separator() String
    }
    class HtmlExporter
    class MarkdownExporter
    class Main {
        +main(String[] args) void$
    }
    Main ..> Document
    Main ..> HtmlExporter
    Main ..> MarkdownExporter
    Document --> "0..*" DocumentElement : stores in order
    Document ..> DocumentVisitor : export
    DocumentElement ..> DocumentVisitor : accept
    DocumentElement <|.. Heading
    DocumentElement <|.. Paragraph
    DocumentElement <|.. Image
    DocumentElement <|.. BulletList
    DocumentVisitor <|.. HtmlExporter
    DocumentVisitor <|.. MarkdownExporter
```
