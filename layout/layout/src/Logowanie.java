import javax.swing.*;
import java.awt.*;

public class Logowanie extends JFrame {

    public Logowanie() {

        setTitle("Ekran Logowania");

        setLayout(new BorderLayout());

        JPanel panelGlowny = new JPanel(new GridLayout(2, 2));


        JLabel Uzytkownik = new JLabel(" Użytkownik:");
        JTextField textFieldUzytkownik = new JTextField(15);
        panelGlowny.add(Uzytkownik);
        panelGlowny.add(textFieldUzytkownik);

        JLabel Haslo = new JLabel(" Hasło:");
        JPasswordField passwordField = new JPasswordField(15);
        panelGlowny.add(Haslo);
        panelGlowny.add(passwordField);

        add(panelGlowny, BorderLayout.CENTER);

        JPanel panelPrzyciski = new JPanel(new FlowLayout());


        JButton przyciskZaloguj = new JButton(" Zaloguj ");
        JButton przyciskAnuluj = new JButton(" Anuluj ");

        panelPrzyciski.add(przyciskZaloguj);
        panelPrzyciski.add(przyciskAnuluj);

        add(panelPrzyciski, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        pack();

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Logowanie());
    }
}
