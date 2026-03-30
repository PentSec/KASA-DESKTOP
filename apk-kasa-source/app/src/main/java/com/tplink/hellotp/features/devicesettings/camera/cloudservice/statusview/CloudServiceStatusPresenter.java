package com.tplink.hellotp.features.devicesettings.camera.cloudservice.statusview;

import com.tplink.hellotp.ui.mvp.e;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: CloudServiceStatusPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/statusview/CloudServiceStatusPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/statusview/b;", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/statusview/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "R", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/domain/cameracloudservice/a;", "d", "Lcom/tplink/hellotp/domain/cameracloudservice/a;", "queryCameraCloudServiceInteractor", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/domain/cameracloudservice/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CloudServiceStatusPresenter extends e<b> implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.cameracloudservice.a queryCameraCloudServiceInteractor;

    public CloudServiceStatusPresenter(zd0.a appConfig, com.tplink.hellotp.domain.cameracloudservice.a queryCameraCloudServiceInteractor) {
        j.h(appConfig, "appConfig");
        j.h(queryCameraCloudServiceInteractor, "queryCameraCloudServiceInteractor");
        this.appConfig = appConfig;
        this.queryCameraCloudServiceInteractor = queryCameraCloudServiceInteractor;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cloudservice.statusview.a
    public void R(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new CloudServiceStatusPresenter$queryCloudServiceSetting$1(this, deviceContext, null), 3, null);
    }
}
