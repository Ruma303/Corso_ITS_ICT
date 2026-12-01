package java2.oop.records;

record Person(String name, int age) { }

record Studente(String name, int age) implements Comparable<Person> {
	@Override
	public int compareTo(Person other) {
		return name.compareTo(other.name());
	}
}

public class TestRecord {
    public static void main(String[] args) {
        Person person = new Person("Alice", 30);

        // Accesso ai campi con metodi getter
        System.out.println("Name: " + person.name());
        System.out.println("Age: " + person.age());

        // Uso del metodo toString
        System.out.println(person);

        // Confronto tra record
        Person anotherPerson = new Person("Alice", 30);
        System.out.println("Equal: " + person.equals(anotherPerson));
    }
}