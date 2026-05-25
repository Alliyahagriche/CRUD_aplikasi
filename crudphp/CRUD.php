<?php
// 1. Koneksi ke Database
$host = "localhost";
$user = "root";
$pass = "";
$db   = "aplikasi_saya";

$conn = mysqli_connect($host, $user, $pass, $db);

if (!$conn) {
    die("Koneksi gagal: " . mysqli_connect_error());
}

// 2. Data Array
$akun = array(
    array('username' => 'Admin', 'email' => 'admin4321@gmail.com', 'password' => '213421'),
    array('username' => 'lian', 'email' => 'anli543@gmail.com', 'password' => '356421'),
    array('username' => 'almira', 'email' => 'almiraimut@gmail.com', 'password' => '736482'),
    array('username' => 'jyan', 'email' => 'jyanlucu@gmail.com', 'password' => '738292')
);

// 3. Menyiapkan Prepared Statement (Hanya perlu di-prepare 1 kali)
$sql = "INSERT INTO akun (username, email, password) VALUES (?, ?, ?)";
$stmt = mysqli_prepare($conn, $sql);

if ($stmt) {
    // 4. Looping untuk memasukkan data
    foreach ($akun as $row) {
        $username = $row['username'];
        $email    = $row['email'];
        $password = $row['password'];

        // "sss" berarti data yang dikirim bertipe String, String, String
        mysqli_stmt_bind_param($stmt, "sss", $username, $email, $password);
        
        if (mysqli_stmt_execute($stmt)) {
            echo "Data <b>$username</b> berhasil disimpan!<br>";
        } else {
            echo "Gagal simpan data: " . mysqli_stmt_error($stmt) . "<br>";
        }
    }
    // Tutup statement
    mysqli_stmt_close($stmt);
}

// 5. Tutup Koneksi
mysqli_close($conn);
?>