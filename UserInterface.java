import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.net.URL;

/**
 * UserInterface - Création de l'interface graphique du jeu.
 * Gère l'affichage du texte, des images et les interactions utilisateur.
 * * @author Mehdi
 * @version 1.2 (2026)
 */
public class UserInterface implements ActionListener
{
    private GameEngine aEngine;
    private JFrame     aMyFrame;
    private JTextField aEntryField;
    private JTextArea  aLog;
    private JLabel     aImage;
    private JButton    aButtonHelp;

    /**
     * Constructeur de l'interface.
     * @param pEngine Le moteur de jeu associé.
     */
    public UserInterface(final GameEngine pEngine)
    {
        this.aEngine = pEngine;
        this.createGUI();
    }

    /**
     * Affiche du texte dans la zone de log.
     * @param pText Texte à afficher.
     */
    public void println(final String pText)
    {
        this.aLog.append(pText + "\n");
        this.aLog.setCaretPosition(this.aLog.getDocument().getLength());
    }

    /**
     * Affiche une image dans la zone prévue à cet effet.
     * @param pImageName Nom du fichier image.
     */
    public void showImage(final String pImageName)
    {
        String vImagePath = "images/" + pImageName;
        URL vImageURL = this.getClass().getClassLoader().getResource(vImagePath);
        if ( vImageURL == null ) {
            this.println("Image non trouvée : " + vImagePath);
        } else {
            this.aImage.setIcon(new ImageIcon(vImageURL));
            this.aMyFrame.pack();
        }
    }

    /**
     * Active ou désactive la saisie de texte.
     * @param pOnOff true pour activer, false pour désactiver.
     */
    public void enable(final boolean pOnOff)
    {
        this.aEntryField.setEditable(pOnOff);
        this.aButtonHelp.setEnabled(pOnOff);
        if ( !pOnOff ) {
            this.aEntryField.removeActionListener(this);
            this.aButtonHelp.removeActionListener(this);
        }
    }

    /**
     * Construction de la fenêtre et des composants.
     */
    private void createGUI()
    {
        this.aMyFrame = new JFrame("Zuul Adventure - MODOS System");
        
        // Zone de texte (Sud)
        this.aEntryField = new JTextField(34);

        // Zone d'affichage log (Centre)
        this.aLog = new JTextArea();
        this.aLog.setEditable(false);
        this.aLog.setLineWrap(true);       // Va à la ligne au lieu de couper le texte
        this.aLog.setWrapStyleWord(true);  // ... et seulement entre deux mots
        JScrollPane vListScroller = new JScrollPane(this.aLog);
        vListScroller.setPreferredSize(new Dimension(200, 200));

        // Zone d'image (Nord)
        this.aImage = new JLabel();

        // Bouton Help (Est)
        this.aButtonHelp = new JButton("Help");

        // Organisation globale
        JPanel vMainPanel = new JPanel();
        vMainPanel.setLayout(new BorderLayout());
        
        vMainPanel.add(this.aImage, BorderLayout.NORTH); 
        vMainPanel.add(vListScroller, BorderLayout.CENTER);   
        vMainPanel.add(this.aEntryField, BorderLayout.SOUTH); 
        vMainPanel.add(this.aButtonHelp, BorderLayout.EAST);  

        this.aMyFrame.getContentPane().add(vMainPanel);

        // Écouteurs d'événements
        this.aEntryField.addActionListener(this);
        this.aButtonHelp.addActionListener(this);

        this.aMyFrame.pack();
        // Fermer la fenêtre arrête aussi le programme (utile hors de BlueJ)
        this.aMyFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.aMyFrame.setVisible(true);
        this.aEntryField.requestFocus();
    }

    /**
     * Gestionnaire des actions (clic bouton ou touche Entrée).
     */
    @Override
    public void actionPerformed(final ActionEvent pE)
    {
        // On vérifie la source de l'événement
        if ( pE.getSource() == this.aButtonHelp ) {
            // Si c'est le bouton, on force la commande help
            this.aEngine.interpretCommand("help");
        } else {
            // Sinon, c'est la ligne de saisie
            this.processCommand();
        }
    }

    /**
     * Lit le contenu du champ texte et l'envoie au moteur.
     */
    private void processCommand()
    {
        String vInput = this.aEntryField.getText();
        this.aEntryField.setText("");
        this.aEngine.interpretCommand(vInput);
    }
}