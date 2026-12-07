package tn.esprit.yasminehajji4emecce11.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.yasminehajji4emecce11.service.*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint pjp) throws Throwable {
        String nomMethode = pjp.getSignature().toShortString();
        long debut = System.currentTimeMillis();
        try {
            return pjp.proceed();
        } finally {
            long duree = System.currentTimeMillis() - debut;
            if (duree > SEUIL_MS) {
                log.warn("[PERF] {} est LENTE : {} ms (seuil {} ms)", nomMethode, duree, SEUIL_MS);
            } else {
                log.info("[PERF] {} exécutée en {} ms", nomMethode, duree);
            }
        }
    }
}