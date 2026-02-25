package com.cashinvoice.ordersystem.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtil {

	
	 public static String getLoggedInUsername() {
	        Authentication authentication =
	                SecurityContextHolder.getContext().getAuthentication();
	        return authentication.getName();
	    }

	    public static String getLoggedInRole() {
	        Authentication authentication =
	                SecurityContextHolder.getContext().getAuthentication();
	        GrantedAuthority authority =
	                authentication.getAuthorities().iterator().next();
	        return authority.getAuthority();
	    }
}
