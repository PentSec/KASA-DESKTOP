package com.tplink.iot.devicefeature.autodiscovery.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.iot.databinding.LayoutSimpleScanningBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SimpleScanningLayout.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001dJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0002R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/devicefeature/autodiscovery/widget/SimpleScanningLayout;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "c", "d", "", "count", "b", "a", "Lcom/tplink/iot/databinding/LayoutSimpleScanningBinding;", "Lcom/tplink/iot/databinding/LayoutSimpleScanningBinding;", "mBinding", "Landroid/view/View;", "Landroid/view/View;", "mRootLayout", "Lcom/tplink/libtpcontrols/tppulltorefresh/TPCircleProgressBar;", "Lcom/tplink/libtpcontrols/tppulltorefresh/TPCircleProgressBar;", "mProgressBar", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mHintTextView", "e", "mCountTextView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SimpleScanningLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutSimpleScanningBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final View mRootLayout;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TPCircleProgressBar mProgressBar;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TextView mHintTextView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TextView mCountTextView;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f39296f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleScanningLayout(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    public final void a() {
        TextView textView = this.mCountTextView;
        textView.setText("");
        textView.setVisibility(8);
    }

    public final void b(int i11) {
        TextView textView = this.mCountTextView;
        textView.setText(String.valueOf(i11));
        textView.setVisibility(0);
    }

    public final void c() {
        this.mProgressBar.g();
        this.mCountTextView.setVisibility(8);
    }

    public final void d() {
        this.mProgressBar.i();
        this.mCountTextView.setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleScanningLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleScanningLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f39296f = new LinkedHashMap();
        LayoutSimpleScanningBinding layoutSimpleScanningBindingD = LayoutSimpleScanningBinding.d(LayoutInflater.from(context), this, true);
        j.g(layoutSimpleScanningBindingD, "inflate(LayoutInflater.from(context), this, true)");
        this.mBinding = layoutSimpleScanningBindingD;
        View root = layoutSimpleScanningBindingD.getRoot();
        j.g(root, "mBinding.root");
        this.mRootLayout = root;
        TPCircleProgressBar tPCircleProgressBar = layoutSimpleScanningBindingD.f38126a;
        j.g(tPCircleProgressBar, "mBinding.circleProgressBar");
        this.mProgressBar = tPCircleProgressBar;
        TextView textView = layoutSimpleScanningBindingD.f38128c;
        j.g(textView, "mBinding.tvHint");
        this.mHintTextView = textView;
        TextView textView2 = layoutSimpleScanningBindingD.f38127b;
        j.g(textView2, "mBinding.tvCount");
        this.mCountTextView = textView2;
        tPCircleProgressBar.setProgressBarColor(ContextCompat.getColor(context, R.color.color_3D1D2529));
    }

    public /* synthetic */ SimpleScanningLayout(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
