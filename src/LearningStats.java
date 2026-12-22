public class LearningStats {
    void main() {
        int minutes = 10;
        int sessions = 3;
        double average_minutes = (double) minutes / sessions;
        String topic = "Java Programming";
        boolean is_enjoying = topic.equals("Java Programming");
        System.out.println("Average minutes per session: " + average_minutes);
        System.out.println("Is enjoying learning " + topic + ": " + is_enjoying);
        System.out.println("Topic: " + topic);

        try {
            double averageResult = calculateAverage(minutes, sessions);
            System.out.println("Calculated average minutes per session: " + averageResult);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static double calculateAverage(int minutes, int sessions) {
        if (sessions <= 0) {
            throw new IllegalArgumentException("Sessions must be greater than zero.");
        }

        return (double) minutes / sessions;
    }
}
