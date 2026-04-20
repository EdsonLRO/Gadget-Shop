
/**
 * Gadget Class
 * @author (Edson Oliveira)
 * @version (1.0)
 */

//This is the main blueprint for a general Gadget, because Mobile Phone and MP3 Player extend this class, they will automatically inherit everything written in here.
public class Gadget
{
    //These are the attributes or the permanent memory slots for the Gadget.
    //private means other classes can't change these values, they are locked safely inside this class.
    private String model;
    private double price;
    private int weight;
    private String size;
    
    //This is the constructor used to create a new Gadget object, inside the parentheses are the parameters that ask for the initial details.
    Gadget(String model, double price, int weight, String size){
        //Save the temporary model the user gave us into this. specific gadget permanent model memory.
        this.model = model;
        this.price = price;
        this.weight = weight;
        this.size = size;
    }
    //These getter methods are windows that let other classes look at the data, if another class asks, What is the model?, this method returns the answer.
    public String getModel()  { 
        return model; 
    }
    //Explained above.
    public double getPrice()  { 
        return price; 
    }
    //Explained above.
    public int getWeight()    { 
        return weight; 
    }
    //Explained above.
    public String getSize()   { 
        return size; 
    }
    // This method grabs all the permanent attributes (model, price, weight, size) and formats them together into an organized, readable text.
    public String display(){
        //It returns the text to the GUI log area.
        return "Model: " + model + "\n" +
        "Price: £" + price + "\n" +
        "Weight: " + weight + "g\n" +
        "Size: " + size;
    }
    // This method grabs all the permanent attributes (model, price, weight, size) and formats them together into an organized, readable text.
    public void displayTerminal(){
        //Instead of returning the text to the GUI, it uses System.out.println to print the text directly to the hidden background terminal (the BlueJ console) for the programmer to see.
        System.out.println("Model: " + model + "\n" +
        "Price: £" + price + "\n" +
        "Weight: " + weight + "g\n" +
        "Size: " + size);
    }
}