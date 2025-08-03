public class FlyingShark extends Shark implements Flyable{
    public void fly() { // well, shark can fly
        System.out.println("FlyingShark is gliding through the air!");
    }

    public void eat(Flyable creature) { // when it eat fly creature
        System.out.println("FlyingShark caught a flying creature!");
    }
}
