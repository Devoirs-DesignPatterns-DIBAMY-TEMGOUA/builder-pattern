import Model.Directeur;

public class App {
    public static void main(String[] args) throws Exception {
        // System.out.println("Hello, World!");

         Directeur directeur = new Directeur();

        System.out.println("...............................Pizza Reine Fabriquée...............................");
        directeur.ConstruirePizzaReine().print();

        System.out.println("...............................Pizza Piquante Fabriquée...............................");
        directeur.ConstruirePizzaPiquante().print();

        System.out.println("...............................Pizza Ananas Fabriquée...............................");
        directeur.ConstruirePizzaAnanas().print();
    }
}
