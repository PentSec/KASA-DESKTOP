package com.tplink.libtapocameraapi.repo.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.Account;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.b;
import df0.l;
import m20.e8;
import qb0.a;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public class CameraBaseRepository extends b<TPCameraDeviceContext> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private e8 f66222a;

    public CameraBaseRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        e8 e8VarX0 = this.mClientManager.X0(tPCameraDeviceContext.getDeviceIdMD5());
        this.f66222a = e8VarX0;
        if (e8VarX0 == null) {
            this.f66222a = new e8(tPCameraDeviceContext);
        }
        if (tPCameraDeviceContext.isSubDevice()) {
            y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ e8 w(String str) throws Exception {
        return this.f66222a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ e8 x(String str) throws Exception {
        return this.f66222a;
    }

    private void y() {
        String parentDeviceIDMD5 = ((TPCameraDeviceContext) this.mThingContext).getCameraDevice() != null ? ((TPCameraDeviceContext) this.mThingContext).getCameraDevice().getParentDeviceIDMD5() : "";
        if (TextUtils.isEmpty(parentDeviceIDMD5)) {
            this.f66222a.D8(null);
        } else {
            this.f66222a.D8(this.mClientManager.X0(parentDeviceIDMD5));
        }
    }

    @NonNull
    public e8 t() {
        String deviceIdMD5 = ((TPCameraDeviceContext) this.mThingContext).getDeviceIdMD5();
        if (!TextUtils.isEmpty(deviceIdMD5)) {
            e8 e8VarX0 = this.mClientManager.X0(deviceIdMD5);
            if (e8VarX0 == null || this.f66222a == e8VarX0) {
                a.d("CameraClientDifferent", "Camera Client is same with pool. " + ((TPCameraDeviceContext) this.mThingContext).getDeviceId());
            } else {
                this.f66222a = e8VarX0;
                a.f("CameraClientDifferent", "Camera Client is different from pool. " + ((TPCameraDeviceContext) this.mThingContext).getDeviceId());
            }
        }
        if (this.f66222a.y4()) {
            y();
        }
        return this.f66222a;
    }

    public q<e8> u(TPCameraDeviceContext tPCameraDeviceContext) {
        e8 e8Var = new e8();
        this.f66222a = e8Var;
        e8Var.p9(tPCameraDeviceContext);
        return this.f66222a.m7(null).R0(jf0.a.c()).i0(new l() { // from class: j20.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f79734a.w((String) obj);
            }
        });
    }

    public q<e8> v(TPCameraDeviceContext tPCameraDeviceContext, Account account) {
        e8 e8Var = new e8();
        this.f66222a = e8Var;
        e8Var.p9(tPCameraDeviceContext);
        return this.f66222a.m7(account).R0(jf0.a.c()).i0(new l() { // from class: j20.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f79733a.x((String) obj);
            }
        });
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void loadCacheData() {
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
    }
}
