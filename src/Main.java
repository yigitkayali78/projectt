// Main.java — Students version
import java.io.*;
import java.util.*;
//  my GitHub username is: yigitkayali78
public class Main {
    static final int MONTHS = 12;
    static final int DAYS = 28;
    static final int COMMS = 5;
    static String[] commodities = {"Gold", "Oil", "Silver", "Wheat", "Copper"};
    static String[] months = {"January","February","March","April","May","June",
            "July","August","September","October","November","December"};
    static int[][][]profitData= new int[12][28][5];


    // ======== REQUIRED METHOD LOAD DATA (Students fill this) ========

    // my GitHub username is: yigitkayali78
    public static void loadData() {
        for(int i=0;i<months.length;i++){
            Scanner sc= null;
                try{
                     sc=new Scanner(new java.io.File("Data_Files",months[i]+".txt"));
                     if(sc.hasNextLine()) {
                         sc.nextLine();
                     }
                     while (sc.hasNextLine()) {
                             String line = sc.nextLine();
                             if (line.trim().length()>0) {
                                 String[] parts = line.split(",");
                                 if(parts.length>=3) {
                                     try {
                                         if (parts.length != 3) continue;
                                         if (parts[0].equals("Day")) continue;
                                         int day = Integer.parseInt(parts[0].trim());
                                         int dayIndex = day - 1;
                                         String commodityName = parts[1];
                                         int commodityIndex = -1;
                                         for (int m = 0; m < commodities.length; m++) {
                                             if (commodities[m].equals(commodityName)) {
                                                 commodityIndex = m;
                                                 break;
                                             }
                                         }
                                         int profit = Integer.parseInt(parts[2].trim());
                                         if ((dayIndex >= 0) && (dayIndex < 28) && (commodityIndex != -1)) {
                                             profitData[i][dayIndex][commodityIndex] = profit;

                                         }
                                     }catch (NumberFormatException e){

                                     }
                                 }
                             }
                     }
                }catch(FileNotFoundException e){
                    continue;
                }
                finally{
                    if(sc != null) sc.close();
                }
        }
    }

    // ======== 10 REQUIRED METHODS (Students fill these) ========

    // my GitHub username is: yigitkayali78
    public static String mostProfitableCommodityInMonth(int month) {
        if((month<0)||(month>11)){
            return "INVALID MONTH";
        }
        int[]totals=new int[5];
        for(int d=0;d<28;d++){
            for(int c=0;c<5;c++){
                int dailyProfit= profitData[month][d][c];
                totals[c]+=dailyProfit;
            }
        }
        int maxProfit=totals[0];
        int maxCommodityIndex=0;
        for(int c=0;c<5;c++){
            if(totals[c]>maxProfit){
                maxProfit=totals[c];
                maxCommodityIndex=c;
            }
        }
        String winnerCommodity=commodities[maxCommodityIndex];
        return winnerCommodity;
    }

    // my GitHub username is yigitkayali78
    public static int totalProfitOnDay(int month, int day) {
        if((month<0)||(month>11)||(day<1)||(day>28)){
            return -99999;
        }
        int[]DailyProfit=new int[5];
        int totalProfit=0;
        int dayIndex=day-1;
        for(int c=0;c<5;c++){
            DailyProfit[c]=profitData[month][dayIndex][c];
            totalProfit=totalProfit+DailyProfit[c];
        }
        return totalProfit;
    }

    public static int commodityProfitInRange(String commodity, int from, int to) {
        if((from<1)||(to>28)||(from>to)){
            return -99999;
        }
        int commodityIndex=-1;
        for(int c=0;c<5;c++){
            if(commodities[c].equals(commodity)){
                commodityIndex=c;
                break;
            }
        }
        if(commodityIndex==-1){
            return -99999;
        }else {
            int total=0;
            for (int m = 0; m < 12; m++) {
                for (int d = from; d <= to; d++) {
                    int dayIndex=-d-1;
                    total = total+profitData[m][dayIndex][commodityIndex];
                }
            }
            return total;
        }
    }

    public static int bestDayOfMonth(int month) {
        if((month<0)||(month>11)){
            return -1;
        }
        int[]bestProfit=new int[28];
        for(int d=0;d<28;d++){
            for(int c=0;c<5;c++){
               bestProfit[d]+=profitData[month][d][c];
            }
        }
        int max=bestProfit[0];
        int x=1;
        for(int i=0;i<28;i++){
            if(max<bestProfit[i]){
                max=bestProfit[i];
                x=i+1;
            }
        }
        return x;
    }

    public static String bestMonthForCommodity(String comm) {
        int commIndex=-1;
        for(int c=0;c<commodities.length;c++){
            if(commodities[c].equals(comm)){
                commIndex=c;
            }
        }
        if(commIndex==-1){
            return "INVALID_COMMODİTY";
        }
        int[]bestMonth=new int[12];
        for(int m=0;m<months.length;m++){
            int totalMonth=0;
            for(int d=0;d<28;d++){
                totalMonth=totalMonth+profitData[m][d][commIndex];
            }
            bestMonth[m]=totalMonth;
        }
        int max=bestMonth[0];
        String x="null";
        for(int m=0;m< months.length;m++){
            if(max<=bestMonth[m]){
                max=bestMonth[m];
                 x=months[m];
            }
        }
        return x;
    }

    public static int consecutiveLossDays(String comm) {
        int commodityIndex=-1;
        for(int i=0;i<commodities.length;i++){
            if(commodities[i].equals(comm)){
                commodityIndex=i;
            }
        }
        if(commodityIndex==-1){
            return -1;
        }
        int maxStreak=0;
        int currentStreak=0;
        for(int m=0;m<12;m++){
            for(int d=1;d<=28;d++){
                int dayIndex=d-1;
                if(profitData[m][dayIndex][commodityIndex]<0){
                    currentStreak+=1;
                }else{
                    currentStreak=0;
                }
                if(maxStreak<currentStreak){
                    maxStreak=currentStreak;
                }
            }
        }

        return maxStreak;
    }

    public static int daysAboveThreshold(String comm, int threshold){
        int commodityIndex=-1;
        for(int i=0;i<commodities.length;i++){
            if(commodities[i].equals(comm)){
                commodityIndex=i;
            }
        }
        if(commodityIndex==-1){
            return -1;
        }
        int dayAmount=0;
        for(int m=0;m<12;m++){
            for(int d=1;d<=28;d++){
                int dayIndex=d-1;
                if(profitData[m][dayIndex][commodityIndex]>threshold){
                    dayAmount=dayAmount+1;
                }
            }
        }
        return dayAmount;
    }

    public static int biggestDailySwing(int month){
        if((month<0)||(month>11)){
            return -99999;
        }
            int[]monthProfit=new int[28];
            for(int d=1;d<=28;d++){
                int total=0;
                int dayIndex=d-1;
                for(int c=0;c<commodities.length;c++){
                    total=total+profitData[month][dayIndex][c];
                }
                monthProfit[dayIndex]=total;
            }
            int max=0;
            for(int i=1;i<=27;i++){
                int b= monthProfit[i]-monthProfit[i-1];
                int a=Math.abs(b);
                if(max<a){
                    max=a;
                }
            }

        return max;
    }

    public static String compareTwoCommodities(String c1, String c2) {
        int commodityIndexC1=-1;
        for(int i=0;i<commodities.length;i++){
            if(commodities[i].equals(c1)){
                commodityIndexC1=i;
            }
        }
        if(commodityIndexC1==-1){
            return "INVALID_COMMODITY";
        }
        int commodityIndexC2=-1;
        for(int i=0;i<commodities.length;i++){
            if(commodities[i].equals(c2)){
                commodityIndexC2=i;
            }
        }
        if(commodityIndexC2==-1){
            return "INVALID_COMMODITY";
        }
        int total1=0;
        int total2=0;
        for(int m=0;m<12;m++){
            for(int d=1;d<=28;d++){
            int dayIndex=d-1;
            total1=total1+profitData[m][dayIndex][commodityIndexC1];
            total2=total2+profitData[m][dayIndex][commodityIndexC2];
            }
        }
        if(total1>total2){
            int x=total1-total2;
            return c1 + " is better by " + x;
        }else if(total2>total1){
            int y=total2-total1;
            return c2 + " is better by " + y;
        }else {
            return "Equal";
        }
    }

    public static String bestWeekOfMonth(int month) {
            if (month < 0 || month > 11) {
                return "INVALID_MONTH";
            }

            int bestWeek = -1;
            int maxProfit = Integer.MIN_VALUE;
            for (int w = 1; w <= 4; w++) {
                int currentWeekProfit = 0;
                int startDayIndex = (w - 1) * 7;
                int endDayIndex = startDayIndex + 6;
                for (int dayIndex = startDayIndex; dayIndex <= endDayIndex; dayIndex++) {
                    for (int c = 0; c < commodities.length; c++) {
                        currentWeekProfit += profitData[month][dayIndex][c];
                    }
                }
                if (currentWeekProfit > maxProfit) {
                    maxProfit = currentWeekProfit;
                    bestWeek = w;
                }
            }
            return "Week " + bestWeek;
    }

    public static void main(String[] args) {
        loadData();
        System.out.println("Data loaded – ready for queries");
    }
}
