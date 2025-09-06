package sp.senac.dado;


public class Jogador {
private String nome;
private int vidas = 6;

public Jogador(String nome){
    this.nome = nome;
}

public int rolarDado(Dado dado) {
    int resultado = dado.rolar();
    if (resultado % 2 == 0){
    ganharVida();
    }else{
    perderVida();
    }
    return resultado;
}
public void ganharVida(){
    vidas++;
}
public void perderVida(){
    vidas--;
}

public boolean estaVivo(){
    if (vidas <= 0){
    return false;
    }else{
        return true;
    }
}

public String getNome() {
    return nome;
}

public int getVidas() {
    return vidas;
}



}