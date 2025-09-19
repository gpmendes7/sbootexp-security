package io.github.cursodsouza.sbootexp_security.config;

import io.github.cursodsouza.sbootexp_security.domain.security.CustomAuthentication;
import io.github.cursodsouza.sbootexp_security.domain.security.IdentificacaoUsuario;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class CustomFilter extends OncePerRequestFilter {

    // role -> grupo de usuario (perfil de usuario) -> Master, gerente, frente de loja, vendedor
    // authority -> permissoes -> cadastrar usuario, acessar tela de relatorio

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        String secretHeader = request.getHeader("x-secret");

        if(secretHeader != null) {
            if(secretHeader.equals("secr3t")){
                var identificacaoUsuario = new IdentificacaoUsuario(
                        "id-secret",
                        "Muito Secreto",
                        "x-secret",
                        List.of("USER")
                );
               /* Authentication authentication = new UsernamePasswordAuthenticationToken(
                        "Muito secreto",
                        null,
                        List.of(new SimpleGrantedAuthority("USER")));*/
                Authentication authentication = new CustomAuthentication(identificacaoUsuario);
                SecurityContext context = SecurityContextHolder.getContext();
                context.setAuthentication(authentication);
            }
        }
        filterChain.doFilter(request, response);
    }
}
