import javax.swing.*;
import java.awt.*;
 
public class LoginScreen {
 
    public static void main(String[] args) {
 
        // === DESAIN VIEW (GUI) ===
 
        // Membuat JFrame dengan judul "Sistem Login Rahasia" berukuran 350x200
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Tampil di tengah layar
 
        // Membuat JPanel dan mengatur layout menjadi GridLayout (3 Baris, 2 Kolom)
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));
 
        // Komponen-komponen yang ditambahkan ke panel
        JLabel labelUsername = new JLabel("Username:");
        JTextField fieldUsername = new JTextField();
 
        JLabel labelPassword = new JLabel("Password:");
        JTextField fieldPassword = new JTextField();
 
        JLabel labelKosong = new JLabel(""); // Label kosong sebagai placeholder
        JButton buttonLogin = new JButton("Login");
 
        // Menyusun komponen ke dalam panel sesuai urutan GridLayout (kiri ke kanan, atas ke bawah)
        panel.add(labelUsername);
        panel.add(fieldUsername);
        panel.add(labelPassword);
        panel.add(fieldPassword);
        panel.add(labelKosong);
        panel.add(buttonLogin);
 
        // Menambahkan panel ke frame dan menampilkan frame
        frame.add(panel);
        frame.setVisible(true);
 
        // === DESAIN CONTROLLER (LISTENER LAMBDA) ===
 
        // Menambahkan addActionListener dengan lambda pada tombol Login
        buttonLogin.addActionListener(e -> {
 
            // Mengambil (Get) teks dari kolom username dan kolom password
            String username = fieldUsername.getText();
            String password = fieldPassword.getText();
 
            // ===== LOGIKA KEAMANAN (IF-ELSE) =====
            // Mengecek apakah username yang dimasukkan adalah "admin"
            // DAN password yang dimasukkan adalah "12345"
            if (username.equals("admin") && password.equals("12345")) {
                // Jika username == "admin" DAN password == "12345" → Login BERHASIL
                // Menampilkan JOptionPane dengan pesan sukses
                JOptionPane.showMessageDialog(frame, "Login Berhasil! Selamat Datang!");
            } else {
                // Jika salah satu atau keduanya TIDAK sesuai → Login GAGAL
                // Menampilkan JOptionPane dengan pesan error
                JOptionPane.showMessageDialog(frame, "Login Gagal! Periksa kembali data Anda!");
            }
            // ===== AKHIR LOGIKA KEAMANAN (IF-ELSE) =====
 
        });
 
    }
 
}