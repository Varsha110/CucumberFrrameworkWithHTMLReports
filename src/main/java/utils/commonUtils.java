package utils;

import java.util.Date;

public class commonUtils {

	public String getEmailwithTimeStamp() {
		Date date = new Date();
		return "vthakur" + date.toString().replace(" ", "_").replace(":", "_") + "@gmail.com";
	}
}
