package com.tplink.libbaseui.base.widget.refreshlayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import rz.b;
import rz.g;
import x6.d;
import x6.f;

/* JADX INFO: loaded from: classes6.dex */
public class SmartRefreshHeader extends SimpleComponent implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LinearLayout f65244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f65245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Animation f65246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f65247g;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f65248a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f65248a = iArr;
            try {
                iArr[RefreshState.PullDownToRefresh.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65248a[RefreshState.ReleaseToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65248a[RefreshState.RefreshFinish.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SmartRefreshHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, a7.h
    public void q(@NonNull f fVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        LinearLayout linearLayout;
        ImageView imageView;
        int i11 = a.f65248a[refreshState2.ordinal()];
        if (i11 == 1) {
            if (!this.f65247g) {
                ImageView imageView2 = this.f65245e;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                    return;
                }
                return;
            }
            ImageView imageView3 = this.f65245e;
            if (imageView3 == null || imageView3.getVisibility() != 8 || (linearLayout = this.f65244d) == null) {
                return;
            }
            linearLayout.setVisibility(0);
            return;
        }
        if (i11 != 2) {
            if (i11 == 3 && (imageView = this.f65245e) != null) {
                imageView.clearAnimation();
                this.f65245e.setVisibility(8);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.f65244d;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        ImageView imageView4 = this.f65245e;
        if (imageView4 != null) {
            imageView4.setVisibility(0);
            this.f65245e.startAnimation(this.f65246f);
        }
    }

    public void setShowPullDownView(boolean z11) {
        this.f65247g = z11;
        LinearLayout linearLayout = this.f65244d;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    public SmartRefreshHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartRefreshHeader(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f65247g = true;
        View viewInflate = LayoutInflater.from(context).inflate(g.layout_smart_refresh_header, this);
        this.f65244d = (LinearLayout) viewInflate.findViewById(rz.f.ll_pull_down_view);
        this.f65245e = (ImageView) viewInflate.findViewById(rz.f.iv_home_loading);
        this.f65246f = AnimationUtils.loadAnimation(context, b.anim_common_roate);
    }
}
