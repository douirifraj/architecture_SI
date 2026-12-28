package tn.esprit.fraj.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {


    @Pointcut("execution(* tn.esprit.fraj.Service..*.*(..))")
    public void packageService() {}


    @AfterThrowing(pointcut = "packageService()", throwing = "exception")
    public void logException(JoinPoint joinPoint, Throwable exception) {
        log.error("Erreur dans {}.{}() : {} - {}",
                joinPoint.getSignature().getDeclaringType().getSimpleName(), // classe concernée
                joinPoint.getSignature().getName(),                          // méthode concernée
                exception.getClass().getSimpleName(),                        // type d'exception
                exception.getMessage());                                     // message de l'exception
    }
}
