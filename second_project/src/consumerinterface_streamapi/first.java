package consumerinterface_streamapi;

public class first {

	public static void main(String[] args) {
		consumer<String>cons=(t)->{
			System.out.println(t.toUpperCase());
		};
		cons.accept("abcd");
		}

	}
	interface consumer<T>
	{
		void accept(T t);
		
	




	}


