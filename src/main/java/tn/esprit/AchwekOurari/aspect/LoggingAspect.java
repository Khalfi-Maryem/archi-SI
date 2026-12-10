package tn.esprit.AchwekOurari.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Value("${app.auteur}")
    private String auteur;

    @Pointcut("execution(* tn.esprit.AchwekOurari.Services..*ServiceImpl.*(..))")
    public void coucheService() {
    }

    @Before("coucheService()")
    public void logEntree(JoinPoint joinPoint) {
        log.info("[{}] >> Appel de {}() avec arguments ={}",
                auteur,
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @After("coucheService()")
    public void logSortie(JoinPoint joinPoint) {
        log.info("[{}] << Fin de {}()",
                auteur,
                joinPoint.getSignature().getName());
    }
}