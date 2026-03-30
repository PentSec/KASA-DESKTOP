package ji;

import android.view.TextureView;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import kotlin.Metadata;

/* JADX INFO: compiled from: LiveStreamMediaBlob.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B=\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lji/n;", "Lji/a;", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "Lpf0/j;", "d", "", "mute", "z", "v", "Z", "isAudioMutedManually", "Lcom/tplinkra/camera/network/TPStreamingContext;", "tpStreamingContext", "Lcom/tplinkra/iot/IOTContext;", "iotContext", "Landroid/view/TextureView;", "textureView", "Lji/q;", "mediaRendererListener", "Lzd0/a;", "appConfig", "Lcom/tplinkra/iot/devices/camera/impl/StreamType;", "streamType", "<init>", "(Lcom/tplinkra/camera/network/TPStreamingContext;Lcom/tplinkra/iot/IOTContext;Landroid/view/TextureView;Lji/q;Lzd0/a;Lcom/tplinkra/iot/devices/camera/impl/StreamType;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class n extends a {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean isAudioMutedManually;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(TPStreamingContext tpStreamingContext, IOTContext iotContext, TextureView textureView, q qVar, zd0.a appConfig, StreamType streamType) {
        super(tpStreamingContext, iotContext, textureView, qVar, appConfig, streamType);
        kotlin.jvm.internal.j.h(tpStreamingContext, "tpStreamingContext");
        kotlin.jvm.internal.j.h(iotContext, "iotContext");
        kotlin.jvm.internal.j.h(textureView, "textureView");
        kotlin.jvm.internal.j.h(appConfig, "appConfig");
    }

    @Override // ji.a, com.tplinkra.camera.network.MediaCollector
    public void d(MediaData mediaData) {
        d audioPlayer;
        if (mediaData == null) {
            return;
        }
        if (mediaData.getStreamType() == StreamType.VIDEO) {
            s videoPlayer = getVideoPlayer();
            if (videoPlayer != null) {
                videoPlayer.k(mediaData);
            }
        } else if (mediaData.getStreamType() == StreamType.AUDIO && (audioPlayer = getAudioPlayer()) != null) {
            audioPlayer.k(mediaData);
            if ((!mediaData.isTwoWayAudioActive() || (getIotContext().getDeviceContext().getDeviceNewFeature() != null && getIotContext().getDeviceContext().getDeviceNewFeature().getSupportFullDuplexAudio().booleanValue())) && getVideoStartDecoding()) {
                audioPlayer.u(this.isAudioMutedManually);
            } else {
                audioPlayer.u(true);
            }
        }
        super.d(mediaData);
    }

    public final void z(boolean z11) {
        this.isAudioMutedManually = z11;
    }
}
