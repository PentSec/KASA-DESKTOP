package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.LiveViewConfig;

/* JADX INFO: loaded from: classes6.dex */
public class LiveViewSettingRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f66073b;

    public LiveViewSettingRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66073b = tPCameraDeviceContext.getDeviceIdMD5();
    }

    public ze0.q<LiveViewConfig> z(CameraComponent cameraComponent) {
        return t().k7(cameraComponent).k(t20.m.i()).R0(jf0.a.c()).E(new bb.d()).o0(bf0.a.a());
    }
}
