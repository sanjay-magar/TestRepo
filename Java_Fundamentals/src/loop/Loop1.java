package loop;

public class Loop1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("New Pattern");
		pattern1();
		System.out.println("New Pattern");
		pattern2();
		System.out.println("New Pattern");
		pattern3();
		System.out.println("New Pattern");
		pattern4();
		System.out.println("New Pattern");
		pattern5();
		System.out.println("New Pattern");
		pattern6();
		System.out.println("New Pattern");
		pattern7();
		System.out.println("New Pattern");
		pattern8();
		System.out.println("New Pattern");
		pattern9();
	}
	public static void pattern1() {
		int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	public static void pattern2() {
		int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<i+1;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	public static void pattern3() {
		int n=5;
		for(int i=0;i<n;i++) {
			for(int j=5;j>i;j--) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	public static void pattern4() {
		int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<i+1;j++) {
				System.out.print(j+1+" ");
			}
			System.out.println();
		}
	}
	public static void pattern5() {
		int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<i+1;j++) {
				System.out.print(i+1+" ");
			}
			System.out.println();
		}
	}
	public static void pattern6() {
		int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	public static void pattern7() {
		int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i;j++) {
				System.out.print(j+1+" ");
			}
			System.out.println();
		}
	}
	public static void pattern8() {
		int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i;j++) {
				System.out.print("1 ");
			}
			System.out.println();
		}
	}
	public static void pattern9() {
		//trick: create a formula for space & * , and use in for loop
		int n=5;
		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i-1;j++) {
				System.out.print(" ");
			}
			for(int j=0;j<i*2+1;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
