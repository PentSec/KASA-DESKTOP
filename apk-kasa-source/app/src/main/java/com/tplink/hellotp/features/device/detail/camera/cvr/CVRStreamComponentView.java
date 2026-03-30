package com.tplink.hellotp.features.device.detail.camera.cvr;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import com.tplink.hellotp.features.device.camera.livestream.base.AbstractStreamComponentView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.ZoomLayout;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.MediaDataFormat;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import java.text.DateFormat;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: CVRStreamComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 o2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001pB\u0013\b\u0016\u0012\b\u0010g\u001a\u0004\u0018\u00010f¢\u0006\u0004\bh\u0010iB\u001d\b\u0016\u0012\b\u0010g\u001a\u0004\u0018\u00010f\u0012\b\u0010k\u001a\u0004\u0018\u00010j¢\u0006\u0004\bh\u0010lB%\b\u0016\u0012\b\u0010g\u001a\u0004\u0018\u00010f\u0012\b\u0010k\u001a\u0004\u0018\u00010j\u0012\u0006\u0010m\u001a\u00020\u0015¢\u0006\u0004\bh\u0010nJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u0016\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\tJ\u0006\u0010\u0014\u001a\u00020\rJ\u0006\u0010\u0016\u001a\u00020\u0015J\b\u0010\u0017\u001a\u00020\u0006H\u0014J(\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0015H\u0014J\b\u0010\u001d\u001a\u00020\u0006H\u0014J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\"\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\tH\u0016J\u0006\u0010%\u001a\u00020\u0006J\u000e\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&J\b\u0010)\u001a\u00020\u0006H\u0016J\u0012\u0010*\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&H\u0016J\n\u0010,\u001a\u0004\u0018\u00010+H\u0014J\u0012\u0010.\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010+H\u0014R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00106\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00105R\u0016\u00108\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u001c\u0010C\u001a\n @*\u0004\u0018\u00010?0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082D¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020D8\u0002X\u0082D¢\u0006\u0006\n\u0004\bH\u0010FR\u0018\u0010L\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0017\u0010W\u001a\u00020S8\u0006¢\u0006\f\n\u0004\b%\u0010T\u001a\u0004\bU\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u00101R$\u0010a\u001a\u0004\u0018\u00010Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006q"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/CVRStreamComponentView;", "Lcom/tplink/hellotp/features/device/camera/livestream/base/AbstractStreamComponentView;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/e;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/d;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/CVRPlaybackControl;", "playbackControl", "Lpf0/j;", "N", "i0", "", "second", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "Y", "O", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "cvrStartTime", "e0", "a0", "", ExifInterface.LATITUDE_SOUTH, "onFinishInflate", "w", "h", "oldw", "oldh", "onSizeChanged", "onAttachedToWindow", "Qd", "y9", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "timeMs", "d1", "P", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "n0", "yf", "ka", "Landroid/os/Parcelable;", "onSaveInstanceState", DefaultStatesBean.KEY_STATE, "onRestoreInstanceState", "Landroid/view/View;", "s", "Landroid/view/View;", "playPauseButton", "v", "playbackControlOverlay", "Z", "isPausing", "x", "isSeeking", "Landroid/widget/TextView;", "y", "Landroid/widget/TextView;", "timestampView", "z", "recordTimeView", "Ljava/text/DateFormat;", "kotlin.jvm.PlatformType", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/text/DateFormat;", "timeFormat", "", "B", "F", "timestampNormalScale", "H", "timestampExpandedScale", "I", "Ljava/lang/Float;", "timeStampStartY", "L", "viewMidY", "Ljava/util/concurrent/atomic/AtomicBoolean;", "M", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isTimestampExpanded", "Lcn/n;", "Lcn/n;", "getRateLimiter", "()Lcn/n;", "rateLimiter", "Q", "cvrEmptyView", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/c;", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/hellotp/features/device/detail/camera/cvr/c;", "getCvrStreamComponentViewListener", "()Lcom/tplink/hellotp/features/device/detail/camera/cvr/c;", "setCvrStreamComponentViewListener", "(Lcom/tplink/hellotp/features/device/detail/camera/cvr/c;)V", "cvrStreamComponentViewListener", "Ljava/lang/Runnable;", "p0", "Ljava/lang/Runnable;", "hidePlaybackControlRunnable", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "i1", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVRStreamComponentView extends AbstractStreamComponentView<e, d> implements e {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final DateFormat timeFormat;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final float timestampNormalScale;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final float timestampExpandedScale;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private Float timeStampStartY;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private Float viewMidY;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private AtomicBoolean isTimestampExpanded;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final cn.n rateLimiter;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private View cvrEmptyView;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private c cvrStreamComponentViewListener;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public Map<Integer, View> f12872b1 = new LinkedHashMap();

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final Runnable hidePlaybackControlRunnable;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private View playPauseButton;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private View playbackControlOverlay;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean isPausing;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isSeeking;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private TextView timestampView;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private TextView recordTimeView;

    public CVRStreamComponentView(Context context) {
        super(context);
        this.timeFormat = DateFormat.getTimeInstance(2);
        this.timestampNormalScale = 1.0f;
        this.timestampExpandedScale = 2.5f;
        this.timeStampStartY = Float.valueOf(getResources().getDimension(u7.g.cvr_timestamp_top_margin));
        this.viewMidY = Float.valueOf(getResources().getDimension(u7.g.cvr_timestamp_mid_margin));
        this.isTimestampExpanded = new AtomicBoolean(false);
        this.rateLimiter = new cn.n(1.0d, 100.0d);
        this.hidePlaybackControlRunnable = new Runnable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.a
            @Override // java.lang.Runnable
            public final void run() {
                CVRStreamComponentView.W(this.f12959a);
            }
        };
        this.f12622p = StreamType.VIDEO_ON_DEMAND;
    }

    private final void N(CVRPlaybackControl cVRPlaybackControl) {
        d dVar = (d) getPresenter();
        if (dVar != null) {
            dVar.o5(cVRPlaybackControl);
        }
    }

    private final String V(long second) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        long j11 = 60;
        int i11 = (int) (second % j11);
        if (i11 < 10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('0');
            sb2.append(i11);
            strValueOf = sb2.toString();
        } else {
            strValueOf = String.valueOf(i11);
        }
        int i12 = (int) ((second / j11) % j11);
        if (i12 < 10) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append('0');
            sb3.append(i12);
            strValueOf2 = sb3.toString();
        } else {
            strValueOf2 = String.valueOf(i12);
        }
        int i13 = (int) (second / ((long) 3600));
        if (i13 < 10) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append('0');
            sb4.append(i13);
            strValueOf3 = sb4.toString();
        } else {
            strValueOf3 = String.valueOf(i13);
        }
        return strValueOf3 + ':' + strValueOf2 + ':' + strValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(CVRStreamComponentView this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        View view = this$0.playbackControlOverlay;
        if (view == null) {
            kotlin.jvm.internal.j.y("playbackControlOverlay");
            view = null;
        }
        view.setVisibility(8);
    }

    private final boolean Y() {
        View view = this.cvrEmptyView;
        return view != null && view.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(CVRStreamComponentView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.N(this$0.isPausing ? CVRPlaybackControl.RESUME : CVRPlaybackControl.PAUSE);
    }

    private final void i0(CVRPlaybackControl cVRPlaybackControl) {
        this.isPausing = cVRPlaybackControl == CVRPlaybackControl.PAUSE;
        View view = this.playPauseButton;
        if (view == null) {
            kotlin.jvm.internal.j.y("playPauseButton");
            view = null;
        }
        view.setActivated(this.isPausing);
    }

    public View M(int i11) {
        Map<Integer, View> map = this.f12872b1;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public d td() {
        Lifecycle lifecycle;
        s8.a aVar;
        UserContext userContextO = td0.c.o(zd0.a.s(getContext()));
        if (getContext() instanceof AppCompatActivity) {
            Context context = getContext();
            kotlin.jvm.internal.j.f(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            x7.i iVarU = x7.i.u();
            lifecycle = ((AppCompatActivity) context).getLifecycle();
            aVar = (s8.a) iVarU.h().get(s8.a.class);
        } else {
            lifecycle = null;
            aVar = null;
        }
        Handler handler = this.f12617f;
        Context context2 = getContext();
        StreamType streamMode = this.f12622p;
        kotlin.jvm.internal.j.g(streamMode, "streamMode");
        return new CVRStreamPresenter(userContextO, handler, context2, streamMode, lifecycle, aVar);
    }

    public final void P() {
        TextView textView = this.recordTimeView;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.e
    public void Qd(CVRPlaybackControl playbackControl) {
        kotlin.jvm.internal.j.h(playbackControl, "playbackControl");
        i0(playbackControl);
    }

    public final int S() {
        if (this.isSeeking) {
            return -1;
        }
        if (!w()) {
            return y() ? 0 : -1;
        }
        B();
        return 1;
    }

    public final boolean a0() {
        return ((d) getPresenter()).T1();
    }

    @Override // com.tplink.hellotp.features.device.camera.livestream.base.AbstractStreamComponentView, za.f
    public void d1(long j11) {
        TextView textView;
        super.d1(j11);
        TextView textView2 = this.recordTimeView;
        if ((textView2 != null && textView2.getVisibility() == 8) && (textView = this.recordTimeView) != null) {
            textView.setVisibility(0);
        }
        TextView textView3 = this.recordTimeView;
        if (textView3 == null) {
            return;
        }
        textView3.setText(V(Math.round(j11 / 1000.0d)));
    }

    public final void e0(DeviceContext deviceContext, long j11) {
        TextureView textureView;
        View view;
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        if (getPresenter() == 0 || (textureView = this.f12616e) == null) {
            return;
        }
        this.isSeeking = true;
        boolean z11 = false;
        if (textureView.getVisibility() != 0) {
            this.f12616e.setVisibility(0);
        }
        View view2 = this.cvrEmptyView;
        if (view2 != null && view2.getVisibility() == 8) {
            z11 = true;
        }
        if (!z11 && (view = this.cvrEmptyView) != null) {
            view.setVisibility(8);
        }
        d dVar = (d) getPresenter();
        TextureView liveTextureView = this.f12616e;
        kotlin.jvm.internal.j.g(liveTextureView, "liveTextureView");
        dVar.v8(deviceContext, liveTextureView, j11);
        c5(true);
    }

    public final c getCvrStreamComponentViewListener() {
        return this.cvrStreamComponentViewListener;
    }

    public final cn.n getRateLimiter() {
        return this.rateLimiter;
    }

    @Override // com.tplink.hellotp.features.device.camera.livestream.base.AbstractStreamComponentView, za.f
    public void ka(MediaData mediaData) {
        View view;
        TextureView textureView;
        super.ka(mediaData);
        if (this.isSeeking) {
            this.isSeeking = false;
        }
        if ((mediaData != null ? mediaData.getStreamType() : null) == StreamType.VIDEO) {
            TextureView textureView2 = this.f12616e;
            if ((textureView2 != null && textureView2.getVisibility() == 8) && (textureView = this.f12616e) != null) {
                textureView.setVisibility(0);
            }
            View view2 = this.cvrEmptyView;
            if ((view2 != null && view2.getVisibility() == 0) && (view = this.cvrEmptyView) != null) {
                view.setVisibility(8);
            }
            if (p()) {
                com.tplink.hellotp.util.r.a("Notification process: ", "Media Rendered");
                c5(false);
            }
        }
        if (MediaDataFormat.EVENT_END_FRAME == (mediaData != null ? mediaData.getMediaDataFormat() : null)) {
            N(CVRPlaybackControl.PAUSE);
        }
    }

    public final void n0(MediaData mediaData) {
        kotlin.jvm.internal.j.h(mediaData, "mediaData");
        TextView textView = this.timestampView;
        if (textView != null) {
            if (mediaData.getStreamNetworkType() == StreamNetworkType.LOCAL) {
                textView.setTextColor(ContextCompat.getColor(getContext(), u7.f.local_live_stream_text_color));
                return;
            }
            if (mediaData.getStreamNetworkType() == StreamNetworkType.PROXY_LOCAL) {
                textView.setTextColor(ContextCompat.getColor(getContext(), u7.f.local_live_stream_text_color));
                return;
            }
            if (mediaData.getStreamNetworkType() == StreamNetworkType.P2P) {
                textView.setTextColor(ContextCompat.getColor(getContext(), u7.f.client_icon_purple));
            } else if (mediaData.getStreamNetworkType() == StreamNetworkType.UPNP) {
                textView.setTextColor(ContextCompat.getColor(getContext(), u7.f.pinkish_red));
            } else {
                textView.setTextColor(ContextCompat.getColor(getContext(), u7.f.remote_live_stream_text_color));
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.livestream.base.AbstractStreamComponentView, com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        d dVar = (d) getPresenter();
        if (dVar != null) {
            dVar.h3();
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.livestream.base.AbstractStreamComponentView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ImageView pause_play_control_button = (ImageView) M(u7.i.pause_play_control_button);
        kotlin.jvm.internal.j.g(pause_play_control_button, "pause_play_control_button");
        this.playPauseButton = pause_play_control_button;
        ConstraintLayout cvr_playback_control = (ConstraintLayout) M(u7.i.cvr_playback_control);
        kotlin.jvm.internal.j.g(cvr_playback_control, "cvr_playback_control");
        this.playbackControlOverlay = cvr_playback_control;
        View view = this.playPauseButton;
        if (view == null) {
            kotlin.jvm.internal.j.y("playPauseButton");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CVRStreamComponentView.Z(this.f12962a, view2);
            }
        });
        this.timestampView = (TextViewPlus) M(u7.i.cvr_timestamp);
        this.recordTimeView = (TextViewPlus) M(u7.i.cvr_record_time);
        this.cvrEmptyView = (ConstraintLayout) M(u7.i.cvr_empty_view);
        ZoomLayout zoomLayout = (ZoomLayout) M(u7.i.zoom_layout);
        if (zoomLayout != null) {
            zoomLayout.u(getContext());
            zoomLayout.setChildTouchListener(this);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getBoolean("SAVED_STATE_IS_SHOWING_NO_RECORDING")) {
            yf();
        }
        super.onRestoreInstanceState(bundle.getParcelable("SAVED_STATE_SUPER_STATE"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("SAVED_STATE_SUPER_STATE", super.onSaveInstanceState());
        bundle.putBoolean("SAVED_STATE_IS_SHOWING_NO_RECORDING", Y());
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.viewMidY = Float.valueOf(i12 / 2.0f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        c cVar = this.cvrStreamComponentViewListener;
        if (cVar != null) {
            cVar.Y7(event);
        }
        if (event != null && (event.getAction() & 255) == 0 && !Y()) {
            removeCallbacks(this.hidePlaybackControlRunnable);
            View view = this.playbackControlOverlay;
            View view2 = null;
            if (view == null) {
                kotlin.jvm.internal.j.y("playbackControlOverlay");
                view = null;
            }
            if (view.getVisibility() == 0) {
                View view3 = this.playbackControlOverlay;
                if (view3 == null) {
                    kotlin.jvm.internal.j.y("playbackControlOverlay");
                } else {
                    view2 = view3;
                }
                view2.setVisibility(8);
            } else {
                View view4 = this.playbackControlOverlay;
                if (view4 == null) {
                    kotlin.jvm.internal.j.y("playbackControlOverlay");
                    view4 = null;
                }
                if (view4.getVisibility() == 8) {
                    View view5 = this.playbackControlOverlay;
                    if (view5 == null) {
                        kotlin.jvm.internal.j.y("playbackControlOverlay");
                    } else {
                        view2 = view5;
                    }
                    view2.setVisibility(0);
                    postDelayed(this.hidePlaybackControlRunnable, 3000L);
                }
            }
        }
        return super.onTouchEvent(event);
    }

    public final void setCvrStreamComponentViewListener(c cVar) {
        this.cvrStreamComponentViewListener = cVar;
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.e
    public void y9(CVRPlaybackControl playbackControl) {
        kotlin.jvm.internal.j.h(playbackControl, "playbackControl");
        i0(playbackControl);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.e
    public void yf() {
        TextureView textureView = this.f12616e;
        if (textureView != null) {
            textureView.setVisibility(8);
        }
        View view = this.cvrEmptyView;
        if (view != null) {
            view.setVisibility(0);
        }
        c5(false);
    }

    public CVRStreamComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.timeFormat = DateFormat.getTimeInstance(2);
        this.timestampNormalScale = 1.0f;
        this.timestampExpandedScale = 2.5f;
        this.timeStampStartY = Float.valueOf(getResources().getDimension(u7.g.cvr_timestamp_top_margin));
        this.viewMidY = Float.valueOf(getResources().getDimension(u7.g.cvr_timestamp_mid_margin));
        this.isTimestampExpanded = new AtomicBoolean(false);
        this.rateLimiter = new cn.n(1.0d, 100.0d);
        this.hidePlaybackControlRunnable = new Runnable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.a
            @Override // java.lang.Runnable
            public final void run() {
                CVRStreamComponentView.W(this.f12959a);
            }
        };
        this.f12622p = StreamType.VIDEO_ON_DEMAND;
    }

    public CVRStreamComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.timeFormat = DateFormat.getTimeInstance(2);
        this.timestampNormalScale = 1.0f;
        this.timestampExpandedScale = 2.5f;
        this.timeStampStartY = Float.valueOf(getResources().getDimension(u7.g.cvr_timestamp_top_margin));
        this.viewMidY = Float.valueOf(getResources().getDimension(u7.g.cvr_timestamp_mid_margin));
        this.isTimestampExpanded = new AtomicBoolean(false);
        this.rateLimiter = new cn.n(1.0d, 100.0d);
        this.hidePlaybackControlRunnable = new Runnable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.a
            @Override // java.lang.Runnable
            public final void run() {
                CVRStreamComponentView.W(this.f12959a);
            }
        };
        this.f12622p = StreamType.VIDEO_ON_DEMAND;
    }
}
