/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.pbo.responsi;

import com.pbo.responsi.controller.TodoController;
import com.pbo.responsi.dto.CartItemDTO;
import com.pbo.responsi.model.CartRepository;
import com.pbo.responsi.model.FakeCartRepository;
import com.pbo.responsi.model.MYSQLTodoRepository;
import com.pbo.responsi.service.DiscountStrategy;
import com.pbo.responsi.service.NoDiscountStrategy;
import com.pbo.responsi.view.CartView;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 *
 * @author farhannivta
 */
public class Responsi {

    public static void main(String[] args) {
        CartRepository repository = new MYSQLTodoRepository();

        CartView view = new CartView();
        
        TodoController controller = new TodoController(view, repository);
        // Runnable untuk Sinkronisasi Data Model ke View (Refresh)
        

        // --- BINDING EVENT LISTENERS (LOGIKA MVP) ---

        // 1. Aksi Tambah Item
        

        // 2. Aksi Ubah Qty
        

        // 3. Aksi Hapus Item
        

        // 4. Aksi Pilih Baris Tabel (Mengisi Form Otomatis jika baris di-klik)
        
    }
}
