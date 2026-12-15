package week12;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LabStopwatch {
    static int seconds = 0;
    static int minutes = 0;
    static int recordCount = 0;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Lab Stopwatch");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new GridLayout(1, 2));

        JPanel timePanel = new JPanel(new BorderLayout());
        JLabel timeLabel = new JLabel("00:00");
        timeLabel.setFont(new Font("SansSerif", Font.BOLD, 40));
        timePanel.add(new JLabel("Elapsed time"), BorderLayout.NORTH);
        timePanel.add(timeLabel, BorderLayout.CENTER);

        JPanel recordedPanel = new JPanel(new BorderLayout());
        JTextArea recordedTimesArea = new JTextArea(5, 12);
        recordedTimesArea.setEditable(false);
        recordedTimesArea.setBackground(frame.getBackground());
        recordedPanel.add(new JLabel("Recorded times"), BorderLayout.NORTH);
        recordedPanel.add(new JScrollPane(recordedTimesArea), BorderLayout.CENTER);

        topPanel.add(timePanel);
        topPanel.add(recordedPanel);

        JPanel bottomPanel = new JPanel(new FlowLayout());
        JButton startButton = new JButton("Start");
        JButton stopButton = new JButton("Stop");
        JButton recordButton = new JButton("Record");
        JButton restartButton = new JButton("Restart");

        bottomPanel.add(startButton);
        bottomPanel.add(stopButton);
        bottomPanel.add(recordButton);
        bottomPanel.add(restartButton);

        frame.add(topPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                seconds++;
                if (seconds == 60) {
                    seconds = 0;
                    minutes++;
                }

                String minText = (minutes < 10) ? "0" + minutes : "" + minutes;
                String secText = (seconds < 10) ? "0" + seconds : "" + seconds;
                timeLabel.setText(minText + ":" + secText);
            }
        });

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.start();
            }
        });

        stopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.stop();
            }
        });

        recordButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                recordCount++;
                recordedTimesArea.append(recordCount + " " + timeLabel.getText() + "\n");
            }
        });

        restartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                seconds = 0;
                minutes = 0;
                recordCount = 0;
                timeLabel.setText("00:00");
                recordedTimesArea.setText("");
                timer.restart();
            }
        });

        frame.pack(); 
        frame.setVisible(true);
    }
}