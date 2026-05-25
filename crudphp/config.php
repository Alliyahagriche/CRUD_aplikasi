<?php
$host = "localhost";
$user = "root";
$pass = "";
$db   = "aplikasi_saya";

$conn = mysqli_connect($host, $user, $pass, $db);

if (!$conn) {
    // Memberikan respon JSON jika koneksi gagal agar Android bisa membacanya
    die(json_encode([
        "status" => "error",
        "message" => "Koneksi database gagal: " . mysqli_connect_error()
    ]));
}
?>