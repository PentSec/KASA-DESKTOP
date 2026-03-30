package com.tplink.iot.devicefeature.tss.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.iot.databinding.LayoutTssScanningBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TSSScanningLayout.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/widget/TSSScanningLayout;", "Landroid/widget/FrameLayout;", "Lcom/tplink/iot/databinding/LayoutTssScanningBinding;", "a", "Lcom/tplink/iot/databinding/LayoutTssScanningBinding;", "mBinding", "Lcom/tplink/libtpcontrols/tppulltorefresh/TPCircleProgressBar;", "b", "Lcom/tplink/libtpcontrols/tppulltorefresh/TPCircleProgressBar;", "mProgressBar", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "mHintTextView", "d", "mCountTextView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TSSScanningLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutTssScanningBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TPCircleProgressBar mProgressBar;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextView mHintTextView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TextView mCountTextView;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f39608e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TSSScanningLayout(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TSSScanningLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TSSScanningLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f39608e = new LinkedHashMap();
        LayoutTssScanningBinding layoutTssScanningBindingD = LayoutTssScanningBinding.d(LayoutInflater.from(context), this, true);
        j.g(layoutTssScanningBindingD, "inflate(LayoutInflater.from(context), this, true)");
        this.mBinding = layoutTssScanningBindingD;
        TPCircleProgressBar tPCircleProgressBar = layoutTssScanningBindingD.f38435a;
        j.g(tPCircleProgressBar, "mBinding.circleProgressBar");
        this.mProgressBar = tPCircleProgressBar;
        TextView textView = layoutTssScanningBindingD.f38437c;
        j.g(textView, "mBinding.tvHint");
        this.mHintTextView = textView;
        TextView textView2 = layoutTssScanningBindingD.f38436b;
        j.g(textView2, "mBinding.tvCount");
        this.mCountTextView = textView2;
        tPCircleProgressBar.setProgressBarColor(ContextCompat.getColor(context, R.color.color_3D1D2529));
    }

    public /* synthetic */ TSSScanningLayout(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
