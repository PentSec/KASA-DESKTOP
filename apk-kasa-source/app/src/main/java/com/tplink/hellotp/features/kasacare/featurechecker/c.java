package com.tplink.hellotp.features.kasacare.featurechecker;

import android.text.TextUtils;
import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.features.kasacare.i;
import com.tplink.hellotp.features.kasacare.model.legacy.DeviceKasaCareInfo;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.t;

/* JADX INFO: compiled from: KasaCareFeatureCheckerV2.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u0002H\u0002J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002J\u001a\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/featurechecker/c;", "", "", "kasaCareFeature", "Lcom/tplink/hellotp/features/kasacare/featurechecker/b;", "handler", "Lpf0/j;", "f", "Lcom/tplink/hellotp/features/kasacare/model/legacy/DeviceKasaCareInfo;", "deviceKasaCareInfo", "kasaCareFeatureV2", "", "a", "kasaFeatureString", "g", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "e", "d", "c", "Lcom/tplink/hellotp/features/kasacare/h;", "Lcom/tplink/hellotp/features/kasacare/h;", "kasaCareRepository", "Lm8/c;", "b", "Lm8/c;", "deviceDAOAdapter", "<init>", "(Lcom/tplink/hellotp/features/kasacare/h;Lm8/c;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h kasaCareRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m8.c deviceDAOAdapter;

    /* JADX INFO: compiled from: KasaCareFeatureCheckerV2.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/kasacare/featurechecker/c$a", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "p0", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f17850d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f17851e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f17852f;

        a(String str, b bVar, String str2) {
            this.f17850d = str;
            this.f17851e = bVar;
            this.f17852f = str2;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            this.f17851e.a(c.this.d(this.f17850d));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            c.this.f(this.f17852f, this.f17851e);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            c.this.f(this.f17852f, this.f17851e);
        }
    }

    public c(h kasaCareRepository, m8.c deviceDAOAdapter) {
        j.h(kasaCareRepository, "kasaCareRepository");
        j.h(deviceDAOAdapter, "deviceDAOAdapter");
        this.kasaCareRepository = kasaCareRepository;
        this.deviceDAOAdapter = deviceDAOAdapter;
    }

    private final boolean a(DeviceKasaCareInfo deviceKasaCareInfo, String kasaCareFeatureV2) {
        if (deviceKasaCareInfo == null) {
            return false;
        }
        if (t.r("kasacare.v3.features.cloud-storage.v1", kasaCareFeatureV2, true)) {
            return Utils.O(Boolean.valueOf(deviceKasaCareInfo.isEligibleForCloudStorage()), false);
        }
        Map<String, KasaCareFeature> kasaCareFeatureMap = deviceKasaCareInfo.getKasaCareFeatureMap();
        if (kasaCareFeatureMap == null) {
            return false;
        }
        return kasaCareFeatureMap.containsKey(kasaCareFeatureV2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(String str, b bVar) {
        bVar.a(d(str));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String g(String kasaFeatureString) {
        String str;
        if (TextUtils.isEmpty(kasaFeatureString)) {
            return "";
        }
        switch (kasaFeatureString.hashCode()) {
            case -1858273754:
                return !kasaFeatureString.equals("kasacare.v3.features.manual-recording.v1") ? "" : "manual-recording";
            case -801608351:
                str = "30-day-video-history";
                if (!kasaFeatureString.equals("30-day-video-history")) {
                    return "";
                }
                break;
            case -667974587:
                str = "12-hour-video-history";
                if (!kasaFeatureString.equals("12-hour-video-history")) {
                    return "";
                }
                break;
            case 428821215:
                str = "kasacare.v3.features.cloud-storage.v1";
                if (!kasaFeatureString.equals("kasacare.v3.features.cloud-storage.v1")) {
                    return "";
                }
                break;
            case 933119911:
                str = "14-day-video-history";
                if (!kasaFeatureString.equals("14-day-video-history")) {
                    return "";
                }
                break;
            case 1046582222:
                return !kasaFeatureString.equals("kasacare.v3.features.video-summary.v1") ? "" : "video-summary";
            case 1179614198:
                str = "2-day-video-history";
                if (!kasaFeatureString.equals("2-day-video-history")) {
                    return "";
                }
                break;
            case 1954760163:
                return !kasaFeatureString.equals("kasacare.v3.features.person-detection.v1") ? "" : "person-detection";
            case 1996691347:
                return !kasaFeatureString.equals("kasacare.v3.features.snapshots.v1") ? "" : "snapshot-history";
            default:
                return "";
        }
        return str;
    }

    public void c(String kasaCareFeature, b handler) {
        j.h(kasaCareFeature, "kasaCareFeature");
        j.h(handler, "handler");
        this.kasaCareRepository.v(new a(g(kasaCareFeature), handler, kasaCareFeature));
    }

    public boolean d(String kasaCareFeature) {
        List<DeviceContext> listA;
        j.h(kasaCareFeature, "kasaCareFeature");
        String strG = g(kasaCareFeature);
        if (TextUtils.isEmpty(strG) || (listA = i.a(this.deviceDAOAdapter)) == null) {
            return false;
        }
        Iterator<DeviceContext> it = listA.iterator();
        while (it.hasNext()) {
            if (e(it.next(), strG)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(DeviceContext deviceContext, String kasaCareFeature) {
        j.h(kasaCareFeature, "kasaCareFeature");
        String strG = g(kasaCareFeature);
        if (deviceContext == null || TextUtils.isEmpty(strG)) {
            return false;
        }
        return a(this.kasaCareRepository.f(deviceContext), strG);
    }
}
