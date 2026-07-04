package files;

public class LibraryPayload {
	public static String addBook(String isbn,String aisle) {
		String payload=" {\r\n"
				+ "			\"name\":\"Learn Appium Automation with Java\",\r\n"
				+ "			\"isbn\":\""+isbn+"\",\r\n"
				+ "			\"aisle\":\""+aisle+"\",\r\n"
				+ "			\"author\":\"Mohini foe\"\r\n"
				+ "			} ";

		return payload;
		
	}
}
