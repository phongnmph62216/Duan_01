/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DuAn_1.dao;

import DuAn1.entity.GiaoDich;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface GiaoDichDAO {
    List<GiaoDich> findById(int id);

    List<GiaoDich> findAll();

    List<GiaoDich> findBymakh(String ma);
}
