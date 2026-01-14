import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite O nome de um aluno");
        String Nome =scanner.nextLine();
        float Nota_final =0;
        for (int i =0; i <3 ;  i++ ){
            System.out.println("Digite a "+ (i+1) +"nota");
                float temp_nota=scanner.nextFloat();
                Nota_final=Nota_final+temp_nota ;

        }
        float MEDIA=Nota_final/3;
        if (MEDIA>=7){
            System.out.println("O aluno "+Nome+"APROVADO");
        }
        else if (MEDIA >=5) {
            System.out.println("O aluno "+Nome+"Recuperação");

        }
        else {
            System.out.println("O aluno "+Nome+"Reprovado");

        }
    }
}