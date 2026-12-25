package mediatheque.service;

public class testParent {
    public final void displayParentTest() {
        System.out.println("This is a final method in the Parent class.");
    }

    /* derniere question de partie 2 

    i created a subclass of testParent called testChild and tried to override the final method displayParentTest() in the subclass
    package mediatheque.service;

    public class testChild extends testParent {

    @Override
    public void displayTestMsg(){
        System.out.println("This is an overridden method in the child class.");
    }
        these two errors were reported:
        Error: displayTestMsg() in testChild cannot override displayTestMsg() in testParentoverridden method is final
        Error: Cannot override the final method from testParent

        we conclude that overriding a final method is not allowed in java and the final keyword is used to prevent method overriding even though the method is inherited by the subclass
        we can enhirite from the parent class
    
    */
}
