package com.example.oms.DTOs;

public class SuccessMsgDTO {
    private String msg;
    public SuccessMsgDTO(){};
    public SuccessMsgDTO(String msg){
        this.msg = msg;
    }


    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
