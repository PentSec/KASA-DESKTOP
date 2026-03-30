package com.tplinkra.iot.devices.common;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class NextAction<T> implements Serializable {
    private static final long serialVersionUID = 1;
    private Integer action;
    private T data;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72851id;
    private Integer scheduleTime;
    private Integer type;

    public enum Type {
        NONE(-1),
        SCHEDULE(1),
        TIMER(2),
        AWAY_MODE_SCHEDULE(3);

        private int value;

        Type(int i11) {
            this.value = i11;
        }

        public static Type fromValue(int i11) {
            for (Type type : values()) {
                if (type.getValue() == i11) {
                    return type;
                }
            }
            return null;
        }

        public int getValue() {
            return this.value;
        }

        public void setValue(int i11) {
            this.value = i11;
        }
    }

    public Integer getAction() {
        return this.action;
    }

    public T getData() {
        return this.data;
    }

    public String getId() {
        return this.f72851id;
    }

    public Integer getScheduleTime() {
        return this.scheduleTime;
    }

    public Integer getType() {
        return this.type;
    }

    public Action resolveAction() {
        Integer num = this.action;
        return num != null ? Action.fromValue(num.intValue()) : Action.NONE;
    }

    public Type resolveType() {
        Integer num = this.type;
        return num != null ? Type.fromValue(num.intValue()) : Type.NONE;
    }

    public void setAction(Integer num) {
        this.action = num;
    }

    public void setData(T t11) {
        this.data = t11;
    }

    public void setId(String str) {
        this.f72851id = str;
    }

    public void setScheduleTime(Integer num) {
        this.scheduleTime = num;
    }

    public void setType(Integer num) {
        this.type = num;
    }
}
