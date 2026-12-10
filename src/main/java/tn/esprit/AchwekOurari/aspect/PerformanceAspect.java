package tn.esprit.AchwekOurari.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    private static final String AUTEUR = "Maryem Khalfi";
    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.AchwekOurari.Services..*ServiceImpl.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint pjp) throws Throwable {

        long debut = System.currentTimeMillis();

        Object resultat = pjp.proceed();

        long duree = System.currentTimeMillis() - debut;
        String methode = pjp.getSignature().getName();

        log.info("[{}] ⏱ {}() exécutée en {} ms", AUTEUR, methode, duree);

        if (duree > SEUIL_MS) {
            log.warn("[{}] ⚠ Méthode LENTE : {}() a pris {} ms (> {} ms)",
                    AUTEUR, methode, duree, SEUIL_MS);
        }

        return resultat;
    }
}