package com.tplink.hellotp.features.device.detail.camera.cvr;

import android.view.TextureView;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: CVRStreamContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&J\b\u0010\u000e\u001a\u00020\tH&J\b\u0010\u0010\u001a\u00020\u000fH&¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/d;", "Lza/e;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/e;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Landroid/view/TextureView;", "textureView", "", "startTimestamp", "Lpf0/j;", "v8", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/CVRPlaybackControl;", "playbackControl", "o5", "h3", "", "T1", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface d extends za.e<e> {
    boolean T1();

    void h3();

    void o5(CVRPlaybackControl cVRPlaybackControl);

    void v8(DeviceContext deviceContext, TextureView textureView, long j11);
}
