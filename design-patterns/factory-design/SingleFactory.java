
interface Burger {
    void prepare();
}

class BasicBurger implements Burger {
    public void prepare() {
        System.out.print("Prepare basic burger");
    }
}

class StandardBurger implements Burger {
    public void prepare() {
        System.out.print("Prepare standard burger");
    }
}

class PremiumBurger implements Burger {
    public void prepare() {
        System.out.print("Prepare premium burger");
    }
}

class BurgerFactory {

    public Burger creatBurger(String type) {
        if (type == "basic") {
            return new BasicBurger();
        } else if (type == "standard") {
            return new StandardBurger();
        } else {
            return new PremiumBurger();
        }
    }
}

// remember that this may not be the client always
public class SingleFactory {
    public static void main(String[] args) {
        BurgerFactory factory = new BurgerFactory();
        Burger burger = factory.creatBurger("basic");
        burger.prepare();
    }
}
