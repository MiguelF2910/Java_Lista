import Controlador.ListaArrays;
import Entidades.Persona;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        ListaArrays ListaPersona = new ListaArrays();
        Persona Persona;
        int pos, persona;
        String cedula, nombre, apellido;
        char sexo;

        Persona= new Persona("001", "Miguel", "Flores",'M',22 );

        ListaPersona.add(Persona);
        ListaPersona.imprimirLista();
    }
}