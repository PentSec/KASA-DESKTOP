package com.tplink.hellotp.features.devicesettings.camera.cvrsettings.statusview;

import com.tplink.hellotp.ui.mvp.e;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: CVRSettingStatusPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/statusview/CVRSettingStatusPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/statusview/b;", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/statusview/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "s3", "Lcom/tplink/hellotp/data/cvr/cvrstatus/a;", "c", "Lcom/tplink/hellotp/data/cvr/cvrstatus/a;", "cameraCVRStatusRepository", "<init>", "(Lcom/tplink/hellotp/data/cvr/cvrstatus/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVRSettingStatusPresenter extends e<b> implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.cvr.cvrstatus.a cameraCVRStatusRepository;

    public CVRSettingStatusPresenter(com.tplink.hellotp.data.cvr.cvrstatus.a cameraCVRStatusRepository) {
        j.h(cameraCVRStatusRepository, "cameraCVRStatusRepository");
        this.cameraCVRStatusRepository = cameraCVRStatusRepository;
        cameraCVRStatusRepository.c(this);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cvrsettings.statusview.a
    public void s3(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new CVRSettingStatusPresenter$queryCVRSetting$1(this, deviceContext, null), 3, null);
    }
}
