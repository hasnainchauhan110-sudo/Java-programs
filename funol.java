class funol{
	public static void main(String args[]) {
		add(10,50);
		add(10,50,40);
		add(10,60.7f);
	}
	static void add(int a, int b){
		System.out.println("a + b = "+(a+b)); // function with argument 
	}
	static void add(int a, int b, int c){
		System.out.println("a + b + c = "+(a+b+c)); // function overloding with intiger
	}
	static void add(int a, float b){
		System.out.println("float a + b = " +(a+b));
	}
}