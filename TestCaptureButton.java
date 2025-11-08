import javax.swing.*;

public class TestCaptureButton extends JFrame {
    public TestCaptureButton() {
        setTitle("Test Capture Button");
        setSize(350, 300);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JButton captureBtn = new JButton("Capture Face");
        captureBtn.setBounds(100, 120, 150, 40); // centered
        add(captureBtn);

        setVisible(true);
    }

    public static void main(String[] args) {
        new TestCaptureButton();
    }
}
