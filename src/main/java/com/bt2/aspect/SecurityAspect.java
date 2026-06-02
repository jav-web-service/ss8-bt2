package com.bt2.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("execution(* com.bt2.service.ProductService.deleteProduct(..)) && args(id, username, role)")
    public void checkAdminBeforeDelete(Long id, String username, String role) {
        if (role == null || !"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("User '" + username + "' with role '" + role + "' is not authorized to delete products");
        }
    }
}

