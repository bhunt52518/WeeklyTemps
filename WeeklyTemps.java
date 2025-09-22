import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;

class DailyWeather {
    String day;
    int temp;

    public DailyWeather(String day, int temp) {
        this.day = day;
        this.temp = temp;
    }
}

public class WeeklyTemps {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        ArrayList<Integer> dailyTemp = new ArrayList<>(Arrays.asList(83, 83, 80, 86, 84, 79, 81));
        int  weeklyAve;
        int sumOfTemps = 0;
        ArrayList<String> dayOfWeek= new ArrayList<>(Arrays.asList( "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"));

        ArrayList<DailyWeather>  weeklyData = new ArrayList<>();

        for (int i = 0; i < dailyTemp.size(); i++) {
            weeklyData.add(new DailyWeather(dayOfWeek.get(i), dailyTemp.get(i)));
        }

        for (int temp : dailyTemp){
            sumOfTemps += temp;
        }

        weeklyAve = sumOfTemps / dailyTemp.size();

        System.out.println("Enter a day of the week for its temperature or type week for each day and the weekly average: ");
        String day = scnr.nextLine();

        if (day.equalsIgnoreCase("week")){
            System.out.println("The daily temperatures for the week were: ");
            for (DailyWeather dailyWeather : weeklyData) {
                System.out.println(dailyWeather.day + ": " + dailyWeather.temp + " degrees");
            }
            System.out.println("The average temperature was: " + weeklyAve + " degrees");
        } else  {
            boolean found = false;
            for (DailyWeather dailyWeather : weeklyData) {
                if (dailyWeather.day.equalsIgnoreCase(day)) {
                    System.out.println("The temperature on " + dailyWeather.day + " was " + dailyWeather.temp + " degrees.");
                    found = true;
                    break;
                }
            }

            if (!found) {
                 System.out.println("Invalid day entered. Please try again.");
            }
        }

    }
}
