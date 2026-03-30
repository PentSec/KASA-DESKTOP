package com.tplinkra.iot.devices.smartplug.impl.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SmartMode implements Serializable {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72867id;
    private int isEnable;
    private String name;
    private List<Routine> routineList;
    private List<Integer> weekdays;

    public String getId() {
        return this.f72867id;
    }

    public String getName() {
        return this.name;
    }

    public List<Routine> getRoutineList() {
        return this.routineList;
    }

    public List<Integer> getWeekdays() {
        return this.weekdays;
    }

    public int isEnable() {
        return this.isEnable;
    }

    public void setEnable(int i11) {
        this.isEnable = i11;
    }

    public void setId(String str) {
        this.f72867id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRoutineList(List<Routine> list) {
        this.routineList = list;
    }

    public void setWeekdays(List<Integer> list) {
        this.weekdays = list;
    }
}
