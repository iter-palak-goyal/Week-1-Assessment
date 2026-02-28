package CompanyStaffRolesSystem;

//Developer Class
class Developer extends Employee {

 public Developer(String name, int id) {
     super(name, id);
 }

 @Override
 public void work() {
     System.out.println(getName() + " (ID " + getId() + ") is writing code");
 }
}
