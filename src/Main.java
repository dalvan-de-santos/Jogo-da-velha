char[][] matrix = { {' ', ' ', ' '},
                    { ' ', ' ', ' '},
                    {' ', ' ', ' '}
};
char jogador = 'x';
boolean winner = false;
boolean empate = false;
boolean gamePlay = true;
void main() {
    Scanner scanner = new Scanner(System.in);
    while (gamePlay) {
        showTable();

        try {

            System.out.println("Jogador " + jogador + " Escolha a linha 0 a 2: ");
            int linha = scanner.nextInt();
            System.out.println("Jogador " + jogador + " Escolha uma coluna 0 a 2: ");
            int coluna = scanner.nextInt();


            if (matrix[linha][coluna] == ' ') {
                matrix[linha][coluna] = jogador;

                winner = winPlayer(jogador);
                empate = velha(jogador);
                if (winner) {
                    System.out.println("Jogador " + jogador + " Ganhou!");
                    gamePlay = false;

                } else if (empate) {
                    System.out.println("Velhaaa!!");
                    gamePlay = false;

                }

                jogador = (jogador == 'x') ? 'o' : 'x';
            } else {
                System.out.println("Espaço ja ocupado, tente novamente");
                continue;
            }
        } catch (InputMismatchException e) {
            System.out.println("Digite apenas números!");
            scanner.nextLine(); // limpa o buffer
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Posição inválida! Escolha entre 0 e 2.");
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }


    }


    }

    public void showTable() {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(" " + matrix[i][j] + " ");
                if (j < matrix[i].length - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();

            if (i < matrix.length - 1) {
                System.out.println("---+---+---");
            }
            System.out.println();
        }
        }

        public boolean winPlayer(char jogador) {
            //win linha
            for (int i = 0; i < matrix.length; i++) {
                if (matrix[i][0] == jogador && matrix[i][1] == jogador && matrix[i][2] == jogador) {
                    return true;
                }
            }
            //win coluna
            for (int i = 0; i < matrix.length; i++) {
                if (matrix[0][i] == jogador && matrix[1][i] == jogador && matrix[2][i] == jogador) {
                    return true;
                }
            }
            //win lateral
            if (matrix[0][0] == jogador && matrix[1][1] == jogador && matrix[2][2] == jogador) {
                return true;
            } else if (matrix[0][2] == jogador && matrix[1][1] == jogador && matrix[2][0] == jogador) {
                return true;
            }
            return false;
        }

        public boolean velha(char jogador) {
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) {
                    if (matrix[i][j] == ' ') {
                        return false;
                    }
                }
            }
            return true;
        }

