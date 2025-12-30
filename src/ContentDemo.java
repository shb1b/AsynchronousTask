import java.util.ArrayList;
import java.util.Scanner;

public class ContentDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<ContentItem> items = new ArrayList<>();

        System.out.print("Enter current year: ");
        int currentYear = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < 2; i++) {
            System.out.println("\nEnter video lecture data:");

            System.out.print("Title: ");
            String title = sc.nextLine();

            System.out.print("Year: ");
            int year = sc.nextInt();

            System.out.print("Duration (minutes): ");
            int duration = sc.nextInt();
            sc.nextLine();

            System.out.print("Quality (HD/4K): ");
            String quality = sc.nextLine();

            items.add(new VideoLecture(title, year, duration, quality));
        }

        for (int i = 0; i < 2; i++) {
            System.out.println("\nEnter podcast episode data:");

            System.out.print("Title: ");
            String title = sc.nextLine();

            System.out.print("Year: ");
            int year = sc.nextInt();

            System.out.print("Duration (minutes): ");
            int duration = sc.nextInt();
            sc.nextLine();

            System.out.print("Host name: ");
            String host = sc.nextLine();

            items.add(new PodcastEpisode(title, year, duration, host));
        }

        System.out.println("\n--- CONTENT LIST ---");

        for (ContentItem item : items) {
            System.out.println(item +
                    " | licenseCost=" +
                    item.getLicenseCost(currentYear));

            if (item instanceof Downloadable) {
                Downloadable d = (Downloadable) item;
                d.download();
                System.out.println("Max downloads per day: " + d.getMaxDownloadsPerDay());
            }

            System.out.println();
        }

        sc.close();
    }
}
