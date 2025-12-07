package fileSystem;

public abstract class Component {

    protected String name;
    protected int level;

    protected Component (String name){
        this.name = name;
        level = 0;
    }

    protected abstract void print();
    public String tabs(){
        String tabs = "";
        for(int i = 0; i < level; i++){
            tabs += "\t";
        }
        return tabs;
    }

}
