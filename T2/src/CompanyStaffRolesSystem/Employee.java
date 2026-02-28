package CompanyStaffRolesSystem;

//Employee Class (MUST be abstract)
abstract class Employee extends Person {

private int id;

public Employee(String name, int id) {
   super(name);
   this.id = id;
   System.out.println("Employee created");
}

public int getId() {
   return id;
}

// Abstract method to be overridden
public abstract void work();
}

