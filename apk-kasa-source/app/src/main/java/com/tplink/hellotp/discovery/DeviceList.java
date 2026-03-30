package com.tplink.hellotp.discovery;

import android.content.Context;
import com.tplink.hellotp.shared.DeviceListEvent;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceList extends CopyOnWriteArrayList<DeviceContext> {
    private DeviceListType deviceListType;
    private boolean persistList;
    private final String TAG = getClass().getSimpleName();
    private m8.c deviceDAOAdapter = x7.i.u().f().b();
    private Executor executor = x7.i.u().g();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f11226a;

        a(DeviceContext deviceContext) {
            this.f11226a = deviceContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            Device deviceA = DeviceList.this.deviceDAOAdapter.a(this.f11226a.getDeviceId());
            if (deviceA != null) {
                DeviceList.this.deviceDAOAdapter.d(deviceA);
            }
        }
    }

    public DeviceList(Context context, boolean z11, DeviceListType deviceListType) {
        this.persistList = z11;
        this.deviceListType = deviceListType;
    }

    private void emitDeviceListChangedEvent(DeviceListEvent deviceListEvent, DeviceContext deviceContext) {
        r.a(this.TAG, "emitDeviceListChangedEvent: " + deviceListEvent + ", device:" + deviceContext.getDeviceAddress() + ", deviceListType:" + this.deviceListType);
        ve0.c.b().i(new cn.g(deviceListEvent, deviceContext, this.deviceListType));
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public void clear() {
        synchronized (this) {
            super.clear();
        }
    }

    public int findIndex(DeviceContext deviceContext) {
        int iBinarySearch = Collections.binarySearch(this, deviceContext, new c());
        return iBinarySearch < 0 ? -(iBinarySearch + 1) : iBinarySearch + 1;
    }

    public DeviceContext getByDeviceId(String str) {
        if (isEmpty() || Utils.h0(str)) {
            return null;
        }
        for (DeviceContext deviceContext : this) {
            if (str.equals(deviceContext.getDeviceId())) {
                return deviceContext;
            }
        }
        return null;
    }

    public int getIndex(String str) {
        if (Utils.h0(str)) {
            return -1;
        }
        Iterator<DeviceContext> it = iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (str.equals(it.next().getDeviceId())) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public boolean remove(DeviceContext deviceContext) {
        synchronized (this) {
            if (!contains(deviceContext)) {
                return false;
            }
            super.remove((Object) deviceContext);
            emitDeviceListChangedEvent(DeviceListEvent.DEVICE_REMOVED, deviceContext);
            Iterator it = iterator();
            while (it.hasNext()) {
                DeviceContext deviceContext2 = (DeviceContext) it.next();
                if (deviceContext2.getParentDeviceContext() != null && deviceContext.getDeviceId().equals(deviceContext2.getParentDeviceContext().getDeviceId())) {
                    super.remove((Object) deviceContext2);
                    emitDeviceListChangedEvent(DeviceListEvent.DEVICE_REMOVED, deviceContext2);
                }
            }
            if (this.persistList) {
                if (deviceContext.getParentDeviceContext() != null) {
                    return true;
                }
                this.executor.execute(new a(deviceContext));
            }
            return true;
        }
    }

    public void set(List<DeviceContext> list) {
        synchronized (this) {
            clear();
            Iterator<DeviceContext> it = list.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public boolean add(DeviceContext deviceContext) {
        synchronized (this) {
            DeviceContext byDeviceId = getByDeviceId(deviceContext.getDeviceId());
            if (byDeviceId == null) {
                super.add(findIndex(deviceContext), deviceContext);
                emitDeviceListChangedEvent(DeviceListEvent.DEVICE_ADDED, deviceContext);
            } else {
                ((DeviceContextImpl) byDeviceId).mergeFrom((DeviceContextImpl) deviceContext);
                emitDeviceListChangedEvent(DeviceListEvent.DEVICE_UPDATED, byDeviceId);
            }
        }
        return true;
    }
}
