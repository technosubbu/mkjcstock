package com.mkjcstock.controller.canteen.billing;

public class Response {

    private boolean success;
    private int billno;
    private String message;

    public Response(boolean success, int billno, String message) {
        this.success = success;
        this.billno = billno;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public int getBillno() {
        return billno;
    }

    public String getMessage() {
        return message;
    }
}

