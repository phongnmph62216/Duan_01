/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package controller_sanpham;

import javax.swing.JDialog;
import javax.swing.JFrame;
import ui.chitietsanphamJDialog;
import ui.quetMaQR;
import ui.readQRcode;
import ui.themSanphamJDialog;
import ui.themcoaoJDialog;
import ui.themkichthuocJDialog;
import ui.themloaisanphamJDialog;
import ui.themmausacJDialog;
import ui.themtayaoJDialog;
import ui.themthuonghieuJDialog;
import ui.themvaiaoJDialog;
import ui.themvatlieuJDialog;

/**
 *
 * @author admin
 */
public interface sanPhamcontroller {
    
    default void showJDialog(JDialog dialog){
dialog.setLocationRelativeTo(null);
dialog.setVisible(true);
}
    
    
    default void showthemcoaoJDialog(JFrame frame){
this.showJDialog(new themcoaoJDialog(frame, true));

}
    
    
      default void showthemkichthuocJDialog(JFrame frame){
this.showJDialog(new themkichthuocJDialog(frame, true));

}
      
        default void showthemloaisanphamJDialog(JFrame frame){
this.showJDialog(new themloaisanphamJDialog(frame, true));

}
        
          default void showthemmausacJDialog(JFrame frame){
this.showJDialog(new themmausacJDialog(frame, true));

}
          
            default void showthemtayaoJDialog(JFrame frame){
this.showJDialog(new themtayaoJDialog(frame, true));

}
            
              default void showthemthuonghieuJDialog(JFrame frame){
this.showJDialog(new themthuonghieuJDialog(frame, true));

}
                default void showthemvaiaoJDialog(JFrame frame){
this.showJDialog(new themvaiaoJDialog(frame, true));

}
                  default void showthemvatlieuJDialog(JFrame frame){
this.showJDialog(new themvatlieuJDialog(frame, true));

}
    
                            default void showthemmaQRJDialog(JFrame frame){
this.showJDialog(new readQRcode(frame, true));

}
                            
                                 default void showquetmaqrJDialog(JFrame frame){
this.showJDialog(new quetMaQR(frame, true));

}
                                 
                                 
                                 default void showthemsanphamJDialog(JFrame frame){
this.showJDialog(new themSanphamJDialog(frame, true));

}
                  
                                 
                                   default void showchitietsanphamJDialog(JFrame frame){
this.showJDialog(new chitietsanphamJDialog(frame, true));

}
                                 
}
