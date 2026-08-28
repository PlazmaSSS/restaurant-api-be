package rs.ac.singidunum.restaurant_api.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {

    private final CustomUserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    public JwtRequestFilter(CustomUserDetailsService userDetailsService, JwtUtil jwtUtil) {
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        // Достаем заголовок Authorization из HTTP-запроса
        final String authorizationHeader = request.getHeader("Authorization");

        String email = null;
        String jwt = null;

        // Электронный пропуск всегда начинается со слова "Bearer "
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            jwt = authorizationHeader.substring(7); // Отрезаем "Bearer " и оставляем только сам токен
            try {
                email = jwtUtil.extractUsername(jwt); // Достаем email из токена
            } catch (Exception e) {
                System.out.println("Error reading token or token expired");
            }
        }

        // Если мы успешно достали email и пользователь еще не авторизован в системе
        if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // Загружаем данные пользователя из нашей базы
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(email);

            // Если токен валидный, пропускаем пользователя
            if (jwtUtil.validateToken(jwt, userDetails.getUsername())) {
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Официально регистрируем пользователя как "вошедшего"
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // Передаем запрос дальше по цепочке
        chain.doFilter(request, response);
    }
}