<?php
include 'koneksi.php';
header('Content-Type: application/json');

// Android akan mengirimkan ID lewat POST
$id = $_POST['id'] ?? null;

if ($id) {
    // Perintah SQL untuk menghapus
    $sql = "DELETE FROM akun WHERE id = ?";
    $stmt = mysqli_prepare($conn, $sql);
    mysqli_stmt_bind_param($stmt, "i", $id);

    if (mysqli_stmt_execute($stmt)) {
        // Respon sukses untuk Android
        echo json_encode(["status" => "success", "message" => "Data Berhasil Dihapus"]);
    } else {
        echo json_encode(["status" => "error", "message" => "Gagal: " . mysqli_error($conn)]);
    }
} else {
    echo json_encode(["status" => "error", "message" => "ID tidak ditemukan"]);
}
?>