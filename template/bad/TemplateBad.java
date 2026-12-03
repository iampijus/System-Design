package template.bad;

class Tea {

    public void prepareTea() {
        boilWater();
        steepTea();
        pourInCup();
        addLemon();
    }

    private void boilWater() {
        System.out.println("Boiling water");
    }

    private void steepTea() {
        System.out.println("Steeping tea leaves");
    }

    private void pourInCup() {
        System.out.println("Pouring into cup");
    }

    private void addLemon() {
        System.out.println("Adding lemon");
    }
}

class Coffee {

    public void prepareCoffee() {
        boilWater();
        brewCoffee();
        pourInCup();
        addSugarAndMilk();
    }

    private void boilWater() {
        System.out.println("Boiling water");
    }

    private void brewCoffee() {
        System.out.println("Brewing coffee");
    }

    private void pourInCup() {
        System.out.println("Pouring into cup");
    }

    private void addSugarAndMilk() {
        System.out.println("Adding sugar and milk");
    }
}

public class TemplateBad {
    public static void main(String[] args) {

        Tea tea = new Tea();
        tea.prepareTea();

        System.out.println("----------");

        Coffee coffee = new Coffee();
        coffee.prepareCoffee();
    }
}

