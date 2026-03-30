package com.tplink.iot.widget.viewgroup;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tplink.iot.databinding.LayoutStepTextTitleBinding;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: StepTextTitleView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0003J\u0010\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006 "}, d2 = {"Lcom/tplink/iot/widget/viewgroup/StepTextTitleView;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "a", "", "text", "setText", "", "number", "setNumber", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "setNumberEnabled", "Lcom/tplink/iot/databinding/LayoutStepTextTitleBinding;", "Lcom/tplink/iot/databinding/LayoutStepTextTitleBinding;", "mBinding", "b", "Ljava/lang/String;", "mText", "c", "I", "mNumber", "d", "Z", "mNumberEnabled", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class StepTextTitleView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutStepTextTitleBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mText;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mNumber;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mNumberEnabled;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f64031e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StepTextTitleView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    @SuppressLint({"SetTextI18n"})
    private final void a() {
        String strValueOf;
        TextView textView = this.mBinding.f38133a;
        if (this.mNumberEnabled) {
            strValueOf = this.mNumber + ". " + this.mText;
        } else {
            strValueOf = String.valueOf(this.mText);
        }
        textView.setText(strValueOf);
    }

    public final void setNumber(int i11) {
        this.mNumber = i11;
        a();
    }

    public final void setNumberEnabled(boolean z11) {
        this.mNumberEnabled = z11;
        a();
    }

    public final void setText(String str) {
        this.mText = str;
        a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StepTextTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepTextTitleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f64031e = new LinkedHashMap();
        LayoutStepTextTitleBinding layoutStepTextTitleBindingD = LayoutStepTextTitleBinding.d(LayoutInflater.from(context), this, true);
        kotlin.jvm.internal.j.g(layoutStepTextTitleBindingD, "inflate(LayoutInflater.from(context), this, true)");
        this.mBinding = layoutStepTextTitleBindingD;
        this.mNumber = 1;
        this.mNumberEnabled = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.StepTextTitleView);
        this.mText = typedArrayObtainStyledAttributes.getString(2);
        this.mNumber = typedArrayObtainStyledAttributes.getInt(0, this.mNumber);
        this.mNumberEnabled = typedArrayObtainStyledAttributes.getBoolean(1, this.mNumberEnabled);
        typedArrayObtainStyledAttributes.recycle();
        a();
    }

    public /* synthetic */ StepTextTitleView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
