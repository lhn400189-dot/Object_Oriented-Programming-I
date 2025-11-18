/*
 * The Sales class represents a collection of sales for different categories,
 * each with its own price. It includes methods for manipulating and retrieving
 * sales data, calculating the total sales amount, providing a string representation
 * of the sales, and comparing sales instances for equality.
 */
public class Sales {

//static constants for the values of each of these sales
    private static final int JUNIOR_PRICE = 5;
    private static final int TEEN_PRICE = 10;
    private static final int MEDIUM_PRICE = 12;
    private static final int BIG_PRICE = 15;
    private static final int FAMILY_PRICE = 20;

    //// Instance variables representing sales quantities for each category
    private int juniorSale;
    private int teenSale;
    private int bigSale;
    private int mediumSale;
    private int familySale;

    //Constructor to initialize sales quantities for each category.
    public Sales(int juniorSale, int teenSale, int bigSale, int mediumSale, int familySale) {
        this.juniorSale = juniorSale;
        this.teenSale = teenSale;
        this.bigSale = bigSale;
        this.familySale = familySale;
        this.mediumSale = mediumSale;
    }

    //Copy constructor to create a new Sales instance based on an existing one.
    public Sales(Sales pSale){
        this.juniorSale = pSale.juniorSale;
        this.mediumSale = pSale.mediumSale;
        this.bigSale = pSale.bigSale;
        this.teenSale = pSale.teenSale;
        this.familySale = pSale.familySale;
    }

    //Getter methods to retrieve sales quantities for each category.
    public int getJuniorSale(){
        return juniorSale;
    }

    public int getTeenSale(){
        return teenSale;
    }

    public int getBigSale(){
        return bigSale;
    }

    public int getMediumSale(){
        return mediumSale;
    }

    public int getFamilySale(){
        return familySale;
    }

    //Setter methods to update sales quantities for each category.
    public void setJuniorSale(int juniorSale){
        this.juniorSale = juniorSale;
    }

    public void setTeenSale(int teenSale){
        this.teenSale = teenSale;
    }

    public void setBigSale(int bigSale){
        this.bigSale = bigSale;
    }

    public void setMediumSale(int mediumSale){
        this.mediumSale = mediumSale;
    }

    public void setFamilySale(int familySale){
        this.familySale = familySale;
    }

    //Method to add additional sales quantities for each category.
    public void addSales(){
        this.juniorSale += juniorSale;
        this.teenSale += teenSale;
        this.bigSale += bigSale;
        this.familySale += familySale;
        this.mediumSale += mediumSale;
    }

    //Method to calculate the total sales amount based on quantities and prices.
    public int SalesTotal() {
        return (juniorSale * JUNIOR_PRICE) + (teenSale * TEEN_PRICE) +
                (bigSale * BIG_PRICE) + (familySale * FAMILY_PRICE) +
                (mediumSale * MEDIUM_PRICE);
    }

    // Method to provide a string representation of the sales.
    public String toString() {
        return  juniorSale + " x $" +
                JUNIOR_PRICE + " + " + teenSale + " x $" +
                TEEN_PRICE + " + " + mediumSale + " x $" +
                MEDIUM_PRICE + " + " + bigSale + " x $" +
                BIG_PRICE + " + " + familySale + " x $" +
                FAMILY_PRICE;
    }

    //Method to check equality between two Sales instances based on sales quantities.
    public boolean equals(Sales pSale) {
        return  this.juniorSale == pSale.juniorSale
                && this.bigSale == pSale.bigSale
                && this.familySale == pSale.familySale
                && this.teenSale == pSale.teenSale
                && this.mediumSale == pSale.mediumSale;
    }
}
