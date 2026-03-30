package com.tplink.iot.widget.time;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.databinding.ViewTimeHourMinSecPickerBinding;
import com.tplink.iot.widget.time.HourMinSecTimePickerView;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libbaseui.base.widget.v;
import eg0.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.d0;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: HourMinSecTimePickerView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0001\rB'\b\u0007\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\u0004R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0016\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011R\u0016\u0010\u001b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011¨\u0006$"}, d2 = {"Lcom/tplink/iot/widget/time/HourMinSecTimePickerView;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "d", "", "hours", "setMaxHours", "seconds", "setMinTimeInSeconds", "setMaxTimeInSeconds", "setTimeInSeconds", "getTimeInSeconds", "Lcom/tplink/iot/databinding/ViewTimeHourMinSecPickerBinding;", "a", "Lcom/tplink/iot/databinding/ViewTimeHourMinSecPickerBinding;", "mBinding", "b", "I", "mMinTimeInSeconds", "c", "mMaxTimeInSeconds", "mMaxHours", "e", "mHourInScrolling", "f", "mMinuteInScrolling", "g", "mSecondInScrolling", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HourMinSecTimePickerView extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewTimeHourMinSecPickerBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mMinTimeInSeconds;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mMaxTimeInSeconds;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mMaxHours;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mHourInScrolling;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mMinuteInScrolling;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mSecondInScrolling;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f63618i;

    /* JADX INFO: renamed from: com.tplink.iot.widget.time.HourMinSecTimePickerView$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HourMinSecTimePickerView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\r"}, d2 = {"Lcom/tplink/iot/widget/time/HourMinSecTimePickerView$a;", "", "", "hour", "min", "sec", "a", "MAX_HOURS", "I", "MAX_MINUTES", "MAX_SECONDS", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final int a(int hour, int min, int sec) {
            return (hour * 3600) + (min * 60) + sec;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HourMinSecTimePickerView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void d() {
        int iA = INSTANCE.a(this.mHourInScrolling, this.mMinuteInScrolling, this.mSecondInScrolling);
        int i11 = this.mMinTimeInSeconds;
        if (iA < i11) {
            setTimeInSeconds(i11);
            return;
        }
        int i12 = this.mMaxTimeInSeconds;
        if (iA > i12) {
            setTimeInSeconds(i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(HourMinSecTimePickerView this$0, NumberPickerView numberPickerView, int i11, int i12) {
        j.h(this$0, "this$0");
        this$0.mHourInScrolling = i12;
        this$0.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(HourMinSecTimePickerView this$0, NumberPickerView numberPickerView, int i11, int i12) {
        j.h(this$0, "this$0");
        this$0.mMinuteInScrolling = i12;
        this$0.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(HourMinSecTimePickerView this$0, NumberPickerView numberPickerView, int i11, int i12) {
        j.h(this$0, "this$0");
        this$0.mSecondInScrolling = i12;
        this$0.d();
    }

    public final int getTimeInSeconds() {
        return INSTANCE.a(this.mBinding.f38779a.getValue(), this.mBinding.f38780b.getValue(), this.mBinding.f38781c.getValue());
    }

    public final void setMaxHours(int i11) {
        if (i11 < 0) {
            return;
        }
        this.mMaxHours = i11;
        d dVar = new d(0, i11);
        ArrayList arrayList = new ArrayList(s.s(dVar, 10));
        Iterator<Integer> it = dVar.iterator();
        while (it.hasNext()) {
            String str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(((d0) it).nextInt())}, 1));
            j.g(str, "format(this, *args)");
            arrayList.add(str);
        }
        this.mBinding.f38779a.S((String[]) arrayList.toArray(new String[0]));
        this.mMaxTimeInSeconds = INSTANCE.a(this.mMaxHours, 59, 59);
    }

    public final void setMaxTimeInSeconds(int i11) {
        this.mMaxTimeInSeconds = i11;
        this.mMaxHours = i11 / 3600;
        d dVar = new d(0, this.mMaxHours);
        ArrayList arrayList = new ArrayList(s.s(dVar, 10));
        Iterator<Integer> it = dVar.iterator();
        while (it.hasNext()) {
            String str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(((d0) it).nextInt())}, 1));
            j.g(str, "format(this, *args)");
            arrayList.add(str);
        }
        this.mBinding.f38779a.S((String[]) arrayList.toArray(new String[0]));
    }

    public final void setMinTimeInSeconds(int i11) {
        this.mMinTimeInSeconds = i11;
    }

    public final void setTimeInSeconds(int i11) {
        int i12 = this.mMinTimeInSeconds;
        if (i11 < i12 || i11 > (i12 = this.mMaxTimeInSeconds)) {
            i11 = i12;
        }
        int i13 = i11 / 3600;
        int i14 = (i11 % 3600) / 60;
        int i15 = i11 % 60;
        this.mBinding.f38779a.setValue(i13);
        this.mBinding.f38780b.setValue(i14);
        this.mBinding.f38781c.setValue(i15);
        this.mHourInScrolling = i13;
        this.mMinuteInScrolling = i14;
        this.mSecondInScrolling = i15;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HourMinSecTimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HourMinSecTimePickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f63618i = new LinkedHashMap();
        ViewTimeHourMinSecPickerBinding viewTimeHourMinSecPickerBindingD = ViewTimeHourMinSecPickerBinding.d(LayoutInflater.from(context), this, true);
        j.g(viewTimeHourMinSecPickerBindingD, "inflate(\n        LayoutI…ontext), this, true\n    )");
        this.mBinding = viewTimeHourMinSecPickerBindingD;
        this.mMaxTimeInSeconds = INSTANCE.a(23, 59, 59);
        this.mMaxHours = 23;
        NumberPickerView numberPickerView = viewTimeHourMinSecPickerBindingD.f38779a;
        numberPickerView.S(v.b());
        numberPickerView.setOnValueChangeListenerInScrolling(new NumberPickerView.e() { // from class: oz.a
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
            public final void ag(NumberPickerView numberPickerView2, int i12, int i13) {
                HourMinSecTimePickerView.e(this.f86091a, numberPickerView2, i12, i13);
            }
        });
        NumberPickerView numberPickerView2 = viewTimeHourMinSecPickerBindingD.f38780b;
        numberPickerView2.S(v.h());
        numberPickerView2.setOnValueChangeListenerInScrolling(new NumberPickerView.e() { // from class: oz.b
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
            public final void ag(NumberPickerView numberPickerView3, int i12, int i13) {
                HourMinSecTimePickerView.f(this.f86092a, numberPickerView3, i12, i13);
            }
        });
        NumberPickerView numberPickerView3 = viewTimeHourMinSecPickerBindingD.f38781c;
        numberPickerView3.S(v.o());
        numberPickerView3.setOnValueChangeListenerInScrolling(new NumberPickerView.e() { // from class: oz.c
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
            public final void ag(NumberPickerView numberPickerView4, int i12, int i13) {
                HourMinSecTimePickerView.g(this.f86093a, numberPickerView4, i12, i13);
            }
        });
        setTimeInSeconds(1);
    }

    public /* synthetic */ HourMinSecTimePickerView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
