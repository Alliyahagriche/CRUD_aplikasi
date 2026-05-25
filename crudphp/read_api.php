<?php
include 'koneksi.php';
header('Content-Type: application/json');

if (ob_get_length()) ob_clean();

$sql = "SELECT * FROM akun";
$query = mysqli_query($conn, $sql);
$result = array();

while ($row = mysqli_fetch_assoc($query)) {
    $result[] = array(
        "id"       => (int)$row['id'], // Paksa jadi Integer. Pastikan 'id' sesuai nama kolom di database!
        "username" => $row['username'],
        "email"    => $row['email'],
        "password" => $row['password']
    );
}

// Mengubah array menjadi format JSON
echo json_encode($result);
exit;
?>