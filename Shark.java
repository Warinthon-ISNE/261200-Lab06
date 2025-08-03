public class Shark extends Fish{
    public void swim(){ // Has its own swim behavior
        System.out.println("Shark is swimming fast!");
    }
    public void eat(Fish fish){ // Eat other fish
        System.out.println(this.toString() + " is eating " + fish.toString());
    }
}
