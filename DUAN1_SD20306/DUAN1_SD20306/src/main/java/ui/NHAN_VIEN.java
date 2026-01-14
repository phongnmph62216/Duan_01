/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package ui;


import DuAn1.dao.impl.NhanVienDAOImpl;
import DuAn1.entity.Email;
import DuAn1.entity.NhanVien;
import DuAn_1.dao.NhanVienDAO;
import com.toedter.calendar.JDateChooser;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;

import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import javax.swing.table.DefaultTableModel;
import util.XIcon;
/**
 *
 * @author Admin
 */
public class NHAN_VIEN extends javax.swing.JInternalFrame {
//    private NhanVienDAO nhanvienDao;
   private String tenFileAnh = null;

    /**
     * Creates new form NHAN_VIEN
     */
    private NhanVienDAO dao = new NhanVienDAOImpl();

    public NHAN_VIEN() {

        initComponents();
        this.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        BasicInternalFrameUI ui = (BasicInternalFrameUI) this.getUI();
        ui.setNorthPane(null);

        List<NhanVien> list = dao.findAll();
        this.fillToTable(list);
        


        SwingUtilities.invokeLater(() -> {
            lbTimKiem.requestFocusInWindow();
        });
        txtTim.setText("Tìm kiếm mã NV,tên NV,....");
        txtTim.setForeground(java.awt.Color.GRAY);
        txtMaNV.setText("###");
         
    }

    private void fillToTable(List<NhanVien> list) {
        DefaultTableModel model = (DefaultTableModel) tblBang.getModel();
        model.setRowCount(0);
        Collections.reverse(list);
        int stt = 1;
        for (NhanVien nv : list) {
            model.addRow(new Object[]{
                stt++,
                nv.getMa_nhan_vien(),
                nv.getHo_va_ten(),
                nv.getTen_dang_nhap(),
                nv.getMat_khau(),
                nv.isChuc_vu() ? "Quản lý" : "Nhân viên",
                nv.getNgay_sinh(),
                nv.getGioi_tinh(),
                nv.isTrang_thai() ? "Đang làm" : "Đã nghỉ",
                nv.getDia_chi(),
                nv.getCan_cuoc(),
                nv.getEmail(),
                nv.getSo_dien_thoai(),
                nv.getAnh()
            });
        }
    }

    
    public void clearForm() {
        txtMaNV.setText("###");
        txtTen.setText("");
        txtTaiKhoan.setText("");
        txtMatKhau.setText("");
        txtCCCD.setText("");
        txtSDT.setText("");
        txtEmail.setText("");
        txtngaySinh.setDate(null);
        txtDiaChi.setText("");
        rdoNam.setSelected(true);
        rdoQuanly.setSelected(true);
        rdoDanglam.setSelected(true);
        lbAnh.setText("");
    }

    private NhanVien readForm() {
        NhanVien nv = new NhanVien();
        nv.setMa_nhan_vien(txtMaNV.getText().trim());
        nv.setHo_va_ten(txtTen.getText().trim());
        nv.setTen_dang_nhap(txtTaiKhoan.getText().trim());
        nv.setMat_khau(txtMatKhau.getText().trim());
        nv.setAnh(lbAnh.getText().trim());
        nv.setCan_cuoc(txtCCCD.getText().trim());
        nv.setSo_dien_thoai(txtSDT.getText().trim());
        nv.setEmail(txtEmail.getText().trim());
        nv.setNgay_sinh(txtngaySinh.getDate());
        nv.setDia_chi(txtDiaChi.getText().trim());
        nv.setGioi_tinh(rdoNam.isSelected() ? "Nam" : "Nữ");
        nv.setChuc_vu(rdoQuanly.isSelected());    
        nv.setTrang_thai(rdoDanglam.isSelected());
        nv.setNgay_tuyen_dung((Date) new java.util.Date());
          nv.setAnh(lbAnh.getText().trim());
        nv.setNgay_tao((Date) new java.util.Date());
        nv.setNgay_sua(null);
        nv.setNguoi_tao("admin");
        nv.setNguoi_sua(null);
        
        return nv;
    }

    private Date parseDate(String str) {
        String[] formats = {"dd/MM/yyyy", "yyyy-MM-dd"};
        for (String fmt : formats) {
            try {
                return (Date) new java.text.SimpleDateFormat(fmt).parse(str);
            } catch (java.text.ParseException e) {

            }
        }
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Ngày sai định dạng: " + str);
        return null;
    }

    private void loadMouse(int row) {
        if (row < 0) {
            return;
        }
        txtMaNV.setText(tblBang.getValueAt(row, 1).toString());
        txtTen.setText(tblBang.getValueAt(row, 2).toString());
        txtTaiKhoan.setText(tblBang.getValueAt(row, 3).toString());
        txtMatKhau.setText(tblBang.getValueAt(row, 4).toString());
        String chucVu = tblBang.getValueAt(row, 5).toString();
        if ("Quản lý".equalsIgnoreCase(chucVu)) {
            rdoQuanly.setSelected(true);
        } else {
            rdoNhanvien.setSelected(true);
        }
        try {
        String dateStr = tblBang.getValueAt(row, 6).toString();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = sdf.parse("2025-07-26");
        txtngaySinh.setDate(date);
    } catch (Exception e) {
        e.printStackTrace();
    }

        String gioiTinh = tblBang.getValueAt(row, 7).toString();
        if ("Nam".equalsIgnoreCase(gioiTinh)) {
            rdoNam.setSelected(true);
        } else {
            rdoNu.setSelected(true);
        }
        String trangThai = tblBang.getValueAt(row, 8).toString();
        if ("Đang làm".equalsIgnoreCase(trangThai)) {
            rdoDanglam.setSelected(true);
        } else {
            rdoDanghi.setSelected(true);
        }
        txtDiaChi.setText(tblBang.getValueAt(row, 9).toString());
        txtCCCD.setText(tblBang.getValueAt(row, 10).toString());
        txtEmail.setText(tblBang.getValueAt(row, 11).toString());
        txtSDT.setText(tblBang.getValueAt(row, 12).toString());
        lbAnh.setText(tblBang.getValueAt(row, 13).toString());
    }

    
    private void timKiem() {
    String keyword = txtTim.getText().trim().toLowerCase();
    DefaultTableModel model = (DefaultTableModel) tblBang.getModel();
    model.setRowCount(0);

    List<NhanVien> danhSach = dao.findAll();
    int stt = 1;

    for (NhanVien nv : danhSach) {
        String maNV = nv.getMa_nhan_vien().toLowerCase();
        String HoTen = nv.getHo_va_ten().toLowerCase();
        String ChucVu = String.valueOf(nv.isChuc_vu()).toLowerCase();
        String gioiTinh = nv.getGioi_tinh();
        String ngaySinh = String.valueOf(nv.getNgay_sinh()).toLowerCase();
        String DiaChi = nv.getDia_chi();
        String Trangthai = String.valueOf(nv.isTrang_thai()).toLowerCase();
        String cccd = nv.getCan_cuoc();
        String email = nv.getEmail();
        String sdt = nv.getSo_dien_thoai();
        
        if (maNV.toLowerCase().contains(keyword.toLowerCase()) ||
            HoTen.toLowerCase().contains(keyword.toLowerCase()) ||
            ChucVu.toLowerCase().contains(keyword.toLowerCase()) ||
            DiaChi.toLowerCase().contains(keyword.toLowerCase()) ||
            Trangthai.toLowerCase().contains(keyword.toLowerCase()) ||  
            cccd.toLowerCase().contains(keyword.toLowerCase()) ||  
            email.toLowerCase().contains(keyword.toLowerCase()) ||   
            ngaySinh.toLowerCase().contains(keyword.toLowerCase()) ||      
            sdt.contains(keyword) ||    
            gioiTinh.toLowerCase().contains(keyword)) {
            
            model.addRow(new Object[]{
                stt++,
                nv.getMa_nhan_vien(),
                nv.getHo_va_ten(),
                nv.isChuc_vu(),
                nv.getNgay_sinh(),
                nv.getGioi_tinh(),
                nv.isTrang_thai(),
                nv.getDia_chi(),
                nv.getCan_cuoc(),
                nv.getEmail(),
                nv.getSo_dien_thoai()
            });
        }
    }
}
    
    
  

    
    
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtMaNV = new javax.swing.JTextField();
        txtTen = new javax.swing.JTextField();
        txtCCCD = new javax.swing.JTextField();
        txtSDT = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtDiaChi = new javax.swing.JTextField();
        lable = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa1 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        txtngaySinh = new com.toedter.calendar.JDateChooser();
        btnEmail = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        rdoNu = new javax.swing.JRadioButton();
        rdoNam = new javax.swing.JRadioButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        txtTim = new javax.swing.JTextField();
        lbTimKiem = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBang = new javax.swing.JTable();
        rdoQuanly = new javax.swing.JRadioButton();
        rdoNhanvien = new javax.swing.JRadioButton();
        rdoDanglam = new javax.swing.JRadioButton();
        rdoDanghi = new javax.swing.JRadioButton();
        jLabel10 = new javax.swing.JLabel();
        txtTaiKhoan = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtMatKhau = new javax.swing.JTextField();
        lbAnh = new javax.swing.JLabel();
        btnLayAnh = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(1122, 752));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(1122, 752));

        jLabel1.setText("Mã Nhân Viên :");

        jLabel2.setText("Tên Nhân Viên :");

        jLabel3.setText("CCCD :");

        jLabel4.setText("SĐT :");

        jLabel5.setText("Email :");

        jLabel6.setText("Ngày Sinh :");

        jLabel7.setText("Địa Chỉ :");

        txtMaNV.setEditable(false);
        txtMaNV.setBackground(new java.awt.Color(255, 255, 255));
        txtMaNV.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtMaNV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMaNVActionPerformed(evt);
            }
        });

        txtTen.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        txtCCCD.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        txtSDT.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        txtEmail.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        txtDiaChi.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtDiaChi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDiaChiActionPerformed(evt);
            }
        });

        lable.setText("Giới tính :");

        jLabel9.setText("Chức vụ :");

        btnThem.setBackground(new java.awt.Color(255, 153, 102));
        btnThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btnThem.setText("Thêm ");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        btnSua.setBackground(new java.awt.Color(255, 153, 102));
        btnSua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/reset.png"))); // NOI18N
        btnSua.setText("Sửa");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        btnXoa1.setBackground(new java.awt.Color(255, 153, 102));
        btnXoa1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/xoa.png"))); // NOI18N
        btnXoa1.setText("Khóa");
        btnXoa1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoa1ActionPerformed(evt);
            }
        });

        jLabel8.setText("Trạng thái");

        txtngaySinh.setDateFormatString("yyyy-MM-dd");

        btnEmail.setBackground(new java.awt.Color(255, 153, 102));
        btnEmail.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/guigmail.png"))); // NOI18N
        btnEmail.setText("Gửi Email");
        btnEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmailActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        buttonGroup1.add(rdoNu);
        rdoNu.setText("Nữ");

        buttonGroup1.add(rdoNam);
        rdoNam.setSelected(true);
        rdoNam.setText("Nam");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(rdoNam)
                .addGap(18, 18, 18)
                .addComponent(rdoNu)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdoNu)
                    .addComponent(rdoNam))
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createTitledBorder("Tìm kiếm nhân viên")));

        txtTim.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtTim.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtTimFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtTimFocusLost(evt);
            }
        });
        txtTim.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTimKeyReleased(evt);
            }
        });

        lbTimKiem.setText("Tìm kiếm :");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTim, javax.swing.GroupLayout.PREFERRED_SIZE, 649, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(32, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lbTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(txtTim, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        tblBang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "STT", "Mã nhân viên", "Họ và tên", "Tài Khoản", "Mật Khẩu", "Chức vụ", "Ngày sinh", "Giới tính", "Trạng thái", "Địa chỉ", "CCCD", "Email", "SĐT", "Ảnh"
            }
        ));
        tblBang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblBang);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1094, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(43, Short.MAX_VALUE))
        );

        buttonGroup2.add(rdoQuanly);
        rdoQuanly.setSelected(true);
        rdoQuanly.setText("Quản lý");

        buttonGroup2.add(rdoNhanvien);
        rdoNhanvien.setText("Nhân viên");

        buttonGroup3.add(rdoDanglam);
        rdoDanglam.setSelected(true);
        rdoDanglam.setText("Đang làm");

        buttonGroup3.add(rdoDanghi);
        rdoDanghi.setText("Đã Nghỉ");

        jLabel10.setText("Tài Khoản :");

        jLabel11.setText("Mật Khẩu :");

        lbAnh.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnLayAnh.setBackground(new java.awt.Color(255, 153, 102));
        btnLayAnh.setText("Lấy Ảnh");
        btnLayAnh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLayAnhActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtCCCD, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTen, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtTaiKhoan, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addGap(13, 13, 13)
                                            .addComponent(lable, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txtMatKhau)))))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(rdoQuanly)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(rdoNhanvien)
                                        .addGap(183, 183, 183))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(rdoDanglam)
                                        .addGap(18, 18, 18)
                                        .addComponent(rdoDanghi)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(353, 353, 353))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(72, 72, 72)
                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(47, 47, 47)
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtngaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE)
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(146, 146, 146)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnLayAnh, javax.swing.GroupLayout.DEFAULT_SIZE, 122, Short.MAX_VALUE)
                            .addComponent(lbAnh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(55, 55, 55)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnXoa1, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSua, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnThem, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE))
                        .addGap(43, 43, 43))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 1110, Short.MAX_VALUE)))
                .addContainerGap())
        );

        jPanel1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnEmail, btnSua, btnThem, btnXoa1});

        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(txtSDT, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(txtMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(txtTen, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(3, 3, 3)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(txtCCCD, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(txtTaiKhoan, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE))
                                        .addGap(12, 12, 12))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGap(10, 10, 10)
                                                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(12, 12, 12)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtngaySinh, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(txtDiaChi, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addComponent(lbAnh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(22, 22, 22)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(rdoDanglam, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(rdoDanghi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(txtMatKhau, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE))
                                        .addGap(0, 0, Short.MAX_VALUE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lable, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(rdoQuanly, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(rdoNhanvien, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(18, 18, 18))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(33, 33, 33)
                                        .addComponent(btnLayAnh, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnXoa1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(76, 76, 76))
        );

        jPanel1Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btnEmail, btnSua});

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 697, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 19, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
         try {
        NhanVien p = readForm();
        if (p == null) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Dữ liệu không hợp lệ.");
            return;
        }

        // === KIỂM TRA TRỐNG TẤT CẢ ===
        if (p.getMa_nhan_vien().trim().isEmpty() ||
            p.getHo_va_ten().trim().isEmpty() ||
            txtngaySinh.getDate() == null ||
            p.getDia_chi().trim().isEmpty() ||
            p.getCan_cuoc().trim().isEmpty() ||
            p.getEmail().trim().isEmpty() ||
            p.getSo_dien_thoai().trim().isEmpty()) {
            
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Vui lòng điền đầy đủ tất cả thông tin.");
            return;
        }

        // === KIỂM TRA ĐỊNH DẠNG ===
        if (!p.getCan_cuoc().matches("\\d{12}")) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "CCCD phải gồm đúng 12 chữ số.");
            return;
        }

        if (!p.getSo_dien_thoai().matches("\\d{10}")) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Số điện thoại phải gồm đúng 10 chữ số.");
            return;
        }

        if (!p.getEmail().matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Email không hợp lệ.");
            return;
        }

        // === KIỂM TRA TRÙNG LẶP ===
        List<NhanVien> list = dao.findAll();
        for (NhanVien nv : list) {
            if (nv.getCan_cuoc().equals(p.getCan_cuoc())) {
                JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "CCCD đã tồn tại.");
                return;
            }

            if (nv.getEmail().equalsIgnoreCase(p.getEmail())) {
                JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Email đã tồn tại.");
                return;
            }

            if (nv.getSo_dien_thoai().equals(p.getSo_dien_thoai())) {
                JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Số điện thoại đã tồn tại.");
                return;
            }
        }

        // === XÁC NHẬN THÊM ===
        int confirm = JOptionPane.showConfirmDialog(
            SwingUtilities.getWindowAncestor(this),
            "Bạn có chắc chắn muốn thêm nhân viên này?",
            "Xác nhận thêm",
            JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // === TIẾN HÀNH THÊM ===
        dao.create(p);
        clearForm();
        fillToTable(dao.findAll());
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Thêm nhân viên thành công!");
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Thêm thất bại: " + e.getMessage());
    }
    }//GEN-LAST:event_btnThemActionPerformed

    private void tblBangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblBangMouseClicked
         int selectedRow = tblBang.getSelectedRow();
    if (selectedRow != -1) {
        // Lấy dữ liệu từ bảng
        String maNV = String.valueOf(tblBang.getValueAt(selectedRow, 1));
        String tenNV = String.valueOf(tblBang.getValueAt(selectedRow, 2));
        String taiKhoan = String.valueOf(tblBang.getValueAt(selectedRow, 3));
        String matKhau = String.valueOf(tblBang.getValueAt(selectedRow, 4));
        String chucVu = String.valueOf(tblBang.getValueAt(selectedRow, 5));
        String ngaySinh = String.valueOf(tblBang.getValueAt(selectedRow, 6));
        String gioiTinh = String.valueOf(tblBang.getValueAt(selectedRow, 7));
        String trangthai = String.valueOf(tblBang.getValueAt(selectedRow, 8));
        String diaChi = String.valueOf(tblBang.getValueAt(selectedRow, 9));
        String cccd = String.valueOf(tblBang.getValueAt(selectedRow, 10));
        String email = String.valueOf(tblBang.getValueAt(selectedRow, 11));
        String sdt = String.valueOf(tblBang.getValueAt(selectedRow, 12));
        String tenAnh = String.valueOf(tblBang.getValueAt(selectedRow, 13));
        if (tenAnh != null && !tenAnh.equals("")) {
            XIcon.setIcon(lbAnh, "ICON/" + tenAnh);
        }
        
        // Set dữ liệu lên form
        txtMaNV.setText(maNV);
        txtTen.setText(tenNV);
        txtTaiKhoan.setText(taiKhoan);
        txtMatKhau.setText(matKhau);
        if ("Quản lý".equalsIgnoreCase(chucVu)) {
            rdoQuanly.setSelected(true);
        } else {
            rdoNhanvien.setSelected(true);
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date date = sdf.parse(ngaySinh); 
            txtngaySinh.setDate(date);       
        } catch (ParseException e) {
            e.printStackTrace();
        }
        if ("Nam".equalsIgnoreCase(gioiTinh)) {
            rdoNam.setSelected(true);
        } else {
            rdoNu.setSelected(true);
        }
        if ("Đang làm".equalsIgnoreCase(trangthai)) {
            rdoDanglam.setSelected(true);
        } else {
            rdoDanghi.setSelected(true);
        }
        txtDiaChi.setText(diaChi);
        txtCCCD.setText(cccd);
        txtEmail.setText(email);
        txtSDT.setText(sdt);
        lbAnh.setText(tenAnh);
        // ... (bạn có thể set thêm các ô khác nếu cần)

        if (tenAnh != null && !tenAnh.trim().isEmpty()) {
    String path = "/ICON/" + tenAnh;
    URL imageUrl = getClass().getResource(path);

    if (imageUrl != null) {
        ImageIcon icon = new ImageIcon(
            new ImageIcon(imageUrl).getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH)
        );
        lbAnh.setIcon(icon);
        lbAnh.setText("");
    } else {
        lbAnh.setIcon(null);
        lbAnh.setText("Ảnh không tồn tại");
    }
}

    }
    }//GEN-LAST:event_tblBangMouseClicked

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        int selectedRow = tblBang.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Vui lòng chọn nhân viên cần sửa.");
        return;
    }

    try {
        NhanVien nv = readForm();
        if (nv == null) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Dữ liệu không hợp lệ.");
            return;
        }

        // === KIỂM TRA TRỐNG ===
        if (nv.getMa_nhan_vien().trim().isEmpty() ||
            nv.getHo_va_ten().trim().isEmpty() ||
            txtngaySinh.getDate() == null ||
            nv.getDia_chi().trim().isEmpty() ||
            nv.getCan_cuoc().trim().isEmpty() ||
            nv.getEmail().trim().isEmpty() ||
            nv.getSo_dien_thoai().trim().isEmpty()) {
            
            
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Vui lòng điền đầy đủ tất cả thông tin.");
            return;
        }

        // === KIỂM TRA ĐỊNH DẠNG ===
        if (!nv.getCan_cuoc().matches("\\d{12}")) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "CCCD phải gồm đúng 12 chữ số.");
            return;
        }

        if (!nv.getSo_dien_thoai().matches("\\d{10}")) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Số điện thoại phải gồm đúng 10 chữ số.");
            return;
        }

        if (!nv.getEmail().matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Email không hợp lệ.");
            return;
        }

        // === KIỂM TRA TRÙNG LẶP (TRỪ BẢN THÂN) ===
        String maDangSua = tblBang.getValueAt(selectedRow, 1).toString(); // cột mã NV trong bảng
        List<NhanVien> list = dao.findAll();
        for (NhanVien existing : list) {
            if (!existing.getMa_nhan_vien().equals(maDangSua)) {
                if (existing.getCan_cuoc().equals(nv.getCan_cuoc())) {
                    JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "CCCD đã tồn tại.");
                    return;
                }

                if (existing.getSo_dien_thoai().equals(nv.getSo_dien_thoai())) {
                    JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Số điện thoại đã tồn tại.");
                    return;
                }
                
                if (existing.getCan_cuoc().trim().equalsIgnoreCase(nv.getCan_cuoc().trim())) {
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Căn cước công dân đã tồn tại.");
        return;
    }

                if (existing.getEmail().equalsIgnoreCase(nv.getEmail())) {
                    JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Email đã tồn tại.");
                    return;
                }
            }
        }

        // === XÁC NHẬN SỬA ===
        int confirm = JOptionPane.showConfirmDialog(
            SwingUtilities.getWindowAncestor(this),
            "Bạn có chắc chắn muốn sửa thông tin nhân viên này?",
            "Xác nhận sửa",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // === CẬP NHẬT ===
        nv.setMa_nhan_vien(maDangSua); // giữ mã gốc không đổi
        dao.update(nv);

        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Cập nhật thành công.");
        fillToTable(dao.findAll());
        clearForm();
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Lỗi cập nhật dữ liệu.");
    }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoa1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoa1ActionPerformed
         int row = tblBang.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Vui lòng chọn nhân viên cần cập nhật trạng thái.");
        return;
    }

    // Xác nhận
    int confirm = JOptionPane.showConfirmDialog(
            SwingUtilities.getWindowAncestor(this),
            "Bạn có chắc chắn muốn chuyển nhân viên này sang trạng thái 'Đã nghỉ'?",
            "Xác nhận cập nhật trạng thái",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try {
        String ma = tblBang.getValueAt(row, 1).toString(); // Lấy mã nhân viên từ cột 1
        NhanVien nv = dao.findByMaNhanVien(ma); // Tìm nhân viên trong CSDL theo mã

        if (nv != null) {
    if (!nv.isTrang_thai()) { // false nghĩa là đã nghỉ
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Nhân viên này đã nghỉ rồi.");
        return;
    }

    nv.setTrang_thai(false); // Cập nhật trạng thái về đã nghỉ (false)
    dao.update(nv); // Cập nhật trong DB
    fillToTable(dao.findAll()); // Refresh bảng
    clearForm();

    JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Chuyển trạng thái thành 'Đã nghỉ' thành công!");
        } else {
            JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Không tìm thấy nhân viên.");
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Lỗi khi cập nhật trạng thái!");
    }
    }//GEN-LAST:event_btnXoa1ActionPerformed

    private void btnEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmailActionPerformed
        String to = txtEmail.getText().trim();  
        String ten = txtTen.getText().trim();
    String taiKhoan = txtTaiKhoan.getText().trim();   
    String matKhau = txtMatKhau.getText().trim();   
    if (to.isEmpty()) {
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Không có địa chỉ email để gửi!");
        return;
    }

    String subject = "Thông báo từ công ty Poly";
String content = "Chào bạn " + ten + ",\n\n"
        + "Đây là email thông báo từ công ty. Cảm ơn bạn đã quan tâm đến công ty!\n\n"
        + "Thông tin tài khoản đăng nhập:\n"
        + "Tài khoản: " + taiKhoan + "\n"
        + "Mật khẩu: " + matKhau + "\n\n"
        + "Trân trọng.";

    boolean sent = Email.sendMail(to, subject, content);

    if (sent) {
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Đã gửi email tới: " + to);
    } else {
        JOptionPane.showMessageDialog(SwingUtilities.getWindowAncestor(this), "Gửi email thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnEmailActionPerformed

    private void txtTimKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTimKeyReleased
        // TODO add your handling code here:
        timKiem();
    }//GEN-LAST:event_txtTimKeyReleased

    private void txtTimFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTimFocusGained
        // TODO add your handling code here:
        if (txtTim.getText().equals("Tìm kiếm mã NV,tên NV,....")) {
    txtTim.setText("");
        txtTim.setForeground(java.awt.Color.BLACK);
    }
    }//GEN-LAST:event_txtTimFocusGained

    private void txtTimFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTimFocusLost
        // TODO add your handling code here:
        if (txtTim.getText().isEmpty()) {
    txtTim.setText("Tìm kiếm mã NV,tên NV,....");
        txtTim.setForeground(java.awt.Color.GRAY);
    }
    }//GEN-LAST:event_txtTimFocusLost

    private void txtDiaChiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDiaChiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDiaChiActionPerformed

    private void txtMaNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaNVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaNVActionPerformed

    private void btnLayAnhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLayAnhActionPerformed
         JFileChooser fileChooser = new JFileChooser();
    int result = fileChooser.showOpenDialog(this);

    if (result == JFileChooser.APPROVE_OPTION) {
        File selectedFile = fileChooser.getSelectedFile(); // ảnh người dùng chọn
        String fileName = selectedFile.getName();

        try {
            // Tạo đường dẫn thư mục đích
            Path destinationDir = Paths.get("src/main/resources/ICON");
            Files.createDirectories(destinationDir); // tạo thư mục nếu chưa có

            // Tạo đường dẫn đích đầy đủ
            Path destinationPath = destinationDir.resolve(fileName);

            // Copy file vào thư mục ICON (ghi đè nếu đã tồn tại)
            Files.copy(selectedFile.toPath(), destinationPath, StandardCopyOption.REPLACE_EXISTING);

            lbAnh.setIcon(new ImageIcon(destinationPath.toString()));
lbAnh.setText(fileName); 



        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Lỗi khi copy ảnh: " + e.getMessage());
        }
    }
    }//GEN-LAST:event_btnLayAnhActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEmail;
    private javax.swing.JButton btnLayAnh;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa1;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lable;
    private javax.swing.JLabel lbAnh;
    private javax.swing.JLabel lbTimKiem;
    private javax.swing.JRadioButton rdoDanghi;
    private javax.swing.JRadioButton rdoDanglam;
    private javax.swing.JRadioButton rdoNam;
    private javax.swing.JRadioButton rdoNhanvien;
    private javax.swing.JRadioButton rdoNu;
    private javax.swing.JRadioButton rdoQuanly;
    private javax.swing.JTable tblBang;
    private javax.swing.JTextField txtCCCD;
    private javax.swing.JTextField txtDiaChi;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtMaNV;
    private javax.swing.JTextField txtMatKhau;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtTaiKhoan;
    private javax.swing.JTextField txtTen;
    private javax.swing.JTextField txtTim;
    private com.toedter.calendar.JDateChooser txtngaySinh;
    // End of variables declaration//GEN-END:variables
}
