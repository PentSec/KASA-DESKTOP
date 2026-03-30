package com.tplink.libtapocameraapi.repo;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CloudTerracePoint;
import com.tplink.libtapocameranetwork.model.CloudTerraceResetInfo;
import com.tplink.libtapocameranetwork.model.MarkPositionConfirmInfo;
import com.tplink.libtapocameranetwork.model.MarkedPositionInfo;
import com.tplink.libtapocameranetwork.model.MarkedPositionListInfo;
import com.tplink.libtapocameranetwork.net.CameraException;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: MarkPositionRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b(\u0010)J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J@\u0010\r\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n0\f2\"\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n0\u0006J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\f2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u0006\u0010\u0013\u001a\u00020\u0012J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u0006\u0010\u000f\u001a\u00020\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR-\u0010#\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 ¨\u0006*"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/MarkPositionRepository;", "Lcom/tplink/libtapocameraapi/repo/base/CameraRepository;", "", "throwable", "Lpf0/j;", "Q", "Lkotlin/Function1;", "Lcom/tplink/libtapocameranetwork/model/MarkedPositionListInfo;", "Ljava/util/ArrayList;", "Lcom/tplink/libtapocameranetwork/model/MarkedPositionInfo;", "Lkotlin/collections/ArrayList;", "parseData", "Lze0/q;", "I", "Lcom/tplink/libtapocameranetwork/model/CloudTerracePoint;", "info", "Lcom/tplink/libtapocameranetwork/model/MarkPositionConfirmInfo;", "R", "", "id", "", "N", "Lcom/tplink/libtapocameranetwork/model/CloudTerraceResetInfo;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "b", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "getContext", "()Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "context", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "M", "()Landroidx/lifecycle/MutableLiveData;", "markedPositionLiveData", "Lp20/a;", "Lcom/tplink/libtapocameranetwork/net/CameraException;", "d", "errorLiveData", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MarkPositionRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TPCameraDeviceContext context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<ArrayList<MarkedPositionInfo>> markedPositionLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<CameraException>> errorLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkPositionRepository(TPCameraDeviceContext context) {
        super(context);
        kotlin.jvm.internal.j.h(context, "context");
        this.context = context;
        this.markedPositionLiveData = new MutableLiveData<>();
        this.errorLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList J(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ArrayList) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean P(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(Throwable th2) {
        if (th2 instanceof CameraException) {
            this.errorLiveData.postValue(new p20.a<>(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean V(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    public final ze0.q<ArrayList<MarkedPositionInfo>> I(final yf0.l<? super MarkedPositionListInfo, ? extends ArrayList<MarkedPositionInfo>> parseData) {
        kotlin.jvm.internal.j.h(parseData, "parseData");
        ze0.q qVarI0 = t().L2().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.v8
            @Override // df0.l
            public final Object apply(Object obj) {
                return MarkPositionRepository.J(parseData, obj);
            }
        });
        final yf0.l<ArrayList<MarkedPositionInfo>, pf0.j> lVar = new yf0.l<ArrayList<MarkedPositionInfo>, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.MarkPositionRepository$getMarkedPosition$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ArrayList<MarkedPositionInfo> arrayList) {
                invoke2(arrayList);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ArrayList<MarkedPositionInfo> arrayList) {
                this.this$0.M().postValue(arrayList);
            }
        };
        ze0.q qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.w8
            @Override // df0.g
            public final void accept(Object obj) {
                MarkPositionRepository.K(lVar, obj);
            }
        });
        final MarkPositionRepository$getMarkedPosition$2 markPositionRepository$getMarkedPosition$2 = new MarkPositionRepository$getMarkedPosition$2(this);
        ze0.q<ArrayList<MarkedPositionInfo>> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.x8
            @Override // df0.g
            public final void accept(Object obj) {
                MarkPositionRepository.L(markPositionRepository$getMarkedPosition$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun getMarkedPosition(pa…rror(this::handleError)\n}");
        return qVarE;
    }

    public final MutableLiveData<ArrayList<MarkedPositionInfo>> M() {
        return this.markedPositionLiveData;
    }

    public final ze0.q<Boolean> N(int id2) {
        ze0.q qVarR0 = t().v4(id2).k(t20.m.o()).R0(jf0.a.c());
        final MarkPositionRepository$gotoPosition$1 markPositionRepository$gotoPosition$1 = new MarkPositionRepository$gotoPosition$1(this);
        ze0.q qVarE = qVarR0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.a9
            @Override // df0.g
            public final void accept(Object obj) {
                MarkPositionRepository.O(markPositionRepository$gotoPosition$1, obj);
            }
        });
        final MarkPositionRepository$gotoPosition$2 markPositionRepository$gotoPosition$2 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.MarkPositionRepository$gotoPosition$2
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.b9
            @Override // df0.l
            public final Object apply(Object obj) {
                return MarkPositionRepository.P(markPositionRepository$gotoPosition$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient.gotoCloudTe…            .map { true }");
        return qVarI0;
    }

    public final ze0.q<MarkPositionConfirmInfo> R(CloudTerracePoint info) {
        kotlin.jvm.internal.j.h(info, "info");
        ze0.q qVarR0 = t().M1(info).k(t20.m.i()).R0(jf0.a.c());
        final MarkPositionRepository$markPosition$1 markPositionRepository$markPosition$1 = new MarkPositionRepository$markPosition$1(this);
        ze0.q<MarkPositionConfirmInfo> qVarE = qVarR0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.c9
            @Override // df0.g
            public final void accept(Object obj) {
                MarkPositionRepository.S(markPositionRepository$markPosition$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "cameraClient.addCloudTer…nError(this::handleError)");
        return qVarE;
    }

    public final ze0.q<Boolean> T(CloudTerraceResetInfo info) {
        kotlin.jvm.internal.j.h(info, "info");
        ze0.q qVarR0 = t().t7(info).k(t20.m.o()).R0(jf0.a.c());
        final MarkPositionRepository$removePosition$1 markPositionRepository$removePosition$1 = new MarkPositionRepository$removePosition$1(this);
        ze0.q qVarE = qVarR0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.y8
            @Override // df0.g
            public final void accept(Object obj) {
                MarkPositionRepository.U(markPositionRepository$removePosition$1, obj);
            }
        });
        final MarkPositionRepository$removePosition$2 markPositionRepository$removePosition$2 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.MarkPositionRepository$removePosition$2
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.z8
            @Override // df0.l
            public final Object apply(Object obj) {
                return MarkPositionRepository.V(markPositionRepository$removePosition$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient.removeTerra…            .map { true }");
        return qVarI0;
    }
}
