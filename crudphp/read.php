<?php 
include 'koneksi.php'; 
$query = mysqli_query($conn, "SELECT * FROM akun");
?>

<h2>Daftar Akun</h2>
<table border="1" cellpadding="10">
    <tr>
        <th>Username</th>
        <th>Email</th>
        <th>Aksi</th>
    </tr>
    <?php while ($row = mysqli_fetch_assoc($query)): ?>
    <tr>
        <td><?= $row['username']; ?></td>
        <td><?= $row['email']; ?></td>
        <td>
            <a href="edit.php?id=<?= $row['id']; ?>">Edit</a> | 
            <a href="hapus.php?id=<?= $row['id']; ?>" onclick="return confirm('Yakin hapus?')">Hapus</a>
        </td>
    </tr>
    <?php endwhile; ?>
</table>
<br>
<a href="tambah_massal.php">Input Data Massal (Looping)</a>