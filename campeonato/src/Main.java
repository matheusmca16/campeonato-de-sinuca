import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int rodadas = 0;
        int bolasJogador1 = 0;
        int bolasJogador2 = 0;
        int bolasencacapadas = 0;
        String bolas = "";
        int faltas;
        int percaDePontos;
        int placarJogador1 = 0;
        int placarJogador2 = 0;
        int pontosTotais1 = 0;
        int pontosTotais2 = 0;
        int bolasJogador11 = 0;
        int bolasJogador22 = 0;

        System.out.println("Olá seja bem-vindo!!");
        System.out.println("Digite o nome do jogador 1..");
        String jogador1 = s.next();
        System.out.println("Digite o nome do jogador 2..");
        String jogador2 = s.next();


        System.out.println("quantas rodadas vão ser?");
        rodadas = s.nextInt();

        while (rodadas < 1) {
            System.out.println("só é valido números positivos e maiores que 0");
            System.out.println("quantas rodadas vão ser?");
            rodadas = s.nextInt();
        }

        for (int r = 0; r < rodadas; r++) {
            System.out.println(r + 1 + "º rodada");
            System.out.println("jogador 1");
            System.out.println("começando!!");

            // jogador 1

            System.out.println("quantas bolas o " + jogador1 + " encaçapou?");
            bolasencacapadas = s.nextInt();

            while (bolasencacapadas < 1) {
                System.out.println("Digite um número de bolas válido!");
                bolasencacapadas = s.nextInt();
            }

            for (int i = 1; i <= bolasencacapadas; i++) {
                System.out.println("qual a cor da " + i + " bola?");
                bolas = s.next();
                while (!bolas.equalsIgnoreCase("vermelha") &&
                        !bolas.equalsIgnoreCase("amarela") &&
                        !bolas.equalsIgnoreCase("verde") &&
                        !bolas.equalsIgnoreCase("marrom") &&
                        !bolas.equalsIgnoreCase("azul") &&
                        !bolas.equalsIgnoreCase("rosa") &&
                        !bolas.equalsIgnoreCase("preta")) {
                    System.out.println("Cor inválida! Digite novamente:");
                    bolas = s.next();
                }

                if (bolas.equalsIgnoreCase("vermelha")) {
                    bolasJogador1 = bolasJogador1 + 1;
                } else if (bolas.equalsIgnoreCase("Amarela")) {
                    bolasJogador1 = bolasJogador1 + 2;
                } else if (bolas.equalsIgnoreCase("Verde")) {
                    bolasJogador1 = bolasJogador1 + 3;
                } else if (bolas.equalsIgnoreCase("Marrom")) {
                    bolasJogador1 = bolasJogador1 + 4;
                } else if (bolas.equalsIgnoreCase("Azul")) {
                    bolasJogador1 = bolasJogador1 + 5;
                } else if (bolas.equalsIgnoreCase("Rosa")) {
                    bolasJogador1 = bolasJogador1 + 6;
                } else if (bolas.equalsIgnoreCase("preta")) {
                    bolasJogador1 = bolasJogador1 + 7;
                }
            }
            System.out.println("jogador " + jogador1 + " tem " + bolasJogador1 + " pontos");

            System.out.println(jogador1 + " quantas faltas você cometeu nessa rodada?");
            faltas = s.nextInt();

            while (faltas < 0) {
                System.out.println("Número de faltas tem que ser maior ou igual a zero, digite novamente:");
                faltas = s.nextInt();
            }

            percaDePontos = faltas * 4;
            bolasJogador1 -= percaDePontos;

            if (bolasJogador1 > 0) {
                System.out.println("jogador " + jogador1 + " tem " + bolasJogador1 + " pontos");
            } else {
                bolasJogador1 = 0;
                System.out.println("jogador " + jogador1 + " tem " + bolasJogador1 + " pontos");
            }

            if (bolasencacapadas >= 5) {
                bolasJogador1 += 10;
                System.out.println("jogador " + jogador1 + " ganhou 10 ponto de bônus por ter matado mais de 5 bolas na rodada, parabéns!!");
                System.out.println("jogador " + jogador1 + " tem " + bolasJogador1 + " pontos");
            } else {
                System.out.println("jogador " + jogador1 + " não ganhou bônus");
            }

            // jogador 2
            System.out.println("jogador 2");

            System.out.println("quantas bolas o " + jogador2 + " encaçapou?");
            bolasencacapadas = s.nextInt();

            while (bolasencacapadas < 1) {
                System.out.println("Número inválido!!");
                System.out.println("quantas bolas o " + jogador2 + " encaçapou?");
                bolasencacapadas = s.nextInt();
            }

            for (int i = 1; i <= bolasencacapadas; i++) {
                System.out.println("qual a cor da " + i + " bola?");
                bolas = s.next();
                while (!bolas.equalsIgnoreCase("vermelha") &&
                        !bolas.equalsIgnoreCase("amarela") &&
                        !bolas.equalsIgnoreCase("verde") &&
                        !bolas.equalsIgnoreCase("marrom") &&
                        !bolas.equalsIgnoreCase("azul") &&
                        !bolas.equalsIgnoreCase("rosa") &&
                        !bolas.equalsIgnoreCase("preta")) {
                    System.out.println("Cor inválida! Digite novamente:");
                    bolas = s.next();
                }

                if (bolas.equalsIgnoreCase("vermelha")) {
                    bolasJogador2 = bolasJogador2 + 1;
                } else if (bolas.equalsIgnoreCase("Amarela")) {
                    bolasJogador2 = bolasJogador2 + 2;
                } else if (bolas.equalsIgnoreCase("Verde")) {
                    bolasJogador2 = bolasJogador2 + 3;
                } else if (bolas.equalsIgnoreCase("Marrom")) {
                    bolasJogador2 = bolasJogador2 + 4;
                } else if (bolas.equalsIgnoreCase("Azul")) {
                    bolasJogador2 = bolasJogador2 + 5;
                } else if (bolas.equalsIgnoreCase("Rosa")) {
                    bolasJogador2 = bolasJogador2 + 6;
                } else if (bolas.equalsIgnoreCase("preta")) {
                    bolasJogador2 = bolasJogador2 + 7;
                }
            }
            System.out.println("jogador " + jogador2 + " tem " + bolasJogador2 + " pontos");

            System.out.println(jogador2 + " quantas faltas você cometeu nessa rodada?");
            faltas = s.nextInt();

            while (faltas < 0) {
                System.out.println("Número de faltas tem que ser maior ou igual a zero, digite novamente:");
                faltas = s.nextInt();
            }

            percaDePontos = faltas * 4;
            bolasJogador2 -= percaDePontos;

            if (bolasJogador2 > 0) {
                System.out.println("jogador " + jogador2 + " tem " + bolasJogador2 + " pontos");
            } else {
                bolasJogador2 = 0;
                System.out.println("jogador " + jogador2 + " tem " + bolasJogador2 + " pontos");
            }

            if (bolasencacapadas >= 5) {
                bolasJogador2 += 10;
                System.out.println("jogador " + jogador2 + " ganhou 10 ponto de bônus por ter matado mais de 5 bolas na rodada, parabéns!!");
                System.out.println("jogador " + jogador2 + " tem " + bolasJogador2 + " pontos");
            } else {
                System.out.println("jogador " + jogador2 + " não ganhou bônus");
            }

            if (bolasJogador1 == bolasJogador2) {
                System.out.println("Nesta rodada, os jogadores " + jogador1 + " e " + jogador2 + " empataram!!");
            } else if (bolasJogador1 > bolasJogador2) {
                System.out.println("jogador " + jogador1 + " venceu a rodada!!");
            } else {
                System.out.println("jogador " + jogador2 + " venceu a rodada!!");
            }

            System.out.println("-------Placar-------");
            System.out.println("jogador " + jogador1 + " tem " + bolasJogador1 + " pontos");
            System.out.println("jogador " + jogador2 + " tem " + bolasJogador2 + " pontos");

            if (bolasJogador1 == bolasJogador2) {
                placarJogador1 += 1;
                placarJogador2 += 1;
            } else if (bolasJogador1 > bolasJogador2) {
                placarJogador1 += 1;
            } else {
                placarJogador2 += 1;
            }

            System.out.println(placarJogador1 + " x " + placarJogador2);


            if (bolasJogador11 < bolasJogador1) {
                bolasJogador11 = bolasJogador1;
            }

            if (bolasJogador22 < bolasJogador2) {
                bolasJogador22 = bolasJogador2;
            }

            pontosTotais1 += bolasJogador1;
            pontosTotais2 += bolasJogador2;

        }

        System.out.println("-------Placar final-------");
        System.out.println("jogador " + jogador1 + " tem " + pontosTotais1 + " pontos");
        System.out.println("jogador " + jogador2 + " tem " + pontosTotais2 + " pontos");
        System.out.println(placarJogador1 + " x " + placarJogador2);

        if (bolasJogador11 == bolasJogador22) {
            System.out.println("Houve um empate de pontuação");
        } else if (bolasJogador11 > bolasJogador22) {
            System.out.println("jogador " + jogador1 + " teve a maior pontuação por rodada " + bolasJogador11);
        } else {
            System.out.println("jogador " + jogador2 + " teve a maior pontuação por rodada " + bolasJogador22);
        }

        if (placarJogador1 > placarJogador2) {
            System.out.println("jogador " + jogador1 + " foi o capeão " + bolasJogador11);
        } else {
            System.out.println("jogador " + jogador2 + " foi o capeão " + bolasJogador22);

        }
    }
}