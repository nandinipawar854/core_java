package copying;

public class h8 {

	public static void main(String[] args) {

		Department e1=new Department("HR");
		Employee one=new Employee("mahi","7700",e1);
		Employee two=new Employee(one);

		two.salary="90000";
		System.out.println("0ne:"+one.salary);
		System.out.println("two:"+two.salary);

		two.department.dept="It";
		System.out.println("one dep:"+one.department.dept);
		System.out.println("two dep:"+two.department.dept);

				
				
			}

		}
		class Employee{
			String name;
			
			String  salary;
			Department department;
			
			
			public Employee(String name, String salary,Department department) {
				this.name = name;
				
				this.salary = salary;
				this.department=department;
			}
			public Employee(Employee one) {
				this.name=one.name;
				this.salary=one.salary;
				this.department=new Department(one.department);
				
			}
			
		}
		class Department{
			String dept;

			public Department(String dept) {
				
				this.dept = dept;
			}
			public Department(Department department) {
				this.dept=department.dept;
			}
		}



	
		

		