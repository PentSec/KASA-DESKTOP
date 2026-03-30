package vc;

import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import pf0.h;
import td0.b;
import u7.j;

/* JADX INFO: compiled from: LightControlPageViewFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J(\u0010\u000b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R0\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0012"}, d2 = {"Lvc/a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "trait", "", "b", "Lkotlin/Pair;", "", "", "a", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "pageLayoutMap", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LinkedHashMap<String, Integer> pageLayoutMap = i0.h(h.a("traits.devices.OnOff", Integer.valueOf(j.view_container_device_power_button2)), h.a("traits.devices.Brightness", Integer.valueOf(j.view_light_brightness_control)), h.a("traits.devices.ColorTemperature", Integer.valueOf(j.view_light_white_light_control)), h.a("traits.devices.ColorSpectrum", Integer.valueOf(j.view_light_color_control)));

    private final boolean b(DeviceContext deviceContext, String trait) {
        if (b.P(deviceContext) && kotlin.jvm.internal.j.c(trait, "traits.devices.ColorTemperature")) {
            return false;
        }
        return b.m(deviceContext, trait);
    }

    public final Pair<List<Integer>, List<String>> a(DeviceContext deviceContext) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (deviceContext != null) {
            for (Map.Entry<String, Integer> entry : this.pageLayoutMap.entrySet()) {
                String key = entry.getKey();
                kotlin.jvm.internal.j.g(key, "pageLayout.key");
                if (b(deviceContext, key)) {
                    arrayList.add(entry.getValue());
                    arrayList2.add(entry.getKey());
                }
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }
}
