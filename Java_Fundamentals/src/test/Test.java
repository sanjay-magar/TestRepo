package test;

class Test { // instance variables
	int a = 10;
	int b = 20;

	static void add()// static method
	{
		Test t = new Test();
		System.out.println(t.a + t.b);
	}

	static void mul()// static method
	{
		Test t = new Test();
		System.out.println(t.a * t.b);
	}

	public static void main(String[] args) {
		Test.add(); // calling static method add()
		Test.mul(); // calling static method mul()
	}
};