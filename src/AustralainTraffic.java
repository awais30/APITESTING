
public class AustralainTraffic implements CentralTraffic{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		CentralTraffic m= new AustralainTraffic();
		
		m.greenGo();
		m.flashYellow();
		m.RedStop();
		

	}

	@Override
	public void greenGo() {
		// TODO Auto-generated method stub
		
		System.out.println("GO GREEN IMPLEMENTATION");
		
	}

	@Override
	public void RedStop() {
		// TODO Auto-generated method stub
		System.out.println("GO RED IMPLEMENTATION");
	}

	@Override
	public void flashYellow() {
		// TODO Auto-generated method stub
		
		System.out.println("GO YELLOW IMPLEMENTATION");
		
	}

}
