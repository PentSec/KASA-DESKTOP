package com.tplink.hellotp.features.device.camera.livestream;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.features.device.camera.livestream.base.AbstractStreamComponentView;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import td0.c;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class LiveStreamComponentView extends AbstractStreamComponentView<Object, ya.a> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f12611s;

    public LiveStreamComponentView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public ya.a i1() {
        return new a(c.o(zd0.a.s(getContext())), this.f12617f, getContext(), this.f12622p, getContext() instanceof AppCompatActivity ? ((AppCompatActivity) getContext()).getLifecycle() : null);
    }

    public void K(boolean z11) {
        if (getPresenter() != 0) {
            ((ya.a) getPresenter()).J1(z11);
        }
    }

    public void M(DeviceContext deviceContext) {
        TextureView textureView;
        if (getPresenter() == 0 || (textureView = this.f12616e) == null) {
            return;
        }
        if (textureView.getVisibility() != 0) {
            this.f12616e.setVisibility(0);
        }
        ((ya.a) getPresenter()).f2(deviceContext, this.f12616e);
    }

    public void N(DeviceContext deviceContext, StreamType streamType) {
        TextureView textureView;
        if (getPresenter() != 0) {
            StreamType streamType2 = StreamType.VIDEO;
            if (streamType2.equals(streamType) && (textureView = this.f12616e) != null) {
                if (textureView.getVisibility() != 0) {
                    this.f12616e.setVisibility(0);
                }
                ((ya.a) getPresenter()).S1(deviceContext, this.f12616e, streamType2);
            } else {
                StreamType streamType3 = StreamType.AUDIO;
                if (!streamType3.equals(streamType) || this.f12616e == null) {
                    return;
                }
                ((ya.a) getPresenter()).S1(deviceContext, this.f12616e, streamType3);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.camera.livestream.base.AbstractStreamComponentView, android.view.View
    protected void onFinishInflate() {
        this.f12611s = findViewById(i.camera_action_control_layout);
        super.onFinishInflate();
    }

    @Override // com.tplink.hellotp.features.device.camera.livestream.base.AbstractStreamComponentView, android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        super.onPreDraw();
        ViewGroup.LayoutParams layoutParams = this.f12616e.getLayoutParams();
        View view = this.f12611s;
        if (view == null) {
            return true;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        layoutParams2.width = layoutParams.width;
        this.f12611s.setLayoutParams(layoutParams2);
        return true;
    }

    public LiveStreamComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LiveStreamComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
