package DummyClassTest.Inter;
interface inter{
    void time();
    void friends();
    void study();
}
class childresn implements inter{
    @Override
    public void study() {
        System.out.println("study");
    }

    @Override
    public void friends() {
        System.out.println("friends not allowed");
    }

    @Override
    public void time() {
        System.out.println("before 10 pm");
    }
}
public class MyRuleBook {
    childresn c=new childresn();
}
