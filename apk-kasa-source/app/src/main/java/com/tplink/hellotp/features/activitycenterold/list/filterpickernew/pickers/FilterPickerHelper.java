package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.f;
import com.tplink.hellotp.model.AppManager;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class FilterPickerHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class<?>, Integer> f11698a = new HashMap<Class<?>, Integer>() { // from class: com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.FilterPickerHelper.1
        {
            put(t9.a.class, Integer.valueOf(j.view_device_filter_picker_new));
            put(com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.e.class, Integer.valueOf(j.view_time_range_filter_picker_new));
            put(s9.a.class, Integer.valueOf(j.view_clip_type_picker_new));
            put(w9.a.class, Integer.valueOf(j.view_video_classification_picker_new));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f11699b = new ArrayList<String>() { // from class: com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.FilterPickerHelper.2
        {
            add("Time_Range_Filter");
            add("Device_filter");
            add("Video_Classification_Filter");
            add("Clip_Type_Filter");
        }
    };

    public static List<c> a(AppManager appManager, List<z9.a> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (z9.a aVar : list) {
                e eVarF = f(appManager, aVar.b());
                if (eVarF != null) {
                    arrayList.add(e(eVarF, aVar.b()));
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

    public static List<e> d(AppManager appManager, List<z9.a> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : f11699b) {
            z9.a aVarC = c(list, str);
            e eVarG = aVarC != null ? g(appManager, aVarC) : f(appManager, str);
            if (eVarG != null) {
                arrayList.add(eVarG);
            }
        }
        return arrayList;
    }

    @Nullable
    public static c e(e eVar, String str) {
        c bVar;
        str.hashCode();
        switch (str) {
            case "Device_filter":
                bVar = new t9.b();
                break;
            case "Clip_Type_Filter":
                bVar = new s9.b();
                break;
            case "Video_Classification_Filter":
                bVar = new w9.b();
                break;
            case "Time_Range_Filter":
                bVar = new f();
                break;
            default:
                bVar = null;
                break;
        }
        if (bVar != null) {
            bVar.c(eVar);
        }
        return bVar;
    }

    @Nullable
    public static e f(AppManager appManager, String str) {
        str.hashCode();
        switch (str) {
            case "Device_filter":
                return new t9.a(b(appManager.getCameraDevices()));
            case "Clip_Type_Filter":
                return new s9.a(false, false, false);
            case "Video_Classification_Filter":
                return new w9.a();
            case "Time_Range_Filter":
                return new com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.e();
            default:
                return null;
        }
    }

    @Nullable
    public static e g(AppManager appManager, z9.a aVar) {
        e aVar2;
        String strB = aVar.b();
        strB.hashCode();
        switch (strB) {
            case "Device_filter":
                aVar2 = new t9.a(b(appManager.getCameraDevices()));
                break;
            case "Clip_Type_Filter":
                aVar2 = new s9.a(false, false, false);
                break;
            case "Video_Classification_Filter":
                aVar2 = new w9.a();
                break;
            case "Time_Range_Filter":
                aVar2 = new com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.e();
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
        Map<Class<?>, Integer> map = f11698a;
        if (map.containsKey(cls)) {
            return map.get(cls).intValue();
        }
        return 0;
    }
}
