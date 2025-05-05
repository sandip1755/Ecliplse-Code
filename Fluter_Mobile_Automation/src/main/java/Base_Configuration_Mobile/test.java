package Base_Configuration_Mobile;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;


public class test {




	///////////// Formating  ////////////////////
	public int getDay(Date date) {
		LocalDate Date = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		int day=Date.getDayOfMonth();
		return day;
	}

	public int getMonth(Date date) {
		LocalDate Date = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		int month=Date.getMonthValue();
		return month;
	}

	public int getYear(Date date) {
		LocalDate Date = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		int year=Date.getYear();
		return year;
	}

	public  String DateToString(Date date) {
		test ad= new test();
		int day=ad.getDay(date);
		int month=ad.getMonth(date);
		int year=ad.getYear(date);

		String Day="";
		String Month="";

		if(day<10) {
			Day="0"+String.valueOf(day);
		}else {
			Day=String.valueOf(day);
		}
		if(month<10) {
			Month="0"+String.valueOf(month);
		}else {
			Month=String.valueOf(month);
		}
		String dateData= Day+"/"+Month+"/"+year;

		return dateData;
	}

	public int DiffBetweenTwoDates(Date date1, Date date2) {
		test ad= new test();

		// Convert Date to LocalDate
		LocalDate Date1 = LocalDate.of(ad.getYear(date1), ad.getMonth(date1), ad.getDay(date1));
		LocalDate Date2 = LocalDate.of(ad.getYear(date2), ad.getMonth(date2), ad.getDay(date2));

		// Calculate the number of days between the two dates
		int DiffBetweenTwoDates = (int) ChronoUnit.DAYS.between(Date1, Date2);
		return DiffBetweenTwoDates;

	}


	public static int diffBetweenTwoDatesExcludeWeekoffDays(Date Today, Date Leave_From_Date, List<String> weekOffDays) throws Exception {
	    	test ad= new test();

			ChronoLocalDate TodayDate=LocalDate.of(ad.getYear(Today), ad.getMonth(Today),ad.getDay(Today));
			ChronoLocalDate From_Date=LocalDate.of(ad.getYear(Leave_From_Date), ad.getMonth(Leave_From_Date),ad.getDay(Leave_From_Date));

			System.out.println("Date1 " + TodayDate);
			System.out.println("Date2 " +From_Date );

			int totalDifferenceDays=ad.DiffBetweenTwoDates(Today, Leave_From_Date);
			//System.out.println("totalDifferenceDays " +totalDifferenceDays );

	        LocalDate currentDate = (LocalDate) TodayDate;
	        while (currentDate.isAfter(From_Date)) {

	            if (currentDate.getDayOfWeek() == DayOfWeek.SUNDAY && weekOffDays.contains("Sunday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }

	            if (currentDate.getDayOfWeek() == DayOfWeek.MONDAY && weekOffDays.contains("Monday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }

	            if (currentDate.getDayOfWeek() == DayOfWeek.TUESDAY && weekOffDays.contains("Tuesday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }

	            if (currentDate.getDayOfWeek() == DayOfWeek.WEDNESDAY && weekOffDays.contains("Wednesday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }

	            if (currentDate.getDayOfWeek() == DayOfWeek.THURSDAY && weekOffDays.contains("Thursday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }

	            if (currentDate.getDayOfWeek() == DayOfWeek.FRIDAY && weekOffDays.contains("Friday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }

	            if (currentDate.getDayOfWeek() == DayOfWeek.SATURDAY && weekOffDays.contains("Saturday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }
	            currentDate = currentDate.plusDays(1); // Move to the next day
	        }

	        while (currentDate.isBefore(From_Date)) {
	            // Check if the current day is Sunday
	            if (currentDate.getDayOfWeek() == DayOfWeek.SUNDAY && weekOffDays.contains("Sunday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }

	            if (currentDate.getDayOfWeek() == DayOfWeek.MONDAY && weekOffDays.contains("Monday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }

	            if (currentDate.getDayOfWeek() == DayOfWeek.TUESDAY && weekOffDays.contains("Tuesday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }

	            if (currentDate.getDayOfWeek() == DayOfWeek.WEDNESDAY && weekOffDays.contains("Wednesday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }

	            if (currentDate.getDayOfWeek() == DayOfWeek.THURSDAY && weekOffDays.contains("Thursday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }

	            if (currentDate.getDayOfWeek() == DayOfWeek.FRIDAY && weekOffDays.contains("Friday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }

	            if (currentDate.getDayOfWeek() == DayOfWeek.SATURDAY && weekOffDays.contains("Saturday")) {
	            	totalDifferenceDays=totalDifferenceDays-1;
	            }
	            currentDate = currentDate.plusDays(1); // Move to the next day
	        }

	        System.out.println("totalDifferenceDays " +totalDifferenceDays );
			return totalDifferenceDays;

	    }	      //  return totalDifferenceDays; // Return false if no Sunday is found







}
