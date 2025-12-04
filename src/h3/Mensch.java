package h3;

public class Mensch {

	public String name;
	public int gebJahr;
	public int alter;
	public int yearNow = 2025;

	public void setName(String newName) {
		name = newName;
	}

	public void setGebJahr(int newGebJahr) {
		gebJahr = newGebJahr;
	}

	public void setAlter() {
		alter = yearNow-gebJahr;
	}

	public String getName() {
		return name;
	}

	public int getGebJahr() {

		return gebJahr;

	}

	public int getAlter() {

		return alter;

	}



}
