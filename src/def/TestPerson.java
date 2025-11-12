package def;

public class TestPerson {

	public static void main(String[] args) {
		new Person("John", "Doe", 30, "Paris", new City("Paris", "France", 1000));
		new Person("Jane", "Doe", 30, "Toulouse", new City("Toulouse", "France"));
		new Person("Roger", "Rabbit", 30, "New York", new City("New York", "USA"));
		new Person("Moto", "Moto", 23, "Paris", new City("New York", "USA"));
		
		for (Person person : Person.persons) {
			if (person.getPob().FilterCountry("France") || person.getAdress().contains("Paris"))
				System.out.println(person);
		}
	}
}
