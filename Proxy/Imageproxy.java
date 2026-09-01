interface Image{
    void display();

}
class RealImage implements Image{
    private String filename;

    public RealImage(String filename){
        this.filename=filename;
        loadfromDisk();
    }

    public void loadfromDisk(){
        System.out.println("file Name:  " +filename);
    }

    public void display(){
        System.out.println("Displaying "+ filename);
    }


}

class ProxyImage implements Image{
    RealImage realImage;
    String fileName;

    public ProxyImage(String fileName){
        this.fileName=fileName;

    }

    @Override
    public void display() {
        if(realImage==null){
            realImage =new RealImage(fileName);
        }
        realImage.display();
    }
}
class Imageproxy{
    public static void main(String[] args) {
        Image i1=new ProxyImage("photo.jpg");
        i1.display();
        System.out.println();
        i1.display();
    }

}