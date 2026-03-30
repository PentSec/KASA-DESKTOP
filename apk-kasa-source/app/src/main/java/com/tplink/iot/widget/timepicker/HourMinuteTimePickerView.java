package com.tplink.iot.widget.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.LayoutHourMinuteTimePickerViewBinding;
import com.tplink.iot.widget.timepicker.HourMinuteTimePickerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libbaseui.base.widget.v;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: HourMinuteTimePickerView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0015B'\b\u0007\u0012\u0006\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010%\u001a\u00020\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007J\u000e\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0016\u0010 \u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019¨\u0006("}, d2 = {"Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerView;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "n", "h", "g", "f", "", "value", "p", "o", "getTimeInMinutes", "minutes", "setTimeInMinutes", "min", "setMinimumMinutes", "setDefaultMinutes", "Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnTimeChangeListener", "Lcom/tplink/iot/databinding/LayoutHourMinuteTimePickerViewBinding;", "a", "Lcom/tplink/iot/databinding/LayoutHourMinuteTimePickerViewBinding;", "mBinding", "b", "I", "mMinimumMinutes", "c", "mDefaultMinutes", "d", "hourPickerScrollState", "e", "minPickerScrollState", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HourMinuteTimePickerView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutHourMinuteTimePickerViewBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mMinimumMinutes;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mDefaultMinutes;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int hourPickerScrollState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int minPickerScrollState;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f63632f;

    /* JADX INFO: compiled from: HourMinuteTimePickerView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/tplink/iot/widget/timepicker/HourMinuteTimePickerView$a;", "", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HourMinuteTimePickerView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void f() {
        int i11;
        if (getTimeInMinutes() < this.mMinimumMinutes) {
            if (this.mBinding.f37211a.getValue() != 0 || (i11 = this.mMinimumMinutes) >= 60) {
                setTimeInMinutes(this.mDefaultMinutes);
            } else {
                setTimeInMinutes(i11);
            }
            o();
        }
    }

    private final void g() {
        if (this.hourPickerScrollState == 0 && this.minPickerScrollState == 0) {
            f();
        }
    }

    private final void h() {
        LayoutHourMinuteTimePickerViewBinding layoutHourMinuteTimePickerViewBinding = this.mBinding;
        layoutHourMinuteTimePickerViewBinding.f37211a.setOnValueChangeListenerInScrolling(new NumberPickerView.e() { // from class: pz.b
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
            public final void ag(NumberPickerView numberPickerView, int i11, int i12) {
                HourMinuteTimePickerView.i(this.f86814a, numberPickerView, i11, i12);
            }
        });
        layoutHourMinuteTimePickerViewBinding.f37211a.setOnScrollListener(new NumberPickerView.c() { // from class: pz.c
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView, int i11) {
                HourMinuteTimePickerView.j(this.f86815a, numberPickerView, i11);
            }
        });
        layoutHourMinuteTimePickerViewBinding.f37212b.setOnScrollListener(new NumberPickerView.c() { // from class: pz.d
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView, int i11) {
                HourMinuteTimePickerView.k(this.f86816a, numberPickerView, i11);
            }
        });
        layoutHourMinuteTimePickerViewBinding.f37211a.setOnValueChangedListener(new NumberPickerView.d() { // from class: pz.e
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView, int i11, int i12) {
                HourMinuteTimePickerView.l(this.f86817a, numberPickerView, i11, i12);
            }
        });
        layoutHourMinuteTimePickerViewBinding.f37212b.setOnValueChangedListener(new NumberPickerView.d() { // from class: pz.f
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView, int i11, int i12) {
                HourMinuteTimePickerView.m(this.f86818a, numberPickerView, i11, i12);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(HourMinuteTimePickerView this$0, NumberPickerView numberPickerView, int i11, int i12) {
        j.h(this$0, "this$0");
        this$0.p(i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(HourMinuteTimePickerView this$0, NumberPickerView numberPickerView, int i11) {
        j.h(this$0, "this$0");
        this$0.hourPickerScrollState = i11;
        this$0.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(HourMinuteTimePickerView this$0, NumberPickerView numberPickerView, int i11) {
        j.h(this$0, "this$0");
        this$0.minPickerScrollState = i11;
        this$0.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(HourMinuteTimePickerView this$0, NumberPickerView numberPickerView, int i11, int i12) {
        j.h(this$0, "this$0");
        this$0.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(HourMinuteTimePickerView this$0, NumberPickerView numberPickerView, int i11, int i12) {
        j.h(this$0, "this$0");
        this$0.o();
    }

    private final void n() {
        LayoutHourMinuteTimePickerViewBinding layoutHourMinuteTimePickerViewBinding = this.mBinding;
        layoutHourMinuteTimePickerViewBinding.f37211a.S(v.c());
        layoutHourMinuteTimePickerViewBinding.f37212b.S(v.j());
    }

    private final void o() {
        getTimeInMinutes();
    }

    private final void p(int i11) {
        String string = i11 == 1 ? getContext().getString(R.string.common_hr) : getContext().getString(R.string.plug_time_unit_hrs);
        j.g(string, "if (value == 1) {\n      …_time_unit_hrs)\n        }");
        this.mBinding.f37211a.setHintText(string);
    }

    public final int getTimeInMinutes() {
        return (this.mBinding.f37211a.getValue() * 60) + this.mBinding.f37212b.getValue();
    }

    public final void setDefaultMinutes(int i11) {
        this.mDefaultMinutes = i11;
        if (i11 < this.mMinimumMinutes) {
            this.mMinimumMinutes = i11;
        }
    }

    public final void setMinimumMinutes(int i11) {
        this.mMinimumMinutes = i11;
        if (i11 > this.mDefaultMinutes) {
            this.mDefaultMinutes = i11;
        }
    }

    public final void setOnTimeChangeListener(a listener) {
        j.h(listener, "listener");
    }

    public final void setTimeInMinutes(int i11) {
        LayoutHourMinuteTimePickerViewBinding layoutHourMinuteTimePickerViewBinding = this.mBinding;
        layoutHourMinuteTimePickerViewBinding.f37211a.a0(i11 / 60, true);
        layoutHourMinuteTimePickerViewBinding.f37212b.a0(i11 % 60, true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HourMinuteTimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HourMinuteTimePickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f63632f = new LinkedHashMap();
        LayoutHourMinuteTimePickerViewBinding layoutHourMinuteTimePickerViewBindingD = LayoutHourMinuteTimePickerViewBinding.d(LayoutInflater.from(context), this, true);
        j.g(layoutHourMinuteTimePickerViewBindingD, "inflate(\n        LayoutI…ontext), this, true\n    )");
        this.mBinding = layoutHourMinuteTimePickerViewBindingD;
        n();
        h();
    }

    public /* synthetic */ HourMinuteTimePickerView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
