package iz;

import androidx.databinding.BindingAdapter;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: compiled from: VideoSurfaceViewLayoutBindingAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
public class j0 {
    @BindingAdapter({"deviceIdMD5"})
    public static void a(VideoSurfaceViewLayout videoSurfaceViewLayout, String str) {
        videoSurfaceViewLayout.setDeviceIdMD5(str);
    }

    @BindingAdapter({"fullScreen"})
    public static void b(VideoSurfaceViewLayout videoSurfaceViewLayout, boolean z11) {
        videoSurfaceViewLayout.setFullScreen(z11);
    }

    @BindingAdapter({"highQuality"})
    public static void c(VideoSurfaceViewLayout videoSurfaceViewLayout, boolean z11) {
        videoSurfaceViewLayout.setIsHQ(z11);
    }

    @BindingAdapter({"isFocused"})
    public static void d(VideoSurfaceViewLayout videoSurfaceViewLayout, boolean z11) {
        videoSurfaceViewLayout.setIsFocused(z11);
    }

    @BindingAdapter({"rearrangeMode"})
    public static void e(VideoSurfaceViewLayout videoSurfaceViewLayout, boolean z11) {
        videoSurfaceViewLayout.T0(z11);
    }

    @BindingAdapter({"relayEventSubject"})
    public static void f(VideoSurfaceViewLayout videoSurfaceViewLayout, PublishSubject<Integer> publishSubject) {
        videoSurfaceViewLayout.setRelayEventSubject(publishSubject);
    }

    @BindingAdapter({"resolutionEventSubject"})
    public static void g(VideoSurfaceViewLayout videoSurfaceViewLayout, PublishSubject<String> publishSubject) {
        videoSurfaceViewLayout.setResolutionEventSubject(publishSubject);
    }

    @BindingAdapter({"videoResolution"})
    public static void h(VideoSurfaceViewLayout videoSurfaceViewLayout, String str) {
        videoSurfaceViewLayout.setVideoResolution(str);
    }

    @BindingAdapter({"viewChangeEventSubject"})
    public static void i(VideoSurfaceViewLayout videoSurfaceViewLayout, PublishSubject<String> publishSubject) {
        videoSurfaceViewLayout.setViewChangeEventSubject(publishSubject);
    }
}
