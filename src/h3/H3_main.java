package h3;

public class H3_main {
        public static void main(String[] args) {
            Mensch m = new Mensch();
            m.setName("Elsa");
            m.setGebJahr(2010);
            m.setAlter();
            System.out.println(m.getName() + " geboren " + m.getGebJahr() + " Alter: " + m.getAlter());
        }
}
