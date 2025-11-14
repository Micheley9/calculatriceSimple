/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculatricesimplestgdgdp.gui.controleur_gui;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author HP ELITEBOOK
 */
public class CalculatriceControleur {

    //fixation de curseur
    public static void firstTextField(JTextField firstTextField) {
        firstTextField.requestFocusInWindow();
    }

    //Methode addition 
    public static float addition(JTextField premierNombreTextField, JTextField deuxiemeNombreTextField, JLabel resultatLabel) {
        float somme = 0;
        if (premierNombreTextField.getText().isEmpty() || deuxiemeNombreTextField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Veuillez saisir dans tous les champs");
        } else {
            float premierNombre = Float.parseFloat(premierNombreTextField.getText());
            float deuxiemeNombre = Float.parseFloat(deuxiemeNombreTextField.getText());
            somme = premierNombre + deuxiemeNombre;
            resultatLabel.setText("" + somme);
        }

        return somme;

    }

    //Methode soustration
    public static float soustraction(JTextField premierNombreTextField, JTextField deuxiemeNombreTextField, JLabel resultatLabel) {
        float diference = 0;
        if (premierNombreTextField.getText().isEmpty() || deuxiemeNombreTextField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Veuillez saisir dans tous les champs");
        } else {
            float premierNombre = Float.parseFloat(premierNombreTextField.getText());
            float deuxiemeNombre = Float.parseFloat(deuxiemeNombreTextField.getText());
            diference = premierNombre - deuxiemeNombre;
            resultatLabel.setText("" + diference);
        }

        return diference;

    }
    //Methode multiplication 

    public static float multiplication(JTextField premierNombreTextField, JTextField deuxiemeNombreTextField, JLabel resultatLabel) {
        float produit = 0;
        if (premierNombreTextField.getText().isEmpty() || deuxiemeNombreTextField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Veuillez saisir dans tous les champs");
        } else {
            float premierNombre = Float.parseFloat(premierNombreTextField.getText());
            float deuxiemeNombre = Float.parseFloat(deuxiemeNombreTextField.getText());
            produit = premierNombre * deuxiemeNombre;
            resultatLabel.setText("" + produit);
        }

        return produit;

    }
    //Methode division 

    public static float division(JTextField premierNombreTextField, JTextField deuxiemeNombreTextField, JLabel resultatLabel) {
        float quotient = 0;
        if (premierNombreTextField.getText().isEmpty() || deuxiemeNombreTextField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Veuillez saisir dans tous les champs");

        } else {
            float premierNombre = Float.parseFloat(premierNombreTextField.getText());
            float deuxiemeNombre = Float.parseFloat(deuxiemeNombreTextField.getText());

            if (deuxiemeNombre == 0) {
                resultatLabel.setText("indeterminé");

            } else {
                quotient = premierNombre / deuxiemeNombre;
                resultatLabel.setText("" + quotient);

            }
        }

        return quotient;
    }
}
