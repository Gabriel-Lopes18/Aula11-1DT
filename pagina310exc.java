import static java.lang.Math.*;
void main() {
    int soma = 0;
    int i = 1;

    while (i <= 100){
       IO.println("Soma = " + soma);
        soma = soma + i;
        i++;
    }
    IO.println("Soma = " + soma);
    IO.println("Fim do programa!");
}