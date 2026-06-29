package resources;

public class LibraryAPIPayloads {

    public static String addBookPayload(String isbn, String aisle)
    {
        String addBook = "{\n" +
                "\"name\":\"Learn Python API Automation with Robin\",\n" +
                "\"isbn\":\""+isbn+"\",\n" +
                "\"aisle\":\""+aisle+"\",\n" +
                "\"author\":\"RobinDeshwal\"\n" +
                "}";
        return addBook;
    }

    public static String deleteBookPayload(String id)
    {
        String deleteBook = "{\n" +
                "    \"ID\": \""+id+"\"\n" +
                "}";
        return deleteBook;
    }

}