public class Date {
    private int day;
    private int month;
    private int year;


    public Date(int day,int month,int year){
        this.day=day;
        this.month=month;
        this.year=year;
    }

    public int getDay(){
        return day;
    }

    public int getMonth(){
        return month;
    }

    public int getYear(){
        return year;
    }

    public void setDay(int new_day){
        this.day=new_day;
    }

    public void setMonth(int new_month){
        this.month=new_month;
    }

    public void setYear(int new_year){
        this.year=new_year;
    }

    public void setDate(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }


    public String getDate() {
        return day + "/" + month + "/" + year;
    }

    public String toString() {
        return "Date: " + getDate();
    }





}
