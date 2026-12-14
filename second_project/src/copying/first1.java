package copying;

public class first1 {

	public static void main(String[] args) {
		
		Department e1=new Department("HR");
		Employee1 one=new Employee1("mahi","7700",e1);
		Employee1 two=new Employee1(one);

		two.salary="90000";
		System.out.println("0ne:"+one.salary);
		System.out.println("two:"+two.salary);

		two.department.dept="It";
		System.out.println("one dep:"+one.department.dept);
		System.out.println("two dep:"+two.department.dept);

				
				
			}

		}
		class Employee1{
			String name;
			
			String  salary;
			Department department;
			
			
			public Employee1(String name, String salary,Department department) {
				this.name = name;
				
				this.salary = salary;
				this.department=department;
			}
			public Employee1(Employee1 one) {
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