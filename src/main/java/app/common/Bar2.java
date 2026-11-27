package app.common;

public record Bar2(String bar) {
    @Override
    public String toString() {
        return "Bar2 [" + this.bar + "]";
    }
}
