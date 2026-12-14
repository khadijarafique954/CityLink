package project;

public class Location {
    String name;
    char type;
    int index;

    public Location(String name, char type, int index) {
        this.name = name;
        this.type = type;
        this.index = index;
    }

    public String toString() {
        return name + " (" +
                (type == 'H' ? "Hospital" : "Normal") + ")";
    }
}
