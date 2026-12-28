package tn.esprit.fraj.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {


    private static final long SEUIL_MS = 1000;


    @Pointcut("execution(* tn.esprit.fraj.Service..*.*(..))")
    public void packageService() {}

    @Around("packageService()")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        String methode = joinPoint.getSignature().getName();

        long debut = System.currentTimeMillis();
        Object resultat = joinPoint.proceed();
        long duree = System.currentTimeMillis() - debut;

        log.info("Temps d'exécution de {}() : {} ms", methode, duree);
        if (duree > SEUIL_MS) {
            log.warn("Méthode lente : {}() a pris {} ms (> {} ms)", methode, duree, SEUIL_MS);
        }

        return resultat;
    }
}
