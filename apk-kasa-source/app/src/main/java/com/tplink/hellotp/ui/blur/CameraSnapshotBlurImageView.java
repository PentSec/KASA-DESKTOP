package com.tplink.hellotp.ui.blur;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.h;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;
import x7.i;
import y.b;

/* JADX INFO: loaded from: classes3.dex */
public class CameraSnapshotBlurImageView extends AppCompatImageView {

    public static class a implements b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f22344b;

        public a(String str) {
            if (str == null) {
                throw new NullPointerException("Signature cannot be null!");
            }
            this.f22344b = str;
        }

        @Override // y.b
        public void b(MessageDigest messageDigest) {
            try {
                messageDigest.update(this.f22344b.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }

        @Override // y.b
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.f22344b.equals(((a) obj).f22344b);
        }

        @Override // y.b
        public int hashCode() {
            return this.f22344b.hashCode();
        }

        public String toString() {
            return "StringSignature{signature='" + this.f22344b + "'}";
        }
    }

    public CameraSnapshotBlurImageView(Context context) {
        super(context);
    }

    private void e(String str, long j11) {
        setVisibility(0);
        if (!(getContext() instanceof Activity) || ((Activity) getContext()).isDestroyed() || TextUtils.isEmpty(str)) {
            return;
        }
        c.u(getContext()).v(str).n0(new a(str + j11)).s0(new nf0.b(10, 8)).I0(this);
    }

    public void a(String str) {
        if (getContext() instanceof Activity) {
            li.a aVarJ = i.u().p().a().j(str);
            if (aVarJ == null || aVarJ.c() == null) {
                d();
            } else {
                e(aVarJ.c(), aVarJ.d());
            }
        }
    }

    public void b(String str, long j11) {
        setVisibility(0);
        if (!(getContext() instanceof Activity) || ((Activity) getContext()).isDestroyed() || TextUtils.isEmpty(str)) {
            return;
        }
        c.u(getContext()).v(str).n0(new a(str + j11)).I0(this);
    }

    public void c(String str) {
        if (getContext() instanceof Activity) {
            li.a aVarJ = i.u().p().a().j(str);
            if (aVarJ == null || aVarJ.c() == null) {
                setVisibility(8);
                return;
            }
            if (!(getContext() instanceof Activity) || ((Activity) getContext()).isDestroyed() || TextUtils.isEmpty(aVarJ.c())) {
                return;
            }
            c.u(getContext()).v(aVarJ.c()).s0(new RoundedCornersTransformation(com.tplink.libbaseui.base.utils.c.a(getContext(), 10.0f), 0)).n0(new a(aVarJ.c() + aVarJ.d())).j(h.f2864a).I0(this);
        }
    }

    public void d() {
        setVisibility(0);
        if (!(getContext() instanceof Activity) || ((Activity) getContext()).isDestroyed()) {
            return;
        }
        c.u(getContext()).t(Integer.valueOf(u7.h.graphic_camera_snapshot_placeholder)).s0(new nf0.b(10, 8)).I0(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
    }

    public CameraSnapshotBlurImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CameraSnapshotBlurImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
    }
}
