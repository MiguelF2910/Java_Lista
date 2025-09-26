package Controlador;

import Entidades.Persona;

public class ListaArrays {
    private Persona[] Lista;
    private final int max = 100;
    private int n;

    public ListaArrays() {
        Lista = new Persona[max];
        n = 0;
    }

    public void add(Persona p) {
        Lista[n] = p;
        n++; // n+=1;
    }

    public void edit(Persona p, int pos) {
        Lista[pos] = p;
    }

    public void delete(int pos) {
        for (int i = pos; i < n; i++) {
            Lista[i] = Lista[i + 1];
        }
    }

    public int buscar(String ced)
    {
        int pos = -1;
        for (int i = 0; i <n ; i++) {
            if (Lista[i].getCedula().equals(ced))
            {
                pos =i;
            }

        }
        return pos;
    }
    public void imprimirLista()
    {
        for (int i = 0; i < n; i++) {
            System.out.println(Lista[i].toString());
        }
    }

    public Persona getPersona(int pos)
    {
        if(pos>=0 && pos<n)
            return Lista[pos];
        else
            return null;
    }

    public int count()
    {
        return n;
    }

}

