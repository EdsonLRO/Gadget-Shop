
/**
 * MobilePhone Class
 * @author (Edson Oliveira)
 * @version (1.0)
 */

//extends Gadget means the MobilePhone is a Gadget. Get atributes from the Gadget blueprint (model, price, weight, size) and use them in this class.
public class MobilePhone extends Gadget{
    //This attribute only belongs to MobilePhones, not Gadgets.
    //private means it's locked inside this class.
    private int creditRemaining;
    //This is the constructor, the tool used to create a new Mobile Phone, it calls for all Gadget parameters plus the new creditRemaining.
    MobilePhone(String model, double price, int weight, String size, int creditRemaining){
        //super stands for Superclass or Parent Class, in this case is Gadget, this line takes the model, price, weight, and size that the user typed, and sends them to the Gadget blueprint.
        super(model, price, weight, size);
        //It takes the user input from private atribute and adds to this.creditRemaining.
        this.creditRemaining = creditRemaining;
    }
    //This is a getter method. If another part of the program needs to know how much credit is left, it calls this method and the phone returns the credit remaining.
    public int getCreditRemaining(){ return creditRemaining; }
    //This method allows the user to top up their phone credit.
    public String addCredit(int credit){
        //Check to make sure the user isn't trying to add a negative amount of credit or zero.
        if(credit > 0){
            //Take the current credit balance, add this new amount to it, and save the new total.
            this.creditRemaining += credit;
            //Returns a success message to be printed in the log area.
            return "Credit added. New balance: " + this.creditRemaining + " minutes.";
        } else {
            //If the user tried to add 0 or a negative number, it returns an error message instead.
            return "Error: Credit amount must be more than 0.";
        }
    }
    //This method simulates making a phone call, it needs the phone number to call and how many minutes the call will take.
    public String phoneCall(String phoneNumber, int duration){
        //Check if the phone actually has enough creditfor the requested duration.
        if(this.creditRemaining >= duration){
            //Take the current credit balance, subtract the duration from it and save the new total.
            this.creditRemaining -= duration;
            //Return a success message showing who was called and the new balance.
            return "Calling " + phoneNumber + " for " + duration + " minutes. Remaining credit: " + this.creditRemaining + " minutes.";
        } else {
            //If there is not enough credit, block the call and return a warning message.
            return "Insufficient credit! Need " + duration + " mins but only have " + creditRemaining + " mins.";
        }
    }
    //The Override note replaces the standard display method that was inherited from the Gadget parent.
    @Override
    public String display(){
        return super.display() + "\nCredit remaining: " + this.creditRemaining + " minutes.";
    }
}