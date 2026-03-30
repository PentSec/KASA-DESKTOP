package com.tplinkra.iot.events;

import com.tplinkra.iot.IOTResponseStatus;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class DevicePassthroughNotificationResponse {

    @c("iot.device.notification")
    private Response response;

    public static class Response {
        private Integer errorCode;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f72891id;
        private String msg;
        private IOTResponseStatus status;

        public Integer getErrorCode() {
            return this.errorCode;
        }

        public String getId() {
            return this.f72891id;
        }

        public String getMsg() {
            return this.msg;
        }

        public IOTResponseStatus getStatus() {
            return this.status;
        }

        public void setErrorCode(Integer num) {
            this.errorCode = num;
        }

        public void setId(String str) {
            this.f72891id = str;
        }

        public void setMsg(String str) {
            this.msg = str;
        }

        public void setStatus(IOTResponseStatus iOTResponseStatus) {
            this.status = iOTResponseStatus;
        }
    }

    public Response getResponse() {
        return this.response;
    }

    public void setResponse(Response response) {
        this.response = response;
    }
}
