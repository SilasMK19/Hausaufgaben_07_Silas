package h1;

public class H1_main {
    public static void main(String[] args) {
         Zahl z1 = new Zahl();
         z1.num = -16;
         z1.setEven();
         z1.setPositive();
         z1.setSmall();
         System.out.println("num=" + z1.num + " even=" + z1.even + " positive=" + z1.positive + " small=" + z1.small);

         Zahl z2 = new Zahl();
         z2.num = 150;
         z2.setEven();
         z2.setPositive();
         z2.setSmall();
         System.out.println("num=" + z2.num + " even=" + z2.even + " positive=" + z2.positive + " small=" + z2.small);
    }
}
