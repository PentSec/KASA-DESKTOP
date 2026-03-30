package ya;

import android.view.TextureView;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import za.e;

/* JADX INFO: compiled from: LiveStreamContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a extends e<Object> {
    void J1(boolean z11);

    void S1(DeviceContext deviceContext, TextureView textureView, StreamType streamType);

    void f2(DeviceContext deviceContext, TextureView textureView);
}
