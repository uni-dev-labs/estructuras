package pilas;

public class App {
    public static void main(String[] args) {

        
        Person persona_uno = new Person(
            "manuel",
            "104965444",
            "2000-01-01",
            "20",
            "masculino",
            "soltero",
            "O+",
            "3212410061",
            true
        );

        Person persona_dos = new Person(
            "dana",
            "31232123312",
            "2000-01-01",
            "20",
            "femenino",
            "soltero",
            "O+",
            "3232323331",
            false
        );

        persona_uno.saludar();
        persona_dos.saludar();
    


    }

}