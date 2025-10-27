// Subclass Assignment mengimplementasikan Assessment dan Gradable
public class Assignment extends Assessment implements Gradable {
    private double score;

    public Assignment(double score) {
        this.score = score;
    }

    @Override
    public double calculateFinalScore() {
        return score;
    }

    @Override
    public String getGrade() {
        return score >= 80 ? "A" : "B";
    }
}
