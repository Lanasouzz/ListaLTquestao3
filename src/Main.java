class BateriaFracaException extends Exception {
    public BateriaFracaException(String mensagem) {
        super(mensagem);
    }
}

class VeiculoOcupadoException extends Exception {
    public VeiculoOcupadoException(String mensagem) {
        super(mensagem);
    }
}

public class Main {

    public static void inicioAluguel(int bateria, boolean veiculoOcupado)
            throws BateriaFracaException, VeiculoOcupadoException {

        boolean cronometroIniciado = false;

        try {

            if (bateria < 20) {
                throw new BateriaFracaException(
                        "Erro: A bateria do veiculo esta abaixo do que é permitido");
            }

            if (veiculoOcupado) {
                throw new VeiculoOcupadoException(
                        "Erro: O patinete esta em uso");
            }

            System.out.println("O patinete foi destravado");

            cronometroIniciado = true;

            System.out.println("O cronômetro foi iniciado.");

        } catch (BateriaFracaException | VeiculoOcupadoException e) {

            System.out.println(e.getMessage());
            System.out.println("O veiculo não pode ser destravado");

        }

        if (!cronometroIniciado) {
            System.out.println("O cronômetro não está contando.");
        }
    }

    public static void main(String[] args) {

        int bateria = 50;
        boolean veiculoOcupado = false;

        try {

            inicioAluguel(bateria, veiculoOcupado);

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}