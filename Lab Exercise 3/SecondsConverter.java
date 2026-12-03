public class SecondsConverter {
    public static void main(String[] args) {

        int totalSeconds = 3725;

        int hours = totalSeconds / 3600;
        int remainingSeconds = totalSeconds % 3600;

        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;

        System.out.println(hours + " h "
                + minutes + " min "
                + seconds + " s");
    }
}
