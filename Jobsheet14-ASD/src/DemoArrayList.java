import java.util.ArrayList;
import java.util.Collections;

public class DemoArrayList {
    public static void main(String[] args) {
        ArrayList<Customer> customers = new ArrayList<>();

        Customer customer1 = new Customer(1, "Zakia");
        Customer customer2 = new Customer(5, "Budi");
        
        customers.add(customer1);
        customers.add(customer2);

        // Menambahkan objek baru melebihi kapasitas
        customers.add(new Customer(4, "Cica"));

        customers.add(2, new Customer(100, "Rosa"));

        System.out.println(customers.indexOf(customer2));

        Customer customer = customers.get(1);
        System.out.println(customer.name);
        customer.name = "Budi Utomo";

        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        ArrayList<Customer> newCustomers = new ArrayList<>();
        newCustomers.add(new Customer(201, "Della"));
        newCustomers.add(new Customer(202, "Victor"));
        newCustomers.add(new Customer(203, "Sarah"));

        customers.addAll(newCustomers);

        System.out.println("Setelah addAll (Langkah 11)");
        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        System.out.println(customers);

        // Praktikum di 13.6: Sorting
        // Sorting List String
        ArrayList<String> daftarSiswa = new ArrayList<>();
        daftarSiswa.add("Zainab");
        daftarSiswa.add("Andi");
        daftarSiswa.add("Rara");
        
        System.out.println("Daftar Siswa sebelum sorting: " + daftarSiswa);
        Collections.sort(daftarSiswa);
        System.out.println("Daftar Siswa setelah sorting: " + daftarSiswa);

        // Sorting List Object Customer berdasarkan atribut name
        System.out.println("Customer sebelum sorting berdasarkan nama: " + customers);
        customers.sort((c1, c2) -> c1.name.compareTo(c2.name));
        System.out.println("Customer setelah sorting berdasarkan nama: " + customers);
    }
}