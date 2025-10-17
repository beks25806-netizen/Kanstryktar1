import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
  Stydent stydent = new Stydent(" Aidana "," +996504811516"," Kyrgyz",
          LocalDate.of(2007,5,11));
  Stydent stydent1 = new Stydent(" Myxa"," +996504811516"," Kyrgyz",
          LocalDate.of(2009,10,26));
  Stydent stydent2 = new Stydent(" Sapargyl"," +996504811516"," Kyrgyz",
          LocalDate.of(2008,2,24));
  Stydent stydent3 = new Stydent(" bekjan"," +996504811516"," Kyrgyz",
          LocalDate.of(2009,9,11 ));
Stydent[] stydents={stydent,stydent1,stydent2,stydent3};
for (Stydent i: stydents){
   i.getInfo();;
    System.out.println("==================================================");
}
    }
}