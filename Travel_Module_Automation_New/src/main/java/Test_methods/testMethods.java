package Test_methods;

public class testMethods {

	static String ConfigFile= "C:\\Users\\Heli\\Desktop\\Selenium ScreenShots\\excel fies\\Travel\\Travel_Admin_Settings.xlsx";


	public static void main(String[] args) throws Exception {
		System.out.println(testMethods.getNumsFromStartingString("12 Krishna"));

	}

	public static int getNumsFromStartingString(String name) {

		char[] name1 = name.toCharArray();
		String c = "";
		for (int i = 0; i < name.length(); i++) {
			if (Character.isDigit(name1[i])) {
				char d = name1[i];
				c = c + d;
			} else {
				break;
			}
		}
		return Integer.valueOf(c);
	}





}
