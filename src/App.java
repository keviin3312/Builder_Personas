import Modelos.Persona;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("\n\n");

        Persona persona1 = new Persona.PersonaBuilder("Torres", "Monsalve", "Kevin", "1123123").build();

        Persona persona2 = new Persona.PersonaBuilder("Vergara", "Vasquez", "Linda Maria", "2345678654")
                .edad(23)
                .build();

        Persona persona3 = new Persona.PersonaBuilder("Munoz", "Cadavid", "Jose David", "754632457576")
                .edad(56)
                .telefono("5643343")
                .direccion("Calle 923 - 43")
                .email("asf@gamil.com")
                .build();

        Persona persona4 = new Persona.PersonaBuilder("Lozano", "Ramirez", "andrade jesis", "rwer324234")
                .edad(67)
                .telefono("345654")
                .direccion("Calle 435 - 45343")
                .email("43f43few@gamil.com")
                .build();

        System.out.println(persona1.toString());
        System.out.println(persona2.toString());
        System.out.println(persona3.toString());
        System.out.println(persona4.toString());

        System.out.println("\n\n");

    }
}
