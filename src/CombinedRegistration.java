public class CombinedRegistration {
    Customer customer = new Customer();
    SimCard simCard = new SimCard();


    
    

    public CombinedRegistration() {
        
    }
    public CombinedRegistration(Customer customer, SimCard simCard) {
        this.customer = customer;
        this.simCard = simCard;
    }
    public Customer getCustomer() {
        return customer;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    public SimCard getSimCard() {
        return simCard;
    }
    public void setSimCard(SimCard simCard) {
        this.simCard = simCard;
    }
    
}
