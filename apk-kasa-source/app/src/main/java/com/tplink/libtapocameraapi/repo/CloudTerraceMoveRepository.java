package com.tplink.libtapocameraapi.repo;

import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CloudTerraceMoveInfo;
import com.tplink.libtapocameranetwork.net.CameraException;
import kotlin.Metadata;

/* JADX INFO: compiled from: CloudTerraceMoveRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000e\u001a\u00020\tJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/CloudTerraceMoveRepository;", "Lcom/tplink/libtapocameraapi/repo/base/CameraRepository;", "", "throwable", "Lpf0/j;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/libtapocameranetwork/model/CloudTerraceMoveInfo;", "info", "Lze0/q;", "", "U", "", "direction", ExifInterface.LONGITUDE_WEST, "isVertical", "N", "Q", "Y", "K", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CloudTerraceMoveRepository extends CameraRepository {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudTerraceMoveRepository(@NonNull TPCameraDeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean M(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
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
    public static final void R(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T(Throwable th2) {
        boolean z11 = th2 instanceof CameraException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean V(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean X(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean a0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    public final ze0.q<Boolean> K() {
        ze0.q qVarR0 = t().v7().k(t20.m.o()).R0(jf0.a.c());
        final CloudTerraceMoveRepository$correct$1 cloudTerraceMoveRepository$correct$1 = new CloudTerraceMoveRepository$correct$1(this);
        ze0.q qVarE = qVarR0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.l4
            @Override // df0.g
            public final void accept(Object obj) {
                CloudTerraceMoveRepository.L(cloudTerraceMoveRepository$correct$1, obj);
            }
        });
        final CloudTerraceMoveRepository$correct$2 cloudTerraceMoveRepository$correct$2 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.CloudTerraceMoveRepository$correct$2
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.m4
            @Override // df0.l
            public final Object apply(Object obj) {
                return CloudTerraceMoveRepository.M(cloudTerraceMoveRepository$correct$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient\n           …            .map { true }");
        return qVarI0;
    }

    public final ze0.q<Boolean> N(boolean isVertical) {
        ze0.q qVarR0 = t().c2(isVertical).k(t20.m.o()).R0(jf0.a.c());
        final CloudTerraceMoveRepository$cruise$1 cloudTerraceMoveRepository$cruise$1 = new CloudTerraceMoveRepository$cruise$1(this);
        ze0.q qVarE = qVarR0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.f4
            @Override // df0.g
            public final void accept(Object obj) {
                CloudTerraceMoveRepository.O(cloudTerraceMoveRepository$cruise$1, obj);
            }
        });
        final CloudTerraceMoveRepository$cruise$2 cloudTerraceMoveRepository$cruise$2 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.CloudTerraceMoveRepository$cruise$2
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.g4
            @Override // df0.l
            public final Object apply(Object obj) {
                return CloudTerraceMoveRepository.P(cloudTerraceMoveRepository$cruise$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient\n           …            .map { true }");
        return qVarI0;
    }

    public final ze0.q<Boolean> Q() {
        ze0.q qVarR0 = t().d2().k(t20.m.o()).R0(jf0.a.c());
        final CloudTerraceMoveRepository$cruiseStop$1 cloudTerraceMoveRepository$cruiseStop$1 = new CloudTerraceMoveRepository$cruiseStop$1(this);
        ze0.q qVarE = qVarR0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.d4
            @Override // df0.g
            public final void accept(Object obj) {
                CloudTerraceMoveRepository.R(cloudTerraceMoveRepository$cruiseStop$1, obj);
            }
        });
        final CloudTerraceMoveRepository$cruiseStop$2 cloudTerraceMoveRepository$cruiseStop$2 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.CloudTerraceMoveRepository$cruiseStop$2
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.e4
            @Override // df0.l
            public final Object apply(Object obj) {
                return CloudTerraceMoveRepository.S(cloudTerraceMoveRepository$cruiseStop$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient\n           …            .map { true }");
        return qVarI0;
    }

    public final ze0.q<Boolean> U(CloudTerraceMoveInfo info) {
        kotlin.jvm.internal.j.h(info, "info");
        ze0.q qVarR0 = t().e2(info).k(t20.m.o()).R0(jf0.a.c());
        final CloudTerraceMoveRepository$move$1 cloudTerraceMoveRepository$move$1 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.CloudTerraceMoveRepository$move$1
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarR0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.k4
            @Override // df0.l
            public final Object apply(Object obj) {
                return CloudTerraceMoveRepository.V(cloudTerraceMoveRepository$move$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient\n           …            .map { true }");
        return qVarI0;
    }

    public final ze0.q<Boolean> W(String direction) {
        kotlin.jvm.internal.j.h(direction, "direction");
        ze0.q qVarR0 = t().f2(direction).k(t20.m.o()).R0(jf0.a.c());
        final CloudTerraceMoveRepository$moveStep$1 cloudTerraceMoveRepository$moveStep$1 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.CloudTerraceMoveRepository$moveStep$1
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarR0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.h4
            @Override // df0.l
            public final Object apply(Object obj) {
                return CloudTerraceMoveRepository.X(cloudTerraceMoveRepository$moveStep$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient\n           …            .map { true }");
        return qVarI0;
    }

    public final ze0.q<Boolean> Y() {
        ze0.q qVarR0 = t().h9().k(t20.m.o()).R0(jf0.a.c());
        final CloudTerraceMoveRepository$stopMove$1 cloudTerraceMoveRepository$stopMove$1 = new CloudTerraceMoveRepository$stopMove$1(this);
        ze0.q qVarE = qVarR0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.i4
            @Override // df0.g
            public final void accept(Object obj) {
                CloudTerraceMoveRepository.Z(cloudTerraceMoveRepository$stopMove$1, obj);
            }
        });
        final CloudTerraceMoveRepository$stopMove$2 cloudTerraceMoveRepository$stopMove$2 = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.CloudTerraceMoveRepository$stopMove$2
            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.j4
            @Override // df0.l
            public final Object apply(Object obj) {
                return CloudTerraceMoveRepository.a0(cloudTerraceMoveRepository$stopMove$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient\n           …            .map { true }");
        return qVarI0;
    }
}
