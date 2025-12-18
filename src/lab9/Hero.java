package lab9;

// Класс Hero
class Hero {
    private String name;
    private int energy;

    public Hero(String name, int energy) {
        this.name = name;
        this.energy = energy;
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getEnergy() {
        return energy;
    }
    public void setEnergy(int energy) {
        this.energy = energy;
    }

    @Override
    public String toString() {
        return "Hero='" + name + "', energy=" + energy;
    }
}

