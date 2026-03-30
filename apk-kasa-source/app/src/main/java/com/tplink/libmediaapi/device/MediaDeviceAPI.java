package com.tplink.libmediaapi.device;

import android.annotation.SuppressLint;
import com.tplink.libmediaapi.device.apibean.MediaDevice;
import com.tplink.libmediaapi.device.apicallback.MediaDeviceListCallBack;
import com.tplink.libmediaapi.device.repo.MediaDeviceListRepository;
import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpappcommonmedia.cloud.e;
import df0.g;
import java.util.ArrayList;
import java.util.List;
import l40.a;

/* JADX INFO: loaded from: classes6.dex */
public class MediaDeviceAPI {
    @SuppressLint({"CheckResult"})
    public static void refreshDeviceList(List<MediaDevice> deviceList, final MediaDeviceListCallBack callBack) {
        ArrayList arrayList = new ArrayList();
        if (deviceList != null) {
            for (MediaDevice mediaDevice : deviceList) {
                if (mediaDevice != null) {
                    TPMediaDevice tPMediaDevice = new TPMediaDevice();
                    tPMediaDevice.setDeviceId(mediaDevice.getDeviceId());
                    tPMediaDevice.setDeviceLocal(mediaDevice.isDeviceLocal());
                    tPMediaDevice.setLocalIp(mediaDevice.getLocalIp());
                    tPMediaDevice.setHttpPort(mediaDevice.getHttpPort());
                    tPMediaDevice.setDeviceMac(mediaDevice.getDeviceMac());
                    tPMediaDevice.setModel(mediaDevice.getModel());
                    tPMediaDevice.setDeviceRemoteOnline(mediaDevice.isDeviceRemoteOnline());
                    tPMediaDevice.setForceMainStream(mediaDevice.isForceMainStream());
                    tPMediaDevice.setSupportMinorStream(mediaDevice.isSupportMinorStream());
                    tPMediaDevice.setP2PAvailable(mediaDevice.isP2PAvailable());
                    tPMediaDevice.setUserRoleTypeDevice(mediaDevice.isUserRoleTypeDevice());
                    tPMediaDevice.setUserShareUsername(mediaDevice.getUserShareUsername());
                    tPMediaDevice.setUserSharePassword(mediaDevice.getUserSharePassword());
                    tPMediaDevice.setAppServerUrl(mediaDevice.getAppServerUrl());
                    tPMediaDevice.setSupportIoTCloud(mediaDevice.isSupportIoTCloud());
                    tPMediaDevice.setIotThingUrl(mediaDevice.getIotThingUrl());
                    tPMediaDevice.setSoftwareVer(mediaDevice.getSoftwareVer());
                    tPMediaDevice.setSubDevice(mediaDevice.isSubDevice());
                    tPMediaDevice.setParentDeviceId(mediaDevice.getParentDeviceId());
                    tPMediaDevice.setSupportRelayK8S(mediaDevice.isSupportRelayK8S());
                    tPMediaDevice.setRelayPreConnectionEnable(mediaDevice.isRelayPreConnectionEnable());
                    tPMediaDevice.setParentDeviceOnline(mediaDevice.isParentHubDeviceOnline());
                    arrayList.add(tPMediaDevice);
                }
            }
        }
        ((MediaDeviceListRepository) e.a(a.b(), MediaDeviceListRepository.class)).refreshDeviceList(arrayList).N0(new g<Boolean>() { // from class: com.tplink.libmediaapi.device.MediaDeviceAPI.1
            @Override // df0.g
            public void accept(Boolean aBoolean) throws Exception {
                MediaDeviceListCallBack mediaDeviceListCallBack = callBack;
                if (mediaDeviceListCallBack != null) {
                    mediaDeviceListCallBack.onResult(aBoolean);
                }
            }
        }, new g<Throwable>() { // from class: com.tplink.libmediaapi.device.MediaDeviceAPI.2
            @Override // df0.g
            public void accept(Throwable throwable) throws Exception {
                MediaDeviceListCallBack mediaDeviceListCallBack = callBack;
                if (mediaDeviceListCallBack != null) {
                    mediaDeviceListCallBack.onError(null);
                }
            }
        });
    }
}
