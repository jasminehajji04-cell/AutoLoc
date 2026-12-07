package tn.esprit.yasminehajji4emecce11.config;

import java.util.Arrays;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* tn.esprit.yasminehajji4emecce11.service.*.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        String nomMethode = joinPoint.getSignature().getName();
        String classe = joinPoint.getTarget().getClass().getSimpleName();
        log.info("[AOP] Appel de {}.{}() avec les paramètres : {}",
                classe, nomMethode, Arrays.toString(joinPoint.getArgs()));
    }

    @After("execution(* tn.esprit.yasminehajji4emecce11.service.*.*(..))")
    public void logMethodExit(JoinPoint joinPoint) {
        log.info("[AOP] Fin d'exécution de {}()", joinPoint.getSignature().getName());
    }
}