package com.tplink.iot.Utils;

import android.text.TextUtils;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.PreFlag;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: RelayRefactorUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0007R&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u0012\u0004\b\u000e\u0010\u000fR&\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u000b8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\n\u0010\r\u0012\u0004\b\u0011\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/Utils/p0;", "", "", "childDeviceIdMD5", "Lpf0/j;", "a", "deviceIdMD5", "", "b", "subDeviceIdMD5", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/tplink/libtapocameranetwork/model/PreFlag;", "Ljava/util/concurrent/ConcurrentHashMap;", "getPreRelayFlagMap$annotations", "()V", "preRelayFlagMap", "getPreWakeupFlagMap$annotations", "preWakeupFlagMap", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p0 f23552a = new p0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final ConcurrentHashMap<String, PreFlag> preRelayFlagMap = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final ConcurrentHashMap<String, Boolean> preWakeupFlagMap = new ConcurrentHashMap<>();

    private p0() {
    }

    public static final void a(String str) {
        ze0.q<Boolean> qVarL1;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        kotlin.jvm.internal.j.e(str);
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        if (cameraDevice != null && cameraDevice.isSubDevice() && cameraDevice.isOnline()) {
            if (b(str)) {
                LiveMediaAPI.createLiveRelayPreConnection(str);
            }
            if (!c(str) || (qVarL1 = ((CameraHubSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(cameraDevice.getParentDeviceIDMD5(), CameraHubSettingRepository.class)).l1(kotlin.collections.q.d(cameraDevice.getDeviceId()))) == null) {
                return;
            }
            qVarL1.L0();
        }
    }

    public static final boolean b(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return false;
        }
        kotlin.jvm.internal.j.e(deviceIdMD5);
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(deviceIdMD5).getCameraDevice();
        return (cameraDevice == null || cameraDevice.getCameraComponent() == null || !cameraDevice.getCameraComponent().isSupportBatCamPreRelay()) ? false : true;
    }

    public static final boolean c(String subDeviceIdMD5) {
        ALCameraDevice cameraDevice;
        if (TextUtils.isEmpty(subDeviceIdMD5)) {
            return false;
        }
        kotlin.jvm.internal.j.e(subDeviceIdMD5);
        ALCameraDevice cameraDevice2 = TPIoTClientManager.Y0(subDeviceIdMD5).getCameraDevice();
        if (cameraDevice2 == null || !cameraDevice2.isSubDevice()) {
            return false;
        }
        String parentDeviceIDMD5 = cameraDevice2.getParentDeviceIDMD5();
        return (TextUtils.isEmpty(parentDeviceIDMD5) || (cameraDevice = TPIoTClientManager.Y0(parentDeviceIDMD5).getCameraDevice()) == null || !cameraDevice.isCameraHub() || cameraDevice.getCameraComponent() == null || !cameraDevice.getCameraComponent().isSupportPreWakeUp()) ? false : true;
    }
}
