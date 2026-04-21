import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ClockClass extends JFrame {
    private JLabel clockLabel;
    private JTextField hourField, minuteField;
    private JButton setAlarmButton;
    private LocalTime alarmTime = null;
    private Timer timer;

    public ClockClass() {
        setTitle("Clock and Alarm");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1));

        // Clock display
        clockLabel = new JLabel("", SwingConstants.CENTER);
        clockLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(clockLabel);

        // Alarm setting panel
        JPanel alarmPanel = new JPanel();
        alarmPanel.add(new JLabel("Set Alarm (HH:MM): "));
        hourField = new JTextField(2);
        minuteField = new JTextField(2);
        setAlarmButton = new JButton("Set Alarm");
        alarmPanel.add(hourField);
        alarmPanel.add(new JLabel(":"));
        alarmPanel.add(minuteField);
        alarmPanel.add(setAlarmButton);
        add(alarmPanel);

        // Status label
        JLabel statusLabel = new JLabel("No alarm set", SwingConstants.CENTER);
        add(statusLabel);

        // Set alarm button action
        setAlarmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int hour = Integer.parseInt(hourField.getText());
                    int minute = Integer.parseInt(minuteField.getText());
                    if (hour >= 0 && hour <= 23 && minute >= 0 && minute <= 59) {
                        alarmTime = LocalTime.of(hour, minute);
                        statusLabel.setText("Alarm set for " + alarmTime.format(DateTimeFormatter.ofPattern("HH:mm")));
                    } else {
                        JOptionPane.showMessageDialog(ClockClass.this, "Invalid time format. Use 00-23 for hours and 00-59 for minutes.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(ClockClass.this, "Please enter valid numbers for hour and minute.");
                }
            }
        });

        // Timer to update clock every second
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LocalTime now = LocalTime.now();
                clockLabel.setText(now.format(DateTimeFormatter.ofPattern("HH:mm:ss")));

                // Check alarm
                if (alarmTime != null && now.getHour() == alarmTime.getHour() &&
                    now.getMinute() == alarmTime.getMinute() && now.getSecond() == 0) {
                    JOptionPane.showMessageDialog(ClockClass.this, "Alarm! Time is " + alarmTime.format(DateTimeFormatter.ofPattern("HH:mm")));
                    alarmTime = null; // Reset alarm after triggering
                    statusLabel.setText("No alarm set");
                }
            }
        });
        timer.start();

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ClockClass();
            }
        });
    }
}