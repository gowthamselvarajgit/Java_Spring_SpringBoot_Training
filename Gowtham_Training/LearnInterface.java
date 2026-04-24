interface Computer{
    void code();
}
class Laptop implements Computer{
    public void code() {
        System.out.println("Code, Compile, Run");
    }
}
class Desktop implements Computer{
    public void code() {
        System.out.println("Code, Compile, Run");
    }
}
class Developer{
    public void devApp(Computer computer){
        computer.code();
    }
}
public class LearnInterface {
    public static void main(String[] args) {
        Computer laptop = new Laptop();
        Computer desktop = new Desktop();

        Developer gowtham = new Developer();
        gowtham.devApp(laptop);
    }
}
