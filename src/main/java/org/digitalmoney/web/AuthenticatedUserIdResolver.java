package org.digitalmoney.web;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

public class AuthenticatedUserIdResolver implements HandlerMethodArgumentResolver {
    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(CurrentUser.class);
    }

    @Override
    public @Nullable Object resolveArgument(@NonNull MethodParameter parameter, @Nullable ModelAndViewContainer mavContainer, @NonNull NativeWebRequest webRequest, @Nullable WebDataBinderFactory binderFactory) throws ResponseStatusException {
        try {
            JwtAuthenticationToken token = (JwtAuthenticationToken) SecurityContextHolder
                    .getContext()
                    .getAuthentication();
            if (token == null) throw new ResponseStatusException(HttpStatusCode.valueOf(401), "Unauthorized");
            return UUID.fromString(token.getName());
        } catch (Exception e) {
            if (e instanceof ResponseStatusException) throw e;
            throw new ResponseStatusException(HttpStatusCode.valueOf(400), "Invalid user ID");
        }
    }
}
