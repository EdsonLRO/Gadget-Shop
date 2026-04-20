/**
 * Shop GUI
 * @author (Edson Oliveira)
 * @version (1.0)
 */

//import tells the computer to get these tools from the Java library.
//Application tool contains all the code needed to make the graphical window.
import javafx.application.Application;
//In JavaFX a Scene is the actual content inside the window, it holds the buttons, text, and colours.
import javafx.scene.Scene;
//The * tells the computer to grab every tool inside the library control folder, buttons, text fields, text areas, and labels all at once.
import javafx.scene.control.*;
//Pane is the blank canvas where you can place things using X and Y coordinates.
import javafx.scene.layout.Pane;
//Stage is the actual window frame, the box with the minimize, maximize, and X buttons at the top.
import javafx.stage.Stage;
//This is standard Java utility, not JavaFX, it uses ArrayList tool, which is a digital folder to store user inputs.
import java.util.ArrayList;

//public class creates a blueprint with the atributes that are going to be used.
//extends Application calls for javafx imported Application tool to use the code in that library to create the graphical window.
public class Shop_GUI extends Application {
    //private final means the text fields belong only to this window.
    //TextField creates a single line blank box where the user can type.
    private final TextField nameField       = new TextField();
    private final TextField priceField       = new TextField();
    private final TextField weightField      = new TextField();
    private final TextField sizeField        = new TextField();
    private final TextField creditField      = new TextField();
    private final TextField memoryField      = new TextField();
    private final TextField phoneField       = new TextField();
    private final TextField durationField    = new TextField();
    private final TextField downloadField    = new TextField();
    private final TextField indexField       = new TextField();
    private final TextArea logArea           = new TextArea();
    private final ArrayList<Gadget> gadgets  = new ArrayList<>();

    //Override is a special note, javafx already has a default start method in the background, but I am replacing it with my own instructions.
    @Override
    public void start(Stage stage) {
        //This creates a blank container where we can place our buttons and text.
        //Pane means we will use X and Y coordinates within the container for the layout.
        Pane root = new Pane();

        //Left column Text Fields
        //This creates a text on the screen that says "Model:".
        Label nameLabel = new Label("Model:");
        //This moves the text 20 pixels away from the left edge of the window.
        nameLabel.setLayoutX(20);
        //This moves the text 20 pixels down from the top edge of the window.
        nameLabel.setLayoutY(20);
        //This moves the actual typing box 200 pixels from the left edge.
        nameField.setLayoutX(200);
        //This moves the typing box 20 pixels down from the top edge.
        nameField.setLayoutY(20);
        
        //As explained above.
        Label priceLabel = new Label("Price (£):");
        priceLabel.setLayoutX(20);
        priceLabel.setLayoutY(55);
        priceField.setLayoutX(200);
        priceField.setLayoutY(55);
        
        //As explained above.
        Label weightLabel = new Label("Weight (g):");
        weightLabel.setLayoutX(20);
        weightLabel.setLayoutY(90);
        weightField.setLayoutX(200);
        weightField.setLayoutY(90);

        //As explained above.
        Label sizeLabel = new Label("Size:");
        sizeLabel.setLayoutX(20);
        sizeLabel.setLayoutY(125);
        sizeField.setLayoutX(200);
        sizeField.setLayoutY(125);

        //As explained above.
        Label creditLabel = new Label("Initial Credit (Mobile):");
        creditLabel.setLayoutX(20);
        creditLabel.setLayoutY(160);
        creditField.setLayoutX(200);
        creditField.setLayoutY(160);

        //Right column Text Fields
        //As explained above.
        Label memoryLabel = new Label("Initial Memory (MP3):");
        memoryLabel.setLayoutX(430);
        memoryLabel.setLayoutY(20);
        memoryField.setLayoutX(620);
        memoryField.setLayoutY(20);

        //As explained above.
        Label phoneLabel = new Label("Phone Number:");
        phoneLabel.setLayoutX(430);
        phoneLabel.setLayoutY(55);
        phoneField.setLayoutX(620);
        phoneField.setLayoutY(55);

        //As explained above.
        Label durationLabel = new Label("Call Duration (mins):");
        durationLabel.setLayoutX(430);
        durationLabel.setLayoutY(90);
        durationField.setLayoutX(620);
        durationField.setLayoutY(90);

        //As explained above.
        Label downloadLabel = new Label("Download Size (MB):");
        downloadLabel.setLayoutX(430);
        downloadLabel.setLayoutY(125);
        downloadField.setLayoutX(620);
        downloadField.setLayoutY(125);

        //As explained above.
        Label indexLabel = new Label("Display Number (Index):");
        indexLabel.setLayoutX(430);
        indexLabel.setLayoutY(160);
        indexField.setLayoutX(620);
        indexField.setLayoutY(160);

        //Buttons row 1
        //This creates a new clickable button, the text in the parentheses is what the user will see written on the button.
        Button addMobileButton = new Button("Add Mobile");
        addMobileButton.setLayoutX(20);
        addMobileButton.setLayoutY(210);
        addMobileButton.setPrefWidth(150);

        //As explained above.
        Button addMP3Button = new Button("Add MP3");
        addMP3Button.setLayoutX(200);
        addMP3Button.setLayoutY(210);
        addMP3Button.setPrefWidth(150);

        //As explained above.
        Button makeCallButton = new Button("Make A Call");
        makeCallButton.setLayoutX(380);
        makeCallButton.setLayoutY(210);
        makeCallButton.setPrefWidth(150);

        //Buttons row 2
        //As explained above.
        Button downloadButton = new Button("Download Music");
        downloadButton.setLayoutX(20);
        downloadButton.setLayoutY(250);
        downloadButton.setPrefWidth(150);

        //As explained above.
        Button displayAllButton = new Button("Display All");
        displayAllButton.setLayoutX(200);
        displayAllButton.setLayoutY(250);
        displayAllButton.setPrefWidth(150);

        //As explained above.
        Button clearButton = new Button("ClearAll");
        clearButton.setLayoutX(380);
        clearButton.setLayoutY(250);
        clearButton.setPrefWidth(150);

        //Log area
        //The log area acts as the communication screen for the application, it displayes confirmation messages, errors, warnings and information related to gadgets.
        logArea.setLayoutX(20);
        logArea.setLayoutY(295);
        logArea.setPrefSize(760, 150);

        //Button actions
        //AddMobile Button
        //When the Add Mobile button is clicked, run this code.
        addMobileButton.setOnAction(e -> {
            //Try to run this code, and if something goes wrong jump to the catch block
            try {
                //Create a new MobilePhone object using the values typed into the text fields
                MobilePhone c = new MobilePhone(
                    // Get the text from the name input field
                    nameField.getText(),
                    //Get price from input field remove extra spaces (trim) and convert it into a decimal number.
                    Double.parseDouble(priceField.getText().trim()),
                    //Get weight form input field, remove extra spaces (trim) and convert it into a whole number.
                    Integer.parseInt(weightField.getText().trim()),
                    //Get the text from the size input field
                    sizeField.getText(),
                    //Get credit from input field, remove spaces (trim) and convert to a whole number
                    Integer.parseInt(creditField.getText().trim())      
                );
                //Saves the new mobilephone to gadgets list.
                gadgets.add(c);
                //It will index the new mobile phone in the list (lists start at 0, so minus 1).
                int index = gadgets.size() - 1; 
                //Print a message in the log area showing the position and details of the mobile phone just added.
                logArea.appendText("[" + index + "] Mobile added: " + c.display() + System.lineSeparator());
                //If the user types text instead of a number in price, weight or credit fields, catch the error.
            } catch (NumberFormatException ex) {
                //Show a popup error message telling the user what they did wrong.
                showError("Please enter valid numbers for Price, Weight and Credit."); 
            }
            
        });
        
        //MP3 Button
        //When Add MP3 Button is clicked, run this code.
        //As explained above.
        addMP3Button.setOnAction(e -> {
            try {
                MP3_Player c = new MP3_Player(
                    nameField.getText(),
                    Double.parseDouble(priceField.getText().trim()),
                    Integer.parseInt(weightField.getText().trim()),
                    sizeField.getText(),
                    Integer.parseInt(memoryField.getText().trim())
                );
                gadgets.add(c);
                int index = gadgets.size() - 1;
                logArea.appendText("[" + index + "] MP3 added: " + c.display() + System.lineSeparator());
            } catch (NumberFormatException ex) {
                showError("Please enter valid numbers for Price, Weight and Memory.");
            }
        });
        
        //Make Call Button
        //When Make a Call button i clicked, run this code.
        makeCallButton.setOnAction(e -> {
            try {
                //Read the display number box and convert it to a whole number.
                int index = Integer.parseInt(indexField.getText().trim());
                //Look inside the list and get the gadget located on that position.
                Gadget g = gadgets.get(index);
                //Confirm the item we got out is actually a MobilePhone not an MP3 player.
                if (g instanceof MobilePhone) {
                    //Use the gadget as a MobilePhone so we can use the phoneCall feature.
                    String result = ((MobilePhone) g).phoneCall(
                        phoneField.getText(),
                        Integer.parseInt(durationField.getText().trim())
                    );
                    //Print the result of the phone call on the log area.
                    logArea.appendText(result + System.lineSeparator());
                } else {
                    //If the gadget is not a phone, show an error message to the user.
                    showError("Gadget " + index + " is not a Mobile Phone.");
                }
            //Catch the error if the user types an index position number that doesn't exist yet.    
            } catch (IndexOutOfBoundsException ex) {
            //Popup error message to the user.
                showError("No gadget found at that index.");
            //Explained above.
            } catch (NumberFormatException ex) {
                showError("Please enter valid numbers for Duration and Index.");
            }
        });
        
        //Download Button
        //When Download Music button is clicked, run this code.
        //As explained above.
        downloadButton.setOnAction(e -> {
            try {
                int index = Integer.parseInt(indexField.getText().trim());
                Gadget g = gadgets.get(index);
                if (g instanceof MP3_Player) {
                    String result = ((MP3_Player) g).downloadMusic(
                        Integer.parseInt(downloadField.getText().trim())
                    );
                    logArea.appendText(result + System.lineSeparator());
                } else {
                    showError("Gadget " + index + " is not an MP3 Player.");
                }
            } catch (IndexOutOfBoundsException ex) {
                showError("No gadget found at that index.");
            } catch (NumberFormatException ex) {
                showError("Please enter valid numbers for Download Size and Index.");
            }
        });
        
        //Display All Button
        displayAllButton.setOnAction(e -> {
            //Check if our list of gadgets is empty.
            if (gadgets.isEmpty()) {
                //Print the message outcome in the log area.
                logArea.appendText("No gadgets added yet." + System.lineSeparator());
            } else {
                //Create a loop that starts at 0 and goes through every single item in our list.
                for (int i = 0; i < gadgets.size(); i++) {
                    //For each gadget, display its position number and all  details in the log area.
                    logArea.appendText("[" + i + "] " + gadgets.get(i).display() + System.lineSeparator());
                }
            }
        });
        
        //Clear All Button
        //Clear the text of input boxes and log area.
        clearButton.setOnAction(e ->{
            nameField.clear();
            priceField.clear();
            weightField.clear();
            sizeField.clear();
            creditField.clear();
            memoryField.clear();
            phoneField.clear();
            durationField.clear();
            downloadField.clear();
            indexField.clear();
            logArea.clear();
        });
        

        //Add everything to the screen
        //Attach all our labels, boxes, and buttons into the container.
        root.getChildren().addAll(
            nameLabel, nameField,
            priceLabel, priceField,
            weightLabel, weightField,
            sizeLabel, sizeField,
            creditLabel, creditField,
            memoryLabel, memoryField,
            phoneLabel, phoneField,
            durationLabel, durationField,
            downloadLabel, downloadField,
            indexLabel, indexField,
            addMobileButton, addMP3Button, makeCallButton,
            downloadButton, displayAllButton, clearButton,
            logArea
        );
        
        //Put the finished container inside the physical window frame and set the window width and height.
        stage.setScene(new Scene(root, 820, 470));
        //Write this text title in the top of the application window.
        stage.setTitle("Gadget Shop Inventory");
        //Make the window visible on the monitor.
        stage.show();
    }
    //Show error popups without repeating the same code.
    private void showError(String message){
        //Print the error in the background console for the programmer to see.
        System.out.println("ERROR: " + message);
        //Create a visual popup warning box.
        Alert alert = new Alert(Alert.AlertType.ERROR);
        //Set the text that appears at the top of the popup window.
        alert.setTitle("Error");
        //Bold text inside the popup window.
        alert.setHeaderText("Something went wrong");
        //Insert the specific error message into popup warning box.
        alert.setContentText(message);
        //Display the popup to the user and stop the rest of the app until user click OK.
        alert.showAndWait();
    }

    public static void main(String[] args) { 
        //Tell javafx to run and build the graphical interface designed above.
        launch(); 
    }
}