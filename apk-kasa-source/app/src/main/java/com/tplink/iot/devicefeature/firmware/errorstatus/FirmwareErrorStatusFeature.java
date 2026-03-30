package com.tplink.iot.devicefeature.firmware.errorstatus;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusView;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.f;
import pf0.j;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: FirmwareErrorStatusFeature.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0002\t\bB#\b\u0002\u0012\u0006\u0010#\u001a\u00020\"\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b$\u0010%J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0007J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\u0014\u0010\f\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\nJ\u001a\u0010\u0010\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\rJ\u0006\u0010\u0011\u001a\u00020\u000eR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006'"}, d2 = {"Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "Landroidx/lifecycle/LifecycleObserver;", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusView$a;", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "firmwareDownloadState", "Lpf0/j;", "h", "onResume", "b", "a", "Lkotlin/Function0;", "onClick", "k", "Lkotlin/Function1;", "", "onUpdate", "j", "i", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusView;", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusView;", "mFirmwareErrorStatusView", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature$b;", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature$b;", "mHelper", "c", "Lyf0/a;", "mOnHowToRestartClick", "d", "Lyf0/l;", "mOnErrorStatusUpdateListener", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/a;", "e", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/a;", "mFirmwareErrorStatus", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusView;Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature$b;)V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FirmwareErrorStatusFeature implements LifecycleObserver, FirmwareErrorStatusView.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FirmwareErrorStatusView mFirmwareErrorStatusView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b mHelper;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private yf0.a<j> mOnHowToRestartClick;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l<? super Boolean, j> mOnErrorStatusUpdateListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private FirmwareErrorStatus mFirmwareErrorStatus;

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature$1, reason: invalid class name */
    /* JADX INFO: compiled from: FirmwareErrorStatusFeature.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements l<FirmwareDownloadState, j> {
        AnonymousClass1(Object obj) {
            super(1, obj, FirmwareErrorStatusFeature.class, "handleCheckedFirmwareDownloadState", "handleCheckedFirmwareDownloadState(Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ j invoke(FirmwareDownloadState firmwareDownloadState) {
            invoke2(firmwareDownloadState);
            return j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(FirmwareDownloadState firmwareDownloadState) {
            ((FirmwareErrorStatusFeature) this.receiver).h(firmwareDownloadState);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FirmwareErrorStatusFeature.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ2\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature$a;", "", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusView;", "firmwareErrorStatusView", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature$b;", "helper", "Lkotlin/Function0;", "Lpf0/j;", "onHowToRestartClickListener", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FirmwareErrorStatusFeature b(Companion companion, LifecycleOwner lifecycleOwner, FirmwareErrorStatusView firmwareErrorStatusView, b bVar, yf0.a aVar, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                aVar = null;
            }
            return companion.a(lifecycleOwner, firmwareErrorStatusView, bVar, aVar);
        }

        public final FirmwareErrorStatusFeature a(LifecycleOwner owner, FirmwareErrorStatusView firmwareErrorStatusView, b helper, yf0.a<j> aVar) {
            kotlin.jvm.internal.j.h(owner, "owner");
            kotlin.jvm.internal.j.h(helper, "helper");
            FirmwareErrorStatusFeature firmwareErrorStatusFeature = new FirmwareErrorStatusFeature(owner, firmwareErrorStatusView, helper, null);
            if (aVar != null) {
                firmwareErrorStatusFeature.k(aVar);
            }
            return firmwareErrorStatusFeature;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FirmwareErrorStatusFeature.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature$b;", "", "Lze0/q;", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "b", "Landroidx/lifecycle/LiveData;", "a", "()Landroidx/lifecycle/LiveData;", "checkedFirmwareDownloadStateLiveData", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        LiveData<FirmwareDownloadState> a();

        q<FirmwareDownloadState> b();
    }

    public /* synthetic */ FirmwareErrorStatusFeature(LifecycleOwner lifecycleOwner, FirmwareErrorStatusView firmwareErrorStatusView, b bVar, f fVar) {
        this(lifecycleOwner, firmwareErrorStatusView, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(FirmwareErrorStatusFeature this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FirmwareErrorStatusView firmwareErrorStatusView = this$0.mFirmwareErrorStatusView;
        if (firmwareErrorStatusView != null) {
            firmwareErrorStatusView.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(FirmwareDownloadState firmwareDownloadState) {
        if (firmwareDownloadState == null) {
            return;
        }
        boolean zB = FirmwareErrorStatusUtils.b(firmwareDownloadState);
        this.mFirmwareErrorStatus.b(zB);
        FirmwareErrorStatusView firmwareErrorStatusView = this.mFirmwareErrorStatusView;
        if (firmwareErrorStatusView != null) {
            firmwareErrorStatusView.setVisibility(zB ? 0 : 8);
        }
        l<? super Boolean, j> lVar = this.mOnErrorStatusUpdateListener;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zB));
        }
    }

    @Override // com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusView.a
    public void a() {
        yf0.a<j> aVar = this.mOnHowToRestartClick;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusView.a
    public void b() {
        this.mHelper.b().o0(bf0.a.a()).A(new df0.a() { // from class: com.tplink.iot.devicefeature.firmware.errorstatus.b
            @Override // df0.a
            public final void run() {
                FirmwareErrorStatusFeature.g(this.f39413a);
            }
        }).L0();
    }

    public final boolean i() {
        return this.mFirmwareErrorStatus.getIsError();
    }

    public final void j(l<? super Boolean, j> onUpdate) {
        kotlin.jvm.internal.j.h(onUpdate, "onUpdate");
        this.mOnErrorStatusUpdateListener = onUpdate;
    }

    public final void k(yf0.a<j> onClick) {
        kotlin.jvm.internal.j.h(onClick, "onClick");
        this.mOnHowToRestartClick = onClick;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.mHelper.a().getValue() == null) {
            this.mHelper.b();
        }
    }

    private FirmwareErrorStatusFeature(LifecycleOwner lifecycleOwner, FirmwareErrorStatusView firmwareErrorStatusView, b bVar) {
        this.mFirmwareErrorStatusView = firmwareErrorStatusView;
        this.mHelper = bVar;
        this.mFirmwareErrorStatus = new FirmwareErrorStatus(false, 1, null);
        lifecycleOwner.getLifecycle().addObserver(this);
        if (firmwareErrorStatusView != null) {
            firmwareErrorStatusView.setCallback(this);
        }
        LiveData<FirmwareDownloadState> liveDataA = bVar.a();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        liveDataA.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.devicefeature.firmware.errorstatus.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FirmwareErrorStatusFeature.e(anonymousClass1, obj);
            }
        });
    }
}
