import java.util.ArrayList;

public class ContentDemo {

    public static void main(String[] args) {

        ArrayList<ContentItem> list = new ArrayList<>(); // shorter name

        list.add(new VideoLecture("Java Basics", 2024, 60, "HD"));
        list.add(new VideoLecture("OOP Intro", 2023, 90, "4K"));

        list.add(new PodcastEpisode("Tech Talk", 2022, 30, "Alex"));
        list.add(new PodcastEpisode("Coding Daily", 2024, 25, "Sam"));

        int currYear = java.time.Year.now().getValue();

        for (ContentItem item : list) {

            System.out.println(item + " | licenseCost=" +
                    item.getLicenseCost(currYear));

            if (item instanceof Downloadable) {
                Downloadable dl = (Downloadable) item; // shorter var
                dl.download();
                System.out.println("Max downloads per day: "
                        + dl.getMaxDownloadsPerDay());
            }
        }
    }
}
