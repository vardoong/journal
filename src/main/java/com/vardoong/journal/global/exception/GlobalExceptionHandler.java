package com.vardoong.journal.global.exception;

import com.vardoong.journal.global.response.ErrorResponse;
import com.vardoong.journal.global.response.ResponseCode;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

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

        return ResponseEntity.status(responseCode.getHttpStatus())
                .body(ErrorResponse.of(responseCode));
    }

    // 도메인 공통 에러들 (Domain**)
    @ExceptionHandler(DomainNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleDomainNotFound(
            DomainNotFoundException ex,
            HttpServletRequest request
    ) {
        ResponseCode code = ResponseCode.NOT_FOUND;

        log.warn(
                "[DOMAIN-NOT-FOUND] code={}, path={}, method={}, message={}",
                code.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ErrorResponse.of(code));
    }

    @ExceptionHandler(DomainDuplicateException.class)
    public ResponseEntity<ErrorResponse> handleDomainDuplicate(
            DomainDuplicateException ex,
            HttpServletRequest request
    ) {
        ResponseCode code = ResponseCode.DUPLICATE;

        log.warn(
                "[DOMAIN-DUPLICATE] code={}, path={}, method={}, message={}",
                code.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ErrorResponse.of(code));
    }

    @ExceptionHandler(DomainValidationException.class)
    public ResponseEntity<ErrorResponse> handleDomainValidation(
            DomainValidationException ex,
            HttpServletRequest request
    ) {
        ResponseCode code = ResponseCode.VALIDATION_FAILED;

        log.warn(
                "[DOMAIN-VALIDATION] code={}, path={}, method={}, message={}",
                code.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ErrorResponse.of(code));
    }

    @ExceptionHandler(DomainStateException.class)
    public ResponseEntity<ErrorResponse> handleDomainState(
            DomainStateException ex,
            HttpServletRequest request
    ) {
        ResponseCode code = ResponseCode.CONFLICT;

        log.error(
                "[DOMAIN-STATE] code={}, path={}, method={}, message={}, exception={}",
                code.getCode(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getMessage(),
                ex.getClass().getSimpleName(),
                ex
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ErrorResponse.of(code));
    }

    @ExceptionHandler(DomainAccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleDomainAccess(DomainAccessDeniedException ex) {
        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(ErrorResponse.of(ResponseCode.UNAUTHORIZED_ACCESS));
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

        return ResponseEntity.status(responseCode.getHttpStatus())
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

        return ResponseEntity.status(responseCode.getHttpStatus())
                .body(ErrorResponse.of(responseCode, ex.getConstraintViolations()));
    }

    // body 가 없는 요청 or JSON 깨짐
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException ex, HttpServletRequest request) {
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

        return ResponseEntity.status(responseCode.getHttpStatus())
                .body(ErrorResponse.of(responseCode));
    }

    // 인증 실패 (401 Unauthorized)
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> handleAuthenticationException(AuthenticationException ex, HttpServletRequest request) {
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

        return ResponseEntity.status(responseCode.getHttpStatus())
                .body(ErrorResponse.of(responseCode));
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

        return ResponseEntity.status(responseCode.getHttpStatus())
                .body(ErrorResponse.of(responseCode));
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

        return ResponseEntity.status(responseCode.getHttpStatus())
                .body(ErrorResponse.of(responseCode, ex.getMessage()));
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

        return ResponseEntity.status(responseCode.getHttpStatus())
                .body(ErrorResponse.of(responseCode));
    }
}
