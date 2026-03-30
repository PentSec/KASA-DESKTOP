package com.tplink.iot.devicefeature.matter.utils;

import android.content.Context;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterBindFabric;
import com.tplink.libtpnetwork.enumerate.EnumMatterVendor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import pf0.h;

/* JADX INFO: compiled from: MatterPlatformResolver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/utils/c;", "", "Landroid/content/Context;", "context", "", "vendorId", "", "a", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterBindFabric;", "bindFabrics", "Lpq/a;", "b", "", "Lcom/tplink/libtpnetwork/enumerate/EnumMatterVendor;", "Ljava/util/Map;", "PlatformDisplayNameMap", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f39444a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Map<EnumMatterVendor, Integer> PlatformDisplayNameMap = i0.i(h.a(EnumMatterVendor.UNKNOWN, Integer.valueOf(R.string.text_unknown)), h.a(EnumMatterVendor.GOOGLE_LLC, Integer.valueOf(R.string.bound_to_google_home)), h.a(EnumMatterVendor.APPLE_HOME, Integer.valueOf(R.string.bound_to_apple_home)), h.a(EnumMatterVendor.APPLE_KEYCHAIN, Integer.valueOf(R.string.bound_to_apple_keychain)), h.a(EnumMatterVendor.AMAZON_ALEXA, Integer.valueOf(R.string.bound_to_amazon_alexa)), h.a(EnumMatterVendor.AMAZON_PRIME_VIDEO, Integer.valueOf(R.string.bound_to_amazon_prime_video)), h.a(EnumMatterVendor.SAMSUNG_SMARTTHINGS, Integer.valueOf(R.string.bound_to_samsung_smartthings)));

    private c() {
    }

    public final String a(Context context, int vendorId) {
        j.h(context, "context");
        Integer num = PlatformDisplayNameMap.get(EnumMatterVendor.INSTANCE.a(vendorId));
        String string = num != null ? context.getString(num.intValue()) : null;
        return string == null ? "" : string;
    }

    public final List<pq.a> b(Context context, List<MatterBindFabric> bindFabrics) {
        pq.a aVar;
        j.h(context, "context");
        j.h(bindFabrics, "bindFabrics");
        HashMap map = new HashMap();
        List<MatterBindFabric> list = bindFabrics;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        for (MatterBindFabric matterBindFabric : list) {
            String label = matterBindFabric.getLabel();
            if (label == null || label.length() == 0) {
                EnumMatterVendor enumMatterVendorA = EnumMatterVendor.INSTANCE.a(matterBindFabric.getVendorId());
                Object obj = map.get(enumMatterVendorA);
                if (obj == null) {
                    obj = 0;
                    map.put(enumMatterVendorA, obj);
                }
                int iIntValue = ((Number) obj).intValue() + 1;
                map.put(enumMatterVendorA, Integer.valueOf(iIntValue));
                aVar = new pq.a(matterBindFabric, f39444a.a(context, matterBindFabric.getVendorId()) + ' ' + iIntValue);
            } else {
                aVar = new pq.a(matterBindFabric, f39444a.a(context, matterBindFabric.getVendorId()));
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }
}
