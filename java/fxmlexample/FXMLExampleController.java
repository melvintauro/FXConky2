package fxmlexample;
 



import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.text.Text;

public class FXMLExampleController {
    @FXML 
    private Text actiontarget;
   
 // Runs automatically after FXML elements are loaded
    @FXML
    public void initialize() {
    	SystemInfo.systemInfo();
    	 actiontarget.setText(SystemInfo.systemInfo().get("CPU_Load"));
    }
    
    
    @FXML
    protected void handleSubmitButtonAction(ActionEvent event) {
       
   
            actiontarget.setText(SystemInfo.systemInfo().get("CPU_Load"));

    	
    }

}