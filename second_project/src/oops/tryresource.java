package oops;

public class tryresource {

	public static void main(String[] args) {
  I_calculator<String,String> i=new Demo();
   System.out.println(i.calc("abcdef","jsdhcui"));
	}

}
interface I_calculator<T,R>
{
	public R calc(T t1,T t2);
}
class Demo implements I_calculator<String,String>
{
	public String calc(String s ,String s2)
{
		return s+s2;
}
}

