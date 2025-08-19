package proyecto1;

public class Ejecutar {

    public static void main(String[] args) {

        Admin admin = new Admin("Jorge", "Pelon", "Admin", 0, 50000);
        Admin admin1 = new Admin("Jorge1", "Pelon1", "Admin1", 0, 55000);

        admin.setAumentoAdmin();
        System.out.println(admin.getSueldo());
        System.out.println(admin.getId());
        
        System.out.println("");
        
        admin1.setAumentoAdmin();
        System.out.println(admin1.getSueldo());
        System.out.println(admin1.getId());

    }

}
