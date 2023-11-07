package com.ve.modsi.showcase.backoffice.aspect;

import com.ve.sb.starter.web.helper.ErrorHelper;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;

/**
 *
 * @author thibaud.bioulac
 */
@Aspect
@Component
public class ExceptionAspect {

    @Autowired
    private ErrorHelper errorHelper;

    @Around (value = "execution(* com.ve.*..controller.*Controller.*(..))")
    public Object manageException(final ProceedingJoinPoint joinPoint) throws Throwable {
        try {
            return joinPoint.proceed();
        } catch (RestClientException restClientException) {
            this.errorHelper.processRestClientException(restClientException);
        } catch (Exception exception) {
            this.errorHelper.processException(exception);
        }
        return null;
    }

}
