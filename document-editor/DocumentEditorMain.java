
//this is a lld of document editor
import java.io.FileWriter;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

interface DocumentElement {
    public abstract String render();
}

class TextElement implements DocumentElement {
    private String text;

    public TextElement(String text) {
        this.text = text;
    }

    public String render() {
        return text;
    }
}

class NewLineElement implements DocumentElement {
    private String text;

    public String render() {
        return "\n";
    }
}

class ImageElement implements DocumentElement {
    private String imagePath;

    public ImageElement(String path) {
        this.imagePath = path;
    }

    public String render() {
        return imagePath;
    }

}

interface SavePersistant {
    public void save(String text);
}

class SaveToFile implements SavePersistant {
    @Override
    public void save(String data) {
        try {
            FileWriter outFile = new FileWriter("document.txt");
            outFile.write(data);
            outFile.close();
            System.out.println("Document saved to document.txt");
        } catch (IOException e) {
            System.out.println("Error: Unable to open file for writing.");
        }
    }
}

class SaveToDB implements SavePersistant {
    public void save(String text) {
        // db logic here
    }
}

class Document {
    private ArrayList<DocumentElement> documentElements = new ArrayList<>();

    public void addElement(DocumentElement element) {
        documentElements.add(element);
    }

    // Renders the document by concatenating the render output of all elements.
    public String render() {
        StringBuilder result = new StringBuilder();
        for (DocumentElement element : documentElements) {
            result.append(element.render());
        }
        return result.toString();
    }
}

class DocumentEditor {
    Document document;
    String renderDocument;
    private SavePersistant storage;

    public DocumentEditor() {
        document = new Document();
        renderDocument = "";
        storage = new SaveToFile();
    }

    public void addText(String text) {
        document.addElement(new TextElement(text));
    }

    public void addImage(String imagePath) {
        document.addElement(new ImageElement(imagePath));
    }

    // Adds a new line to the document.
    public void addNewLine() {
        document.addElement(new NewLineElement());
    }

    public String renderDocument() {
        if (renderDocument.isEmpty()) {
            renderDocument = document.render();
        }
        return renderDocument;
    }

    public void saveDocument() {
        storage.save(renderDocument());
    }
}

public class DocumentEditorMain {
    // this is the client;
    public static void main() {
        DocumentEditor documentEditor = new DocumentEditor();
        documentEditor.addText("My name is khan");
        documentEditor.addText("my name is khan");
        documentEditor.addNewLine();
        documentEditor.saveDocument();
    }
}
