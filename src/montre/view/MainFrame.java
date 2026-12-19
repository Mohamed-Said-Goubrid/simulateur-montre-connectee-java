package montre.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.filechooser.FileNameExtensionFilter;

import montre.io.WatchIO;
import montre.model.BackgroundMode;
import montre.model.CaseShape;
import montre.model.DateDisplayMode;
import montre.model.DisplayMode;
import montre.model.OverlayElement;
import montre.model.SecondDisplayMode;
import montre.model.TimeSourceMode;
import montre.model.WatchModel;

/**
 * Fenêtre principale de l'application.
 */
public class MainFrame extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter INPUT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private WatchModel model;
    private final WatchPanel watchPanel;
    private final JComboBox<CaseShape> caseShapeCombo;
    private final JSpinner sizeSpinner;
    private final JComboBox<BackgroundMode> backgroundModeCombo;
    private final JButton primaryColorButton;
    private final JButton secondaryColorButton;
    private final JButton imageButton;
    private final JComboBox<DisplayMode> displayModeCombo;
    private final JComboBox<SecondDisplayMode> secondModeCombo;
    private final JComboBox<DateDisplayMode> dateModeCombo;
    private final JButton handColorButton;
    private final JButton secondHandColorButton;
    private final JButton digitalColorButton;
    private final JComboBox<String> fontCombo;
    private final JSpinner fontSizeSpinner;
    private final JComboBox<TimeSourceMode> timeSourceCombo;
    private final JTextField customStartField;
    private final JCheckBox dateCheck;
    private final JCheckBox heartCheck;
    private final JCheckBox batteryCheck;
    private final JCheckBox tempCheck;
    private final JLabel statusLabel;
    private final Timer timer;

    public MainFrame(WatchModel model) {
        super("Projet POO1 - Simulateur de montre connectée");
        this.model = model;
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout(8, 8));

        this.watchPanel = new WatchPanel(model);
        this.add(this.watchPanel, BorderLayout.CENTER);

        this.caseShapeCombo = new JComboBox<CaseShape>(CaseShape.values());
        this.sizeSpinner = new JSpinner(new SpinnerNumberModel(320, 180, 500, 10));
        this.backgroundModeCombo = new JComboBox<BackgroundMode>(BackgroundMode.values());
        this.primaryColorButton = createColorButton("Couleur 1");
        this.secondaryColorButton = createColorButton("Couleur 2");
        this.imageButton = new JButton("Choisir image");
        this.displayModeCombo = new JComboBox<DisplayMode>(DisplayMode.values());
        this.secondModeCombo = new JComboBox<SecondDisplayMode>(SecondDisplayMode.values());
        this.dateModeCombo = new JComboBox<DateDisplayMode>(DateDisplayMode.values());
        this.handColorButton = createColorButton("Aiguilles");
        this.secondHandColorButton = createColorButton("Secondes");
        this.digitalColorButton = createColorButton("Numérique");
        this.fontCombo = new JComboBox<String>(new String[] { "SansSerif", "Serif", "Monospaced", "Dialog" });
        this.fontSizeSpinner = new JSpinner(new SpinnerNumberModel(28, 12, 72, 2));
        this.timeSourceCombo = new JComboBox<TimeSourceMode>(TimeSourceMode.values());
        this.customStartField = new JTextField(16);
        this.dateCheck = new JCheckBox("Date");
        this.heartCheck = new JCheckBox("Rythme cardiaque");
        this.batteryCheck = new JCheckBox("Batterie");
        this.tempCheck = new JCheckBox("Température");
        this.statusLabel = new JLabel("Prêt");

        this.add(buildRightPanel(), BorderLayout.EAST);
        this.add(buildBottomPanel(), BorderLayout.SOUTH);
        this.setJMenuBar(buildMenuBar());

        installActions();
        refreshControlsFromModel();

        this.timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                watchPanel.repaint();
                updateStatusTime();
            }
        });
        this.timer.start();

        this.pack();
        this.setMinimumSize(new Dimension(1050, 720));
        this.setLocationRelativeTo(null);
    }

    private JButton createColorButton(String text) {
        JButton button = new JButton(text);
        button.setToolTipText(text);
        return button;
    }

    private JMenuBar buildMenuBar() {
        JMenuBar bar = new JMenuBar();
        JMenu fichier = new JMenu("Fichier");
        JMenuItem nouveau = new JMenuItem("Nouveau");
        JMenuItem ouvrir = new JMenuItem("Ouvrir...");
        JMenuItem enregistrer = new JMenuItem("Enregistrer...");
        JMenuItem quitter = new JMenuItem("Quitter");

        nouveau.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setModel(new WatchModel());
                setStatus("Nouveau projet créé.");
            }
        });
        ouvrir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadModel();
            }
        });
        enregistrer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveModel();
            }
        });
        quitter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        fichier.add(nouveau);
        fichier.add(ouvrir);
        fichier.add(enregistrer);
        fichier.addSeparator();
        fichier.add(quitter);

        JMenu aide = new JMenu("Aide");
        JMenuItem aPropos = new JMenuItem("À propos");
        aPropos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(MainFrame.this,
                        "Projet POO1 : simulateur de montre connectée\n"
                                + "- affichage analogique / numérique\n"
                                + "- éléments optionnels déplaçables\n"
                                + "- sauvegarde / chargement\n"
                                + "- simulation de temps",
                        "À propos", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        aide.add(aPropos);

        bar.add(fichier);
        bar.add(aide);
        return bar;
    }

    private JPanel buildRightPanel() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 8));

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        content.add(buildStylePanel());
        content.add(Box.createRigidArea(new Dimension(0, 8)));
        content.add(buildDisplayPanel());
        content.add(Box.createRigidArea(new Dimension(0, 8)));
        content.add(buildOptionsPanel());
        content.add(Box.createRigidArea(new Dimension(0, 8)));
        content.add(buildSimulationPanel());
        content.add(Box.createRigidArea(new Dimension(0, 8)));
        content.add(buildFilePanel());
        content.add(Box.createVerticalGlue());

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setPreferredSize(new Dimension(360, 620));
        root.add(scrollPane, BorderLayout.CENTER);
        return root;
    }

    private JPanel buildStylePanel() {
        JPanel panel = createSectionPanel("Boîtier et fond");
        GridBagConstraints gbc = baseConstraints();

        addLabel(panel, gbc, 0, "Forme :");
        addField(panel, gbc, 1, this.caseShapeCombo);

        addLabel(panel, gbc, 2, "Taille :");
        addField(panel, gbc, 3, this.sizeSpinner);

        addLabel(panel, gbc, 4, "Fond :");
        addField(panel, gbc, 5, this.backgroundModeCombo);

        addLabel(panel, gbc, 6, "Couleur 1 :");
        addField(panel, gbc, 7, this.primaryColorButton);

        addLabel(panel, gbc, 8, "Couleur 2 :");
        addField(panel, gbc, 9, this.secondaryColorButton);

        addLabel(panel, gbc, 10, "Image :");
        addField(panel, gbc, 11, this.imageButton);
        return panel;
    }

    private JPanel buildDisplayPanel() {
        JPanel panel = createSectionPanel("Affichage");
        GridBagConstraints gbc = baseConstraints();

        addLabel(panel, gbc, 0, "Mode :");
        addField(panel, gbc, 1, this.displayModeCombo);

        addLabel(panel, gbc, 2, "Secondes :");
        addField(panel, gbc, 3, this.secondModeCombo);

        addLabel(panel, gbc, 4, "Date :");
        addField(panel, gbc, 5, this.dateModeCombo);

        addLabel(panel, gbc, 6, "Aiguilles :");
        addField(panel, gbc, 7, this.handColorButton);

        addLabel(panel, gbc, 8, "Secondes :");
        addField(panel, gbc, 9, this.secondHandColorButton);

        addLabel(panel, gbc, 10, "Texte num. :");
        addField(panel, gbc, 11, this.digitalColorButton);

        addLabel(panel, gbc, 12, "Police :");
        addField(panel, gbc, 13, this.fontCombo);

        addLabel(panel, gbc, 14, "Taille police :");
        addField(panel, gbc, 15, this.fontSizeSpinner);
        return panel;
    }

    private JPanel buildOptionsPanel() {
        JPanel panel = createSectionPanel("Éléments optionnels");
        GridBagConstraints gbc = baseConstraints();

        this.dateCheck.setOpaque(false);
        this.heartCheck.setOpaque(false);
        this.batteryCheck.setOpaque(false);
        this.tempCheck.setOpaque(false);

        addFullWidth(panel, gbc, 0, this.dateCheck);
        addFullWidth(panel, gbc, 1, this.heartCheck);
        addFullWidth(panel, gbc, 2, this.batteryCheck);
        addFullWidth(panel, gbc, 3, this.tempCheck);

        JLabel info = new JLabel("Les éléments sont déplaçables à la souris.");
        info.setFont(info.getFont().deriveFont(Font.ITALIC, 12f));
        addFullWidth(panel, gbc, 4, info);
        return panel;
    }

    private JPanel buildSimulationPanel() {
        JPanel panel = createSectionPanel("Simulation");
        GridBagConstraints gbc = baseConstraints();

        addLabel(panel, gbc, 0, "Source :");
        addField(panel, gbc, 1, this.timeSourceCombo);

        addLabel(panel, gbc, 2, "Départ :");
        addField(panel, gbc, 3, this.customStartField);

        JLabel info = new JLabel("Format : yyyy-MM-dd HH:mm:ss");
        info.setFont(info.getFont().deriveFont(Font.ITALIC, 12f));
        addFullWidth(panel, gbc, 4, info);
        return panel;
    }

    private JPanel buildFilePanel() {
        JPanel panel = createSectionPanel("Actions");
        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        buttonRow.setOpaque(false);

        JButton applyButton = new JButton("Appliquer");
        JButton saveButton = new JButton("Enregistrer");
        JButton loadButton = new JButton("Ouvrir");
        JButton resetButton = new JButton("Réinitialiser");

        applyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                applyControlsToModel();
                setStatus("Modifications appliquées.");
            }
        });
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveModel();
            }
        });
        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadModel();
            }
        });
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setModel(new WatchModel());
                setStatus("Valeurs réinitialisées.");
            }
        });

        buttonRow.add(applyButton);
        buttonRow.add(saveButton);
        buttonRow.add(loadButton);
        buttonRow.add(resetButton);
        panel.add(buttonRow, new GridBagConstraints());
        return panel;
    }

    private JPanel buildBottomPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        this.statusLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
        panel.add(this.statusLabel, BorderLayout.CENTER);
        updateStatusTime();
        return panel;
    }

    private JPanel createSectionPanel(String title) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)), title));
        panel.setOpaque(true);
        panel.setBackground(UIManager.getColor("Panel.background"));
        panel.setAlignmentX(LEFT_ALIGNMENT);
        return panel;
    }

    private GridBagConstraints baseConstraints() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        return gbc;
    }

    private void addLabel(JPanel panel, GridBagConstraints gbc, int row, String text) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.0;
        panel.add(new JLabel(text), gbc);
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int row, java.awt.Component component) {
        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.weightx = 1.0;
        panel.add(component, gbc);
    }

    private void addFullWidth(JPanel panel, GridBagConstraints gbc, int row, java.awt.Component component) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        panel.add(component, gbc);
        gbc.gridwidth = 1;
    }

    private void installActions() {
        this.primaryColorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chooseColor(primaryColorButton, model.getStyle().getBackgroundStyle().getPrimaryColor());
            }
        });
        this.secondaryColorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chooseColor(secondaryColorButton, model.getStyle().getBackgroundStyle().getSecondaryColor());
            }
        });
        this.handColorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chooseColor(handColorButton, model.getStyle().getHandColor());
            }
        });
        this.secondHandColorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chooseColor(secondHandColorButton, model.getStyle().getSecondHandColor());
            }
        });
        this.digitalColorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chooseColor(digitalColorButton, model.getStyle().getDigitalColor());
            }
        });
        this.imageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chooseBackgroundImage();
            }
        });
    }

    private void chooseColor(JButton button, Color initial) {
        Color chosen = JColorChooser.showDialog(this, "Choisir une couleur", initial);
        if (chosen != null) {
            button.setBackground(chosen);
            button.setForeground(contrastColor(chosen));
        }
    }

    private Color contrastColor(Color color) {
        int value = (color.getRed() * 299 + color.getGreen() * 587 + color.getBlue() * 114) / 1000;
        return value >= 128 ? Color.BLACK : Color.WHITE;
    }

    private void chooseBackgroundImage() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Images", "jpg", "jpeg", "png", "gif", "bmp"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            this.model.getStyle().getBackgroundStyle().setImagePath(file.getAbsolutePath());
            this.backgroundModeCombo.setSelectedItem(BackgroundMode.IMAGE);
            setStatus("Image sélectionnée : " + file.getName());
            this.watchPanel.repaint();
        }
    }

    private void refreshControlsFromModel() {
        this.caseShapeCombo.setSelectedItem(this.model.getStyle().getCaseShape());
        this.sizeSpinner.setValue(Integer.valueOf(this.model.getStyle().getSize()));
        this.backgroundModeCombo.setSelectedItem(this.model.getStyle().getBackgroundStyle().getMode());
        this.primaryColorButton.setBackground(this.model.getStyle().getBackgroundStyle().getPrimaryColor());
        this.primaryColorButton.setForeground(contrastColor(this.primaryColorButton.getBackground()));
        this.secondaryColorButton.setBackground(this.model.getStyle().getBackgroundStyle().getSecondaryColor());
        this.secondaryColorButton.setForeground(contrastColor(this.secondaryColorButton.getBackground()));
        this.displayModeCombo.setSelectedItem(this.model.getStyle().getDisplayMode());
        this.secondModeCombo.setSelectedItem(this.model.getStyle().getSecondDisplayMode());
        this.dateModeCombo.setSelectedItem(this.model.getStyle().getDateDisplayMode());
        this.handColorButton.setBackground(this.model.getStyle().getHandColor());
        this.handColorButton.setForeground(contrastColor(this.handColorButton.getBackground()));
        this.secondHandColorButton.setBackground(this.model.getStyle().getSecondHandColor());
        this.secondHandColorButton.setForeground(contrastColor(this.secondHandColorButton.getBackground()));
        this.digitalColorButton.setBackground(this.model.getStyle().getDigitalColor());
        this.digitalColorButton.setForeground(contrastColor(this.digitalColorButton.getBackground()));
        this.fontCombo.setSelectedItem(this.model.getStyle().getDigitalFontFamily());
        this.fontSizeSpinner.setValue(Integer.valueOf(this.model.getStyle().getDigitalFontSize()));
        this.timeSourceCombo.setSelectedItem(this.model.getTimeSourceMode());
        this.customStartField.setText(this.model.getCustomStartTime().format(INPUT_FORMAT));
        setCheckboxState(this.dateCheck, "Date");
        setCheckboxState(this.heartCheck, "Rythme cardiaque");
        setCheckboxState(this.batteryCheck, "Batterie");
        setCheckboxState(this.tempCheck, "Température");
    }

    private void setCheckboxState(JCheckBox checkBox, String elementName) {
        OverlayElement element = this.model.getElementByName(elementName);
        checkBox.setSelected(element != null && element.isVisible());
    }

    private void applyControlsToModel() {
        this.model.getStyle().setCaseShape((CaseShape) this.caseShapeCombo.getSelectedItem());
        this.model.getStyle().setSize(((Integer) this.sizeSpinner.getValue()).intValue());
        this.model.getStyle().getBackgroundStyle().setMode((BackgroundMode) this.backgroundModeCombo.getSelectedItem());
        this.model.getStyle().getBackgroundStyle().setPrimaryColor(this.primaryColorButton.getBackground());
        this.model.getStyle().getBackgroundStyle().setSecondaryColor(this.secondaryColorButton.getBackground());
        this.model.getStyle().setDisplayMode((DisplayMode) this.displayModeCombo.getSelectedItem());
        this.model.getStyle().setSecondDisplayMode((SecondDisplayMode) this.secondModeCombo.getSelectedItem());
        this.model.getStyle().setDateDisplayMode((DateDisplayMode) this.dateModeCombo.getSelectedItem());
        this.model.getStyle().setHandColor(this.handColorButton.getBackground());
        this.model.getStyle().setSecondHandColor(this.secondHandColorButton.getBackground());
        this.model.getStyle().setDigitalColor(this.digitalColorButton.getBackground());
        this.model.getStyle().setDigitalFontFamily((String) this.fontCombo.getSelectedItem());
        this.model.getStyle().setDigitalFontSize(((Integer) this.fontSizeSpinner.getValue()).intValue());
        this.model.setTimeSourceMode((TimeSourceMode) this.timeSourceCombo.getSelectedItem());

        try {
            this.model.setCustomStartTime(LocalDateTime.parse(this.customStartField.getText().trim(), INPUT_FORMAT));
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                    "La date de départ n'est pas valide. Format attendu : yyyy-MM-dd HH:mm:ss",
                    "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
            this.customStartField.requestFocus();
        }

        applyCheckbox(this.dateCheck, "Date");
        applyCheckbox(this.heartCheck, "Rythme cardiaque");
        applyCheckbox(this.batteryCheck, "Batterie");
        applyCheckbox(this.tempCheck, "Température");

        this.watchPanel.resetSimulationReference();
        this.watchPanel.repaint();
    }

    private void applyCheckbox(JCheckBox checkBox, String elementName) {
        OverlayElement element = this.model.getElementByName(elementName);
        if (element != null) {
            element.setVisible(checkBox.isSelected());
        }
    }

    private void saveModel() {
        applyControlsToModel();
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Projet montre (*.watch)", "watch"));
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".watch")) {
                file = new File(file.getParentFile(), file.getName() + ".watch");
            }
            try {
                WatchIO.save(this.model, file);
                setStatus("Projet enregistré : " + file.getName());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur pendant l'enregistrement : " + e.getMessage(),
                        "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void loadModel() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Projet montre (*.watch)", "watch"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                WatchModel loaded = WatchIO.load(chooser.getSelectedFile());
                setModel(loaded);
                setStatus("Projet chargé : " + chooser.getSelectedFile().getName());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erreur pendant le chargement : " + e.getMessage(),
                        "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void setModel(WatchModel model) {
        this.model = model;
        this.watchPanel.setModel(model);
        refreshControlsFromModel();
        this.watchPanel.repaint();
    }

    private void updateStatusTime() {
        LocalDateTime displayed = this.watchPanel.getDisplayedDateTime();
        this.statusLabel.setText("Heure affichée : " + displayed.format(INPUT_FORMAT)
                + "   |   Mode : " + this.model.getTimeSourceMode());
    }

    private void setStatus(String message) {
        this.statusLabel.setText(message);
    }
}
