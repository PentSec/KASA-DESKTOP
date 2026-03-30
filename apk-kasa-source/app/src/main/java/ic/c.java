package ic;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.detail.camera.videosummary.cliplist.VideoSummaryClipModel;
import com.tplink.hellotp.util.r;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: VideoSummaryHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<Long, String> f78118a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f78119b = "c";

    @Nullable
    private String c(long j11) {
        if (f78118a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f78118a.keySet());
        Long lD = d(j11, arrayList);
        String str = f78119b;
        r.f(str, "Summary list: timeBar at position --> " + j11);
        r.f(str, "Summary list: findSplitPoint --> " + lD);
        if (lD == null) {
            r.f(str, "Summary list: findClipEventId --> null");
            return null;
        }
        r.f(str, "Summary list: findClipEventId --> " + f78118a.get(lD));
        return f78118a.get(lD);
    }

    private Long d(long j11, List<Long> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int size = 0;
        if (list.size() == 1) {
            return list.get(0);
        }
        int size2 = list.size() - 1;
        while (size <= size2) {
            int i11 = (size2 + size) / 2;
            if (list.get(i11).longValue() == j11) {
                return list.get(i11);
            }
            if (list.get(i11).longValue() > j11) {
                size2 = i11 - 1;
            } else {
                size = i11 + 1;
            }
        }
        if (size >= list.size()) {
            size = list.size() - 1;
        }
        return list.get(size);
    }

    public void a(List<Long> list, List<String> list2) {
        f78118a = new LinkedHashMap();
        r.f(f78119b, "************************* Summary list: Start of Map *************************************************");
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (TextUtils.isEmpty(f78118a.get(list.get(i11)))) {
                f78118a.put(list.get(i11), list2.get(i11));
                r.f(f78119b, "Summary list: Adding item:  Adapter position --> " + i11 + " Key(splitPoint) = " + list.get(i11) + ", Val(eventId) = " + list2.get(i11));
            }
        }
        r.f(f78119b, "************************* Summary list: End of Map *************************************************");
    }

    public int b(long j11, @Nullable List<VideoSummaryClipModel> list) {
        if (list != null && !list.isEmpty()) {
            String strC = c(j11);
            if (strC != null) {
                for (int i11 = 0; i11 < list.size(); i11++) {
                    if (strC.equals(list.get(i11).getEventId())) {
                        r.f(f78119b, "Summary list: findAdapterPosition --> " + i11);
                        return i11;
                    }
                }
            }
            r.f(f78119b, "Summary list: findAdapterPosition --> -1");
        }
        return -1;
    }

    @Nullable
    public Long e(int i11, List<VideoSummaryClipModel> list) {
        if (f78118a == null) {
            return null;
        }
        String eventId = list.get(i11).getEventId();
        if (!TextUtils.isEmpty(eventId)) {
            Long key = 0L;
            for (Map.Entry<Long, String> entry : f78118a.entrySet()) {
                if (eventId.equals(entry.getValue())) {
                    return key;
                }
                key = entry.getKey();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String f(com.tplinkra.iot.devices.DeviceContext r4, java.util.Date r5, java.lang.String r6) {
        /*
            r3 = this;
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "MMddyyyy"
            java.util.Locale r2 = java.util.Locale.ENGLISH
            r0.<init>(r1, r2)
            if (r6 == 0) goto L14
            java.lang.String r1 = ".mov"
            boolean r6 = r6.contains(r1)
            if (r6 == 0) goto L14
            goto L16
        L14:
            java.lang.String r1 = ".mp4"
        L16:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "Video_Summary"
            r6.<init>(r2)
            java.lang.String r2 = "_"
            r6.append(r2)
            java.lang.String r4 = r4.getDeviceAlias()
            r6.append(r4)
            r6.append(r2)
            java.lang.String r4 = r0.format(r5)
            r6.append(r4)
            r6.append(r1)
            java.lang.String r4 = r6.toString()
            java.lang.String r5 = " "
            java.lang.String r6 = ""
            java.lang.String r4 = r4.replace(r5, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ic.c.f(com.tplinkra.iot.devices.DeviceContext, java.util.Date, java.lang.String):java.lang.String");
    }
}
