/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controller;

import DuAn1.entity.GiaoDich;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface GiaoDichController {
    List<GiaoDich> findById(int id);

    List<GiaoDich> findAll();

    List<GiaoDich> findByTen(String ten);
}
