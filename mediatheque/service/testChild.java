package mediatheque.service;

public class testChild extends testParent {
    /* 

    @Override
    public void displayTestMsg(){
        System.out.println("This is an overridden method in the child class.");
    }
        */

    //Error: displayTestMsg() in testChild cannot override displayTestMsg() in testParent overridden method is final
    //mediatheque.​service.​testChild

    // even though we could inherite from the parent class, we could not override rhe method of the parent class because it is declared as final
    // final methods cannot be overridden by subclasses.

  
    
}
