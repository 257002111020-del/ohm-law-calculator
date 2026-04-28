#include <iostream>
using namespace std;

int main() {
    int pilih;
    double V, I, R;

    cout << "=== Program Hukum Ohm ===" << endl;
    cout << "1. Hitung Tegangan (V)" << endl;
    cout << "2. Hitung Arus (I)" << endl;
    cout << "3. Hitung Hambatan (R)" << endl;
    cout << "Pilih menu: ";
    cin >> pilih;

    switch(pilih) {
        case 1:
            cout << "Masukkan Arus: "; cin >> I;
            cout << "Masukkan Hambatan: "; cin >> R;
            V = I * R;
            cout << "Tegangan = " << V << " Volt";
                        break;
        case 2:
            cout << "Masukkan Tegangan: "; cin >> V;
            cout << "Masukkan Hambatan: "; cin >> R;
            I = V / R;
            cout << "Arus = " << I << " Ampere";
            break;
        case 3:
            cout << "Masukkan Tegangan: "; cin >> V;
            cout << "Masukkan Arus: "; cin >> I;
            R = V / I;
            cout << "Hambatan = " << R << " Ohm";
            break;
        default:
            cout << "Pilihan tidak tersedia";
    }
    return 0;
}