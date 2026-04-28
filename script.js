function hitungOhm() {
  let pilihan = document.getElementById("pilihan").value;
  let nilai1 = parseFloat(document.getElementById("nilai1").value);
  let nilai2 = parseFloat(document.getElementById("nilai2").value);
  let hasil = 0;

  if (pilihan === "tegangan") {
    hasil = nilai1 * nilai2;
    document.getElementById("hasil").innerHTML = "Hasil Tegangan = " + hasil + " Volt";
  }
  else if (pilihan === "arus") {
    hasil = nilai1 / nilai2;
    document.getElementById("hasil").innerHTML = "Hasil Arus = " + hasil + " Ampere";
  }
  else if (pilihan === "hambatan") {
    hasil = nilai1 / nilai2;
    document.getElementById("hasil").innerHTML = "Hasil Hambatan = " + hasil + " Ohm";
  }
}