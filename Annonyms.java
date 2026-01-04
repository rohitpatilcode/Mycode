abstract class Feno
{
	public abstract void mun();
}

interface Geno
{
	int add(int x, int y);
}

interface Jeno
{
	void  get(String s);
}

interface Demo
{
	 void fun();
}

interface Memo
{
	void gun();
}

class Annonyms
{
	public static void main(String args[])
	{
		//Annonymous class
		Feno obj2 = new Feno()
		{
			public  void mun()
			{
				System.out.println("Good night");
			}
		};
		obj2.mun();

		Demo obj = new Demo()
		{
			public void fun()
			{
				System.out.println("in fun");

			}
		};
		obj.fun();

		//lambda Expression
		Memo obj1= ()  -> System.out.println("Good Morning");  
		obj1.gun();

		Geno obj3 = (x, y) -> x+y;
		int result = obj3.add(5,7);
		System.out.println(result);

		Jeno obj4 = s -> System.out.println(s.length());
		obj4.get("Rohit");
		//last line annonymus class (lambda)

	}
}