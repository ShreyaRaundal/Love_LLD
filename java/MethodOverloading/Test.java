class Test{

    public static void test(int a){
        System.out.println("int version is called "+a);
    }

    public static void test(Integer a){
        System.out.println("Integer version is called "+a);
    }

    public static void main(String[] args){
        test(10);

        Integer x=20;
        test(x);

        int y=30;
        test(y);       

    }
    
}