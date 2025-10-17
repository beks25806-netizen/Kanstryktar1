import java.time.LocalDate;
import java.time.Period;

public class Stydent {
    String name;
    String phoNamber;
    String natsional;
    LocalDate data;

    public Stydent() {

    }

    public Stydent(String name, String phoNamber, String natsional, LocalDate data) {
        this.name = name;
        this.phoNamber = phoNamber;
        this.natsional = natsional;
        this.data = data;
    }

    public void getInfo() {
        System.out.println("name" + name + "\n"
                + "phoName" + phoNamber + "\n"
                + "natsional" + natsional + "\n"
                + "data " + data + "\n" +
                "age" + getage());
    }

    public int getage() {
        Period age = Period.between(data, LocalDate.now());
        return age.getYears();
    }

}
