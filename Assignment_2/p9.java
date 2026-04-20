import java.util.*;


interface Explore {
    public void explore();
}

abstract class PlanetExplorer implements Explore {
    protected final String name;

    public PlanetExplorer(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}

class MarsExplorer extends PlanetExplorer {

    public MarsExplorer(String name) {
        super(name);
    }

    @Override
    public void explore() {
        System.out.println(this.name + " is Exploring Mars");
    }
}

class VenusExplorer extends PlanetExplorer {

    public VenusExplorer(String name) {
        super(name);
    }

    @Override
    public void explore() {
        System.out.println(this.name + " is Exploring Venus");
    }
}

class SaturnExplorer extends PlanetExplorer {

    public SaturnExplorer(String name) {
        super(name);
    }

    @Override
    public void explore() {
        System.out.println(this.name + " is Exploring Saturn");
    }
}

public class p9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name for Mars Explorer: ");
        MarsExplorer a = new MarsExplorer(sc.nextLine());
        System.out.print("Enter name for Venus Explorer: ");
        VenusExplorer b = new VenusExplorer(sc.nextLine());
        System.out.print("Enter name for Saturn Explorer: ");
        SaturnExplorer c = new SaturnExplorer(sc.nextLine());
        System.out.println(a.getName());
        a.explore();
        System.out.println(b.getName());
        b.explore();
        System.out.println(c.getName());
        c.explore();
    }
}
