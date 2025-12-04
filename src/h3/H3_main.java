package h3;

public class H3_main {
	public static void main(String[] args) {

		Mensch m;
		m = new Mensch();

		m.setName("Elsa");
		m.setGebJahr(2010);
		m.setAlter();



		System.out.println("Alter ist: " + m.getAlter());
		System.out.println("Geburtstagsjahr ist: " + m.getGebJahr());
		System.out.println("Name ist: " + m.getName());

	}


}

