package com.tplink.hellotp.ui.lottie;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.RenderMode;

/* JADX INFO: loaded from: classes3.dex */
public class KasaLottieAnimationView extends LottieAnimationView {
    public KasaLottieAnimationView(Context context) {
        super(context);
        v();
    }

    private void v() {
        if (!"HUAWEI".equalsIgnoreCase(Build.MANUFACTURER) || Build.VERSION.SDK_INT < 28) {
            setRenderMode(RenderMode.SOFTWARE);
        } else {
            setRenderMode(RenderMode.HARDWARE);
        }
    }

    public KasaLottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        v();
    }

    public KasaLottieAnimationView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        v();
    }
}
