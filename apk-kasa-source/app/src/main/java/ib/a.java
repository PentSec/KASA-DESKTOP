package ib;

import com.tplinkra.iot.devices.common.UpnpCommStatus;
import com.tplinkra.iot.devices.common.UpnpDesc;
import com.tplinkra.iot.devices.common.UpnpEntry;
import com.tplinkra.iot.devices.common.UpnpStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: UpnpMultiInfoBean.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f78087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f78088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<UpnpCommStatus> f78089c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<UpnpEntry> f78090d = new ArrayList();

    public List<UpnpCommStatus> a() {
        return this.f78089c;
    }

    public List<UpnpEntry> b() {
        return this.f78090d;
    }

    public String c() {
        return this.f78088b;
    }

    public long d(UpnpDesc upnpDesc) {
        if (this.f78089c.isEmpty()) {
            return -1L;
        }
        for (UpnpCommStatus upnpCommStatus : this.f78089c) {
            if (upnpCommStatus.getDesc() == upnpDesc) {
                return upnpCommStatus.getTimestamp();
            }
        }
        return -1L;
    }

    public UpnpEntry e(int i11) {
        if (this.f78090d.isEmpty()) {
            return null;
        }
        for (UpnpEntry upnpEntry : this.f78090d) {
            if (i11 == upnpEntry.getInnerPort()) {
                return upnpEntry;
            }
        }
        return null;
    }

    public UpnpStatus f(UpnpDesc upnpDesc) {
        if (this.f78089c.isEmpty()) {
            return null;
        }
        for (UpnpCommStatus upnpCommStatus : this.f78089c) {
            if (upnpCommStatus.getDesc() == upnpDesc) {
                return upnpCommStatus.getStatus();
            }
        }
        return null;
    }

    public boolean g() {
        Iterator<UpnpCommStatus> it = this.f78089c.iterator();
        while (it.hasNext()) {
            if (it.next().getStatus() == null) {
                return false;
            }
        }
        return true;
    }

    public boolean h() {
        return this.f78087a;
    }

    public boolean i() {
        Iterator<UpnpEntry> it = this.f78090d.iterator();
        while (it.hasNext()) {
            if (!it.next().isStatus()) {
                return false;
            }
        }
        return true;
    }

    public void j(List<UpnpCommStatus> list) {
        this.f78089c = list;
    }

    public void k(boolean z11) {
        this.f78087a = z11;
    }

    public void l(List<UpnpEntry> list) {
        this.f78090d = list;
    }

    public void m(String str) {
        this.f78088b = str;
    }

    public void n(UpnpDesc upnpDesc, UpnpStatus upnpStatus) {
        for (UpnpCommStatus upnpCommStatus : this.f78089c) {
            if (upnpCommStatus.getDesc() == upnpDesc) {
                upnpCommStatus.setStatus(upnpStatus);
            }
        }
    }
}
