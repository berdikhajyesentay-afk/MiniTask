public class VideoLecture extends ContentItem implements Downloadable {

    private String quality;

    public VideoLecture(String title, int year,
                        int durationMinutes, String quality) {
        super(title, year, durationMinutes);
        this.quality = quality;
    }

    public double getLicenseCost(int currentYear) {

        int a = getAge(currentYear); // shorter name

        if (a <= 2) {
            return 0.05 * durationMinutes + 5;
        }
        return 0.05 * durationMinutes + 2;
    }

    public void download() {
        System.out.println("Downloading video in " + quality);
    }

    public int getMaxDownloadsPerDay() {
        return 3;
    }

    public String toString() {
        return "VideoLecture " + super.toString()
                + ", quality=" + quality;
    }
}
