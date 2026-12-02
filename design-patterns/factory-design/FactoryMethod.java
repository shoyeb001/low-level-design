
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

class BasicWheatBurger implements Burger {
    public void prepare() {
        System.out.print("Prepare basic wheat burger");
    }
}

class StandardWheatBurger implements Burger {
    public void prepare() {
        System.out.print("Prepare Standard Weat burger");
    }
}

class PremiumWheatBurger implements Burger {
    public void prepare() {
        System.out.print("Prepare Premium Weat burger");
    }
}

interface BurgerFactory {
    Burger createBurger(String type);
    // public Burger creatBurger(String type) {
    // if (type == "basic") {
    // return new BasicBurger();
    // } else if (type == "standard") {
    // return new StandardBurger();
    // } else {
    // return new PremiumBurger();
    // }
    // }
}

class SignBurger implements BurgerFactory {
    public Burger createBurger(String type) {
        if (type == "basic") {
            return new BasicBurger();
        } else if (type == "standard") {
            return new StandardBurger();
        } else {
            return new PremiumBurger();
        }
    }
}

class KingBurger implements BurgerFactory {
    public Burger createBurger(String type) {
        if (type == "basic") {
            return new BasicWheatBurger();
        } else if (type == "standard") {
            return new StandardWheatBurger();
        } else {
            return new PremiumWheatBurger();
        }
    }
}

public class FactoryMethod {
    public static void main(String[] args) {
        BurgerFactory signBurger = new SignBurger();
        BurgerFactory kingBurger = new KingBurger();

        Burger burger1 = signBurger.createBurger("basic");
        burger1.prepare();
        Burger burger2 = kingBurger.createBurger("basic");
        burger2.prepare();
        Burger burger3 = signBurger.createBurger("standard");
        burger3.prepare();
    }
}
