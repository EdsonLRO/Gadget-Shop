/**
 * MP3 Class
 * @author (Edson Oliveira)
 * @version (1.0)
 */
//We are creating a new blueprint called MP3_Player.
//extends Gadget means the MP3_Player is a Gadget. Get atributes from the Gadget blueprint (model, price, weight, size) and use them in this class.
public class MP3_Player extends Gadget
{
    //This attribute only belongs to MP3_Player, not Gadgets.
    //private means it's locked inside this class.
    private int availableMemory;
    //This is the constructor, the tool used to create a new MP3_Player, it calls for all Gadget parameters plus the new availableMemory.
    MP3_Player(String model, double price, int weight, String size, int availableMemory){
        //super stands for Superclass or Parent Class, in this case is Gadget, this line takes the model, price, weight, and size that the user typed, and sends them to the Gadget blueprint.
        super(model, price, weight, size);
        //It takes the user input from private atribute and adds to availableMemory.
        this.availableMemory = availableMemory;
    }
    //This is a getter method. If another part of the program needs to know how much memory is left, it calls this method to return the MP3 available memory.
    public int getAvailableMemory(){ return availableMemory; }
    //This method allows the user to download a music.
    public String downloadMusic(int memoryRequired){
        //Checks if the MP3 has enough memory to download the file.
        if(memoryRequired <= availableMemory){
            //The MP3 subtracts the availableMemory with the download size and show a message with memory remaing.
            availableMemory -= memoryRequired;
            //Returns the message to the log area.
            return "Music downloaded. Memory remaining: " + availableMemory + " MB.";
        } else {
            //If there is not enough memory print message in the log area.
            return "Not enough memory! Need " + memoryRequired + " MB but only have " + availableMemory + " MB.";
        }
    }
    //This method allows the user to delete the music.
    public String deleteMusic(int freeMemory){
        //It adds the size of the file deleted and adds to the free memory.
        availableMemory += freeMemory;
        //Returns a message with new available memory in the log area.
        return "Music deleted. Available memory: " + availableMemory + " MB.";
    }
    //The Override note replaces the standard display method that was inherited from the Gadget parent.
    @Override
    public String display(){
        return super.display() + "\nAvailable Memory: " + availableMemory + " MB.";
    }
}