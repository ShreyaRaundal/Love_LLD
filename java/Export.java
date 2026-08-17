interface Export1 {
    public String generate();

}

class Pdf implements Export1 {

    public String generate() {
        return "Pdf";
    }

}

class HTML implements Export1 {
    public String generate() {
        return "HTML";
    }

}

interface Factory {
    public Export1 createFactory();

}

class Pdffactory implements Factory {
    public Export1 createFactory() {
        return new Pdf();
    }

}

class HTMLfactory implements Factory {
    public Export1 createFactory() {
        return new HTML();
    }

}

public class Export {
    public static void main(String[] args) {
        Factory f1 = new Pdffactory();
        Export1 pdf = f1.createFactory();
        System.out.println(pdf.generate());
        Factory f2 = new HTMLfactory();
        Export1 e2 = f2.createFactory();
        System.out.println(e2.generate());

    }
}