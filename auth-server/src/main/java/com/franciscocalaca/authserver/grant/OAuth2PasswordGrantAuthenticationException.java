package com.franciscocalaca.authserver.grant;

import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;

/**
 * Exceção customizada para erros de autenticação do Password Grant.
 */
public class OAuth2PasswordGrantAuthenticationException extends OAuth2AuthenticationException {

    public OAuth2PasswordGrantAuthenticationException(String errorCode, String description) {
        super(new OAuth2Error(errorCode, description, null));
    }
}
