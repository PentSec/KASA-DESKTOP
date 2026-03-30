package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.tplink.hellotp.util.livedata.AppLiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DeleteEffectSharedViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006J\u001c\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/DeleteEffectSharedViewModel;", "Landroidx/lifecycle/ViewModel;", "", "id", "Lpf0/j;", "q", "", "silently", "r", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Landroidx/lifecycle/Observer;", "observer", "p", "Landroidx/lifecycle/MutableLiveData;", "a", "Landroidx/lifecycle/MutableLiveData;", "getEffectId", "()Landroidx/lifecycle/MutableLiveData;", "effectId", "Lcom/tplink/hellotp/util/livedata/AppLiveData;", "b", "Lcom/tplink/hellotp/util/livedata/AppLiveData;", "o", "()Lcom/tplink/hellotp/util/livedata/AppLiveData;", "replacementEffectId", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeleteEffectSharedViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> effectId = new MutableLiveData<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AppLiveData<String> replacementEffectId = new AppLiveData<>();

    public static /* synthetic */ void s(DeleteEffectSharedViewModel deleteEffectSharedViewModel, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        deleteEffectSharedViewModel.r(str, z11);
    }

    public final AppLiveData<String> o() {
        return this.replacementEffectId;
    }

    public final void p(LifecycleOwner owner, Observer<String> observer) {
        j.h(owner, "owner");
        j.h(observer, "observer");
        this.replacementEffectId.observe(owner, observer);
    }

    public final void q(String id2) {
        j.h(id2, "id");
        this.effectId.setValue(id2);
    }

    public final void r(String id2, boolean z11) {
        j.h(id2, "id");
        if (z11) {
            this.replacementEffectId.c(id2);
        } else {
            this.replacementEffectId.setValue(id2);
        }
    }
}
