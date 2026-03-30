package com.tplink.hellotp.features.device.filter;

import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDeviceListFilter implements DeviceListFilter {
    private static final String TAG = "AbstractDeviceListFilter";
    private String typeUri = getClass().getName();

    public static final class DeviceListFilterDeserializer implements g<DeviceListFilter> {
        @Override // com.google.gson.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceListFilter deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            Class cls;
            Class<?> cls2;
            j jVarF = hVar.f();
            String strW = Utils.W(jVarF, "typeUri");
            cls = DeviceListFilter.class;
            if (Utils.h0(strW)) {
                return (DeviceListFilter) JsonUtils.b(jVarF, cls);
            }
            try {
                cls2 = Class.forName(strW);
            } catch (ClassNotFoundException e11) {
                r.b(AbstractDeviceListFilter.TAG, r.d(e11));
                cls2 = null;
            }
            return (DeviceListFilter) JsonUtils.b(jVarF, cls2 != null ? cls2 : DeviceListFilter.class);
        }
    }

    static {
        JsonUtils.k(DeviceListFilter.class, new DeviceListFilterDeserializer());
    }

    @Override // com.tplink.hellotp.features.device.filter.DeviceListFilter
    public abstract boolean excludeDevice(DeviceContext deviceContext);

    @Override // com.tplink.hellotp.features.device.filter.DeviceListFilter
    public List<DeviceContext> filter(List<DeviceContext> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (DeviceContext deviceContext : list) {
                if (!excludeDevice(deviceContext)) {
                    arrayList.add(deviceContext);
                }
            }
        }
        return arrayList;
    }
}
