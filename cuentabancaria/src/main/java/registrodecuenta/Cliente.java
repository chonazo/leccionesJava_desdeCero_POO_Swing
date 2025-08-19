package registrodecuenta;

public class Cliente {
    
    private String nombre;
    private String apellido;
    private String dni;
    //este vector es de la clase Cuenta que se llama cuentas[]por lo tanto puede acceder a los metodos
    //que tenga esta clase y con el m,etodo getter a sus atributos y parametros de los metodos
    Cuenta cuentas[];
    
    public Cliente(String nombre, String apellido, String dni, Cuenta[] cuentas) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.cuentas = cuentas;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public String getDni() {
        return dni;
    }
    //este metodo me va retornar en un vector en la posicion que este el saldo actualizado 
    //de cuanto tengo en la cuenta ya sea que deposite o retire dinero si tengo ina cuenta 
    //el valor se aloja que la posicion [0] y si tengo dos cuentas en la posicion [0][1].

    public double consultarSaldo(int indice) {
        return cuentas[indice].getSaldo();
    }

    //en la pocicion que este de un vector va guardarnos con el parametro cantidad el 
    //deposito de dinero que vamos a realizar 
    public void depositarDinero(int indice, double cantidad) {
        cuentas[indice].depositarDinero(cantidad);
    }
    
    public void retirarDinero(int indice, double cantidad) {
        cuentas[indice].retirarDinero(cantidad);
    }
}
