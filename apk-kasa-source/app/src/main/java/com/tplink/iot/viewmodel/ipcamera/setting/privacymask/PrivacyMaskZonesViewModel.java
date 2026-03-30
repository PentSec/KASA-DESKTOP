package com.tplink.iot.viewmodel.ipcamera.setting.privacymask;

import android.app.Application;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.basic.RegionEditViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.PrivacyMaskRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: PrivacyMaskZonesViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0006\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002J \u0010\f\u001a\u00020\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0014\u0010\u0010\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0014\u0010\u0012\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\b\u0010\u0013\u001a\u00020\u0002H\u0014J\"\u0010\u0016\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014R\u001c\u0010\u001a\u001a\n \u0017*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001c\u001a\n \u0017*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR.\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00078\u0006¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b/\u0010$¨\u00067"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/privacymask/PrivacyMaskZonesViewModel;", "Lcom/tplink/iot/viewmodel/ipcamera/basic/RegionEditViewModel;", "Lpf0/j;", "H", ExifInterface.GPS_DIRECTION_TRUE, "Lze0/q;", "w", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "", "t", ExifInterface.LONGITUDE_EAST, "", "Ln20/e;", "list", "v", "regions", "I", "onCleared", "Lkotlin/Function0;", "runIfSuccess", "F", "kotlin.jvm.PlatformType", "e", "Ljava/lang/String;", "tag", "f", "mDeviceIdMD5", "Lcom/tplink/libtapocameraapi/repo/PrivacyMaskRepository;", "g", "Lcom/tplink/libtapocameraapi/repo/PrivacyMaskRepository;", "privacyMaskRepository", "i", "Landroidx/lifecycle/MutableLiveData;", "C", "()Landroidx/lifecycle/MutableLiveData;", "setPrivacyMaskZones", "(Landroidx/lifecycle/MutableLiveData;)V", "privacyMaskZones", "Lio/reactivex/disposables/a;", "k", "Lio/reactivex/disposables/a;", "getCompositeDisposable", "()Lio/reactivex/disposables/a;", "compositeDisposable", "o", "D", "toast", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "context", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PrivacyMaskZonesViewModel extends RegionEditViewModel {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final PrivacyMaskRepository privacyMaskRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<List<n20.e>> privacyMaskZones;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<String>> toast;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyMaskZonesViewModel(Application application, TPCameraDeviceContext context) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(context, "context");
        this.tag = PrivacyMaskZonesViewModel.class.getSimpleName();
        String deviceIdMD5 = context.getDeviceIdMD5();
        this.mDeviceIdMD5 = deviceIdMD5;
        MutableLiveData<List<n20.e>> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(new LinkedList());
        this.privacyMaskZones = mutableLiveData;
        this.compositeDisposable = new io.reactivex.disposables.a();
        this.toast = new MutableLiveData<>();
        this.privacyMaskRepository = (PrivacyMaskRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, PrivacyMaskRepository.class);
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(MutableLiveData<p20.a<String>> mutableLiveData, int i11) {
        mutableLiveData.postValue(new p20.a<>(getApplication().getResources().getString(i11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void H() {
        List<n20.e> linkedList;
        MutableLiveData<n20.f> mutableLiveData;
        n20.f value;
        MutableLiveData<List<n20.e>> mutableLiveData2 = this.privacyMaskZones;
        PrivacyMaskRepository privacyMaskRepository = this.privacyMaskRepository;
        if (privacyMaskRepository == null || (mutableLiveData = privacyMaskRepository.f66164b) == null || (value = mutableLiveData.getValue()) == null || (linkedList = value.a()) == null) {
            linkedList = new LinkedList<>();
        }
        mutableLiveData2.setValue(linkedList);
        List<n20.e> value2 = this.privacyMaskZones.getValue();
        if (value2 != null) {
            v(value2);
        }
    }

    private final <T> void w(q<T> qVar) {
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskZonesViewModel$commonSubscribe$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.f58902d.set(true);
            }
        };
        q<T> qVarA = qVar.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.i
            @Override // df0.g
            public final void accept(Object obj) {
                PrivacyMaskZonesViewModel.y(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.j
            @Override // df0.a
            public final void run() {
                PrivacyMaskZonesViewModel.z(this.f61428a);
            }
        });
        final PrivacyMaskZonesViewModel$commonSubscribe$3 privacyMaskZonesViewModel$commonSubscribe$3 = new yf0.l<T, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskZonesViewModel$commonSubscribe$3
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(T t11) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Object obj) {
                invoke2(obj);
                return pf0.j.f86523a;
            }
        };
        df0.g<? super T> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.k
            @Override // df0.g
            public final void accept(Object obj) {
                PrivacyMaskZonesViewModel.A(privacyMaskZonesViewModel$commonSubscribe$3, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskZonesViewModel$commonSubscribe$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.f(this.this$0.tag, Log.getStackTraceString(th2));
                PrivacyMaskZonesViewModel privacyMaskZonesViewModel = this.this$0;
                privacyMaskZonesViewModel.E(privacyMaskZonesViewModel.D(), R.string.general_failed);
            }
        };
        this.compositeDisposable.c(qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.l
            @Override // df0.g
            public final void accept(Object obj) {
                PrivacyMaskZonesViewModel.B(lVar2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(PrivacyMaskZonesViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.f58902d.set(false);
    }

    public final MutableLiveData<List<n20.e>> C() {
        return this.privacyMaskZones;
    }

    public final MutableLiveData<p20.a<String>> D() {
        return this.toast;
    }

    public final void F(List<? extends n20.e> regions, final yf0.a<pf0.j> runIfSuccess) {
        q<Boolean> qVarU;
        kotlin.jvm.internal.j.h(regions, "regions");
        kotlin.jvm.internal.j.h(runIfSuccess, "runIfSuccess");
        PrivacyMaskRepository privacyMaskRepository = this.privacyMaskRepository;
        if (privacyMaskRepository == null || (qVarU = privacyMaskRepository.U(regions)) == null) {
            return;
        }
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskZonesViewModel$setCoverRegion$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                runIfSuccess.invoke();
            }
        };
        q<Boolean> qVarG = qVarU.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.h
            @Override // df0.g
            public final void accept(Object obj) {
                PrivacyMaskZonesViewModel.G(lVar, obj);
            }
        });
        if (qVarG != null) {
            w(qVarG);
        }
    }

    public final void I(List<? extends n20.e> regions) {
        kotlin.jvm.internal.j.h(regions, "regions");
        this.privacyMaskZones.setValue(regions);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.e();
    }

    public final void v(List<? extends n20.e> list) {
        kotlin.jvm.internal.j.h(list, "list");
        for (n20.e eVar : list) {
            if (eVar.c() == 0 && eVar.d() == 0 && eVar.a() == 10000 && eVar.b() == 10000) {
                this.f58901c.set(true);
                return;
            }
            this.f58901c.set(false);
        }
    }
}
