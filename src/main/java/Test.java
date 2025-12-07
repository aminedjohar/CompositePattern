import fileSystem.Component;
import fileSystem.File;
import fileSystem.Folder;

import javax.swing.*;

public class Test {
    public static void main(String[] args) {
        Folder root = new Folder("Root");
        root.addChile(new File("pom.xml"));
        root.addChile(new File(".git"));
        root.addChile(new File(".github"));
       Folder src = (Folder) root.addChile(new Folder("src"));
       src.addChile(new Folder("sous src 1"));
       src.addChile(new File("README.md"));
       src.addChile(new Folder("Java"));
        root.print();

    }
}
