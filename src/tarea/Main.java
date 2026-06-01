package tarea;

import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        AlarmManager manager = new AlarmManager();

        // Creamos los arrays de días [Lun, Mar, Mie, Jue, Vie, Sab, Dom]
        boolean[] deLunesAViernes = {true, true, true, true, true, false, false};
        boolean[] lunesMiercolesViernes = {true, false, true, false, true, false, false};

        // Crear las alarmas pasando el array de días y el String de categoría
        Alarm workAlarm = new Alarm("Despertar Trabajo", LocalTime.of(7, 0), deLunesAViernes, "TRABAJO");
        Alarm gymAlarm = new Alarm("Gimnasio", LocalTime.of(6, 30), lunesMiercolesViernes, "DEPORTE");
        
        // Activamos el reto matemático en una de ellas
        gymAlarm.setRequiresMathChallenge(true);

        // Añadir alarmas al gestor
        manager.addAlarm(workAlarm);
        manager.addAlarm(gymAlarm);

        // Mostrar el estado actual
        System.out.println();
        manager.printUpcomingAlarms();

        // Simular que el usuario pospone (Snooze) la alarma del gimnasio
        System.out.println("\n--- Suena alarma: Gimnasio ---");
        gymAlarm.snooze(10);
        
        // Simular intento de apagar con reto matemático
        System.out.println("\n--- Intento de apagar alarma Gimnasio ---");
        manager.stopAlarm(gymAlarm, 12); // Pasamos un número simulando la respuesta del usuario
        
        // Simular Modo Vacaciones
        System.out.println("\n--- Activando modo vacaciones ---");
        manager.setVacationMode(true);
        manager.printUpcomingAlarms();
    }
}