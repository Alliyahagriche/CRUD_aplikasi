<?php
include 'koneksi.php';
header('Content-Type: application/json');

// Android mengirim data lewat POST
$id       = $_POST['id'] ?? null;
$username = $_POST['username'] ?? null;
$email    = $_POST['email'] ?? null;
$password = $_POST['password'] ?? null;

if ($id && $username && $email && $password) {
    // Jalankan perintah Update
    $sql = "UPDATE akun SET username = ?, email = ?, password = ? WHERE id = ?";
    $stmt = mysqli_prepare($conn, $sql);
    mysqli_stmt_bind_param($stmt, "sssi", $username, $email, $password, $id);

    if (mysqli_stmt_execute($stmt)) {
        // Balas dengan JSON sukses
        echo json_encode([
            "status" => "success",
            "message" => "Data $username berhasil diperbarui!"
        ]);
    } else {
        echo json_encode([
            "status" => "error",
            "message" => "Gagal update: " . mysqli_error($conn)
        ]);
    }
    mysqli_stmt_close($stmt);
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Cek Data: ID='$id', User='$username', Email='$email', Pass='$password'"
    ]);
}

mysqli_close($conn);
?>