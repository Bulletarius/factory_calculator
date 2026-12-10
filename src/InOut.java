import javax.swing.*;
import java.io.Serializable;

/**
 * Just a basic class to represent an input or an output
 * @author Patrik Novotný
 */
public class InOut implements Serializable {
    private final boolean output;
    private final String item;
    private final double countPS;
    private final boolean goal;

    public InOut(boolean goal, boolean output, JComboBox<String> item, JSpinner countPS){
        this.goal = goal;
        this.output = output;
        this.countPS = (double) countPS.getValue();
        this.item = (String) item.getSelectedItem();
    }

    public String getItem() {return item;}

    public boolean isOutput() {return output;}

    public double getCountPS() {return countPS;}

    public boolean isGoal() {return goal;}
}
