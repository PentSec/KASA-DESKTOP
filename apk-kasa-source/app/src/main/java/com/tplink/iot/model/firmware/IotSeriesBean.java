package com.tplink.iot.model.firmware;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.iot.view.quicksetup.base.EnumCountry;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lt.i0;

/* JADX INFO: loaded from: classes4.dex */
public class IotSeriesBean implements Serializable {
    private EnumCountry countrySpecs;
    private String deviceType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f46526id;
    private int installTime;
    private String model;
    private String newVersion;
    private String releaseNote;
    private EnumIoTSeriesState currentState = EnumIoTSeriesState.IDLE;
    private final List<i0> ioTDeviceStateList = new ArrayList();
    private int progress = 0;
    private int successCount = 0;

    public ArrayList<i0> getBatteryDisallowList() {
        ArrayList<i0> arrayList = new ArrayList<>();
        for (i0 i0Var : this.ioTDeviceStateList) {
            if (i0Var.i()) {
                arrayList.add(i0Var);
            }
        }
        return arrayList;
    }

    public EnumCountry getCountrySpecs() {
        return this.countrySpecs;
    }

    public EnumIoTSeriesState getCurrentState() {
        return this.currentState;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public ArrayList<i0> getDownloadFailedList() {
        ArrayList<i0> arrayList = new ArrayList<>();
        for (i0 i0Var : this.ioTDeviceStateList) {
            if (i0Var.l()) {
                arrayList.add(i0Var);
            }
        }
        return arrayList;
    }

    public ArrayList<i0> getDownloadSuccessList() {
        ArrayList<i0> arrayList = new ArrayList<>();
        for (i0 i0Var : this.ioTDeviceStateList) {
            if (i0Var.m()) {
                arrayList.add(i0Var);
            }
        }
        return arrayList;
    }

    public ArrayList<i0> getDownloadedButNotTransferredList() {
        ArrayList<i0> arrayList = new ArrayList<>();
        for (i0 i0Var : this.ioTDeviceStateList) {
            if (i0Var.n()) {
                arrayList.add(i0Var);
            }
        }
        return arrayList;
    }

    public String getId() {
        return this.f46526id;
    }

    public int getInstallTime() {
        return this.installTime;
    }

    public List<i0> getIoTDeviceStateList() {
        return this.ioTDeviceStateList;
    }

    public String getModel() {
        return this.model;
    }

    public String getNewVersion() {
        return TextUtils.isEmpty(this.newVersion) ? "" : this.newVersion;
    }

    public int getProgress() {
        return this.progress;
    }

    public String getReleaseNote() {
        return this.releaseNote;
    }

    public int getSize() {
        return this.ioTDeviceStateList.size();
    }

    public int getSuccessCount() {
        return this.successCount;
    }

    public ArrayList<i0> getTransferFailedList() {
        ArrayList<i0> arrayList = new ArrayList<>();
        for (i0 i0Var : this.ioTDeviceStateList) {
            if (i0Var.t()) {
                arrayList.add(i0Var);
            }
        }
        return arrayList;
    }

    public boolean isInSeries(i0 i0Var) {
        Iterator<i0> it = this.ioTDeviceStateList.iterator();
        while (it.hasNext()) {
            if (i0Var == it.next()) {
                return true;
            }
        }
        return false;
    }

    public void putIotDevice(i0 i0Var) {
        this.ioTDeviceStateList.add(i0Var);
    }

    public void removeUpdateSuccessDevices() {
        Iterator<i0> it = this.ioTDeviceStateList.iterator();
        while (it.hasNext()) {
            if (it.next().b() == 3) {
                it.remove();
            }
        }
    }

    public void replaceAllDevices(List<i0> list) {
        for (i0 i0Var : list) {
            Iterator<i0> it = this.ioTDeviceStateList.iterator();
            while (true) {
                if (it.hasNext()) {
                    i0 next = it.next();
                    if (i0Var.a().equals(next.a())) {
                        if (next.g() > i0Var.g()) {
                            i0Var.x(next.g());
                            i0Var.u(next.b());
                            i0Var.v(next.c());
                        }
                    }
                }
            }
        }
        this.ioTDeviceStateList.clear();
        setIoTDeviceStateList(list);
    }

    public void setCountrySpecs(EnumCountry enumCountry) {
        this.countrySpecs = enumCountry;
    }

    public void setCurrentState(EnumIoTSeriesState enumIoTSeriesState) {
        this.currentState = enumIoTSeriesState;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setId(String str) {
        this.f46526id = str;
    }

    public void setInstallTime(int i11) {
        this.installTime = i11;
    }

    public void setIoTDeviceStateList(List<i0> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.ioTDeviceStateList.addAll(list);
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setNewVersion(String str) {
        this.newVersion = str;
    }

    public void setProgress(int i11) {
        this.progress = i11;
    }

    public void setReleaseNote(String str) {
        this.releaseNote = str;
    }

    public void setSuccessCount(int i11) {
        this.successCount = i11;
    }

    @NonNull
    public String toString() {
        return "IotSeriesBean id: " + this.f46526id + " iotDevicesStateList.size: " + this.ioTDeviceStateList.size();
    }
}
