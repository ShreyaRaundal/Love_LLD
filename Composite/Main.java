import java.util.ArrayList;
import java.util.List;

interface fileSystemItem{
    int getSize();
    void printItem();
    void delete();

}

class File implements fileSystemItem{
    private String name;
    private int size;

    public File(String name,int size){
        this.name=name;
        this.size=size;
    }

    public int getSize(){
        return size;
    }

    public void printItem(){
        System.out.println("the name of item is :"+name);
    }

    public void delete(){
        System.out.println("the delted item is: "+name);
    }

}

// import java.util.ArrayList;
class Folder implements fileSystemItem{
    private String name;
    private List<fileSystemItem> children=new ArrayList<>();


    public Folder(String name){
        this.name=name;
    }

    public void addItem(fileSystemItem item){
        children.add(item);
    }

    public void deleteItem(fileSystemItem item){
        children.remove(item);
    }

    @Override
    public int getSize() {
        int total=0;

        for(fileSystemItem item:children){
            total+=item.getSize();
        }
        return total;
    }

    @Override
    public void printItem() {
        for(fileSystemItem item:children){
            item.delete();
        }
        System.out.println(name);
    }

   @Override
public void delete() {

    for(fileSystemItem item : children){
        item.delete();
    }

    System.out.println("The deleted folder is: " + name);
    children.clear();
}
}

class Main{
    public static void main(String[]args){
        File f1=new File("resume.pdf", 100);
        File f2=new File("doc.txt",200);
        File f3=new File("notes.txt", 10);


        Folder shubham=new Folder("shub");
        Folder shreya =new Folder("shreya");
        shubham.addItem(f1);
        shubham.addItem(f2);

        shreya.addItem(f2);
        shreya.addItem(shubham);

        System.out.println( shreya.getSize()+"KB");
        System.out.println("\nStructure");
        shreya.printItem();

        System.out.println("deleted");
        shreya.delete();




    }
}