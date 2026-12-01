package java3.design_patterns.notifiche;

import java3.design_patterns.Notifica;

public class SocialNotifica implements Notifica {
   private String handle;
    public SocialNotifica(String handle) { this.handle = handle; }

    @Override
    public void notifica(int scorta) {
        if (scorta < 5) {
            System.out.printf("[SOCIAL @%s] ⚠️ Scorte in esaurimento: solo %d rimasti!%n", handle, scorta);
        } else {
            System.out.printf("[SOCIAL @%s] Scorta: %d%n", handle, scorta);
        }
    }
}