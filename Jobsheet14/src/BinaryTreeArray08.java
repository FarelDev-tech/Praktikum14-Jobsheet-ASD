public class BinaryTreeArray08 {
    Mahasiswa08[] dataMahasiswa;
    int idxLast;

    public BinaryTreeArray08() {
        this.dataMahasiswa = new Mahasiswa08[10];
    }

    void populateData(Mahasiswa08 dataMhs[], int idxLast) {
        this.dataMahasiswa = dataMhs;
        this.idxLast = idxLast;
    }

    void traverseInOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                traverseInOrder(2 * idxStart + 1);
                dataMahasiswa[idxStart].tampilInformasi();
                traverseInOrder(2 * idxStart + 2);
            }
        }
    }

    void add(Mahasiswa08 data) {
        int currentIdx = 0;
        while (true) {
            if (currentIdx >= dataMahasiswa.length) {
                resize(currentIdx + 1);
            }
            if (dataMahasiswa[currentIdx] == null) {
                dataMahasiswa[currentIdx] = data;
                if (currentIdx > idxLast) {
                    idxLast = currentIdx;
                }
                return;
            }
            if (data.ipk < dataMahasiswa[currentIdx].ipk) {
                currentIdx = 2 * currentIdx + 1;
            } else {
                currentIdx = 2 * currentIdx + 2;
            }
        }
    }

    // resize untuk tugas praktikum
    public void resize(int minCapacity) {
        int newLength = dataMahasiswa.length;
        while (newLength < minCapacity) {
            newLength *= 2;
        }
        Mahasiswa08[] temp = new Mahasiswa08[newLength];
        System.arraycopy(dataMahasiswa, 0, temp, 0, dataMahasiswa.length);
        dataMahasiswa = temp;
    }

    void traversePreOrder() {
        traversePreOrder(0);
    }

    // traverse pre order untuk tugas praktikum
    public void traversePreOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                dataMahasiswa[idxStart].tampilInformasi();
                traversePreOrder(2 * idxStart + 1);
                traversePreOrder(2 * idxStart + 2);
            }
        }
    }
}
