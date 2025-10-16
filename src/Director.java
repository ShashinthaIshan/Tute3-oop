public class Director {
    private String name;
    private String surname;
    private int numDirectedMovie;
    private Date Dob;

    public Director(String name,String surname){
        this.name=name;
        this.surname=surname;

    }

    public String getName(){
        return name;
    }

    public String getSurname(){
        return surname;
    }

    public void setDob(Date dob){
        this.Dob=dob;
    }

    public void setNumDirectedMovie(int nMovie){
        this.numDirectedMovie=nMovie;
    }

    public Date getDob(){
        return Dob;
    }

    @Override
    public String toString() {
        return "movie directed " + numDirectedMovie +" date: "+Dob;
    }


}
