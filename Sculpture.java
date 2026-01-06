/**
 * Represents a sculpture with specific attributes defining its artistic style, material, market value, and other properties.
 * This class provides methods to access the sculpture's details and manage its sale status.
 */
public class Sculpture {
    public static final String STYLE_CLASSICAL = "CLASSICAL";
    public static final String STYLE_MODERNIST = "MODERNIST";
    public static final String STYLE_ABSTRACT = "ABSTRACT";

    public static final String MATERIAL_WOOD = "WOOD";
    public static final String MATERIAL_BRONZE = "BRONZE";
    public static final String MATERIAL_MARBLE = "MARBLE";
    public static final String MATERIAL_OTHER = "OTHER";

    private final String title;
    private final String artisticStyle;
    private final String material;
    private final double marketValue;
    private final double weight;
    private boolean isSold;

    /**
     * Constructs a new Sculpture object with specified details.
     *
     * @param title The title of the sculpture.
     * @param artisticStyle The artistic style of the sculpture (must be one of the STYLE_ constants).
     * @param material The material from which the sculpture is made (must be one of the MATERIAL_ constants).
     * @param marketValue The market value of the sculpture in dollars.
     * @param weight The weight of the sculpture in kilograms.
     * @param isSold The sale status of the sculpture; true if already sold, false otherwise.
     */
    public Sculpture(String title, String artisticStyle, String material,
                     double marketValue, double weight, boolean isSold) {
        this.title = title;
        this.artisticStyle = artisticStyle;
        this.material = material;
        this.marketValue = marketValue;
        this.weight = weight;
        this.isSold = isSold;
    }

    public String getTitle() { return title; }
    public String getArtisticStyle() { return artisticStyle; }
    public String getMaterial() { return material; }
    public double getMarketValue() { return marketValue; }
    public double getWeight() { return weight; }
    public boolean isSold() { return isSold; }
    public void setSold(boolean sold) { isSold = sold; }

    /**
     * Returns a string representation of the sculpture with all its attributes formatted neatly.
     * This method is particularly useful for logging or displaying sculpture information directly to the user.
     *
     * @return A formatted string containing details of the sculpture including its title, style, material, value, weight, and sold status.
     */
    @Override
    public String toString() {
        return String.format("%s (%s, %s, $%.1f, %.1fkg, %s)",
                title, artisticStyle, material, marketValue, weight,
                isSold ? "Sold" : "Available");
    }
}
