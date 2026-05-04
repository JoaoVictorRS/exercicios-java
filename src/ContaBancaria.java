public class ContaBancaria {
    private String titular;
    private double saldo;
    private double chequeEspecial;
    private double chequeEspecialUtilizado;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;

        if (saldo <= 500) {
            this.chequeEspecial = 50;
        } else {
            this.chequeEspecial = saldo * 0.5;
        }
        this.chequeEspecialUtilizado = 0;
    }
    
    public String getTitular() {
        return this.titular;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public double getChequeEspecial() {
        return this.chequeEspecial;
    }

    public double getChequeEspecialUtilizado() {
        return this.chequeEspecialUtilizado;
    }

    public double getChequeEspecialDisponivel() {
        return this.chequeEspecial - this.chequeEspecialUtilizado;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            if (this.chequeEspecialUtilizado > 0) {
                if (valor >= this.chequeEspecialUtilizado) {
                    double resto = valor - (this.chequeEspecialUtilizado + (this.chequeEspecialUtilizado * 0.2));
                    this.chequeEspecialUtilizado = 0;
                    this.saldo += resto;
                } else {
                    this.chequeEspecialUtilizado -= valor;
                }
            } else {
                this.saldo += valor;
            }
        }
    }
    
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    public void pagarBoleto(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
        } else {
            double limiteDisponivel = this.getChequeEspecialDisponivel();
            if (valor > this.saldo && valor <= this.saldo + limiteDisponivel) {
                double valorChequeEspecialUtilizado = valor - this.saldo;
                this.saldo = 0;
                this.chequeEspecialUtilizado += valorChequeEspecialUtilizado;

                System.out.println("Valor do boleto pago utilizando o cheque especial: R$ " + valorChequeEspecialUtilizado);
            } else {
                System.out.println("Saldo insuficiente para pagar o boleto.");
            }
        }
    }

}