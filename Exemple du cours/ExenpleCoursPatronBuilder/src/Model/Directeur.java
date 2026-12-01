package Model;

public class Directeur {

    //construire une pizza piquante
    public Pizza ConstruirePizzaPiquante(){
        MonteurPizza pizzaP = new MonteurPizzaPiquante();

        return pizzaP.getPizza();
    }

    //construire une pizza reine
    public Pizza ConstruirePizzaReine(){
        MonteurPizza pizzaP = new MonteurPizzaReine();

        return pizzaP.getPizza();
    }
}
