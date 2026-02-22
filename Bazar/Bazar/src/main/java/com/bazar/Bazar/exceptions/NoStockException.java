package com.bazar.Bazar.exceptions;

import org.apache.logging.log4j.message.Message;

public class NoStockException extends RuntimeException{


    public NoStockException(String message) {
        super(message);
    }
}
