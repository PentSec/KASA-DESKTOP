package com.tplinkra.tplink.appserver.impl;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GetDeviceUserInfoResponse extends AppServerResponse {
    private Integer margin;
    private List<UserInfo> userList;

    public static class UserInfo {
        private Long bindingTime;
        private String email;
        private String nickname;
        private Integer role;

        public Long getBindingTime() {
            return this.bindingTime;
        }

        public String getEmail() {
            return this.email;
        }

        public String getNickname() {
            return this.nickname;
        }

        public Integer getRole() {
            return this.role;
        }

        public void setBindingTime(Long l11) {
            this.bindingTime = l11;
        }

        public void setEmail(String str) {
            this.email = str;
        }

        public void setNickname(String str) {
            this.nickname = str;
        }

        public void setRole(Integer num) {
            this.role = num;
        }
    }

    public Integer getMargin() {
        return this.margin;
    }

    public List<UserInfo> getUserList() {
        return this.userList;
    }

    public void setMargin(Integer num) {
        this.margin = num;
    }

    public void setUserList(List<UserInfo> list) {
        this.userList = list;
    }
}
