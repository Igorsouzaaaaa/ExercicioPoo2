import java.time.LocalDateTime;

public class Testa {
    public static void main(String[] args) {
        Medico medico = new Medico(1, "Dr. Carlos Silva", "Cardiologia");
        Paciente paciente = new Paciente(1, "Ana Souza", "123.456.789-00");

        LocalDateTime dataConsulta = LocalDateTime.of(2026, 5, 20, 14, 30);

        Consulta consulta = new Consulta(dataConsulta, 250.00, medico, paciente);

        System.out.println("Consulta registrada com sucesso!");
        System.out.println(consulta);
    }
}