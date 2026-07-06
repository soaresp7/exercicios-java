void main() {

    Scanner teclado = new Scanner(System.in);


    System.out.println("digite quantidade de linhas da matriz");
    int n = teclado.nextInt();


    System.out.println("digite quantidade de colunas da matriz");
    int m = teclado.nextInt();

    int [][] matriz = new int[n][m];

    for(int i = 0; i<n; i++){
        for(int j = 0; j<m; j++){
         matriz[i][j] = teclado.nextInt();

        }
    }


    for(int i = 0; i<n; i++){
        for(int j = 0; j<m; j++){
            System.out.print(matriz[i][j] + " ");
        }
        System.out.println();
    }

    System.out.println("digite um numero para verificar sua posição e vizinhos");
    int numero = teclado.nextInt();

    for(int i = 0; i<n; i++){
        for(int j = 0; j<m; j++){
            if(matriz[i][j]==numero){
                System.out.println("posição "+i+","+j);
                System.out.println("direita:"+matriz[i][j+1]);
                System.out.println("esquerda:"+matriz[i][j-1]);
                System.out.println("cima:"+matriz[i-1][j]);
                System.out.println("baixo:"+matriz[i+1][j]);

            }

        }
    }




}
