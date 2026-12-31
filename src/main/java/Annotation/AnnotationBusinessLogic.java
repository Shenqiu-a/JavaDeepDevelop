package Annotation;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

/**
 * 功能：
 * 作者：yml
 * 日期：2026/11/2411:37
 */

@Aspect
@Component
public class AnnotationBusinessLogic {

    @Around(value = "@annotation(myAnnotation)", argNames = "joinPoint,myAnnotation")
    public Object businessLogic(ProceedingJoinPoint joinPoint,
                                MyAnnotation myAnnotation) throws Throwable {
        // 可通过 myAnnotation.id() 和 myAnnotation.name() 获取注解属性
        System.out.println("正在进行处理...");
        System.out.println("ID is : " + myAnnotation.id());
        System.out.println("Name is : " + myAnnotation.name());
        return joinPoint.proceed();
    }
    @Pointcut(value = "@annotation(Annotation.MyAnnotation)")
    public void myPointCut() {
        System.out.println("This is a point cut method");
    }

    @Before("myPointCut()")
    public void beforeService(JoinPoint joinPoint) {
        System.out.println("Before Service execute method : " + joinPoint.getSignature().getName());
    }

    @Around("myPointCut()")
    public Object aroundService(ProceedingJoinPoint  proceedingJoinPoint) throws Throwable {
        String name = proceedingJoinPoint.getTarget().getClass().getName();
        System.out.println("Around Service execute method before : " + name);
        Object result = proceedingJoinPoint.proceed();
        System.out.println("Around Service execute method after : " + name);
        return result;
    }

    @Around("myPointCut()")
    public Object aroundService2(ProceedingJoinPoint     proceedingJoinPoint) throws Throwable {
        String name = proceedingJoinPoint.getTarget().getClass().getName();
        System.out.println("Around Service execute method before2 : " + name);
        Object result = proceedingJoinPoint.proceed();
        System.out.println("Around Service execute method after2 : " + name);
        return result;
    }
}
