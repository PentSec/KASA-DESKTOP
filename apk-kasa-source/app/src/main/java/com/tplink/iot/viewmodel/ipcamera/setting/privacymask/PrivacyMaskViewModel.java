package com.tplink.iot.viewmodel.ipcamera.setting.privacymask;

import android.app.Application;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.PrivacyMaskRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: PrivacyMaskViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010@\u001a\u00020?\u0012\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u0018\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002J \u0010\u000b\u001a\u00020\u0004*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000fJ\b\u0010\u0014\u001a\u00020\u0004H\u0014R\u001f\u0010\u001a\u001a\n \u0015*\u0004\u0018\u00010\b0\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0019\u0010#\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R.\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010.R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0006¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b1\u0010'R\u001d\u00105\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0006¢\u0006\f\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'R\u0017\u0010;\u001a\u0002068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R#\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b<\u0010%\u001a\u0004\b=\u0010'¨\u0006E"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/privacymask/PrivacyMaskViewModel;", "Landroidx/lifecycle/AndroidViewModel;", ExifInterface.GPS_DIRECTION_TRUE, "Lze0/q;", "Lpf0/j;", "w", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "", "t", "K", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "L", "", "J", "C", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "N", "onCleared", "kotlin.jvm.PlatformType", "a", "Ljava/lang/String;", "G", "()Ljava/lang/String;", "tag", "b", "getMDeviceIdMD5", "mDeviceIdMD5", "Lcom/tplink/libtapocameraapi/repo/PrivacyMaskRepository;", "c", "Lcom/tplink/libtapocameraapi/repo/PrivacyMaskRepository;", "getPrivacyMaskRepository", "()Lcom/tplink/libtapocameraapi/repo/PrivacyMaskRepository;", "privacyMaskRepository", "d", "Landroidx/lifecycle/MutableLiveData;", ExifInterface.LONGITUDE_EAST, "()Landroidx/lifecycle/MutableLiveData;", "privacyMaskEnabled", "", "Ln20/e;", "e", "F", "setPrivacyMaskZones", "(Landroidx/lifecycle/MutableLiveData;)V", "privacyMaskZones", "f", "D", "hasPreview", "g", "I", "isLoading", "Lio/reactivex/disposables/a;", "i", "Lio/reactivex/disposables/a;", "getCompositeDisposable", "()Lio/reactivex/disposables/a;", "compositeDisposable", "k", "H", "toast", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "context", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PrivacyMaskViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final PrivacyMaskRepository privacyMaskRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> privacyMaskEnabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<List<n20.e>> privacyMaskZones;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> hasPreview;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isLoading;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<String>> toast;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyMaskViewModel(Application application, TPCameraDeviceContext context) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(context, "context");
        this.tag = PrivacyMaskViewModel.class.getSimpleName();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Boolean.FALSE);
        this.privacyMaskEnabled = mutableLiveData;
        MutableLiveData<List<n20.e>> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(new LinkedList());
        this.privacyMaskZones = mutableLiveData2;
        this.hasPreview = new MutableLiveData<>();
        this.isLoading = new MutableLiveData<>();
        this.compositeDisposable = new io.reactivex.disposables.a();
        this.toast = new MutableLiveData<>();
        String deviceIdMD5 = context.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "context.deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
        this.privacyMaskRepository = (PrivacyMaskRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, PrivacyMaskRepository.class);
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
    public final void K(MutableLiveData<p20.a<String>> mutableLiveData, int i11) {
        mutableLiveData.postValue(new p20.a<>(getApplication().getResources().getString(i11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(PrivacyMaskViewModel this$0, n20.f fVar) {
        List<n20.e> linkedList;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.privacyMaskEnabled.setValue(fVar != null ? Boolean.valueOf(fVar.b()) : Boolean.FALSE);
        MutableLiveData<List<n20.e>> mutableLiveData = this$0.privacyMaskZones;
        if (fVar == null || (linkedList = fVar.a()) == null) {
            linkedList = new LinkedList<>();
        }
        mutableLiveData.setValue(linkedList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final <T> void w(q<T> qVar) {
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskViewModel$commonSubscribe$1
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
                this.this$0.I().postValue(Boolean.TRUE);
            }
        };
        q<T> qVarA = qVar.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.b
            @Override // df0.g
            public final void accept(Object obj) {
                PrivacyMaskViewModel.y(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.c
            @Override // df0.a
            public final void run() {
                PrivacyMaskViewModel.z(this.f61421a);
            }
        });
        final PrivacyMaskViewModel$commonSubscribe$3 privacyMaskViewModel$commonSubscribe$3 = new yf0.l<T, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskViewModel$commonSubscribe$3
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
        df0.g<? super T> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.d
            @Override // df0.g
            public final void accept(Object obj) {
                PrivacyMaskViewModel.A(privacyMaskViewModel$commonSubscribe$3, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskViewModel$commonSubscribe$4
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
                qb0.a.f(this.this$0.getTag(), Log.getStackTraceString(th2));
                PrivacyMaskViewModel privacyMaskViewModel = this.this$0;
                privacyMaskViewModel.K(privacyMaskViewModel.H(), R.string.general_failed);
            }
        };
        this.compositeDisposable.c(qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.e
            @Override // df0.g
            public final void accept(Object obj) {
                PrivacyMaskViewModel.B(lVar2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(PrivacyMaskViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    public final void C() {
        q<Boolean> qVarI;
        PrivacyMaskRepository privacyMaskRepository = this.privacyMaskRepository;
        if (privacyMaskRepository == null || (qVarI = privacyMaskRepository.I()) == null) {
            return;
        }
        w(qVarI);
    }

    public final MutableLiveData<Boolean> D() {
        return this.hasPreview;
    }

    public final MutableLiveData<Boolean> E() {
        return this.privacyMaskEnabled;
    }

    public final MutableLiveData<List<n20.e>> F() {
        return this.privacyMaskZones;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    public final MutableLiveData<p20.a<String>> H() {
        return this.toast;
    }

    public final MutableLiveData<Boolean> I() {
        return this.isLoading;
    }

    public final boolean J() {
        MutableLiveData<n20.f> mutableLiveData;
        PrivacyMaskRepository privacyMaskRepository = this.privacyMaskRepository;
        return ((privacyMaskRepository == null || (mutableLiveData = privacyMaskRepository.f66164b) == null) ? null : mutableLiveData.getValue()) != null;
    }

    public final void L(LifecycleOwner lifecycleOwner) {
        MutableLiveData<n20.f> mutableLiveData;
        kotlin.jvm.internal.j.h(lifecycleOwner, "lifecycleOwner");
        PrivacyMaskRepository privacyMaskRepository = this.privacyMaskRepository;
        if (privacyMaskRepository == null || (mutableLiveData = privacyMaskRepository.f66164b) == null) {
            return;
        }
        mutableLiveData.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PrivacyMaskViewModel.M(this.f61419a, (n20.f) obj);
            }
        });
    }

    public final void N(final boolean z11) {
        q<Boolean> qVarT;
        PrivacyMaskRepository privacyMaskRepository = this.privacyMaskRepository;
        if (privacyMaskRepository == null || (qVarT = privacyMaskRepository.T(z11)) == null) {
            return;
        }
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskViewModel$switchPrivacyMask$1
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
                this.this$0.E().setValue(Boolean.valueOf(z11));
            }
        };
        q<Boolean> qVarG = qVarT.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.f
            @Override // df0.g
            public final void accept(Object obj) {
                PrivacyMaskViewModel.O(lVar, obj);
            }
        });
        if (qVarG != null) {
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.PrivacyMaskViewModel$switchPrivacyMask$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    this.this$0.E().setValue(Boolean.valueOf(!z11));
                }
            };
            q<Boolean> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.privacymask.g
                @Override // df0.g
                public final void accept(Object obj) {
                    PrivacyMaskViewModel.P(lVar2, obj);
                }
            });
            if (qVarE != null) {
                w(qVarE);
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.e();
    }
}
