package com.tplink.iot.dailysummary.util;

import com.tplink.iot.dailysummary.network.bean.common.SummaryClip;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.j;
import pf0.f;

/* JADX INFO: compiled from: SummaryManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b5\u00106J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\bJ$\u0010\u0011\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000eJ\u001e\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\bJ\u0006\u0010\u0016\u001a\u00020\u0004J\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017J\u0014\u0010\u001b\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\"R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010+\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\"\u001a\u0004\b%\u0010(\"\u0004\b)\u0010*R\"\u0010-\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\"\u001a\u0004\b\u001c\u0010(\"\u0004\b,\u0010*R3\u00101\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0.0.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010/\u001a\u0004\b\u001f\u00100R\u001e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00102R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010&¨\u00067"}, d2 = {"Lcom/tplink/iot/dailysummary/util/SummaryManager;", "", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "curDevice", "Lpf0/j;", "k", "", "deviceId", "", "g", "(Ljava/lang/String;)Ljava/lang/Boolean;", "device", PreviewAudio.AUDIO_ENABLE, "j", "", "", "summaryStatusMap", "h", "f", "a", "has", "m", "i", "", "Lcom/tplink/iot/dailysummary/network/bean/common/SummaryClip;", "d", "clipList", "n", "b", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "mCurDevice", "c", "I", "mCurrentSummaryListPage", "Z", "mHasRecentSummaryStatus", "Ljava/util/HashMap;", "e", "Ljava/util/HashMap;", "mEventId", "()Z", "o", "(Z)V", "summaryHistoryAcitiityNeedRefresh", "l", "dailySummaryActivityNeedRefresh", "", "Lpf0/f;", "()Ljava/util/Map;", "mSummaryStatusRecord", "Ljava/util/List;", "mSummaryClipList", "mCreateSummaryEnableMap", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryManager {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static ALCameraDevice mCurDevice;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static int mCurrentSummaryListPage;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static boolean mHasRecentSummaryStatus;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static boolean summaryHistoryAcitiityNeedRefresh;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static boolean dailySummaryActivityNeedRefresh;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static List<? extends SummaryClip> mSummaryClipList;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SummaryManager f24937a = new SummaryManager();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final HashMap<String, String> mEventId = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final f mSummaryStatusRecord = kotlin.b.b(new yf0.a<Map<String, Map<String, Integer>>>() { // from class: com.tplink.iot.dailysummary.util.SummaryManager$mSummaryStatusRecord$2
        @Override // yf0.a
        public final Map<String, Map<String, Integer>> invoke() {
            return new LinkedHashMap();
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final HashMap<String, Boolean> mCreateSummaryEnableMap = new HashMap<>();

    private SummaryManager() {
    }

    private final Map<String, Map<String, Integer>> c() {
        return (Map) mSummaryStatusRecord.getValue();
    }

    public final String a() {
        ALCameraDevice aLCameraDevice = mCurDevice;
        if (aLCameraDevice != null) {
            return aLCameraDevice.getDeviceId();
        }
        return null;
    }

    public final boolean b() {
        return dailySummaryActivityNeedRefresh;
    }

    public final List<SummaryClip> d() {
        return mSummaryClipList;
    }

    public final boolean e() {
        return summaryHistoryAcitiityNeedRefresh;
    }

    public final Map<String, Integer> f(String deviceId) {
        if (deviceId != null) {
            return f24937a.c().get(deviceId);
        }
        return null;
    }

    public final Boolean g(String deviceId) {
        if (deviceId != null) {
            return mCreateSummaryEnableMap.get(deviceId);
        }
        return null;
    }

    public final void h(String str, Map<String, Integer> summaryStatusMap) {
        j.h(summaryStatusMap, "summaryStatusMap");
        if (str != null) {
            f24937a.c().put(str, i0.r(summaryStatusMap));
        }
    }

    public final void i() {
        mHasRecentSummaryStatus = false;
        mCurrentSummaryListPage = 0;
        mEventId.clear();
        mSummaryClipList = null;
    }

    public final void j(ALCameraDevice aLCameraDevice, boolean z11) {
        String deviceId;
        if (aLCameraDevice == null || (deviceId = aLCameraDevice.getDeviceId()) == null) {
            return;
        }
        mCreateSummaryEnableMap.put(deviceId, Boolean.valueOf(z11));
    }

    public final void k(ALCameraDevice curDevice) {
        j.h(curDevice, "curDevice");
        mCurDevice = curDevice;
    }

    public final void l(boolean z11) {
        dailySummaryActivityNeedRefresh = z11;
    }

    public final void m(boolean z11) {
        mHasRecentSummaryStatus = z11;
    }

    public final void n(List<? extends SummaryClip> clipList) {
        j.h(clipList, "clipList");
        mSummaryClipList = clipList;
    }

    public final void o(boolean z11) {
        summaryHistoryAcitiityNeedRefresh = z11;
    }
}
