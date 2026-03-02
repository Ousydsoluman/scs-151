import java.awt.*;
//Written by:Elijah Goodman - This edit allows for list storing and file readingand writing
import java.io.*;
import java.util.ArrayList;
import javax.swing.*;

public class JavaCode_GroupProject_02_POLISHED {
//Written by:Elijah Goodman - This code lets data come in from a csv file
private static final String FILE_NAME = "Data.csv";

public static void main(String[] args) {

    JFrame frame = new JFrame("Carolina Panthers 2026 Organization");
    frame.setSize(500, 350);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    JPanel panel = new JPanel(new GridLayout(5, 1));
    
    JButton playersButton = new JButton("View Players");
    JButton coachesButton = new JButton("View Coaches");
    JButton managersButton = new JButton("View Managers");
    JButton addButton = new JButton("Add New Member");
    JButton exitButton = new JButton("Exit");
    
            playersButton.addActionListener(e ->
            showData(frame, "Player"));


            coachesButton.addActionListener(e -> 
            showData(frame, "Coach"));

            managersButton.addActionListener(e ->
            showData(frame, "Manager"));

            addButton.addActionListener(e ->
                addNewMember(frame));

             exitButton.addActionListener(e -> System.exit(0));

             panel.add(playersButton);
             panel.add(coachesButton);
             panel.add(managersButton);
             panel.add(addButton);
             panel.add(exitButton);

             frame.add(panel);

             frame.setVisible(true);
}

//Written by:Elijah Goodman - This code is where files a read
private static ArrayList<String> readFromFile() {
    ArrayList<String> data = new ArrayList<>();
    
    try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
        String line;
        br.readLine();
        
        while ((line = br.readLine()) != null) {
            data.add(line);
    }

} catch (IOException e) {
    JOptionPane.showMessageDialog(null,
   "Error reading file.",
     "File Error",
           JOptionPane.ERROR_MESSAGE);
 }
   return data;
}

//Written by:Elijah Goodman - This code displays filtered data so its notgrouped in seperate strings
private static void showData(JFrame frame, String type) {

    ArrayList<String> data = readFromFile();
    StringBuilder output = new StringBuilder(type.toUpperCase() + "S\n\n");

    for (String line : data) {
        String[] parts = line.split(",");

        if (parts[0].equalsIgnoreCase(type)) {
            output.append(parts[1])
                  .append(" - ")
                  .append(parts[2])
                  .append("\n");
        }
}
JOptionPane.showMessageDialog(frame,
        output.toString(),
        "Panthers " + type + "s",
        JOptionPane.INFORMATION_MESSAGE);
}
//Written by:Elijah Goodman - This code writes to the csv file
private static void addNewMember(JFrame frame) {

    String type = JOptionPane.showInputDialog(frame,
    "Enter Type (Player/Coach/Manager):");


    String name = JOptionPane.showInputDialog(frame,
    "Enter Name:");

    String position = JOptionPane.showInputDialog(frame,
    "Enter Position/Title:");

    if (type == null || name == null || position == null) {
        return;
    }
//Added by: Ousyd Soluman - Prevent empty input valus
    if (type.trim().isEmpty()|| name.trim().isEmpty()){
        JOptionPane.showMessageDialog(frame,
        "All fields must be filled.",
        "Input Error",
        JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME,
true))) {
        bw.write(type + "," + name + "," + position);
        bw.newLine();

        JOptionPane.showMessageDialog(frame,
"New member added successfully!",
  "Success",
        JOptionPane.INFORMATION_MESSAGE);
} catch (IOException e) {
    JOptionPane.showMessageDialog(frame,
   "Error writing to file.",
     "File Error",
            JOptionPane.ERROR_MESSAGE);
 
        }
 
    }
}
