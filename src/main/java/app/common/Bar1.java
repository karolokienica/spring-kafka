package app.common;

public record Bar1(String bar) {
    @Override
    public String toString() {
        return "Bar1 [" + this.bar + "]";
    }
}
