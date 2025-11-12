package def;

public class TestCity {
	public static void main(String[] args) {
		new City("Toulouse", "France", 1000);
		new City("Pau", "France", 10);
		new City("New York", "United States of America", 1000);
		new City("Paris", 1000);
		
		for (City city : City.cities) {
			System.out.printf("[%-10s | %-25s | %6s]", city.getName(), city.getCountry(), city.getPopulation());
			System.out.println();
			city.Display();
		}
	}
}
