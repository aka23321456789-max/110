package pojo;

public class JinMao extends Dog{
    private String eat;

    public String getEat() {
        return eat;
    }


    public void setEat(String eat) {
        this.eat = eat;
    }

    public JinMao(String name, String color, String eat) {
        super(color, name);
        this.eat = eat;
    }

    public JinMao() {
    }




}
