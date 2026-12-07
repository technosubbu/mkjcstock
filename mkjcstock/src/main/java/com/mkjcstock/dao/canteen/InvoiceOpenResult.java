package com.mkjcstock.dao.canteen;

public enum InvoiceOpenResult {
    OPENED,
    ALREADY_OPENED,
    ALREADY_CLOSED,
    NOT_OPENED_FOR_DATE,
    CLOSED,
    NOT_FOUND,
    INVALID_STATUS,
    ERROR,
    RETURNED
}

