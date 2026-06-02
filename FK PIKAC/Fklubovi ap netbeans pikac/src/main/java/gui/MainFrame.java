package gui;

import dao.*;
import model.*;
import db.DatabaseConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.net.URI;
import java.sql.Date;
import java.util.List;

public class MainFrame extends JFrame {

    private DrzavaDAO drzavaDAO = new DrzavaDAO();
    private GradDAO gradDAO = new GradDAO();
    private KlubDAO klubDAO = new KlubDAO();
    private StadionDAO stadionDAO = new StadionDAO();
    private UtakmicaDAO utakmicaDAO = new UtakmicaDAO();

    private JComboBox<Drzava> cmbDrzava;
    private JComboBox<Grad> cmbGrad;
    private JComboBox<Klub> cmbKlub;
    private JLabel lblAmblem;
    private JLabel lblGrad;
    private JLabel lblStadion;
    private JLabel lblSajt;
    private JButton btnReset1;
    private JButton btnIzadji1;

    private JSpinner spinnerDatum;
    private JButton btnPrikazi;
    private JButton btnIzadji2;
    private JTable tableUtakmice;
    private DefaultTableModel tableModel;

    private JTextArea txtUputstvo;

    public MainFrame() {
        setTitle("The name of the game");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Podaci o klubovima", createTab1());
        tabbedPane.addTab("Pregled rezultata", createTab2());
        tabbedPane.addTab("Uputstvo", createTab3());

        add(tabbedPane);
    }

    private JPanel createTab1() {
        JPanel panel = new JPanel(null);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblDrzavaTitle = new JLabel("Država:");
        lblDrzavaTitle.setBounds(20, 20, 100, 25);
        panel.add(lblDrzavaTitle);

        JLabel lblGradTitle = new JLabel("Grad:");
        lblGradTitle.setBounds(200, 20, 100, 25);
        panel.add(lblGradTitle);

        JLabel lblKlubTitle = new JLabel("Klub:");
        lblKlubTitle.setBounds(380, 20, 100, 25);
        panel.add(lblKlubTitle);

        cmbDrzava = new JComboBox<>();
        cmbDrzava.setBounds(20, 45, 160, 25);
        panel.add(cmbDrzava);

        cmbGrad = new JComboBox<>();
        cmbGrad.setBounds(200, 45, 160, 25);
        cmbGrad.setEnabled(false);
        panel.add(cmbGrad);

        cmbKlub = new JComboBox<>();
        cmbKlub.setBounds(380, 45, 160, 25);
        cmbKlub.setEnabled(false);
        panel.add(cmbKlub);

        btnReset1 = new JButton("Reset pretrage");
        btnReset1.setBounds(570, 20, 130, 25);
        panel.add(btnReset1);

        btnIzadji1 = new JButton("Izađi");
        btnIzadji1.setBounds(570, 50, 130, 25);
        panel.add(btnIzadji1);

        JPanel infoPanel = new JPanel(null);
        infoPanel.setBorder(BorderFactory.createTitledBorder("Podaci o klubu:"));
        infoPanel.setBounds(20, 90, 840, 480);
        panel.add(infoPanel);

        lblAmblem = new JLabel();
        lblAmblem.setBounds(30, 30, 200, 200);
        lblAmblem.setBorder(BorderFactory.createEtchedBorder());
        lblAmblem.setHorizontalAlignment(JLabel.CENTER);
        lblAmblem.setVerticalAlignment(JLabel.CENTER);
        infoPanel.add(lblAmblem);

        lblGrad = new JLabel("Grad: ");
        lblGrad.setBounds(250, 40, 400, 25);
        lblGrad.setFont(new Font("Arial", Font.BOLD, 14));
        infoPanel.add(lblGrad);

        lblStadion = new JLabel("Stadion: ");
        lblStadion.setBounds(250, 80, 400, 25);
        lblStadion.setFont(new Font("Arial", Font.PLAIN, 14));
        infoPanel.add(lblStadion);

        lblSajt = new JLabel("Sajt: ");
        lblSajt.setBounds(250, 120, 550, 25);
        lblSajt.setFont(new Font("Arial", Font.PLAIN, 12));
        lblSajt.setForeground(Color.BLUE);
        lblSajt.setCursor(new Cursor(Cursor.HAND_CURSOR));
        infoPanel.add(lblSajt);

        loadDrzave();

        cmbDrzava.addActionListener(e -> {
            if (cmbDrzava.getSelectedIndex() > 0) {
                Drzava d = (Drzava) cmbDrzava.getSelectedItem();
                loadGradovi(d.getDrzavaID());
                cmbGrad.setEnabled(true);
            } else {
                cmbGrad.removeAllItems();
                cmbGrad.setEnabled(false);
                cmbKlub.removeAllItems();
                cmbKlub.setEnabled(false);
                clearClubInfo();
            }
        });

        cmbGrad.addActionListener(e -> {
            if (cmbGrad.getSelectedIndex() > 0) {
                Grad g = (Grad) cmbGrad.getSelectedItem();
                loadKlubovi(g.getGradID());
                cmbKlub.setEnabled(true);
            } else {
                cmbKlub.removeAllItems();
                cmbKlub.setEnabled(false);
                clearClubInfo();
            }
        });

        cmbKlub.addActionListener(e -> {
            if (cmbKlub.getSelectedIndex() > 0) {
                showClubInfo((Klub) cmbKlub.getSelectedItem());
            } else {
                clearClubInfo();
            }
        });

        btnReset1.addActionListener(e -> {
            cmbDrzava.setSelectedIndex(0);
        });

        btnIzadji1.addActionListener(e -> System.exit(0));

        lblSajt.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String url = lblSajt.getText().replace("Sajt: ", "").trim();
                if (!url.isEmpty() && !url.equals("Sajt:")) {
                    try {
                        Desktop.getDesktop().browse(new URI(url));
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(MainFrame.this, 
                            "Ne mogu otvoriti link: " + url);
                    }
                }
            }
        });

        return panel;
    }

    private void loadDrzave() {
        cmbDrzava.addItem(new Drzava(0, "Sve države"));
        for (Drzava d : drzavaDAO.getAllDrzave()) {
            cmbDrzava.addItem(d);
        }
    }

    private void loadGradovi(int drzavaID) {
        cmbGrad.removeAllItems();
        cmbGrad.addItem(new Grad(0, "Svi gradovi", 0));
        for (Grad g : gradDAO.getGradoviByDrzava(drzavaID)) {
            cmbGrad.addItem(g);
        }
    }

    private void loadKlubovi(int gradID) {
        cmbKlub.removeAllItems();
        cmbKlub.addItem(new Klub(0, "Svi klubovi", 0, "", "", "", "", 0));
        for (Klub k : klubDAO.getKluboviByGrad(gradID)) {
            cmbKlub.addItem(k);
        }
    }

    private void showClubInfo(Klub klub) {
        Grad grad = gradDAO.getGradByID(klub.getGradID());
        lblGrad.setText("Grad: " + (grad != null ? grad.getGrad() : "N/A"));

        Stadion stadion = stadionDAO.getStadionByID(klub.getStadionID());
        lblStadion.setText("Stadion: " + (stadion != null ? stadion.getNaziv() : "N/A"));

        String sajt = klub.getSajt();
        lblSajt.setText("Sajt: " + (sajt != null ? sajt : "N/A"));

        String amblemPath = klub.getAmblem();
        if (amblemPath != null && !amblemPath.isEmpty()) {
            File f = new File("klubovi/" + amblemPath);
            if (!f.exists()) f = new File(amblemPath);

            if (f.exists()) {
                ImageIcon icon = new ImageIcon(f.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
                lblAmblem.setIcon(new ImageIcon(img));
                lblAmblem.setText("");
            } else {
                showNoImage();
            }
        } else {
            showNoImage();
        }
    }

    private void showNoImage() {
        File f = new File("klubovi/no_image.jpg");
        if (f.exists()) {
            ImageIcon icon = new ImageIcon(f.getAbsolutePath());
            Image img = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
            lblAmblem.setIcon(new ImageIcon(img));
            lblAmblem.setText("");
        } else {
            lblAmblem.setIcon(null);
            lblAmblem.setText("Nema slike");
        }
    }

    private void clearClubInfo() {
        lblGrad.setText("Grad: ");
        lblStadion.setText("Stadion: ");
        lblSajt.setText("Sajt: ");
        lblAmblem.setIcon(null);
        lblAmblem.setText("Izaberite klub");
    }

    private JPanel createTab2() {
        JPanel panel = new JPanel(null);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblDatum = new JLabel("Datum utakmice:");
        lblDatum.setBounds(20, 20, 100, 25);
        panel.add(lblDatum);

        SpinnerDateModel model = new SpinnerDateModel();
        spinnerDatum = new JSpinner(model);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(spinnerDatum, "dd.MM.yyyy");
        spinnerDatum.setEditor(editor);
        spinnerDatum.setBounds(130, 20, 120, 25);
        panel.add(spinnerDatum);

        btnPrikazi = new JButton("Prikaži");
        btnPrikazi.setBounds(270, 20, 100, 25);
        panel.add(btnPrikazi);

        btnIzadji2 = new JButton("Izađi");
        btnIzadji2.setBounds(390, 20, 100, 25);
        panel.add(btnIzadji2);

        String[] cols = {"Stadion", "Domaća ekipa", "Golovi Domaća", "Golovi Gostujuća", "Gostujuća ekipa"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tableUtakmice = new JTable(tableModel);
        tableUtakmice.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableUtakmice.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane scroll = new JScrollPane(tableUtakmice);
        scroll.setBounds(20, 60, 840, 510);
        panel.add(scroll);

        btnPrikazi.addActionListener(e -> {
            java.util.Date d = (java.util.Date) spinnerDatum.getValue();
            loadUtakmice(new Date(d.getTime()));
        });

        btnIzadji2.addActionListener(e -> System.exit(0));

        return panel;
    }

    private void loadUtakmice(Date datum) {
        tableModel.setRowCount(0);
        List<Utakmica> lista = utakmicaDAO.getUtakmiceByDatum(datum);

        for (Utakmica u : lista) {
            tableModel.addRow(new Object[]{
                u.getNazivStadiona(),
                u.getDomacaEkipa(),
                u.getGolovaDomacin(),
                u.getGolovaGost(),
                u.getGostujucaEkipa()
            });
        }

        tableModel.fireTableDataChanged();

        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Nema utakmica za izabrani datum!", 
                "Informacija", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private JPanel createTab3() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        txtUputstvo = new JTextArea();
        txtUputstvo.setEditable(false);
        txtUputstvo.setLineWrap(true);
        txtUputstvo.setWrapStyleWord(true);
        txtUputstvo.setFont(new Font("Consolas", Font.PLAIN, 13));

        String text = 
            "UPUTSTVO ZA KORIŠĆENJE APLIKACIJE" +
            "1. TAB PODACI O KLUBOVIMA:" +
            "   • Izaberite DRŽAVU iz prvog padajućeg " +
            "   • Nakon toga omogući se izbor " +
            "   • Nakon izbora grada omogući se izbor KLUBA" +
            "   • Prikazuju se: emblema, grad, stadion, sajt kluba" +
            "   • Klik na sajt otvara stranicu u browseru" +
            "   • Reset pretrage vraća sve na početno stanje" +
            "2. TAB PREGLED REZULTATA:" +
            "   • Izaberite DATUM utakmice (dd.MM.yyyy)" +
            "   • Kliknite Prikaži da vidite sve utakmice" +
            "   • Tabela prikazuje: stadion, domaćin, golovi, gost" +
            "3. Dugme Izađi zatvara aplikaciju." +
            "STRUKTURA BAZE PODATAKA:" +
            "Drzava (DrzavaID, Naziv)" +
            "Grad (GradID, Grad, PozivniBroj, PostanskiBroj, BrojStanovnika, DrzavaID)" +
            "Stadion (StadionID, Naziv, Adresa, Kapacitet, BrojUlaza, GradID)" +
            "Klub (KlubID, NazivKluba, StadionID, Email, Sajt, ZiroRacun, Amblem, GradID)" +
            "Takmicenje (TakmicenjeID, Naziv) " +
            "Utakmica (UtakmicaID, DatumIgranja, VremeIgranja, TakmicenjeID, " +
            "DomacinID, GostID, GolovaDomacin, GolovaGost)" +
            "PROŠIRENJE:" +
            "Igrac (IgracID, Ime, Prezime, DatumRodjenja, DrzavaID)" +
            "IgracKlub (IgracKlubID, IgracID, KlubID, DatumOd, DatumDo)";

        txtUputstvo.setText(text);

        JScrollPane scroll = new JScrollPane(txtUputstvo);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        DatabaseConnection.testConnection();

        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}