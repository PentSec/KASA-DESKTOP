package com.tplink.iot.widget.viewgroup;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: StepNumberView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/StepNumberView;", "Landroid/widget/FrameLayout;", "", "number", "Lpf0/j;", "setNumber", "getNumber", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "mNumberTv", "b", "I", "mNumber", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class StepNumberView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TextView mNumberTv;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mNumber;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f64026c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StepNumberView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: renamed from: getNumber, reason: from getter */
    public final int getMNumber() {
        return this.mNumber;
    }

    public final void setNumber(int i11) {
        TextView textView = this.mNumberTv;
        this.mNumber = i11;
        textView.setText(String.valueOf(i11));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StepNumberView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepNumberView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f64026c = new LinkedHashMap();
        this.mNumber = 1;
        View viewFindViewById = LayoutInflater.from(context).inflate(R.layout.layout_step_number, (ViewGroup) this, true).findViewById(R.id.tv_number);
        kotlin.jvm.internal.j.g(viewFindViewById, "layout.findViewById(R.id.tv_number)");
        this.mNumberTv = (TextView) viewFindViewById;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.StepNumberView);
        kotlin.jvm.internal.j.g(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…styleable.StepNumberView)");
        this.mNumber = typedArrayObtainStyledAttributes.getInteger(0, this.mNumber);
        typedArrayObtainStyledAttributes.recycle();
        setNumber(this.mNumber);
    }

    public /* synthetic */ StepNumberView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
