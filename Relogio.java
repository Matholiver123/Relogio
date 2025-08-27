import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Relogio {
    public static void main(String[] args) throws InterruptedException {
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Data atual 
        LocalDate dataAtual = LocalDate.now();
        System.out.println("Data: " + dataAtual.format(formatoData));

        // Loop para atualizar a hora
        while (true) {
            LocalTime horaAtual = LocalTime.now();
            System.out.print("\rHora atual: " + horaAtual.format(formatoHora));
            Thread.sleep(1000); 
        }
    }
}
