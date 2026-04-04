package com.hpzyy.jx.common.aspect;

//import com.hpzyy.jx.common.annotation.DataPermission;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

/**
 * 数据权限切面 - 最简版
 * <p>
 * 只检查是否有权限注解，不做复杂检查
 * </p>
 */
@Aspect
@Component
@Slf4j
public class DataPermissionAspect {

    /**
     * 定义切点：拦截所有带有@DataPermission注解的方法
     */
    @Pointcut("@annotation(com.hpzyy.jx.common.annotation.DataPermission)")
    public void dataPermissionPointcut() {
    }

    /**
     * 环绕通知：只记录日志，不做实际权限检查
     */
    @Around("dataPermissionPointcut()")
    public Object doAround(ProceedingJoinPoint joinPoint) throws Throwable {
        // 获取方法信息
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        String methodName = method.getDeclaringClass().getSimpleName() + "." + method.getName();

        // 记录日志
        log.info("数据权限检查: 方法={}", methodName);

        // 执行原方法
        return joinPoint.proceed();
    }
}