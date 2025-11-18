public class Pos {

    //will contain Meals Sales and PrePaiCards (typically more than one)
    //which will be represented by an object of type Meals Sales and an array of objects of type PrePaiCards.
    private Sales PSales;
    private PrePaiCard[] PPrePaiCard = null;


    //Constructor with 2 parameters to set the initial value of each attribute.
    //Be sure to set the attributes of PoS in such a way so as to avoid the risk of any privacy leaks
    public Pos(Sales Meals, PrePaiCard[] PPrePaiCard) {
        this.PSales = Meals;
        if (PPrePaiCard == null){
            this.PPrePaiCard = new PrePaiCard[0];
        }
        else {
            PrePaiCard[] p = new PrePaiCard[PPrePaiCard.length];
            for (int i = 0; i < PPrePaiCard.length; i++) {
                p[i] = PPrePaiCard[i];
            }
            this.PPrePaiCard = p;
        }
    }

    //A method which will return true if the total $ value of sales of two PoS objects are equal, and false otherwise.
    public boolean equal(Pos PPos) {
        return this.PSales.SalesTotal() == PPos.PSales.SalesTotal();
    }

    //A method which will return true if the number of each sales category of two PoS objects are equal, and false otherwise.
    public boolean equal2(Pos PPos) {
        return this.PSales.getBigSale() == PPos.PSales.getBigSale()
                && this.PSales.getFamilySale() == PPos.PSales.getFamilySale()
                && this.PSales.getJuniorSale() == PPos.PSales.getJuniorSale()
                && this.PSales.getMediumSale() == PPos.PSales.getMediumSale()
                && this.PSales.getTeenSale() == PPos.PSales.getTeenSale();
    }

    //A method which will return the total $ sales of a PoS.
    public int ReturnTotal() {
        return this.PSales.SalesTotal();
    }

    //A method which will return the number of prepaid cards in a PoS.
    public int ReturnNumOfPrepaidCard() {
        if(this.PPrePaiCard == null){
            return 0;
        }
        return this.PPrePaiCard.length;
    }

    //A method which will add a new PrePaiCard to the PoS
    public int AddNewPrePaiCard(PrePaiCard NewPrePaiCard) {
        //if Array is null.
        if (this.PPrePaiCard == null) {
            PrePaiCard[] p1 = new PrePaiCard[1];
            p1[0] = NewPrePaiCard;
            return 1;
        }
        //increase the number of elements in an array
        PrePaiCard[] p2 = new PrePaiCard[PPrePaiCard.length + 1];
        for (int i = 0; i < PPrePaiCard.length; i++) {
            p2[i] = PPrePaiCard[i];
        }
        p2[p2.length - 1] = NewPrePaiCard;
        this.PPrePaiCard = p2;
        return p2.length;
    }

    //A method which will remove a pre-paid card from the PoS.
    public boolean RemovePrePaidCard(int place) {
        if (this.PPrePaiCard == null || place >= PPrePaiCard.length) {
            return false;
        }
        PrePaiCard[] p3 = new PrePaiCard[PPrePaiCard.length - 1];
        for (int i = 0; i < place; i++) {
            p3[i] = PPrePaiCard[i];
        }
        for (int i = place+1; i < PPrePaiCard.length; i++) {
            p3[i-1] = PPrePaiCard[i];
        }
        this.PPrePaiCard = p3;
        return true;
    }

    //A method which will update the expiry day and month of a prepaid card.
    public void UpdateExpiryDM(int Day, int Month, int index) {
        PPrePaiCard[index].setExpiryDay(Day);
        PPrePaiCard[index].setExpiryMonth(Month);
    }

    //A method which will add meals sales to the PoS
    public int AddMealsSales(int junior, int teen, int big, int family, int medium) {
        PSales.setBigSale(PSales.getBigSale() + big);
        PSales.setFamilySale(PSales.getFamilySale() + family);
        PSales.setJuniorSale(PSales.getJuniorSale() + junior);
        PSales.setMediumSale(PSales.getMediumSale() + medium);
        PSales.setTeenSale(PSales.getTeenSale() + teen);
        return PSales.SalesTotal();
    }

    //method which will return true if the total $ amount sales value and the number
    //of pre-paid card of two PoS objects are equal, and false otherwise.
    public boolean equals(Pos PPos) {
        return this.PSales.SalesTotal() == PPos.PSales.SalesTotal() &&
                PPrePaiCard.length == PPos.PPrePaiCard.length;
    }

    //which will return a string clearly indicating the number of each meal sales category
    //as well as the details of each pre-paid card of the PoS.
    public String toString() {
        String s = "";
        s += PSales.toString();
        if (this.PPrePaiCard.length == 0) {
            s += ("\nNo PrePaidcards ");
        } else {
            for (int i = 0; i < PPrePaiCard.length; i++) {
                s = s +"\n" + PPrePaiCard[i].toString() ;
            }
        }
        return s;
    }

    //A method which will return a string with just the breakdown of the sales.
    public String Breakdown(){
        return PSales.toString();
    }

}
