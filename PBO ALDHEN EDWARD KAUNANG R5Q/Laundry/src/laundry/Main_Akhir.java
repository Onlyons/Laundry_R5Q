/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundry;

/**
 *
 * @author maula
 */
import javax.swing.SwingUtilities;
import laundry.FormLaundry_Akhir;

public class Main_Akhir {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() { //@Override
                new FormLaundry_Akhir().setVisible(true);
            }
        });
    }
}