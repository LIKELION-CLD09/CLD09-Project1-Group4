package com.likelion.project1.common.exception;

/** 이미 존재하는 username/email 등 중복 전용 예외. 이 타입만 409 DUPLICATE로 매핑된다. */
public class DuplicateException extends BusinessException {

    public DuplicateException(String message) {
        super(ErrorCode.DUPLICATE, message);
    }
}
