package tarea;

import java.time.LocalTime;

public class Alarm {
    private String label;
    private LocalTime time;
    // Array de 7 posiciones: 0=Lunes, 1=Martes, 2=Miércoles, 3=Jueves, 4=Viernes, 5=Sábado, 6=Domingo
    private boolean[] activeDays; 
    private boolean isActive;
    private String soundPath;
    private int volume;
    private String category; // Ahora es un String normal
    private boolean requiresMathChallenge;

    public Alarm(String label, LocalTime time, boolean[] activeDays, String category) {
        this.label = label;
        this.time = time;
        this.activeDays = activeDays;
        this.category = category;
        this.isActive = true;
        this.soundPath = "default_beep.mp3";
        this.volume = 50;
        this.requiresMathChallenge = false;
    }

    // Getters y Setters estándar
    public void setRequiresMathChallenge(boolean requires) { this.requiresMathChallenge = requires; }
    public boolean isRequiresMathChallenge() { return requiresMathChallenge; }
    public LocalTime getTime() { return time; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
    public String getLabel() { return label; }
    public String getCategory() { return category; }
    
    public void snooze(int minutes) {
        this.time = this.time.plusMinutes(minutes);
        System.out.println("Alarma pospuesta. Nueva hora: " + this.time);
    }

    @Override
    public String toString() {
        // Traducimos el array de booleanos a texto legible para la consola
        String diasTexto = "";
        String[] nombresDias = {"Lun", "Mar", "Mie", "Jue", "Vie", "Sab", "Dom"};
        for (int i = 0; i < 7; i++) {
            if (activeDays[i]) {
                diasTexto += nombresDias[i] + " ";
            }
        }
        
        return String.format("[%s] %s - %s | Días: %s(Activa: %b, Reto: %b)", 
                category, time.toString(), label, diasTexto, isActive, requiresMathChallenge);
    }
}