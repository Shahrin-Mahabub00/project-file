public class SimpleSum {
    class person{
        int age;
        String name;
 
        person(){
            //default constructor
        }
 
        public person(int age, String name) {
            this.age = age;
            this.name = name;
        }
        
        void setAge(int age){
            this.age = age;
        }
        void setName(String name){
            this.name = name;
        }
        int getAge(){
            return age;
        }
        String getName(){
            return name;
        }
 
    }
    class Manager extends person{
        int id;
        double salary;
 
        Manager(){
            //default constructor
        }
        Manager(int id, double salary, int age, String name){
            super(age, name);
            this.id = id;
            this.salary = salary;
        }
 
        void setId(int id){
            this.id = id;
        }
        void setSalary(double salary){
            this.salary = salary;
        }
        int getId(){
            return id;
        }
        double getSalary(){
            return salary;
        }
        double annualSalary(){
            return salary*12;
        }
        void taxAmount(){
            double tax = 0;
            if(salary <= 20000){
                tax = 0;
            }else if(salary > 20000 && salary <= 40000){
                tax = salary*0.05;
            }else if(salary > 40000 && salary <= 60000){
                tax = salary*0.1;
            }else if(salary > 60000){
                tax = salary*0.15;
            }
            System.out.println("Tax Amount: "+tax);
        }
        void display(){
            System.out.println("ID: "+id);
            System.out.println("Name: "+name);
            System.out.println("Age: "+age);
            System.out.println("Salary: "+salary);
            System.out.println("Annual Salary: "+annualSalary());
            taxAmount();
        }
    }
    public static void main(String[] args) {
        SimpleSum simpleSum = new SimpleSum();
        Manager manager = simpleSum.new Manager(1, 50000, 25, "John");
        manager.display();
    }
}
 