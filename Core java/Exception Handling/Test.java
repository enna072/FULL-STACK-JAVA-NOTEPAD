public class Test{
	static void m4(){
		try{
		System.out.println(10/0);
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	static void m3(){
		m4();
		
		System.out.println("last of m3");
	}
	static void m2(){
		
			m3();
		
		System.out.println("last of m2");
	}
	static void m1(){
		m2();
		System.out.println("last of m4");
	}
	public static void main(String[] args){
		m1();
		System.out.println("last of main");
	}
	
}