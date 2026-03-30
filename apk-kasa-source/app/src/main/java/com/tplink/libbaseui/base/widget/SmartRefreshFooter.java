package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;

/* JADX INFO: loaded from: classes6.dex */
public class SmartRefreshFooter extends SimpleComponent implements x6.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f64736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Animation f64737e;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f64738a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f64738a = iArr;
            try {
                iArr[RefreshState.PullUpToLoad.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64738a[RefreshState.Loading.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64738a[RefreshState.LoadFinish.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SmartRefreshFooter(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, a7.h
    public void q(@NonNull x6.f fVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView;
        int i11 = a.f64738a[refreshState2.ordinal()];
        if (i11 == 1) {
            ImageView imageView2 = this.f64736d;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
                return;
            }
            return;
        }
        if (i11 != 2) {
            if (i11 == 3 && (imageView = this.f64736d) != null) {
                imageView.clearAnimation();
                this.f64736d.setVisibility(8);
                return;
            }
            return;
        }
        ImageView imageView3 = this.f64736d;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
            this.f64736d.startAnimation(this.f64737e);
        }
    }

    public SmartRefreshFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartRefreshFooter(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64736d = (ImageView) LayoutInflater.from(context).inflate(rz.g.layout_smart_refresh_footer, this).findViewById(rz.f.iv_loading);
        this.f64737e = AnimationUtils.loadAnimation(context, rz.b.anim_common_roate);
    }
}
