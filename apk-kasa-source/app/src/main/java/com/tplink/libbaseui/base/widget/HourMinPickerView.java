package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libbaseui.databinding.LayoutHourMinPickerViewBinding;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.d0;

/* JADX INFO: compiled from: HourMinPickerView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001$B'\b\u0007\u0012\u0006\u00104\u001a\u000203\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u00107\u001a\u00020\b¢\u0006\u0004\b8\u00109J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0016\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\bJ\u000e\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\bJ\u000e\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0017\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u0018\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\bJ\u000e\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001bJ\"\u0010\"\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\bH\u0016R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010(R\u0016\u0010+\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0016\u0010/\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010(R\u0016\u00101\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(R\u0016\u00102\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010(¨\u0006:"}, d2 = {"Lcom/tplink/libbaseui/base/widget/HourMinPickerView;", "Landroid/widget/LinearLayout;", "Lcom/tplink/libbaseui/base/widget/NumberPickerView$d;", "Lpf0/j;", "i", "e", "c", "j", "", "min", "max", "l", "k", "step", "setMinStep", "Lcom/tplink/libbaseui/base/widget/HourMinPickerView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnTimeChangeListener", "getTimeInMinutes", "minutes", "setTimeInMinutes", "h", "setMinimumMinutes", "setDefaultMinutes", "setMaximumMinutes", "color", "setViewTextColor", "", "show", "d", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "picker", "oldVal", "newVal", "j7", "Lcom/tplink/libbaseui/databinding/LayoutHourMinPickerViewBinding;", "a", "Lcom/tplink/libbaseui/databinding/LayoutHourMinPickerViewBinding;", "mBinding", "b", "I", "mMinimumMinutes", "mDefaultMinutes", "mMaximumMinutes", "Lcom/tplink/libbaseui/base/widget/HourMinPickerView$a;", "mOnTimeChangeListener", "f", "minStep", "g", "hourPickerScrollState", "minPickerScrollState", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HourMinPickerView extends LinearLayout implements NumberPickerView.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutHourMinPickerViewBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mMinimumMinutes;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mDefaultMinutes;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mMaximumMinutes;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a mOnTimeChangeListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int minStep;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int hourPickerScrollState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int minPickerScrollState;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f64579k;

    /* JADX INFO: compiled from: HourMinPickerView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/libbaseui/base/widget/HourMinPickerView$a;", "", "", "minutes", "Lpf0/j;", "H8", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void H8(int i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HourMinPickerView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void c() {
        if (this.hourPickerScrollState == 0 && this.minPickerScrollState == 0) {
            int timeInMinutes = getTimeInMinutes();
            int i11 = this.mMaximumMinutes;
            if (timeInMinutes > i11) {
                setTimeInMinutes(i11);
            } else if (getTimeInMinutes() < this.mMinimumMinutes) {
                setTimeInMinutes(this.mDefaultMinutes);
            }
        }
    }

    private final void e() {
        NumberPickerView numberPickerView = this.mBinding.f65333a;
        numberPickerView.setWrapSelectorWheel(false);
        numberPickerView.setOnValueChangedListener(this);
        numberPickerView.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.libbaseui.base.widget.j
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView2, int i11) {
                HourMinPickerView.f(this.f65130a, numberPickerView2, i11);
            }
        });
        NumberPickerView numberPickerView2 = this.mBinding.f65334b;
        numberPickerView2.setWrapSelectorWheel(false);
        numberPickerView2.setOnValueChangedListener(this);
        numberPickerView2.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.libbaseui.base.widget.k
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView3, int i11) {
                HourMinPickerView.g(this.f65131a, numberPickerView3, i11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(HourMinPickerView this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.hourPickerScrollState = i11;
        this$0.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(HourMinPickerView this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.minPickerScrollState = i11;
        this$0.c();
    }

    private final void i() {
        LayoutHourMinPickerViewBinding layoutHourMinPickerViewBinding = this.mBinding;
        layoutHourMinPickerViewBinding.f65333a.S(v.c());
        layoutHourMinPickerViewBinding.f65334b.S(v.j());
    }

    private final void j() {
        int timeInMinutes = getTimeInMinutes();
        if (timeInMinutes < this.mMinimumMinutes) {
            timeInMinutes = this.mDefaultMinutes;
            setTimeInMinutes(timeInMinutes);
        }
        int i11 = this.mMaximumMinutes;
        if (timeInMinutes > i11) {
            setTimeInMinutes(i11);
            timeInMinutes = i11;
        }
        a aVar = this.mOnTimeChangeListener;
        if (aVar != null) {
            aVar.H8(timeInMinutes);
        }
    }

    public final void d(boolean z11) {
        if (!z11) {
            this.mBinding.f65335c.setVisibility(0);
            return;
        }
        LayoutHourMinPickerViewBinding layoutHourMinPickerViewBinding = this.mBinding;
        layoutHourMinPickerViewBinding.f65335c.setVisibility(8);
        layoutHourMinPickerViewBinding.f65333a.setHintText(getContext().getString(rz.i.plug_time_unit_hrs));
        layoutHourMinPickerViewBinding.f65334b.setHintText(getContext().getString(rz.i.plug_time_unit_min));
    }

    public final int getTimeInMinutes() {
        return (this.mBinding.f65333a.getValue() * 60) + (this.mBinding.f65334b.getValue() * this.minStep);
    }

    public final void h(int i11) {
        LayoutHourMinPickerViewBinding layoutHourMinPickerViewBinding = this.mBinding;
        layoutHourMinPickerViewBinding.f65333a.setValue(i11 / 60);
        layoutHourMinPickerViewBinding.f65334b.setValue((i11 % 60) / this.minStep);
    }

    @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
    public void j7(NumberPickerView numberPickerView, int i11, int i12) {
        if (kotlin.jvm.internal.j.c(numberPickerView, this.mBinding.f65333a)) {
            if (i12 == 1) {
                this.mBinding.f65333a.setHintText(getContext().getString(rz.i.common_hr));
            } else {
                this.mBinding.f65333a.setHintText(getContext().getString(rz.i.plug_time_unit_hrs));
            }
        }
        j();
    }

    public final void k(int i11, int i12) {
        NumberPickerView numberPickerView = this.mBinding.f65333a;
        numberPickerView.setMaxValue(i12);
        numberPickerView.setMinValue(i11);
    }

    public final void l(int i11, int i12) {
        NumberPickerView numberPickerView = this.mBinding.f65334b;
        eg0.d dVar = new eg0.d(numberPickerView.getMinValue(), numberPickerView.getMaxValue());
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(dVar, 10));
        Iterator<Integer> it = dVar.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((d0) it).nextInt() * this.minStep));
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            arrayList2.add(str);
        }
        numberPickerView.setDisplayedValues((String[]) arrayList2.toArray(new String[0]));
        numberPickerView.setMaxValue(i12);
        numberPickerView.setMinValue(i11);
        numberPickerView.setValue(numberPickerView.getValue() * this.minStep);
    }

    public final void setDefaultMinutes(int i11) {
        this.mDefaultMinutes = i11;
        if (i11 < this.mMinimumMinutes) {
            this.mMinimumMinutes = i11;
        }
    }

    public final void setMaximumMinutes(int i11) {
        this.mMaximumMinutes = i11;
    }

    public final void setMinStep(int i11) {
        this.minStep = i11;
    }

    public final void setMinimumMinutes(int i11) {
        this.mMinimumMinutes = i11;
        if (i11 > this.mDefaultMinutes) {
            this.mDefaultMinutes = i11;
        }
    }

    public final void setOnTimeChangeListener(a listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mOnTimeChangeListener = listener;
    }

    public final void setTimeInMinutes(int i11) {
        LayoutHourMinPickerViewBinding layoutHourMinPickerViewBinding = this.mBinding;
        layoutHourMinPickerViewBinding.f65333a.a0(i11 / 60, true);
        layoutHourMinPickerViewBinding.f65334b.a0((i11 % 60) / this.minStep, true);
    }

    public final void setViewTextColor(int i11) {
        NumberPickerView numberPickerView = this.mBinding.f65333a;
        numberPickerView.setSelectedTextColor(i11);
        numberPickerView.setHintTextColor(i11);
        NumberPickerView numberPickerView2 = this.mBinding.f65334b;
        numberPickerView2.setSelectedTextColor(i11);
        numberPickerView2.setHintTextColor(i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HourMinPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HourMinPickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f64579k = new LinkedHashMap();
        LayoutHourMinPickerViewBinding layoutHourMinPickerViewBindingD = LayoutHourMinPickerViewBinding.d(LayoutInflater.from(context), this, true);
        kotlin.jvm.internal.j.g(layoutHourMinPickerViewBindingD, "inflate(\n        LayoutI…ontext), this, true\n    )");
        this.mBinding = layoutHourMinPickerViewBindingD;
        this.mMaximumMinutes = 1440;
        this.minStep = 1;
        i();
        e();
    }

    public /* synthetic */ HourMinPickerView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
