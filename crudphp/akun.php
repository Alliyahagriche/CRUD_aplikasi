<?php
/**
 * Export to PHP Array plugin for PHPMyAdmin
 * @version 5.2.1
 */

/**
 * Database `aplikasi_saya`
 */

/* `aplikasi_saya`.`akun` */
$akun = array(
  array('id' => NULL,'username' => 'Admin','email' => 'admin4321@gmail.com','password' => '213421'),
  array('id' => NULL,'username' => 'Admin','email' => 'admin4321@gmail.com','password' => '213421'),
  array('id' => NULL,'username' => 'Admin','email' => 'admin4321@gmail.com','password' => '213421'),
  array('id' => NULL,'username' => 'lian','email' => 'anli543@gmail.com','password' => '356421'),
  array('id' => NULL,'username' => 'almira','email' => 'almiraimut@gmail.com','password' => '736482'),
  array('id' => NULL,'username' => 'jyan','email' => 'jyanlucu@gmail.com','password' => '738292'),
  array('id' => NULL,'username' => 'almira','email' => 'almiraimut@gmail.com','password' => '736482'),
  array('id' => NULL,'username' => 'jyan','email' => 'jyanlucu@gmail.com','password' => '738292')
);

$host = "localhost";
$user = "root"; // Default XAMPP adalah root
$pass = "";     // Default XAMPP adalah kosong
$db   = "aplikasi_saya";

$conn = mysqli_connect($host, $user, $pass, $db);

if (!$conn) {
    die("Koneksi gagal: " . mysqli_connect_error());
}
