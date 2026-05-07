public class Carro {
    private String estado;
    private int velocidade;
    private byte marcha;

    private void detectarMarcha() {
        if (this.velocidade == 0) {
            this.marcha = 0;
            System.out.println("Marcha atual: Neutro"); 
        } else if (this.velocidade > 0 && this.velocidade <= 20) {
            this.marcha = 1;
            System.out.println("Marcha atual: 1ª");
        } else if (this.velocidade > 20 && this.velocidade <= 40) {
            this.marcha = 2;
            System.out.println("Marcha atual: 2ª");
        } else if (this.velocidade > 40 && this.velocidade <= 60) {
            this.marcha = 3;
            System.out.println("Marcha atual: 3ª");
        } else if (this.velocidade > 60 && this.velocidade <= 80) {
            this.marcha = 4;
            System.out.println("Marcha atual: 4ª");
        } else if (this.velocidade > 80 && this.velocidade <= 120) {
            this.marcha = 5;
            System.out.println("Marcha atual: 5ª");
        } else {
            this.marcha = 6;
            System.out.println("Marcha atual: 6ª");
        }
    }

    public Carro() {
        this.estado = "desligado";
        this.velocidade = 0;
    }

    public String ligar() {
        this.estado = "ligado";
        return this.estado;
    }

    public String desligar() {
        if (marcha != 0) {
            System.out.println("O carro precisa estar em neutro para desligar. Desacelere até a velocidade 0 km/h e tente novamente.");
        }
        this.estado = "desligado";
        return this.estado;
    }

    public void acelerar() {
        if (this.estado.equals("ligado") && this.velocidade < 121) {
                this.velocidade++;
                System.out.println("Velocidade atual: " + this.velocidade + " km/h");
                this.detectarMarcha();
            }else{
                System.out.println("O carro está desligado ou já atingiu a velocidade máxima. Não é possível acelerar.");
            }
        }

    public void desacelerar() {
        if (this.estado.equals("ligado") && this.velocidade > 0) {
                this.velocidade--;
                System.out.println("Velocidade atual: " + this.velocidade + " km/h\n");
                this.detectarMarcha();
            }else{
                System.out.println("O carro está desligado ou já está parado. Não é possível desacelerar.");
            }
        }

    public void virarEsquerda() {
        if (this.velocidade > 0 && this.velocidade <= 40 && this.estado.equals("ligado")) {
            System.out.println("Virando para a esquerda...");
        }else{
            System.out.println("O carro precisa estar ligado e com velocidade entre 1 e 40 km/h para virar. Não é possível virar.");
        }
    }

    public void virarDireita() {
        if (this.velocidade > 0 && this.velocidade <= 40 && this.estado.equals("ligado")) {
            System.out.println("Virando para a direita...");
        }else{
            System.out.println("O carro precisa estar ligado e com velocidade entre 1 e 40 km/h para virar. Não é possível virar.");
        }
    }

    // Getters

    public String getEstado() {
        return this.estado;
    }

    public int getVelocidade() {
        return this.velocidade;
    }
}
