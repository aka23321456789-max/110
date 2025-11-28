package pojo;

public class TuSong extends Dog{

    private String eat;

    public String getEat() {
        return eat;
    }

    public void setEat(String eat) {
        this.eat = eat;
    }

    public TuSong() {
    }

    public TuSong(String name, String color, String eat) {
        super(color, name);
        this.eat = eat;
    }
}
