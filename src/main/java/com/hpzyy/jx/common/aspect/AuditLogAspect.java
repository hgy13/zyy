package com.hpzyy.jx.common.aspect;

import com.hpzyy.jx.common.annotation.AuditLog;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;

/**
 * 审计日志切面 - 简化版
 * <p>
 * 只记录最基本的信息：方法名、执行时间
 * </p>
 */
@Aspect
@Component
@Slf4j
public class AuditLogAspect {

    /**
     * 定义切点：拦截所有带有@AuditLog注解的方法
     */
    @Pointcut("@annotation(com.hpzyy.jx.common.annotation.AuditLog)")
    public void auditLogPointcut() {
    }

    /**
     * 环绕通知：记录方法执行时间和基本信息
     */
    @Around("auditLogPointcut()")
    public Object doAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        // 获取方法信息
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        String methodName = method.getDeclaringClass().getSimpleName() + "." + method.getName();

        try {
            // 执行原方法
            Object result = joinPoint.proceed();

            // 计算执行时间
            long executeTime = System.currentTimeMillis() - startTime;

            // 打印日志
            log.info("审计日志: 方法={}, 执行时间={}ms", methodName, executeTime);

            return result;
        } catch (Throwable e) {
            // 异常情况下也记录日志
            long executeTime = System.currentTimeMillis() - startTime;
            log.error("审计日志异常: 方法={}, 执行时间={}ms, 错误={}", methodName, executeTime, e.getMessage());
            throw e;
        }
    }
}