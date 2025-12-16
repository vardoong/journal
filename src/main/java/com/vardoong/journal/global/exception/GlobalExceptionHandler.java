package com.vardoong.journal.global.exception;

import com.vardoong.journal.domain.auth.infra.security.WithdrawnAccountException;
import com.vardoong.journal.domain.common.exception.*;
import com.vardoong.journal.global.response.ErrorResponse;
import com.vardoong.journal.global.response.ResponseCode;
import com.vardoong.journal.global.response.ResponseFactory;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tools.jackson.databind.exc.InvalidFormatException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // 공통 에러
    @ExceptionHandler(CommonException.class)
    public ResponseEntity<ErrorResponse> handleCommonException(CommonException ex, HttpServletRequest request) {
        ResponseCode responseCode = ex.getResponseCode();

        log.error(
                "[BUSINESS-EX] code={}, httpStatus={}, path={}, method={}, message={}, exception={}",
                responseCode.getCode(),
                responseCode.getHttpStatus().value(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage(),
                ex.getClass().getSimpleName(),
                ex
        );

        return ResponseFactory.error(responseCode);
    }

    // 도메인 공통 에러들 (Domain**)
    @ExceptionHandler(DomainNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleDomainNotFound(
            DomainNotFoundException ex,
            HttpServletRequest request
    ) {
        ResponseCode responseCode = ResponseCode.NOT_FOUND;

        log.warn(
                "[DOMAIN-NOT-FOUND] code={}, path={}, method={}, message={}",
                responseCode.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage()
        );

        return ResponseFactory.error(responseCode, ex.getMessage());
    }

    @ExceptionHandler(DomainDuplicateException.class)
    public ResponseEntity<ErrorResponse> handleDomainDuplicate(
            DomainDuplicateException ex,
            HttpServletRequest request
    ) {
        ResponseCode responseCode = ResponseCode.DUPLICATE;

        log.warn(
                "[DOMAIN-DUPLICATE] code={}, path={}, method={}, message={}",
                responseCode.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage()
        );

        return ResponseFactory.error(responseCode, ex.getMessage());
    }

    @ExceptionHandler(DomainValidationException.class)
    public ResponseEntity<ErrorResponse> handleDomainValidation(
            DomainValidationException ex,
            HttpServletRequest request
    ) {
        ResponseCode responseCode = ResponseCode.VALIDATION_FAILED;

        log.warn(
                "[DOMAIN-VALIDATION] code={}, path={}, method={}, message={}",
                responseCode.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage()
        );

        return ResponseFactory.error(responseCode, ex.getMessage());
    }

    @ExceptionHandler(DomainStateException.class)
    public ResponseEntity<ErrorResponse> handleDomainState(
            DomainStateException ex,
            HttpServletRequest request
    ) {
        ResponseCode responseCode = ResponseCode.CONFLICT;

        log.error(
                "[DOMAIN-STATE] code={}, path={}, method={}, message={}, exception={}",
                responseCode.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage(),
                ex.getClass().getSimpleName(),
                ex
        );

        return ResponseFactory.error(responseCode, ex.getMessage());
    }

    @ExceptionHandler(DomainAccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleDomainAccess() {
        ResponseCode responseCode = ResponseCode.UNAUTHORIZED_ACCESS;
        return ResponseFactory.error(responseCode);
    }

    // @Valid 실패 (RequestBody 검증 실패, RequestParam 검증 실패)
    @ExceptionHandler({MethodArgumentNotValidException.class, BindException.class})
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(Exception ex, HttpServletRequest request) {
        ResponseCode responseCode = ResponseCode.VALIDATION_FAILED;

        BindingResult bindingResult = ex instanceof MethodArgumentNotValidException e1
                ? e1.getBindingResult()
                : ((BindException) ex).getBindingResult();

        log.warn(
                "[VALIDATION-EX] code={}, path={}, method={}, fieldErrors={}",
                responseCode.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                bindingResult.getFieldErrors().stream()
                        .map(err -> err.getField() + "=" + err.getDefaultMessage())
                        .toList()
        );

        return ResponseEntity
                .status(responseCode.getHttpStatus())
                .body(ErrorResponse.of(responseCode, bindingResult));
    }

    // @Valid 실패 (ConstraintViolationException 직접 발생하는 경우)
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolation(
            ConstraintViolationException ex,
            HttpServletRequest request
    ) {
        ResponseCode responseCode = ResponseCode.VALIDATION_FAILED;

        log.warn(
                "[CONSTRAINT-EX] code={}, path={}, method={}, violations={}",
                responseCode.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getConstraintViolations().stream()
                        .map(v -> v.getPropertyPath() + "=" + v.getMessage())
                        .toList()
        );

        return ResponseEntity
                .status(responseCode.getHttpStatus())
                .body(ErrorResponse.of(responseCode, ex.getConstraintViolations()));
    }

    // body 가 없는 요청 or JSON 깨짐
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException ex, HttpServletRequest request) {

        Throwable cause = ex.getCause();
        if (cause instanceof InvalidFormatException invalidFormatEx) {

            ResponseCode responseCode = ResponseCode.VALIDATION_FAILED;
            log.warn(
                    "[REQUEST-EX] code={}, path={}, method={}, value={}, rawMessage={}, exception={}",
                    responseCode.getCode(),
                    request.getRequestURI(),
                    request.getMethod(),
                    invalidFormatEx.getValue(),
                    invalidFormatEx.getOriginalMessage(),
                    ex.getClass().getSimpleName(),
                    ex
            );

            return ResponseEntity
                    .status(responseCode.getHttpStatus())
                    .body(ErrorResponse.of(responseCode, invalidFormatEx));

        } else {

            ResponseCode responseCode = ResponseCode.WRONG_REQUEST_BODY;
            log.warn(
                    "[REQUEST-EX] code={}, path={}, method={}, message={}, exception={}",
                    responseCode.getCode(),
                    request.getRequestURI(),
                    request.getMethod(),
                    ex.getMessage(),
                    ex.getClass().getSimpleName(),
                    ex
            );

            return ResponseFactory.error(responseCode);
        }
    }

    @ExceptionHandler(WithdrawnAccountException.class)
    public ResponseEntity<ErrorResponse> handleWithdrawnAccountException(WithdrawnAccountException ex) {
        ResponseCode responseCode = ResponseCode.USER_WITHDRAWN;
        return ResponseFactory.error(responseCode);
    }

    // 사용자 unable (status)
    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<ErrorResponse> handleDisabledException(DisabledException ex) {
        ResponseCode responseCode = ResponseCode.USER_SUSPENDED;
        return ResponseFactory.error(responseCode);
    }

    // 사용자 unable (locked)
    @ExceptionHandler(LockedException.class)
    public ResponseEntity<ErrorResponse> handleLockedException(LockedException ex) {
        ResponseCode responseCode = ResponseCode.USER_LOCKED;
        return ResponseFactory.error(responseCode);
    }

    // 인증 실패 (401 Unauthorized)
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> handleAuthenticationException(AuthenticationException ex, HttpServletRequest request) {

        // UserDetailsService에서 던진 예외가 DaoAuthenticationProvider에서 래핑되는 케이스 처리
        if (ex instanceof InternalAuthenticationServiceException internalEx) {
            Throwable cause = internalEx.getCause();

            if (cause instanceof WithdrawnAccountException) {
                ResponseCode responseCode = ResponseCode.USER_WITHDRAWN;

                log.warn(
                        "[AUTH-EX] code={}, path={}, method={}, message={}, exception={}",
                        responseCode.getCode(),
                        request.getRequestURI(),
                        request.getMethod(),
                        cause.getMessage(),
                        cause.getClass().getSimpleName(),
                        ex
                );

                return ResponseFactory.error(responseCode);
            }
        }

        // 인증 실패
        ResponseCode responseCode = ResponseCode.UNAUTHORIZED;

        log.warn(
                "[AUTH-EX] code={}, path={}, method={}, message={}, exception={}",
                responseCode.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage(),
                ex.getClass().getSimpleName(),
                ex
        );

        return ResponseFactory.error(responseCode);
    }

    // 권한 거부 (403 Forbidden)
    @ExceptionHandler({AccessDeniedException.class, AuthorizationDeniedException.class})
    public ResponseEntity<ErrorResponse> handleAccessDeniedException(RuntimeException ex, HttpServletRequest request) {
        ResponseCode responseCode = ResponseCode.FORBIDDEN;

        log.warn(
                "[ACCESS-EX] code={}, path={}, method={}, message={}, exception={}",
                responseCode.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage(),
                ex.getClass().getSimpleName(),
                ex
        );

        return ResponseFactory.error(responseCode);
    }

    // 도메인 계층(VO 등)에서 발생한 IllegalArgumentException 처리
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex, HttpServletRequest request) {
        ResponseCode responseCode = ResponseCode.VALIDATION_FAILED;

        log.warn(
                "[ARGUMENT-EX] code={}, path={}, method={}, message={}, exception={}",
                responseCode.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage(),
                ex.getClass().getSimpleName(),
                ex
        );

        return ResponseFactory.error(responseCode, ex.getMessage());
    }

    @ExceptionHandler(TransactionSystemException.class)
    public ResponseEntity<ErrorResponse> handleTransactionSystemException(
            TransactionSystemException ex,
            HttpServletRequest request
    ) {
        Throwable cause = ex.getRootCause();

        if (cause instanceof ConstraintViolationException cve) {
            ResponseCode responseCode = ResponseCode.VALIDATION_FAILED;

            log.warn(
                    "[T-CONSTRAINT-EX] code={}, path={}, method={}, violations={}",
                    responseCode.getCode(),
                    request.getRequestURI(),
                    request.getMethod(),
                    cve.getConstraintViolations().stream()
                            .map(v -> v.getPropertyPath() + "=" + v.getMessage())
                            .toList()
            );

            return ResponseEntity
                    .status(responseCode.getHttpStatus())
                    .body(ErrorResponse.of(responseCode, cve.getConstraintViolations()));
        } else {
            ResponseCode responseCode = ResponseCode.INTERNAL_SERVER_ERROR;
            return ResponseFactory.error(responseCode);
        }
    }

    // 나머지 모든 예외 (예비용)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex, HttpServletRequest request) {
        ResponseCode responseCode = ResponseCode.INTERNAL_SERVER_ERROR;

        log.warn(
                "[UNKNOWN-EX] code={}, path={}, method={}, message={}, exception={}",
                responseCode.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage(),
                ex.getClass().getSimpleName(),
                ex
        );

        return ResponseFactory.error(responseCode);
    }
}
