public class PodcastEpisode extends ContentItem implements Downloadable {

    private String hostName;

    public PodcastEpisode(String title, int year,
                          int durationMinutes, String hostName) {
        super(title, year, durationMinutes);
        this.hostName = hostName;
    }

    public double getLicenseCost(int currentYear) {

        int a = getAge(currentYear);

        if (a <= 2) {
            return 0.03 * durationMinutes + 3;
        }
        return 0.03 * durationMinutes + 1;
    }

    public void download() {
        System.out.println("Downloading podcast hosted by " + hostName);
    }

    public int getMaxDownloadsPerDay() {
        return 10;
    }

    public String toString() {
        return "PodcastEpisode " + super.toString()
                + ", host=" + hostName;
    }
}
