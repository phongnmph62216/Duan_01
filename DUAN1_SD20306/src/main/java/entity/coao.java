/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author admin
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class coao {
    int id;
    String ma_co_ao;
    String co_ao;

    public coao(String ma_co_ao, String co_ao) {
        this.ma_co_ao = ma_co_ao;
        this.co_ao = co_ao;
    }
    
    
    
}
