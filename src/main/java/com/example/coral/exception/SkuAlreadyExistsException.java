package com.example.coral.exception;

public class SkuAlreadyExistsException extends RuntimeException
{
    public SkuAlreadyExistsException(String message)
    {
        super(message);
    }
}
