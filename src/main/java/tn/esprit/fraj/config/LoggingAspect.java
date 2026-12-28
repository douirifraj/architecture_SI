package tn.esprit.fraj.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {


    @Pointcut("execution(* tn.esprit.fraj..*Impl.*(..))")
    public void coucheService() {}


    @Before("coucheService()")
    public void logEntree(JoinPoint joinPoint) {
        log.info(">>[fraj douiri] Début : {}() | paramètres = {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }


    @After("coucheService()")
    public void logSortie(JoinPoint joinPoint) {
        log.info("<<[fraj douiri] Fin : {}()", joinPoint.getSignature().getName());
    }
}
