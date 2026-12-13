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

![UML class diagram](diagram.png)

[View the report](docs/Visitor_Report.pdf) or [edit the LaTeX and TikZ source](docs/main.tex).
