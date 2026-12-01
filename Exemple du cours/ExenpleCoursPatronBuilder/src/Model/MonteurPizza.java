package Model;

public abstract class MonteurPizza {

public Pizza getPizza(){
    monterPate();
    monterSauce();
    monterGarniture();
    return pizza;
}

public abstract void monterPate();
public abstract void monterSauce();
public abstract void monterGarniture();

}
