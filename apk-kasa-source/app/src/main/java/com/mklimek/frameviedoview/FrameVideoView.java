package com.mklimek.frameviedoview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes3.dex */
public class FrameVideoView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f10249f = LoggerFactory.getLogger(FrameVideoView.class.getSimpleName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mklimek.frameviedoview.a f10250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImplType f10251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f10252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Uri f10253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f10254e;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10255a;

        static {
            int[] iArr = new int[ImplType.values().length];
            f10255a = iArr;
            try {
                iArr[ImplType.TEXTURE_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10255a[ImplType.VIDEO_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public FrameVideoView(Context context) {
        super(context);
        this.f10254e = context;
        this.f10252c = a(context);
        this.f10250a = b(context);
        addView(this.f10252c);
    }

    private View a(Context context) {
        View view = new View(context);
        view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return view;
    }

    private com.mklimek.frameviedoview.a b(Context context) {
        this.f10251b = ImplType.TEXTURE_VIEW;
        TextureViewImpl textureViewImpl = new TextureViewImpl(context);
        addView(textureViewImpl);
        return textureViewImpl;
    }

    private com.mklimek.frameviedoview.a c(Context context, AttributeSet attributeSet) {
        this.f10251b = ImplType.TEXTURE_VIEW;
        TextureViewImpl textureViewImpl = new TextureViewImpl(context, attributeSet);
        addView(textureViewImpl);
        return textureViewImpl;
    }

    public void d() {
        this.f10250a.onResume();
    }

    public ImplType getImplType() {
        return this.f10251b;
    }

    public View getPlaceholderView() {
        return this.f10252c;
    }

    public void setFrameVideoViewListener(q6.a aVar) {
        this.f10250a.setFrameVideoViewListener(aVar);
    }

    public void setImpl(ImplType implType) {
        removeAllViews();
        ImplType implType2 = ImplType.TEXTURE_VIEW;
        this.f10251b = implType;
        int i11 = a.f10255a[implType.ordinal()];
        if (i11 == 1) {
            TextureViewImpl textureViewImpl = new TextureViewImpl(this.f10254e);
            textureViewImpl.a(this.f10252c, this.f10253d);
            addView(textureViewImpl);
            this.f10250a = textureViewImpl;
        } else if (i11 == 2) {
            VideoViewImpl videoViewImpl = new VideoViewImpl(this.f10254e);
            videoViewImpl.a(this.f10252c, this.f10253d);
            addView(videoViewImpl);
            this.f10250a = videoViewImpl;
        }
        addView(this.f10252c);
        d();
    }

    public void setup(Uri uri) {
        this.f10253d = uri;
        this.f10250a.a(this.f10252c, uri);
    }

    public void setup(Uri uri, int i11) {
        this.f10253d = uri;
        this.f10252c.setBackgroundColor(i11);
        this.f10250a.a(this.f10252c, uri);
    }

    public FrameVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10254e = context;
        this.f10252c = a(context);
        this.f10250a = c(context, attributeSet);
        addView(this.f10252c);
    }

    @SuppressLint({"NewApi"})
    public void setup(Uri uri, Drawable drawable) {
        this.f10253d = uri;
        this.f10252c.setBackground(drawable);
    }
}
