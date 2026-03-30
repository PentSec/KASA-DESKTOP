package com.tplink.hellotp.features.lightingeffects.createedit;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplink.hellotp.util.livedata.AppLiveData;
import com.tplinkra.common.color.HSB;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CreateEditSharedViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b#\u0010$J\u001c\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010J\u0016\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014J\u0016\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/CreateEditSharedViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Landroidx/lifecycle/Observer;", "", "observer", "Lpf0/j;", "p", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "data", "", "silently", "s", AppMeasurementSdk.ConditionalUserProperty.NAME, "t", "", "speed", "u", FirebaseAnalytics.Param.INDEX, "Lcom/tplinkra/common/color/HSB;", "hsb", "q", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSegment;", "segment", "r", "Landroidx/lifecycle/MutableLiveData;", "a", "Landroidx/lifecycle/MutableLiveData;", "effectName", "Lcom/tplink/hellotp/util/livedata/AppLiveData;", "b", "Lcom/tplink/hellotp/util/livedata/AppLiveData;", "o", "()Lcom/tplink/hellotp/util/livedata/AppLiveData;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CreateEditSharedViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> effectName = new MutableLiveData<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AppLiveData<CustomEffectViewModelData> data = new AppLiveData<>();

    public final AppLiveData<CustomEffectViewModelData> o() {
        return this.data;
    }

    public final void p(LifecycleOwner owner, Observer<String> observer) {
        j.h(owner, "owner");
        j.h(observer, "observer");
        this.effectName.observe(owner, observer);
    }

    public final void q(int i11, HSB hsb) {
        j.h(hsb, "hsb");
        CustomEffectViewModelData value = this.data.getValue();
        this.data.setValue(value != null ? com.tplink.hellotp.domain.lightingeffects.createedit.b.e(value, i11, hsb) : null);
    }

    public final void r(int i11, ColorPaintingSegment segment) {
        j.h(segment, "segment");
        CustomEffectViewModelData value = this.data.getValue();
        this.data.setValue(value != null ? com.tplink.hellotp.domain.lightingeffects.createedit.b.d(value, i11, segment) : null);
    }

    public final void s(CustomEffectViewModelData data, boolean z11) {
        j.h(data, "data");
        if (z11) {
            this.data.c(data);
        } else {
            this.data.setValue(data);
        }
    }

    public final void t(String name) {
        j.h(name, "name");
        this.effectName.setValue(name);
        CustomEffectViewModelData value = this.data.getValue();
        this.data.setValue(value != null ? com.tplink.hellotp.domain.lightingeffects.createedit.b.f(value, name) : null);
    }

    public final void u(int i11) {
        CustomEffectViewModelData value = this.data.getValue();
        this.data.setValue(value != null ? com.tplink.hellotp.domain.lightingeffects.createedit.b.c(value, i11) : null);
    }
}
