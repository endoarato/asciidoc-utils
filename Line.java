public class Line {

    LineType type;
    int number;
    String content;

    public Line(LineType type, int number, String content) {
        this.type = type;
        this.number = number;
        this.content = content;
    }

    public void setType(LineType type) {
        this.type = type;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LineType getType() {
        return this.type;
    }

    public int getNumber() {
        return this.number;
    }

    public String getContent() {
        return this.content;
    }
}
