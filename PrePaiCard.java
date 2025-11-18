/*
 * The PrePaiCard class represents a prepaid card with attributes such as card type,
 * card holder ID, and expiration date. It includes methods for initializing the card,
 * copying an existing card, accessing and modifying attributes, generating a string
 * representation, and checking equality with another PrePaiCard instance.
 */
public class PrePaiCard {

    // Private attributes of the PrePaiCard class
    private String cardType;
    private int cardHolderId;
    private int expiryDay = 0;
    private int expiryMonth = 0;

    // Constructor to initialize a PrePaiCard instance with provided values.
    public PrePaiCard(String cardType, int cardHolderId, int expiryDay, int expiryMonth) {

        // Assigning values to attributes, with validation for expiryDay and expiryMonth
        this.cardType = cardType;
        this.cardHolderId = cardHolderId;

        //the expiration day of the card (1-31)
        if (expiryDay >= 1 && expiryDay <= 31) {
            this.expiryDay = expiryDay;
        }

        //the expiration month of the card (1-12)
        if (expiryMonth >= 1 && expiryMonth <= 12) {
            this.expiryMonth = expiryMonth;
        }

    }

    //Copy constructor to create a new PrePaiCard instance based on an existing one.
    public PrePaiCard(PrePaiCard PPrePaiCard){
        this.cardType = PPrePaiCard.cardType;
        this.cardHolderId = PPrePaiCard.cardHolderId;
        this.expiryMonth = PPrePaiCard.expiryMonth;
        this.expiryDay = PPrePaiCard.expiryDay;
    }

    //Accessor methods for all private attributes.
    //Getter method for the card type.
    public String getcardType(){
        return cardType;
    }

    public int getcardHolderId() {
        return cardHolderId;
    }

    public int expiryDay() {
        return expiryDay;
    }

    public int expiryMonth() {
        return expiryMonth;
    }

    //Setter method for the card type.
    public void setCardType(String cardType){
        this.cardType = cardType;
    }

    public void setCardHolderId(int cardHolderId){
        this.cardHolderId =cardHolderId;
    }

    public void setExpiryDay(int expiryDay){
        this.expiryDay = expiryDay;
    }

    public void setExpiryMonth(int expiryMonth){
        this.expiryMonth = expiryMonth;
    }

    //Method to generate a string representation of the PrePaiCard instance.
    public String toString() {
        return 	cardType + " - " + cardHolderId +
                " - " + String.format("%02d", expiryDay) +
                "/" + String.format("%02d", expiryMonth);
    }

    //Method to check equality between two PrePaiCard instances.
    public boolean equals(PrePaiCard PprePaiCard) {
        return this.cardHolderId == PprePaiCard.cardHolderId
                && this.expiryDay == PprePaiCard.expiryDay
                && this.expiryMonth == PprePaiCard.expiryMonth
                && this.cardType.equals(PprePaiCard.cardType);
    }




}
