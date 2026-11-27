package com.likelion.project1.common.exception;

public class BadRequestException extends BusinessException {
    public BadRequestException(String message) { super(ErrorCode.BAD_REQUEST, message); }
}
