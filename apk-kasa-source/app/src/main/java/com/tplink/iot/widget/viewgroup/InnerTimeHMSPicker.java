package com.tplink.iot.widget.viewgroup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.databinding.LayoutTimeHmsPickerBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libbaseui.base.widget.v;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.router.AbstractRouter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: InnerTimeHMSPicker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0002\u0012\u0015B'\b\u0007\u0012\u0006\u0010\"\u001a\u00020!\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010%\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0002J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002R\u001c\u0010\u0014\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0016\u0010\u001d\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0018\u0010 \u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006)"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/InnerTimeHMSPicker;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", AbstractSmartDevice.getTime, "Lpf0/j;", "M", "G", ExifInterface.LONGITUDE_WEST, "O", "Lcom/tplink/iot/widget/viewgroup/InnerTimeHMSPicker$b;", "onOnTimePickerChangedListener", "setOnTimePickerChangedListener", "minSec", "setMinimumSeconds", "time", AbstractRouter.setTime, "Lcom/tplink/iot/databinding/LayoutTimeHmsPickerBinding;", "kotlin.jvm.PlatformType", "a", "Lcom/tplink/iot/databinding/LayoutTimeHmsPickerBinding;", "mBinding", "b", "I", "hourPickerScrollState", "c", "minPickerScrollState", "d", "secPickerScrollState", "e", "mMinSeconds", "f", "Lcom/tplink/iot/widget/viewgroup/InnerTimeHMSPicker$b;", "mOnTimePickerChangedListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class InnerTimeHMSPicker extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutTimeHmsPickerBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int hourPickerScrollState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int minPickerScrollState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int secPickerScrollState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mMinSeconds;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b mOnTimePickerChangedListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f63936g;

    /* JADX INFO: compiled from: InnerTimeHMSPicker.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/InnerTimeHMSPicker$b;", "", "", "time", "Lpf0/j;", "P1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void P1(int i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InnerTimeHMSPicker(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void G() {
        final LayoutTimeHmsPickerBinding layoutTimeHmsPickerBinding = this.mBinding;
        post(new Runnable() { // from class: com.tplink.iot.widget.viewgroup.l
            @Override // java.lang.Runnable
            public final void run() {
                InnerTimeHMSPicker.K(layoutTimeHmsPickerBinding, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(LayoutTimeHmsPickerBinding layoutTimeHmsPickerBinding, InnerTimeHMSPicker this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        NumberPickerView numberPickerView = layoutTimeHmsPickerBinding.f38272a;
        numberPickerView.setHintText(numberPickerView.getValue() == 1 ? this$0.getContext().getString(R.string.common_hr) : this$0.getContext().getString(R.string.plug_time_unit_hrs));
    }

    private final void M() {
        LayoutTimeHmsPickerBinding layoutTimeHmsPickerBinding = this.mBinding;
        if (this.hourPickerScrollState == 0 && this.minPickerScrollState == 0 && this.secPickerScrollState == 0) {
            if (getTime() == 0) {
                layoutTimeHmsPickerBinding.f38273b.Y(1);
            } else {
                post(new Runnable() { // from class: com.tplink.iot.widget.viewgroup.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        InnerTimeHMSPicker.N(this.f64056a);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(InnerTimeHMSPicker this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int time = this$0.getTime();
        int i11 = this$0.mMinSeconds;
        if (time >= i11) {
            b bVar = this$0.mOnTimePickerChangedListener;
            if (bVar != null) {
                bVar.P1(time);
                return;
            }
            return;
        }
        this$0.setTime(i11);
        b bVar2 = this$0.mOnTimePickerChangedListener;
        if (bVar2 != null) {
            bVar2.P1(time);
        }
    }

    private final void O() {
        LayoutTimeHmsPickerBinding layoutTimeHmsPickerBinding = this.mBinding;
        layoutTimeHmsPickerBinding.f38272a.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.iot.widget.viewgroup.i
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView, int i11) {
                InnerTimeHMSPicker.P(this.f64051a, numberPickerView, i11);
            }
        });
        layoutTimeHmsPickerBinding.f38273b.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.iot.widget.viewgroup.j
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView, int i11) {
                InnerTimeHMSPicker.S(this.f64052a, numberPickerView, i11);
            }
        });
        layoutTimeHmsPickerBinding.f38274c.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.iot.widget.viewgroup.k
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView, int i11) {
                InnerTimeHMSPicker.V(this.f64053a, numberPickerView, i11);
            }
        });
        if (n00.a.d(getContext())) {
            layoutTimeHmsPickerBinding.f38275d.setVisibility(8);
            layoutTimeHmsPickerBinding.f38276e.setVisibility(0);
            layoutTimeHmsPickerBinding.f38277f.setVisibility(8);
            layoutTimeHmsPickerBinding.f38278g.setVisibility(0);
            layoutTimeHmsPickerBinding.f38279i.setVisibility(8);
            layoutTimeHmsPickerBinding.f38280k.setVisibility(0);
            layoutTimeHmsPickerBinding.f38281o.setVisibility(8);
            layoutTimeHmsPickerBinding.f38282p.setVisibility(0);
            layoutTimeHmsPickerBinding.f38283q.setVisibility(8);
            layoutTimeHmsPickerBinding.f38284r.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(InnerTimeHMSPicker this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.hourPickerScrollState = i11;
        this$0.G();
        this$0.M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(InnerTimeHMSPicker this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.minPickerScrollState = i11;
        this$0.M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(InnerTimeHMSPicker this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.secPickerScrollState = i11;
        this$0.M();
    }

    private final void W() {
        LayoutTimeHmsPickerBinding layoutTimeHmsPickerBinding = this.mBinding;
        layoutTimeHmsPickerBinding.f38272a.S(v.c());
        layoutTimeHmsPickerBinding.f38273b.S(v.j());
        layoutTimeHmsPickerBinding.f38274c.S(v.j());
    }

    private final int getTime() {
        LayoutTimeHmsPickerBinding layoutTimeHmsPickerBinding = this.mBinding;
        return (layoutTimeHmsPickerBinding.f38272a.getValue() * 3600) + (layoutTimeHmsPickerBinding.f38273b.getValue() * 60) + layoutTimeHmsPickerBinding.f38274c.getValue();
    }

    public final void setMinimumSeconds(int i11) {
        this.mMinSeconds = i11;
    }

    public final void setOnTimePickerChangedListener(b onOnTimePickerChangedListener) {
        kotlin.jvm.internal.j.h(onOnTimePickerChangedListener, "onOnTimePickerChangedListener");
        this.mOnTimePickerChangedListener = onOnTimePickerChangedListener;
    }

    public final void setTime(int i11) {
        int iMin = Math.min(86399, Math.max(0, i11));
        int i12 = iMin / 3600;
        int i13 = iMin % 3600;
        LayoutTimeHmsPickerBinding layoutTimeHmsPickerBinding = this.mBinding;
        layoutTimeHmsPickerBinding.f38272a.setValue(i12);
        layoutTimeHmsPickerBinding.f38273b.setValue(i13 / 60);
        layoutTimeHmsPickerBinding.f38274c.setValue(i13 % 60);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InnerTimeHMSPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerTimeHMSPicker(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63936g = new LinkedHashMap();
        this.mBinding = (LayoutTimeHmsPickerBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_time_hms_picker, this, true);
        W();
        O();
        setTime(60);
        G();
    }

    public /* synthetic */ InnerTimeHMSPicker(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
