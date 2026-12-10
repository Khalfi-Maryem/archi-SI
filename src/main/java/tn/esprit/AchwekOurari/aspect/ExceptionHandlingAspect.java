package tn.esprit.AchwekOurari.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {

    @Value("${app.auteur}")
    private String auteur;

    @AfterThrowing(
            pointcut = "execution(* tn.esprit.AchwekOurari.Services..*ServiceImpl.*(..))",
            throwing = "exception")
    public void logException(JoinPoint joinPoint, Throwable exception) {
        log.error("[{}] !! Exception dans {}() : {} - {}",
                auteur,
                joinPoint.getSignature().getName(),
                exception.getClass().getSimpleName(),
                exception.getMessage());
    }
}