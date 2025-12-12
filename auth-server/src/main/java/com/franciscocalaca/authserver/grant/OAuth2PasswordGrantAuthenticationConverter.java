package com.franciscocalaca.authserver.grant;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.OAuth2ErrorCodes;
import org.springframework.security.oauth2.core.endpoint.OAuth2ParameterNames;
import org.springframework.security.web.authentication.AuthenticationConverter;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringUtils;

import java.util.*;

/**
 * Converte requisições HTTP de password grant para
 * OAuth2PasswordGrantAuthenticationToken.
 */
public class OAuth2PasswordGrantAuthenticationConverter implements AuthenticationConverter {

    @Override
    public Authentication convert(HttpServletRequest request) {
        // Verifica se é uma requisição de password grant
        String grantType = request.getParameter(OAuth2ParameterNames.GRANT_TYPE);
        if (!"password".equals(grantType)) {
            return null;
        }

        // Extrai parâmetros da requisição
        MultiValueMap<String, String> parameters = getParameters(request);

        // Valida username
        String username = parameters.getFirst(OAuth2ParameterNames.USERNAME);
        if (!StringUtils.hasText(username) || parameters.get(OAuth2ParameterNames.USERNAME).size() != 1) {
            throw new OAuth2PasswordGrantAuthenticationException(
                    OAuth2ErrorCodes.INVALID_REQUEST,
                    "username é obrigatório");
        }

        // Valida password
        String password = parameters.getFirst(OAuth2ParameterNames.PASSWORD);
        if (!StringUtils.hasText(password) || parameters.get(OAuth2ParameterNames.PASSWORD).size() != 1) {
            throw new OAuth2PasswordGrantAuthenticationException(
                    OAuth2ErrorCodes.INVALID_REQUEST,
                    "password é obrigatório");
        }

        // Extrai scopes (opcional)
        String scope = parameters.getFirst(OAuth2ParameterNames.SCOPE);
        Set<String> scopes = new HashSet<>();
        if (StringUtils.hasText(scope)) {
            scopes = new HashSet<>(Arrays.asList(scope.split(" ")));
        }

        // Obtém o clientPrincipal (autenticação do cliente OAuth2)
        Authentication clientPrincipal = SecurityContextHolder.getContext().getAuthentication();

        // Cria parâmetros adicionais
        Map<String, Object> additionalParameters = new HashMap<>();
        parameters.forEach((key, value) -> {
            if (!OAuth2ParameterNames.GRANT_TYPE.equals(key) &&
                    !OAuth2ParameterNames.USERNAME.equals(key) &&
                    !OAuth2ParameterNames.PASSWORD.equals(key) &&
                    !OAuth2ParameterNames.SCOPE.equals(key)) {
                additionalParameters.put(key, value.get(0));
            }
        });

        return new OAuth2PasswordGrantAuthenticationToken(
                username,
                password,
                clientPrincipal,
                scopes,
                additionalParameters);
    }

    private MultiValueMap<String, String> getParameters(HttpServletRequest request) {
        Map<String, String[]> parameterMap = request.getParameterMap();
        MultiValueMap<String, String> parameters = new LinkedMultiValueMap<>();
        parameterMap.forEach((key, values) -> {
            for (String value : values) {
                parameters.add(key, value);
            }
        });
        return parameters;
    }
}
