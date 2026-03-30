package com.tplink.libtapocameraapi.repo;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.LensMaskInfo;
import com.tplink.libtapocameranetwork.net.CameraException;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import kotlin.Metadata;

/* JADX INFO: compiled from: LensMaskRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 !2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007J!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\fJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00168\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006#"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/LensMaskRepository;", "Lcom/tplink/libtapocameraapi/repo/base/CameraRepository;", "", "throwable", "Lpf0/j;", "a0", "", "fromNetwork", "Lze0/q;", "d0", PreviewAudio.AUDIO_ENABLE, "N", "(Ljava/lang/Boolean;)Lze0/q;", ExifInterface.GPS_DIRECTION_TRUE, "isLenMask", "h0", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "b", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "Z", "()Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "cameraDeviceContext", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "c0", "()Landroidx/lifecycle/MutableLiveData;", "isMaskedLiveData", "d", "b0", "isMaskRequestingLiveData", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "e", "a", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LensMaskRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TPCameraDeviceContext cameraDeviceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isMaskedLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isMaskRequestingLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LensMaskRepository(TPCameraDeviceContext cameraDeviceContext) {
        super(cameraDeviceContext);
        kotlin.jvm.internal.j.h(cameraDeviceContext, "cameraDeviceContext");
        this.cameraDeviceContext = cameraDeviceContext;
        this.isMaskedLiveData = new MutableLiveData<>();
        this.isMaskRequestingLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean O(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(LensMaskRepository this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isMaskRequestingLiveData.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(LensMaskRepository this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isMaskRequestingLiveData.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean X(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(Throwable th2) {
        boolean z11 = th2 instanceof CameraException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean e0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ze0.q<java.lang.Boolean> N(java.lang.Boolean r5) {
        /*
            r4 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.j.c(r5, r0)
            java.lang.String r2 = "on"
            if (r1 == 0) goto Lb
            goto L26
        Lb:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r1 = kotlin.jvm.internal.j.c(r5, r1)
            java.lang.String r3 = "off"
            if (r1 == 0) goto L17
        L15:
            r2 = r3
            goto L26
        L17:
            if (r5 != 0) goto L8f
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r4.isMaskedLiveData
            java.lang.Object r5 = r5.getValue()
            boolean r5 = kotlin.jvm.internal.j.c(r5, r0)
            if (r5 == 0) goto L26
            goto L15
        L26:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r4.isMaskedLiveData
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            m20.e8 r0 = r4.t()
            com.tplink.libtapocameranetwork.model.LensMaskInfo r1 = new com.tplink.libtapocameranetwork.model.LensMaskInfo
            r1.<init>(r2)
            ze0.q r0 = r0.l8(r1)
            ze0.u r1 = t20.m.o()
            ze0.q r0 = r0.k(r1)
            ze0.w r1 = jf0.a.c()
            ze0.q r0 = r0.R0(r1)
            com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$1 r1 = new yf0.l<java.lang.Boolean, java.lang.Boolean>() { // from class: com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$1
                static {
                    /*
                        com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$1 r0 = new com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$1) com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$1.INSTANCE com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$1.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$1.<init>():void");
                }

                @Override // yf0.l
                public final java.lang.Boolean invoke(java.lang.Boolean r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.j.h(r2, r0)
                        java.lang.Boolean r2 = java.lang.Boolean.TRUE
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$1.invoke(java.lang.Boolean):java.lang.Boolean");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ java.lang.Boolean invoke(java.lang.Boolean r1) {
                    /*
                        r0 = this;
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        java.lang.Boolean r1 = r0.invoke(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$1.invoke(java.lang.Object):java.lang.Object");
                }
            }
            com.tplink.libtapocameraapi.repo.z7 r2 = new com.tplink.libtapocameraapi.repo.z7
            r2.<init>()
            ze0.q r0 = r0.i0(r2)
            com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$2 r1 = new com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$2
            r1.<init>()
            com.tplink.libtapocameraapi.repo.a8 r5 = new com.tplink.libtapocameraapi.repo.a8
            r5.<init>()
            ze0.q r5 = r0.G(r5)
            com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$3 r0 = new com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$3
            r0.<init>(r4)
            com.tplink.libtapocameraapi.repo.p7 r1 = new com.tplink.libtapocameraapi.repo.p7
            r1.<init>()
            ze0.q r5 = r5.E(r1)
            com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$4 r0 = new com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskState$4
            r0.<init>()
            com.tplink.libtapocameraapi.repo.q7 r1 = new com.tplink.libtapocameraapi.repo.q7
            r1.<init>()
            ze0.q r5 = r5.H(r1)
            com.tplink.libtapocameraapi.repo.r7 r0 = new com.tplink.libtapocameraapi.repo.r7
            r0.<init>()
            ze0.q r5 = r5.A(r0)
            java.lang.String r0 = "@JvmOverloads\n    fun al….postValue(false) }\n    }"
            kotlin.jvm.internal.j.g(r5, r0)
            return r5
        L8f:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.LensMaskRepository.N(java.lang.Boolean):ze0.q");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ze0.q<java.lang.Boolean> T(java.lang.Boolean r5) {
        /*
            r4 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.j.c(r5, r0)
            java.lang.String r2 = "on"
            if (r1 == 0) goto Lb
            goto L26
        Lb:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r1 = kotlin.jvm.internal.j.c(r5, r1)
            java.lang.String r3 = "off"
            if (r1 == 0) goto L17
        L15:
            r2 = r3
            goto L26
        L17:
            if (r5 != 0) goto L8f
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r4.isMaskedLiveData
            java.lang.Object r5 = r5.getValue()
            boolean r5 = kotlin.jvm.internal.j.c(r5, r0)
            if (r5 == 0) goto L26
            goto L15
        L26:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5 = r4.isMaskedLiveData
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            m20.e8 r0 = r4.t()
            com.tplink.libtapocameranetwork.model.LensMaskInfo r1 = new com.tplink.libtapocameranetwork.model.LensMaskInfo
            r1.<init>(r2)
            ze0.q r0 = r0.m8(r1)
            ze0.u r1 = t20.m.o()
            ze0.q r0 = r0.k(r1)
            ze0.w r1 = jf0.a.c()
            ze0.q r0 = r0.R0(r1)
            com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$1 r1 = new yf0.l<java.lang.Boolean, java.lang.Boolean>() { // from class: com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$1
                static {
                    /*
                        com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$1 r0 = new com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$1) com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$1.INSTANCE com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$1.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$1.<init>():void");
                }

                @Override // yf0.l
                public final java.lang.Boolean invoke(java.lang.Boolean r2) {
                    /*
                        r1 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.j.h(r2, r0)
                        java.lang.Boolean r2 = java.lang.Boolean.TRUE
                        return r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$1.invoke(java.lang.Boolean):java.lang.Boolean");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ java.lang.Boolean invoke(java.lang.Boolean r1) {
                    /*
                        r0 = this;
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        java.lang.Boolean r1 = r0.invoke(r1)
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$1.invoke(java.lang.Object):java.lang.Object");
                }
            }
            com.tplink.libtapocameraapi.repo.u7 r2 = new com.tplink.libtapocameraapi.repo.u7
            r2.<init>()
            ze0.q r0 = r0.i0(r2)
            com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$2 r1 = new com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$2
            r1.<init>()
            com.tplink.libtapocameraapi.repo.v7 r5 = new com.tplink.libtapocameraapi.repo.v7
            r5.<init>()
            ze0.q r5 = r0.G(r5)
            com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$3 r0 = new com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$3
            r0.<init>(r4)
            com.tplink.libtapocameraapi.repo.w7 r1 = new com.tplink.libtapocameraapi.repo.w7
            r1.<init>()
            ze0.q r5 = r5.E(r1)
            com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$4 r0 = new com.tplink.libtapocameraapi.repo.LensMaskRepository$alterMaskStateDeprecated$4
            r0.<init>()
            com.tplink.libtapocameraapi.repo.x7 r1 = new com.tplink.libtapocameraapi.repo.x7
            r1.<init>()
            ze0.q r5 = r5.H(r1)
            com.tplink.libtapocameraapi.repo.y7 r0 = new com.tplink.libtapocameraapi.repo.y7
            r0.<init>()
            ze0.q r5 = r5.A(r0)
            java.lang.String r0 = "fun alterMaskStateDeprec….postValue(false) }\n    }"
            kotlin.jvm.internal.j.g(r5, r0)
            return r5
        L8f:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.LensMaskRepository.T(java.lang.Boolean):ze0.q");
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final TPCameraDeviceContext getCameraDeviceContext() {
        return this.cameraDeviceContext;
    }

    public final MutableLiveData<Boolean> b0() {
        return this.isMaskRequestingLiveData;
    }

    public final MutableLiveData<Boolean> c0() {
        return this.isMaskedLiveData;
    }

    public final ze0.q<Boolean> d0(boolean fromNetwork) {
        if (!fromNetwork && this.isMaskedLiveData.getValue() != null) {
            ze0.q<Boolean> qVarH0 = ze0.q.h0(this.isMaskedLiveData.getValue());
            kotlin.jvm.internal.j.g(qVarH0, "just(isMaskedLiveData.value)");
            return qVarH0;
        }
        ze0.q qVarR0 = t().s3().k(t20.m.i()).R0(jf0.a.c());
        final LensMaskRepository$loadConfig$1 lensMaskRepository$loadConfig$1 = new yf0.l<LensMaskInfo, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.LensMaskRepository$loadConfig$1
            @Override // yf0.l
            public final Boolean invoke(LensMaskInfo it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(kotlin.jvm.internal.j.c(it.getEnabled(), "on"));
            }
        };
        ze0.q qVarI0 = qVarR0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.o7
            @Override // df0.l
            public final Object apply(Object obj) {
                return LensMaskRepository.e0(lensMaskRepository$loadConfig$1, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.LensMaskRepository$loadConfig$2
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
                this.this$0.c0().postValue(bool);
            }
        };
        ze0.q qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.s7
            @Override // df0.g
            public final void accept(Object obj) {
                LensMaskRepository.f0(lVar, obj);
            }
        });
        final LensMaskRepository$loadConfig$3 lensMaskRepository$loadConfig$3 = new LensMaskRepository$loadConfig$3(this);
        ze0.q<Boolean> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.t7
            @Override // df0.g
            public final void accept(Object obj) {
                LensMaskRepository.g0(lensMaskRepository$loadConfig$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "@JvmOverloads\n    fun lo…e) //本地已经保有状态，可直接返回\n    }");
        return qVarE;
    }

    public final void h0(boolean z11) {
        this.isMaskedLiveData.postValue(Boolean.valueOf(z11));
    }
}
