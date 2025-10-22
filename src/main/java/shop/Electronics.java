package shop;

public class Electronics extends Products{
    private float power_draw;
    public Electronics(Integer count, String name, float cost, float power_draw) {
        super(count, name, cost);
        this.power_draw = power_draw;
    }

    public float getPower_draw() {
        return power_draw;
    }

    public void setPower_draw(float power_draw) {
        this.power_draw = power_draw;
    }
}
