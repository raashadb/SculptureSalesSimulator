import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * This class manages a collection of sculptures, handles CSV parsing, and simulates their sales over several months.
 */
public class SculptureApp {
    private final List<Sculpture> initialStock = new ArrayList<>();
    private final List<Sculpture> gallery = new ArrayList<>();
    private final Map<String, Integer> styleSales = new HashMap<>();
    private static final Random random = new Random();

    /**
     * Loads sculptures from a CSV file into the initial stock.
     * @param filePath Path to the CSV file containing sculpture data.
     * @throws IOException If an error occurs while reading the file.
     */
    public void loadFromCSV(String filePath) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                initialStock.add(new Sculpture(
                        data[0],
                        data[1],
                        data[2],
                        Double.parseDouble(data[3]),
                        Double.parseDouble(data[4]),
                        Boolean.parseBoolean(data[5])
                ));
            }
        }
    }

    /**
     * Purchases a portion of sculptures from the initial stock to populate the gallery.
     */
    public void initialPurchase() {
        int purchaseSize = initialStock.size() / 3;
        moveSculptures(purchaseSize, Arrays.asList(
                Sculpture.STYLE_CLASSICAL,
                Sculpture.STYLE_MODERNIST,
                Sculpture.STYLE_ABSTRACT
        ));
    }

    /**
     * Replenishes the gallery stock based on sculpture sales and current stock levels.
     */
    public void replenishStock() {
        if (initialStock.isEmpty()) return;

        int replenishAmount = Math.max((int) (initialStock.size() * 0.2), 1);
        List<String> preferredStyles = getPopularStylesSorted();
        moveSculptures(replenishAmount, preferredStyles);
    }

    /**
     * Moves sculptures from the initial stock to the gallery based on specified criteria.
     * @param amount Number of sculptures to move.
     * @param stylePriority List of styles prioritized for movement.
     */
    private void moveSculptures(int amount, List<String> stylePriority) {
        List<Sculpture> toMove = new ArrayList<>();
        int remaining = amount;

        for (String style : stylePriority) {
            List<Sculpture> available = initialStock.stream()
                    .filter(s -> s.getArtisticStyle().equals(style))
                    .toList();

            int take = Math.min(available.size(), remaining);
            toMove.addAll(available.subList(0, take));
            remaining -= take;
            if (remaining == 0) break;
        }

        if (remaining > 0) {
            toMove.addAll(initialStock.subList(0, Math.min(initialStock.size(), remaining)));
        }

        initialStock.removeAll(toMove);
        gallery.addAll(toMove);
    }

    /**
     * Returns a list of styles sorted by their popularity (sale volume).
     * @return Sorted list of styles.
     */
    private List<String> getPopularStylesSorted() {
        return styleSales.entrySet().stream()
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    /**
     * Marks a sculpture as sold and updates the sales record.
     * @param sculpture Sculpture to be sold.
     */
    public void sellSculpture(Sculpture sculpture) {
        if (gallery.contains(sculpture) && !sculpture.isSold()) {
            sculpture.setSold(true);
            styleSales.merge(sculpture.getArtisticStyle(), 1, Integer::sum);
        }
    }

    /**
     * Simulates a month of sculpture sales.
     * @param month The current month number for which sales are being simulated.
     */
    public void simulateMonth(int month) {
        List<Sculpture> unsold = getUnsoldGallery();
        Collections.shuffle(unsold);

        int minToSell = (int) (unsold.size() * 0.2);
        int maxToSell = (int) (unsold.size() * 0.4);
        int toSell = minToSell + random.nextInt(maxToSell - minToSell + 1);

        unsold.stream().limit(toSell).forEach(this::sellSculpture);

        System.out.printf("Month %d sales:%n", month);
        System.out.println("- Sold: " + toSell);
        System.out.println("- Popularity:");
        styleSales.forEach((style, count) -> System.out.println("  " + style + ": " + count));
    }

    /**
     * Prints the current status of the sculpture stock.
     */
    public void printStatus() {
        System.out.println("Initial stock remaining: " + initialStock.size());
        System.out.println("Gallery size: " + gallery.size());
        System.out.println("Gallery unsold: " + getUnsoldGallery().size());
    }

    /**
     * Returns a list of unsold sculptures in the gallery.
     * @return List of unsold sculptures.
     */
    public List<Sculpture> getUnsoldGallery() {
        return gallery.stream().filter(s -> !s.isSold()).collect(Collectors.toList());
    }

    /**
     * Returns the modifiable initial stock list for testing purposes.
     * @return The modifiable initial stock list.
     */
    public List<Sculpture> getModifiableInitialStock() {
        return initialStock;
    }

    /**
     * Returns an unmodifiable view of the initial stock list.
     * @return Unmodifiable list of initial stock.
     */
    public List<Sculpture> getInitialStock() {
        return Collections.unmodifiableList(initialStock);
    }

    /**
     * Returns an unmodifiable view of the gallery list.
     * @return Unmodifiable list of gallery sculptures.
     */
    public List<Sculpture> getGallery() {
        return Collections.unmodifiableList(gallery);
    }

    /**
     * Returns an unmodifiable view of the style sales map.
     * @return Unmodifiable map of style sales.
     */
    public Map<String, Integer> getStyleSales() {
        return Collections.unmodifiableMap(styleSales);
    }
}
