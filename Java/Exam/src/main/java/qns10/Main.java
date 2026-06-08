package qns10;

@SuppressWarnings("serial")
class VoteException extends Exception{
	public VoteException(String s) {
		super(s);
	}
}


public class Main{
	void vote(int age) throws VoteException{
		if (age<18) {
			throw new VoteException("not eligible");
			
		} else {
			System.out.println(age + " is eligible");

		}
		
		
		
	}
	public static void main(String[] args) {
		Main main=new Main();
		try {
			main.vote(19);

		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
	}

}
