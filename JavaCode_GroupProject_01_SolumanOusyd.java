import javax.swing.JOptionPane;

public class JavaCode_GroupProject_01_SolumanOusyd {
    public static void main(String[] args) {
        String menu = "FC Barcelona - 2026 Season\n"
                + "1. View Players\n"
                + "2. View Coaches\n"
                + "3. Exit\n\n"
                + "Enter your choice:";

        String choice = JOptionPane.showInputDialog(menu);

        if (choice == null) {
            JOptionPane.showMessageDialog(null, "Program closed.");
        } else if (choice.equals("1")) {
            JOptionPane.showMessageDialog(null,
                    "Players:\n"
                            + "- Robert Lewandowski (ST)\n"
                            + "- Pedri (CM)\n"
                            + "- Gavi (CM)\n"
                            + "- Frenkie de Jong (CM)\n"
                            + "- Ronald Araujo (CB)\n"
                            + "- Marc-Andre ter Stegen (GK)");
        } else if (choice.equals("2")) {
            JOptionPane.showMessageDialog(null,
                    "Coaches:\n"
                            + "- Head Coach: Xavi Hernandez\n"
                            + "- Assistant Coach\n"
                            + "- Goalkeeping Coach\n"
                            + "- Fitness Coach");
        } else if (choice.equals("3")) {
            JOptionPane.showMessageDialog(null, "Goodbye!");
        } else {
            JOptionPane.showMessageDialog(null, "Invalid choice.");
        }
    }
}