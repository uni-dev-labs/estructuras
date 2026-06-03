package pilas;

public class Person {
    //caracteristicas
    String name;
    String document_id;
    String date;
    String age;
    String gender;
    String state;
    String rh;
    String phone;
    boolean active;

    Person(
        String nombre, 
        String cedula, 
        String fecha, 
        String edad, 
        String genero, 
        String estado, 
        String rh, 
        String telefono, 
        boolean activo
    ) {
        this.name = nombre;
        this.document_id = cedula;
        this.date = fecha;
        this.age = edad;
        this.gender = genero;
        this.state = estado;
        this.rh = rh;
        this.phone = telefono;
        this.active = activo;
    }

    //acciones
    public void saludar() {
        System.out.println("Hola, mi nombre es " + name + " y este es mi numero: " + phone);
    }
}
