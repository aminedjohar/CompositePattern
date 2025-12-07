package fileSystem;

import java.util.ArrayList;
import java.util.List;

public class Folder extends Component{

    List<Component> components = new ArrayList<>();

    public Folder(String name) {
        super(name);
    }

    @Override
    public void print() {
        System.out.println("Folder " + name );
        for (Component component : components) {
            component.print();
        }
    }


    public Component addChile(Component component) {
        component.level = this.level+1;
        this.components.add(component);
        return component;
    }
}
