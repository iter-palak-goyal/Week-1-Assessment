package CompanyStaffRolesSystem;

//Tester Class
class Tester extends Employee {

public Tester(String name, int id) {
   super(name, id);
}

@Override
public void work() {
   System.out.println(getName() + " (ID " + getId() + ") is testing software");
}
}
