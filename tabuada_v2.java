import static java.lang.IO.*;
void main() {
    IO.println("--- Tabuada ---");
    int num = Integer.parseInt(readln("Digite o número da tabuda: "));
    for (int i = 1; i <= 10; i++){
        IO.println(i + " x " + num + " = " + (i * num));
    }
    IO.println("Fim da tabuada!!!");
}