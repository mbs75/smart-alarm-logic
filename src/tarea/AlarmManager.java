package tarea;

import java.util.ArrayList;
import java.util.List;

public class AlarmManager {
    private List<Alarm> alarms;
    private boolean vacationMode;

    public AlarmManager() {
        this.alarms = new ArrayList<>();
        this.vacationMode = false;
    }

    public void addAlarm(Alarm alarm) {
        // Evitamos alarmas duplicadas comparando la hora
        for (Alarm a : alarms) {
            if (a.getTime().equals(alarm.getTime()) && a.isActive()) {
                System.out.println("⚠️ Conflicto: Ya existe una alarma activa a las " + a.getTime());
                return;
            }
        }
        alarms.add(alarm);
        System.out.println("✅ Alarma añadida: " + alarm.getLabel());
    }

    public void deleteAlarm(Alarm alarm) {
        alarms.remove(alarm);
        System.out.println("🗑️ Alarma eliminada.");
    }

    public void setVacationMode(boolean status) {
        this.vacationMode = status;
        System.out.println("🌴 Modo vacaciones " + (status ? "ACTIVADO" : "DESACTIVADO"));
    }

    public void printUpcomingAlarms() {
        if (vacationMode) {
            System.out.println("🌴 Modo vacaciones activo. Las alarmas no sonarán.");
            return;
        }
        System.out.println("--- Próximas Alarmas Activas ---");
        for (Alarm a : alarms) {
            if (a.isActive()) {
                System.out.println(a);
            }
        }
    }

    public void stopAlarm(Alarm alarm, int userInputForMath) {
        if (alarm.isRequiresMathChallenge()) {
            MathChallenge challenge = new MathChallenge();
            System.out.println("Para apagar, resuelve: " + challenge.getChallengePrompt());
            if (challenge.checkAnswer(userInputForMath)) {
                System.out.println("✔️ Correcto. Alarma detenida.");
                alarm.setActive(false);
            } else {
                System.out.println("❌ Incorrecto. La alarma sigue sonando...");
            }
        } else {
            System.out.println("⏹️ Alarma '" + alarm.getLabel() + "' detenida.");
            alarm.setActive(false);
        }
    }
}