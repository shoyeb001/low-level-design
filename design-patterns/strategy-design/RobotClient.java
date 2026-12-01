//strategy design pattern.

interface FlyRobot {
    void fly();
}

interface WalkRobot {
    void walk();
}

interface TalkRobot {
    void talk();
}

class WingsFly implements FlyRobot {
    public void fly() {
        System.out.print("Robot flying through wings");
    }
}

class JetFly implements FlyRobot {
    public void fly() {
        System.out.print("Robot fly through Jet");
    }
}

class Walkable implements WalkRobot {
    public void walk() {
        System.out.print("Robot can walk with legs");
    }
}

class NotWalkable implements WalkRobot {
    public void walk() {
        System.out.print("Robot cannot walk");
    }
}

class Talkable implements TalkRobot {
    public void talk() {
        System.out.print("Robot can talk");
    }
}

class NotTalkable implements TalkRobot {
    public void talk() {
        System.out.print("Robot cannot talk");
    }
}

class Robot {

    protected TalkRobot talkBehaviour;
    protected WalkRobot walkBehaviour;
    protected FlyRobot flyBehaviour;

    public Robot(TalkRobot t, WalkRobot w, FlyRobot f) {
        this.talkBehaviour = t;
        this.walkBehaviour = w;
        this.flyBehaviour = f;
    }

    // now this methos become unchanagale and you can add different types of talk,
    // walk and fly as you with without increasing the hirarchy
    public void fly() {
        flyBehaviour.fly();
    }

    public void talk() {
        talkBehaviour.talk();
    }

    public void walk() {
        walkBehaviour.walk();
    }

    public void projecttion() {
        System.out.print("Robot is simultaing itself");
    }
}

public class RobotClient {
    public static void main(String[] args) {
        Robot robot = new Robot(new NotTalkable(), new Walkable(), new JetFly());
        robot.talk();
        robot.walk();
        robot.fly();
    }

}
