import static java.lang.IO.*;
void main(){
    float soma = 0;
    int maior = 0;
    int menor = 0;
    int pares = 0;
    int impares = 0;
    float media = 0;
    int i = 1;
    while (i <= 10){
        int num = Integer.parseInt(readln("Digite 10 números"));
        soma = num + soma;
         i++;
         if (num % 2 == 0){
             pares += + 1;
         }else {
             impares += 1;
         }
         if (i == 1){
             maior = num;
             menor = num;
         }
         if(num > maior){
             maior = num;
         }
         if(num < menor) {
             menor = num;
         }
    }
    media = soma / (i - 1);
    IO.println("Soma:" + soma);
    IO.println("Media:" + media);
    IO.println("Pares:" + pares);
    IO.println("Impares:" + impares);
    IO.println("Maior:" + maior);
    IO.println("Menor:" + menor);
}