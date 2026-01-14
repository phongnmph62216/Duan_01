/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package controller_banhang;

import javax.swing.JDialog;
import javax.swing.JFrame;
import ui.quetmabanhang;
import ui.themcoaoJDialog;

/**
 *
 * @author admin
 */
public interface banhangcontrollre {
    default void showJDialog(JDialog dialog){
dialog.setLocationRelativeTo(null);
dialog.setVisible(true);
}
    
    
    default void showquetmabanhangJDialog(JFrame frame){
this.showJDialog(new quetmabanhang(frame, true));

}
}
