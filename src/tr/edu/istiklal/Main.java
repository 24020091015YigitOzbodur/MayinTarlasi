package tr.edu.istiklal;

public class Main {
    public static void main(String[] args) {

        javax.swing.UIManager.put("Button.disabledText", java.awt.Color.BLACK);

        MayinTarlasi oyun = new MayinTarlasi();

        oyun.setVisible(true);
    }
}
