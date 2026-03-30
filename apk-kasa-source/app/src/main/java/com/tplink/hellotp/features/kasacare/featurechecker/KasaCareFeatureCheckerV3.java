package com.tplink.hellotp.features.kasacare.featurechecker;

import android.text.TextUtils;
import com.tplink.hellotp.data.kasacare.d;
import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: KasaCareFeatureCheckerV3.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010 J\"\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\tH\u0002J\u001a\u0010\u000e\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/featurechecker/KasaCareFeatureCheckerV3;", "", "Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "kasaCareFeature", "Lcom/tplink/hellotp/data/kasacare/model/KasaCarePlan;", "kasaCarePlan", "", "e", "g", "h", "d", "f", "c", "Lcom/tplink/hellotp/features/kasacare/featurechecker/b;", "handler", "Lpf0/j;", "b", "Lcom/tplink/hellotp/data/kasacare/d;", "a", "Lcom/tplink/hellotp/data/kasacare/d;", "kasaCareRepository", "Lm8/c;", "Lm8/c;", "deviceDAOAdapter", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lcom/tplink/hellotp/data/kasacare/d;Lm8/c;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareFeatureCheckerV3 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d kasaCareRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m8.c deviceDAOAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ j0 f17843c;

    public KasaCareFeatureCheckerV3(d kasaCareRepository, m8.c deviceDAOAdapter) {
        j.h(kasaCareRepository, "kasaCareRepository");
        j.h(deviceDAOAdapter, "deviceDAOAdapter");
        this.kasaCareRepository = kasaCareRepository;
        this.deviceDAOAdapter = deviceDAOAdapter;
        this.f17843c = io.b.e(null, 1, null);
        kasaCareRepository.c(this);
    }

    private final boolean d() {
        List<Device> listC = this.deviceDAOAdapter.c();
        ArrayList arrayList = new ArrayList();
        Iterator<Device> it = listC.iterator();
        while (it.hasNext()) {
            DeviceContext deviceContextF = this.deviceDAOAdapter.f(it.next());
            if (deviceContextF != null) {
                arrayList.add(deviceContextF);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (h((DeviceContext) it2.next())) {
                return true;
            }
        }
        return false;
    }

    private final boolean e(DeviceContext deviceContext, String kasaCareFeature, KasaCarePlan kasaCarePlan) {
        if (g(kasaCareFeature) && h(deviceContext)) {
            return true;
        }
        if (kasaCarePlan == null) {
            return false;
        }
        List<KasaCareFeature> includedFeatures = kasaCarePlan.getIncludedFeatures();
        ArrayList arrayList = new ArrayList(s.s(includedFeatures, 10));
        Iterator<T> it = includedFeatures.iterator();
        while (it.hasNext()) {
            arrayList.add(((KasaCareFeature) it.next()).getKey());
        }
        Set setS0 = CollectionsKt___CollectionsKt.s0(arrayList);
        Set setS02 = CollectionsKt___CollectionsKt.s0(kasaCarePlan.getIncludedDevices());
        j.f(setS02, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String?>");
        return setS0.contains(kasaCareFeature) && setS02.contains(deviceContext.getDeviceId());
    }

    private final boolean g(String kasaCareFeature) {
        return j.c(kasaCareFeature, "kasacare.v3.features.manual-recording.v1") || j.c(kasaCareFeature, "kasacare.v3.features.cloud-storage.v1");
    }

    private final boolean h(DeviceContext deviceContext) {
        return !td0.b.m(deviceContext, "traits.devices.ContinuousVideoRecording");
    }

    public void b(String kasaCareFeature, b handler) {
        j.h(kasaCareFeature, "kasaCareFeature");
        j.h(handler, "handler");
        if (TextUtils.isEmpty(kasaCareFeature)) {
            handler.a(false);
        } else if (g(kasaCareFeature) && d()) {
            handler.a(true);
        } else {
            l.d(this, null, null, new KasaCareFeatureCheckerV3$doesAccountSupportKasaCareFeature$1(this, handler, kasaCareFeature, null), 3, null);
        }
    }

    public boolean c(String kasaCareFeature) {
        j.h(kasaCareFeature, "kasaCareFeature");
        if (TextUtils.isEmpty(kasaCareFeature)) {
            return false;
        }
        if (g(kasaCareFeature) && d()) {
            return true;
        }
        KasaCarePlan kasaCarePlanC = this.kasaCareRepository.C();
        if (kasaCarePlanC == null) {
            return false;
        }
        List<KasaCareFeature> includedFeatures = kasaCarePlanC.getIncludedFeatures();
        ArrayList arrayList = new ArrayList(s.s(includedFeatures, 10));
        Iterator<T> it = includedFeatures.iterator();
        while (it.hasNext()) {
            arrayList.add(((KasaCareFeature) it.next()).getKey());
        }
        return CollectionsKt___CollectionsKt.s0(arrayList).contains(kasaCareFeature);
    }

    public boolean f(DeviceContext deviceContext, String kasaCareFeature) {
        j.h(kasaCareFeature, "kasaCareFeature");
        if (deviceContext == null || TextUtils.isEmpty(kasaCareFeature)) {
            return false;
        }
        return e(deviceContext, kasaCareFeature, this.kasaCareRepository.C());
    }

    @Override // kotlinx.coroutines.j0
    public CoroutineContext getCoroutineContext() {
        return this.f17843c.getCoroutineContext();
    }
}
