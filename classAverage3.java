public class classAverage3 {
  public static double calculateClassAverage(double[] scores) {

    double sum = 0;

    for (int i = 0; i < scores.length; i++) {
        sum += scores[i];
    }

    return sum / scores.length;
}
}
