package com.tplink.hellotp.model;

import android.content.Context;
import android.os.Build;
import com.tplinkra.db.android.model.Device;
import d20.c;
import d20.d;
import java.util.Vector;
import org.ksoap2.serialization.PropertyInfo;

/* JADX INFO: loaded from: classes3.dex */
public class MobileDeviceInfo {
    public c a(Context context) {
        Vector vector = new Vector();
        Class cls = PropertyInfo.STRING_CLASS;
        vector.add(new d(Device.MANUFACTURER, cls, getManufacturer()));
        vector.add(new d("model", cls, getModel()));
        vector.add(new d("uuid", cls, b(context)));
        return new c(vector);
    }

    public String b(Context context) {
        return u7.c.a(context);
    }

    public String getManufacturer() {
        return Build.MANUFACTURER;
    }

    public String getModel() {
        return Build.MODEL;
    }
}
