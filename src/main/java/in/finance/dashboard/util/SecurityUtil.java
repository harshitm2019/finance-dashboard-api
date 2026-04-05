package in.finance.dashboard.util;

import in.finance.dashboard.exception.UnauthorizedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import static in.finance.dashboard.constants.SecurityConstants.USER_NOT_AUTHENTICATED;
import static in.finance.dashboard.constants.SecurityConstants.ROLE_PREFIX;

public class SecurityUtil {

    private SecurityUtil() {}


    public static String getCurrentUserEmail() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UnauthorizedException(USER_NOT_AUTHENTICATED);
        }

        return authentication.getName();
    }

    public static String getCurrentUserRole() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new UnauthorizedException(USER_NOT_AUTHENTICATED);
        }

        return authentication.getAuthorities()
                .iterator()
                .next()
                .getAuthority()
                .replace(ROLE_PREFIX, "");
    }
}