package Modelos;

public class Persona {

    // Estos son los Atributos Requeridos:
    private final String apellido1;
    private final String apellido2;
    private final String nombres;
    private final String identificacion;

    // Aqui es donde entra el builden, con los atributos opcionales:

    private final Integer edad;
    private final String direccion;
    private final String telefono;
    private final String email;
    private final Boolean ingles;

    // Inicializar el constructor

    public Persona(PersonaBuilder builder) {
        this.apellido1 = builder.apellido1;
        this.apellido2 = builder.apellido2;
        this.nombres = builder.nombres;
        this.identificacion = builder.identificacion;
        this.edad = builder.edad;
        this.direccion = builder.direccion;
        this.telefono = builder.telefono;
        this.email = builder.email;
        this.ingles = builder.ingles;

    }

    public String getApellido1() {
        return apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public String getNombres() {
        return nombres;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public Integer getEdad() {
        return edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public Boolean hablaIngles() {
        return ingles;
    }

    private String GetDato(String Dato){
        return Dato != null ? Dato : "sindato";
    }

    

    @Override
    public String toString() {
        return "Persona: " + this.apellido1 + " | " + this.apellido2 + " | " + this.nombres + " | " + this.identificacion
                + " | " 
                + (this.edad > 0 ? this.edad + " años | " : "sin edad |") 
                + GetDato(this.direccion) + " | " // + (this.direccion != null ? this.direccion + " " : "Sin Direccion, ") 
                + GetDato(this.telefono) + " | " 
                + GetDato(this.email) + " | "
                + (this.hablaIngles() ? "Habla ingles" : "No habla ingles");
                // + (this.hablaIngles()?"Habla ingles" : "No habla inglés");
    }

    // Creacion del constructor:
    public static class PersonaBuilder {

        private final String apellido1;
        private final String apellido2;
        private final String nombres;
        private final String identificacion;
        private Integer edad = 0;
        private String direccion;
        private String telefono;
        private String email;
        private Boolean ingles = false;

        public PersonaBuilder(String apellido1, String apellido2, String nombres, String identificacion) {
            this.apellido1 = apellido1;
            this.apellido2 = apellido2;
            this.nombres = nombres;
            this.identificacion = identificacion;
        }

        public PersonaBuilder edad(Integer edad) {
            this.edad = edad;
            return this;
        }

        public PersonaBuilder direccion(String direccion) {
            this.direccion = direccion;
            return this;
        }

        public PersonaBuilder telefono(String telefono) {
            this.telefono = telefono;
            return this;
        }

        public PersonaBuilder ingles(Boolean ingles) {
            this.ingles = ingles;
            return this;
        }

        public PersonaBuilder email(String email) {
            this.email = email;
            return this;
        }

        // Aqui es donde se devuelve el objeto de persona completo
        public Persona build() {
            return new Persona(this);
        }

    }

    public Boolean getIngles() {
        return ingles;
    }

}
