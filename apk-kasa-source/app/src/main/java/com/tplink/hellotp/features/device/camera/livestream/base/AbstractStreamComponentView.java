package com.tplink.hellotp.features.device.camera.livestream.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import ji.b;
import ji.q;
import ji.v;
import u7.i;
import u7.r;
import za.e;
import za.f;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractStreamComponentView<V extends f, P extends e<V>> extends AbstractMvpFrameLayout<V, P> implements f, ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f12615r = LiveStreamComponentView.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected TextureView f12616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Handler f12617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected View f12618g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected q f12619i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected b f12620k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected v f12621o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected StreamType f12622p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected View f12623q;

    public AbstractStreamComponentView(Context context) {
        super(context);
        k(context, null, 0);
    }

    private void k(Context context, @Nullable AttributeSet attributeSet, int i11) {
        this.f12622p = StreamType.MIXED;
        if (attributeSet != null) {
            f(context, attributeSet, i11);
        }
    }

    public void A() {
        if (getPresenter() != null) {
            getPresenter().A4();
        }
    }

    public void B() {
        getPresenter().e1();
    }

    @Override // za.f
    public void B1(MediaStreamResponse mediaStreamResponse) {
        q qVar = this.f12619i;
        if (qVar != null) {
            qVar.B1(mediaStreamResponse);
        }
    }

    public void E() {
        if (getPresenter() != null) {
            this.f12616e.setVisibility(4);
            getPresenter().k6(this.f12616e);
        }
    }

    @Override // za.f
    public void c5(boolean z11) {
        View view = this.f12618g;
        if (view != null) {
            view.setVisibility(z11 ? 0 : 8);
        }
    }

    @Override // za.f
    public void d1(long j11) {
        v vVar = this.f12621o;
        if (vVar != null) {
            vVar.d1(j11);
        }
    }

    protected void f(Context context, AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.LiveStreamView, i11, 0);
        try {
            try {
                String string = typedArrayObtainStyledAttributes.getString(r.LiveStreamView_lsv_stream_mode);
                if (!TextUtils.isEmpty(string)) {
                    StreamType streamTypeFromValue = StreamType.fromValue(string);
                    if (streamTypeFromValue == null) {
                        streamTypeFromValue = StreamType.MIXED;
                    }
                    this.f12622p = streamTypeFromValue;
                }
            } catch (Exception e11) {
                com.tplink.hellotp.util.r.b(f12615r, com.tplink.hellotp.util.r.d(e11));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public Bitmap getCurrentBitmap() {
        TextureView textureView = this.f12616e;
        if (textureView == null || textureView.getVisibility() != 0) {
            return null;
        }
        return this.f12616e.getBitmap();
    }

    public Rect getTextureViewPosition() {
        Rect rect = new Rect();
        TextureView textureView = this.f12616e;
        if (textureView != null) {
            int[] iArr = new int[2];
            textureView.getLocationOnScreen(iArr);
            int i11 = iArr[0];
            rect.left = i11;
            rect.right = i11 + this.f12616e.getWidth();
            int i12 = iArr[1];
            rect.top = i12;
            rect.bottom = i12 + this.f12616e.getHeight();
        }
        return rect;
    }

    @Override // za.f
    public void ka(MediaData mediaData) {
        q qVar = this.f12619i;
        if (qVar != null) {
            qVar.Yb(mediaData, true);
        }
    }

    @Override // za.f
    public void m0(byte[] bArr, long j11) {
        b bVar = this.f12620k;
        if (bVar != null) {
            bVar.m0(bArr, j11);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        getViewTreeObserver().addOnPreDrawListener(this);
        this.f12616e = (TextureView) findViewById(i.live_view);
        this.f12618g = findViewById(i.progress_indicator);
        this.f12623q = findViewById(i.camera_action_control_layout_vertical);
        this.f12617f = new Handler();
        setPresenter(i1());
    }

    public boolean onPreDraw() {
        getViewTreeObserver().removeOnPreDrawListener(this);
        int height = getHeight();
        int width = getWidth();
        if (getResources().getConfiguration().orientation != 1 && height / width <= 0.5625f) {
            width = (height * 16) / 9;
        } else {
            height = (width * 9) / 16;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f12616e.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        layoutParams.gravity = 17;
        this.f12616e.setLayoutParams(layoutParams);
        View view = this.f12623q;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            layoutParams2.width = width;
            layoutParams2.height = height;
            this.f12623q.setLayoutParams(layoutParams2);
        }
        return true;
    }

    public boolean p() {
        View view = this.f12618g;
        return view != null && view.getVisibility() == 0;
    }

    @Override // za.f
    public void r1(MediaStreamResponse mediaStreamResponse) {
        q qVar = this.f12619i;
        if (qVar != null) {
            qVar.r1(mediaStreamResponse);
        }
    }

    @Override // za.f
    public void s1(Uri uri, String str) {
        v vVar = this.f12621o;
        if (vVar != null) {
            vVar.s1(uri, str);
        }
    }

    public void setAudioConsumeListener(b bVar) {
        this.f12620k = bVar;
    }

    public void setMediaRendererListener(q qVar) {
        this.f12619i = qVar;
    }

    public void setVideoRecordListener(v vVar) {
        this.f12621o = vVar;
    }

    public boolean w() {
        return getPresenter().U6();
    }

    public void x(DeviceContext deviceContext) {
        getPresenter().n2(deviceContext, this.f12616e);
    }

    public boolean y() {
        return getPresenter().g3();
    }

    @Override // za.f
    public void y0(int i11, Uri uri, String str) {
        v vVar = this.f12621o;
        if (vVar != null) {
            vVar.y0(i11, uri, str);
        }
    }

    public AbstractStreamComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k(context, attributeSet, 0);
    }

    public AbstractStreamComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        k(context, attributeSet, i11);
    }
}
