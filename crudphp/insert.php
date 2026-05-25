<?php
include 'config.php';

// Cek apakah data dikirim melalui metode POST
if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    
    // Ambil data dari aplikasi Android
    $username = $_POST['username'] ?? '';
    $email    = $_POST['email'] ?? '';
    $password = $_POST['password'] ?? '';

    // Validasi sederhana
    if (empty($username) || empty($email) || empty($password)) {
        echo json_encode(["status" => "error", "message" => "Data tidak boleh kosong"]);
        exit;
    }

    // Gunakan Prepared Statement untuk keamanan
    $sql  = "INSERT INTO akun (username, email, password) VALUES (?, ?, ?)";
    $stmt = mysqli_prepare($conn, $sql);

    if ($stmt) {
        mysqli_stmt_bind_param($stmt, "sss", $username, $email, $password);
        
        if (mysqli_stmt_execute($stmt)) {
            // Berikan respon sukses dalam format JSON
            echo json_encode([
                "status" => "success",
                "message" => "Data $username berhasil disimpan!"
            ]);
        } else {
            echo json_encode([
                "status" => "error", 
                "message" => "Gagal simpan data: " . mysqli_stmt_error($stmt)
            ]);
        }
        mysqli_stmt_close($stmt);
    }
} else {
    echo json_encode(["status" => "error", "message" => "Metode tidak diizinkan"]);
}

mysqli_close($conn);
?>