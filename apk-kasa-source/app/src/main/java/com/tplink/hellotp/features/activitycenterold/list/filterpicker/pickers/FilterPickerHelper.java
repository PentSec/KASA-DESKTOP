package com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers;

import androidx.annotation.Nullable;
import com.tplink.hellotp.model.AppManager;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n9.l;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class FilterPickerHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class<?>, Integer> f11574a = new HashMap<Class<?>, Integer>() { // from class: com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.FilterPickerHelper.1
        {
            put(l9.a.class, Integer.valueOf(j.view_device_filter_picker));
            put(o9.a.class, Integer.valueOf(j.view_time_range_filter_picker));
            put(k9.a.class, Integer.valueOf(j.view_clip_type_picker));
            put(q9.a.class, Integer.valueOf(j.view_video_classification_picker));
            put(n9.a.class, Integer.valueOf(j.view_intelligence_activity_clip_picker));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f11575b = new ArrayList<String>() { // from class: com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.FilterPickerHelper.2
        {
            add("Time_Range_Filter");
            add("Device_filter");
            add("Intelligence_Classification_Filter");
            add("Clip_Type_Filter");
        }
    };

    public static List<b> a(AppManager appManager, List<z9.a> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (z9.a aVar : list) {
                c cVarF = f(appManager, aVar.b());
                if (cVarF != null) {
                    arrayList.add(e(cVarF, aVar.b()));
                }
            }
        }
        return arrayList;
    }

    public static List<String> b(List<DeviceContext> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<DeviceContext> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getDeviceId());
            }
        }
        return arrayList;
    }

    @Nullable
    private static z9.a c(List<z9.a> list, String str) {
        if (list != null) {
            for (z9.a aVar : list) {
                if (str.equalsIgnoreCase(aVar.b())) {
                    return aVar;
                }
            }
        }
        return null;
    }

    public static List<c> d(AppManager appManager, List<z9.a> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : f11575b) {
            z9.a aVarC = c(list, str);
            c cVarG = aVarC != null ? g(appManager, aVarC) : f(appManager, str);
            if (cVarG != null) {
                arrayList.add(cVarG);
            }
        }
        return arrayList;
    }

    @Nullable
    public static b e(c cVar, String str) {
        b bVar;
        str.hashCode();
        switch (str) {
            case "Device_filter":
                bVar = new l9.b();
                break;
            case "Clip_Type_Filter":
                bVar = new k9.b();
                break;
            case "Video_Classification_Filter":
                bVar = new q9.b();
                break;
            case "Time_Range_Filter":
                bVar = new o9.b();
                break;
            case "Intelligence_Classification_Filter":
                bVar = new l();
                break;
            default:
                bVar = null;
                break;
        }
        if (bVar != null) {
            bVar.c(cVar);
        }
        return bVar;
    }

    @Nullable
    public static c f(AppManager appManager, String str) {
        str.hashCode();
        switch (str) {
            case "Device_filter":
                return new l9.a(b(appManager.getCameraDevices()));
            case "Clip_Type_Filter":
                return new k9.a(false, false);
            case "Video_Classification_Filter":
                return new q9.a();
            case "Time_Range_Filter":
                return new o9.a();
            case "Intelligence_Classification_Filter":
                return new n9.a(false, false, false, false, false);
            default:
                return null;
        }
    }

    @Nullable
    public static c g(AppManager appManager, z9.a aVar) {
        c aVar2;
        String strB = aVar.b();
        strB.hashCode();
        switch (strB) {
            case "Device_filter":
                aVar2 = new l9.a(b(appManager.getCameraDevices()));
                break;
            case "Clip_Type_Filter":
                aVar2 = new k9.a(false, false);
                break;
            case "Video_Classification_Filter":
                aVar2 = new q9.a();
                break;
            case "Time_Range_Filter":
                aVar2 = new o9.a();
                break;
            case "Intelligence_Classification_Filter":
                aVar2 = new n9.a(false, false, false, false, false);
                break;
            default:
                aVar2 = null;
                break;
        }
        if (aVar2 != null) {
            aVar2.a(aVar);
        }
        return aVar2;
    }

    public static int h(Class<?> cls) {
        Map<Class<?>, Integer> map = f11574a;
        if (map.containsKey(cls)) {
            return map.get(cls).intValue();
        }
        return 0;
    }
}
