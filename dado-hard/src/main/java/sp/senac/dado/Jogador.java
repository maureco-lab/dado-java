package sp.senac.dado;

public class Jogador {

    private String nome;
    private int vidas= 5;

    public Jogador(String nome){
        this.nome =nome;
    }

    public int rolarDado(Dado dado){
        int resultado = dado.rolar();

        if(resultado %2 == 0){
            ganharVida();
        }else{
            perderVida();
        }

        return resultado;
    }

    public void ganharVida(){
        if(vidas < 5) this.vidas++;

    }

    public void perderVida(){
        if(vidas > 0) this.vidas--;
    }

    public boolean estaVivo(){
        return vidas>0;

    }

    public String getNome() {
        return nome;
    }

    public int getVidas() {
        return vidas;
    }
}


