package com.tplink.iot.view.ipcamera.widget.dialog;

import java.io.Serializable;
import java.util.List;
import pw.d;

/* JADX INFO: loaded from: classes5.dex */
public class FilterBeans implements Serializable {
    private List<Integer> ChosenTypes;
    private d end;
    private d start;

    public FilterBeans(d dVar, d dVar2, List<Integer> list) {
        this.start = dVar;
        this.end = dVar2;
        this.ChosenTypes = list;
    }

    public List<Integer> getChosenTypes() {
        return this.ChosenTypes;
    }

    public d getEnd() {
        return this.end;
    }

    public d getStart() {
        return this.start;
    }

    public void setChosenTypes(List<Integer> list) {
        this.ChosenTypes = list;
    }

    public void setEnd(d dVar) {
        this.end = dVar;
    }

    public void setStart(d dVar) {
        this.start = dVar;
    }
}
