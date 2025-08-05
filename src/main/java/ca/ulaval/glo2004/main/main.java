/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ca.ulaval.glo2004;
import ca.ulaval.glo2004.domain.*;

/**
 *
 * @author nicol
 */
public class main {

    /**
     * @param args the command line arguments
     */
     public static void main(String[] args) 
    {
        CNC nouvellecnc = new CNC(); //Debug line pour voir si mon constructeur plante. Impacte pas le reste du programme
        
        ca.ulaval.glo2004.gui.MainWindow mainWindow = new ca.ulaval.glo2004.gui.MainWindow();
        mainWindow.setVisible(true);
    }
    
}
