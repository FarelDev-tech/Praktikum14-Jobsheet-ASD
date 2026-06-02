public class BinaryTreeMain08 {
    public static void main(String[] args) {
        BinaryTree08 bst = new BinaryTree08();

        bst.add(new Mahasiswa08("244160121", "Ali", "A", 3.57));
        bst.add(new Mahasiswa08("244160221", "Badar", "B", 3.85));
        bst.add(new Mahasiswa08("244160185", "Candra", "C", 3.21));
        bst.add(new Mahasiswa08("244160220", "Dewi", "B", 3.54));

        System.out.println("\nDaftar semua mahasiswa (in oder traversal):");
        bst.traverseInOrder(bst.root);

        System.out.println("\nPencarian data mahasiswa:");
        System.out.print("Cari mahasiswa dengan ipk: 3.54 : ");
        String hasilCari = bst.find(3.54) ? "Ditemukan" : "Tidak ditemukan";
        System.out.println(hasilCari);

        System.out.print("Cari mahasiswa dengan ipk: 3.22 : ");
        hasilCari = bst.find(3.22) ? "Ditemukan" : "Tidak ditemukan";
        System.out.println(hasilCari);

        bst.add(new Mahasiswa08("244160131", "Devi", "A", 3.72));
        bst.add(new Mahasiswa08("244160205", "Ehsan", "D", 3.37));
        bst.add(new Mahasiswa08("244160170", "Fizi", "B", 3.46));

        System.out.println("\nDaftar semua mahasiswa setelah penambahan 3 mahasiswa:");
        System.out.println("\nInOrder Traversal:");
        bst.traverseInOrder(bst.root);

        System.out.println("\nPreOrder Traversal:");
        bst.traversePreOrder(bst.root);

        System.out.println("\nPostOrder Traversal:");
        bst.traversePostOrder(bst.root);

        System.out.println("\nPenghapusan data mahasiswa");
        bst.delete(3.57);

        System.out.println("\nDaftar semua mahasiswa setelah penghapusan 1 mahasiswa (in oder traversal):");
        bst.traverseInOrder(bst.root);

        // 1. Uji addRekursif
        System.out.println("Menambahkan mahasiswa dengan addRekursif: Farel (IPK: 3.90)");
        bst.addRekursif(new Mahasiswa08("244160299", "Farel", "A", 3.90));
        System.out.println("Daftar mahasiswa setelah addRekursif (in-order):");
        bst.traverseInOrder(bst.root);

        // 2. Uji cariMinIPK dan cariMaxIPK
        System.out.println();
        bst.cariMinIPK();
        bst.cariMaxIPK();

        // 3. Uji tampilMahasiswaIPKdiAtas
        System.out.println("Mahasiswa dengan IPK di atas 3.50:");
        bst.tampilMahasiswaIPKdiAtas(3.50);
    }
}
