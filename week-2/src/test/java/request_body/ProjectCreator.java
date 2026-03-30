package request_body;

public class ProjectCreator {
public static String createProjectMethod() {
	return "{\r\n"
			+ "  \"createdBy\": \"admin\",\r\n"
			+ "  \"projectName\": \"project_sd\",\r\n"
			+ "  \"status\": \"OnGoing\",\r\n"
			+ "  \"teamSize\": 0\r\n"
			+ "}";
}
}
