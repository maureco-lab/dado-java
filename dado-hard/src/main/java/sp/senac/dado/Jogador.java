package sp.senac.dado;

public class Jogador {
    private String nome;
    private int vidas;

    public Jogador(String nome) {
        this.nome= nome;
        this.vidas=5;
    }

    public int rolarDado(Dado dado){
        int resultado=dado.rolar();

        if(resultado %2==0){
            ganharVida();
        }else {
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
        return vidas > 0;
    }

    public String getNome(){
        return nome;
    }

    public int getVidas(){
        return vidas;
    }

}


