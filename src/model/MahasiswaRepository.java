package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/**
 * "Database" sederhana berbasis file CSV (tanpa koneksi database).
 * Data disimpan ke file data_mahasiswa.csv di folder kerja aplikasi
 * (saat dijalankan dari NetBeans: folder proyek), sehingga tidak hilang
 * ketika aplikasi ditutup dan dimuat kembali saat aplikasi dibuka.
 *
 * Format baris: nim,nama,prodi,ipk  (nilai berisi koma/kutip dibungkus "...")
 */
public class MahasiswaRepository {

    private final Path file;

    public MahasiswaRepository() {
        this("data_mahasiswa.csv");
    }

    public MahasiswaRepository(String namaFile) {
        this.file = Paths.get(namaFile);
    }

    public Path getFile() {
        return file;
    }

    /** Membaca seluruh data; mengembalikan list kosong jika file belum ada. */
    public List<Mahasiswa> muat() throws IOException {
        List<Mahasiswa> hasil = new ArrayList<>();
        if (!Files.exists(file)) {
            return hasil;
        }
        try (BufferedReader br = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String baris;
            while ((baris = br.readLine()) != null) {
                if (baris.trim().isEmpty()) {
                    continue;
                }
                List<String> f = pecah(baris);
                if (f.size() < 4) {
                    continue; // baris rusak dilewati
                }
                try {
                    hasil.add(new Mahasiswa(f.get(0), f.get(1), f.get(2),
                            Double.parseDouble(f.get(3))));
                } catch (NumberFormatException e) {
                    // IPK tidak valid -> lewati baris ini
                }
            }
        }
        return hasil;
    }

    /** Menyimpan seluruh data (menimpa isi file lama). */
    public void simpan(List<Mahasiswa> daftar) throws IOException {
        Path tmp = Paths.get(file.toString() + ".tmp");
        try (BufferedWriter bw = Files.newBufferedWriter(tmp, StandardCharsets.UTF_8)) {
            for (Mahasiswa m : daftar) {
                bw.write(kutip(m.getNim()) + "," + kutip(m.getNama()) + ","
                        + kutip(m.getProdi()) + "," + Double.toString(m.getIpk()));
                bw.newLine();
            }
        }
        // tulis ke file sementara dulu agar data lama tidak rusak jika gagal di tengah jalan
        Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING);
    }

    private static String kutip(String s) {
        if (s.contains(",") || s.contains("\"") || s.contains("\n")) {
            return "\"" + s.replace("\"", "\"\"") + "\"";
        }
        return s;
    }

    private static List<String> pecah(String baris) {
        List<String> out = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean dalamKutip = false;
        for (int i = 0; i < baris.length(); i++) {
            char c = baris.charAt(i);
            if (dalamKutip) {
                if (c == '"') {
                    if (i + 1 < baris.length() && baris.charAt(i + 1) == '"') {
                        sb.append('"');
                        i++;
                    } else {
                        dalamKutip = false;
                    }
                } else {
                    sb.append(c);
                }
            } else if (c == '"') {
                dalamKutip = true;
            } else if (c == ',') {
                out.add(sb.toString());
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }
        out.add(sb.toString());
        return out;
    }
}
