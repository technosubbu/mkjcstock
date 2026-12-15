package com.mkjcstock.dao.canteen;

public enum InvoiceOpenResult {
    OPENED,
    ALREADY_OPENED,
    ALREADY_CLOSED,
    NOT_OPENED_FOR_DATE,
    CLOSED,
    NOT_FOUND,
    ITEM_NOT_CLOSED_FOR_SALES,
    ERROR,
    RETURNED,
    INVALID_STATUS,
    SOLD_OUT
}

