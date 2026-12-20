
public class Monkey extends RescueAnimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	private String tailLength;
	private String height;
	private String bodyLength;
	private String species;
	
	public Monkey(String name, String species, String gender, String age,
				  String weight, String height, String bodyLength, String tailLength,
				  String acquisitionDate, String acquisitionCountry,
				  String trainingStatus, boolean reserved, String inServiceCountry) {
		
		setName(name);
		setAnimalType("Monkey");
		setGender(gender);
		setAge(age);
		setWeight(weight);
		setAcquisitionDate(acquisitionDate);
		setAcquisitionLocation(acquisitionCountry);
		setTrainingStatus(trainingStatus);
		setReserved(reserved);
		setInServiceCountry(inServiceCountry);
		
		this.species = species;
		this.height = height;
		this.bodyLength = bodyLength;
		this.tailLength = tailLength;
	}
	
	public String getTailLength() {
		return tailLength;
	}
	
	public void setTailLength(String tailLength) {
		this.tailLength = tailLength;
	}
	
	public String getHeight() {
		return height;
	}
	
	public void setHeight(String height) {
		this.height = height;
	}
	
	public String getBodyLength() {
		return bodyLength;
	}
	
	public void setBodyLength(String bodyLength) {
		this.bodyLength = bodyLength;
	}
	
	public String getSpecies() {
		return species;
	}
	
	public void setSpecies(String species) {
		this.species = species;
	}
}
