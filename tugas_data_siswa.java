public class tugas_data_siswa {
    public static void main(String[] args) {
        String[] nama={
            "Jasmine",
            "Rohman",
            "Hasna",
            "grisli",
            "zizi",
        };
        String[] kelas={
            "XRPL7", "XRPL 7", "XRPL 7", "XRPL 7", "XRPL 7"
        };
        String[] hobi={
            "main game",
            "lari",
            "baking",
            "belajar",
            "nonton drakor"
        };
        int[] umur={
            15,15,15,16,16
        };

        // reminder, int i= 0 itu index
        for (int i= 0; i < nama.length; i++){
            System.out.println("Siswa ke-" + (i + 1));
            System.out.println("Nama : " + nama[i]);
            System.out.println("Kelas: " + kelas[i]);
            System.out.println("Hobi : " + hobi[i]);
            System.out.println("Umur : " + umur[i] +" tahun");
        }
    }
}
