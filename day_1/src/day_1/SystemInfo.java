package day_1;


public class SystemInfo {

	public static void main(String[] args) {
		String javaVersion = System.getProperty("java.version");
		String operatingSystem = System.getProperty("os.version");
		String userName = System.getProperty("user.name");
		String Architecture = System.getProperty("os.arch");
		String WorkingDirectory = System.getProperty("user.dir");
		
		
	System.out.println("SYSTEM INFORMATION");
	System.out.println("Java Version: "+javaVersion);
	System.out.println("Operating System: "+operatingSystem);
	System.out.println("User Name: "+userName);
	System.out.println("Architecture: "+Architecture);
	System.out.println("Working Directory: "+WorkingDirectory);
	
		

	}

}
