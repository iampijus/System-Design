package template.good;

abstract class Beverage{
    public final void prepareBeverage(){
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }

    private void boilWater(){
        System.out.println("Boiling water");
    }
    protected abstract void brew();
    private void pourInCup(){
        System.out.println("Pouring in cup");
    }
    protected abstract void addCondiments();
}

class Tea extends Beverage{
    protected void brew(){
        System.out.println("Stepping tea leaves");
    }
    protected void addCondiments(){
        System.out.println("Adding lemon");
    }
}

class Coffe extends Beverage{
    protected void brew(){
        System.out.println("Brewing coffe powder");
    }
    protected void addCondiments(){
        System.out.println("Adding milk and sugar");
    }
}

public class TemplateGood{
    public static void main(String[] args){
        Beverage tea=new Tea();
        tea.prepareBeverage();
        System.out.println("----------");
        Beverage coffe=new Coffe();
        coffe.prepareBeverage();
    }
}