public class Carro {
    private String estado;
    private int velocidade;
    private String direcao;

    public Carro() {
        this.estado = "desligado";
        this.velocidade = 0;
    }

    public String ligar() {
        this.estado = "ligado";
        return this.estado;
    }

    public String desligar() {
        this.estado = "desligado";
        return this.estado;
    }

    public String acelerar() {
        if (this.estado.equals("ligado") && this.velocidade < 121) {
            this.velocidade++;
        }
        return this.estado;
    }

    public String desacelerar() {
        if (this.estado.equals("ligado") && this.velocidade > 0) {
            this.velocidade--;
        }
        return this.estado;
    }

    public String virarEsquerda() {
        if (this.velocidade > 0 && this.velocidade <= 40 && this.estado.equals("ligado")) {
            this.direcao = "esquerda";
            System.out.println("Virando para a esquerda...");
        }
        return this.direcao;
    }

    public String virarDireita() {
        if (this.velocidade > 0 && this.velocidade <= 40 && this.estado.equals("ligado")) {
            this.direcao = "direita";
            System.out.println("Virando para a direita...");
        }
        return this.direcao;
    }

    // Getters

    public String getEstado() {
        return this.estado;
    }

    public int getVelocidade() {
        return this.velocidade;
    }
}
