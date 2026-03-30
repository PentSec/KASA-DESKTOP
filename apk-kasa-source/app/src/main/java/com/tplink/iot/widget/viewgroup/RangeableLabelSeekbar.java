package com.tplink.iot.widget.viewgroup;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.databinding.LayoutLabelSeekbarBinding;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RangeableLabelSeekbar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001$B'\b\u0007\u0012\u0006\u00107\u001a\u000206\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u0012\b\b\u0002\u0010:\u001a\u00020\u0002¢\u0006\u0004\b;\u0010<J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\bJ0\u0010\u0011\u001a\u00020\u00042\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u000f2\b\b\u0002\u0010\r\u001a\u00020\bJ\u001a\u0010\u0015\u001a\u00020\u00042\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u0012J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0017\u001a\u00020\u0002J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0002J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0002J\u0016\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002J\u0006\u0010\u001d\u001a\u00020\u0002J\u0006\u0010\u001e\u001a\u00020\u0002R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\"\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0016\u00105\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u0006="}, d2 = {"Lcom/tplink/iot/widget/viewgroup/RangeableLabelSeekbar;", "Landroid/widget/LinearLayout;", "", "value", "Lpf0/j;", "f", "visibility", "setVisibility", "", "show", "setShowDivider", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, NotificationCompat.CATEGORY_CALL, "setOnSeekBarChangeListener", "Lkotlin/Function3;", "Landroid/widget/SeekBar;", "setOnProgressChangedListener", "Lkotlin/Function1;", "", "transformer", "setValueTextTransformer", "setValue", "getValue", "max", "setMaxValue", "min", "setMinValue", "setMinAndMaxValue", "getMaxValue", "getMinValue", "Lcom/tplink/iot/databinding/LayoutLabelSeekbarBinding;", "a", "Lcom/tplink/iot/databinding/LayoutLabelSeekbarBinding;", "mBinding", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "mTvProgress", "c", "Landroid/widget/SeekBar;", "mSeekBar", "Lcom/tplink/iot/widget/viewgroup/RangeableLabelSeekbar$b;", "d", "Lcom/tplink/iot/widget/viewgroup/RangeableLabelSeekbar$b;", "mTransformer", "e", "Lyf0/l;", "mValueTextTransformer", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "mListener", "g", "Z", "mShowDivider", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RangeableLabelSeekbar extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutLabelSeekbarBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextView mTvProgress;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SeekBar mSeekBar;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b mTransformer;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private yf0.l<? super Integer, String> mValueTextTransformer;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private SeekBar.OnSeekBarChangeListener mListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mShowDivider;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f63999i;

    /* JADX INFO: compiled from: RangeableLabelSeekbar.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/widget/viewgroup/RangeableLabelSeekbar$a", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "seekBar", "", NotificationCompat.CATEGORY_PROGRESS, "", "fromUser", "Lpf0/j;", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            RangeableLabelSeekbar rangeableLabelSeekbar = RangeableLabelSeekbar.this;
            rangeableLabelSeekbar.f(rangeableLabelSeekbar.getValue());
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = RangeableLabelSeekbar.this.mListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(seekBar, i11, z11);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = RangeableLabelSeekbar.this.mListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = RangeableLabelSeekbar.this.mListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStopTrackingTouch(seekBar);
            }
        }
    }

    /* JADX INFO: compiled from: RangeableLabelSeekbar.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004J\u0016\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004R$\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/RangeableLabelSeekbar$b;", "", "Lpf0/j;", "i", "", "min", "g", "max", "f", "h", "d", "actualVal", "e", NotificationCompat.CATEGORY_PROGRESS, "a", "<set-?>", "I", "c", "()I", "mActualMin", "b", "mActualMax", "mMaxProgress", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int mActualMax = 100;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private int mActualMin;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int mMaxProgress = 100 - this.mActualMin;

        private final void i() {
            this.mMaxProgress = this.mActualMax - this.mActualMin;
        }

        public final int a(int progress) {
            return progress + this.mActualMin;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getMActualMax() {
            return this.mActualMax;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getMActualMin() {
            return this.mActualMin;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getMMaxProgress() {
            return this.mMaxProgress;
        }

        public final int e(int actualVal) {
            return actualVal - this.mActualMin;
        }

        public final void f(int i11) {
            this.mActualMax = i11;
            i();
        }

        public final void g(int i11) {
            this.mActualMin = i11;
            i();
        }

        public final void h(int i11, int i12) {
            this.mActualMin = i11;
            this.mActualMax = i12;
            i();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeableLabelSeekbar(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(RangeableLabelSeekbar this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.f(this$0.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(int i11) {
        this.mTvProgress.setText(this.mValueTextTransformer.invoke(Integer.valueOf(i11)));
        this.mTvProgress.measure(0, 0);
        int iMin = Math.min(Math.max(0, (int) (((((this.mSeekBar.getWidth() - this.mSeekBar.getPaddingLeft()) - this.mSeekBar.getPaddingRight()) * (this.mSeekBar.getProgress() / this.mSeekBar.getMax())) + this.mSeekBar.getPaddingLeft()) - (this.mTvProgress.getMeasuredWidth() / 2.0f))), this.mSeekBar.getWidth() - this.mTvProgress.getMeasuredWidth());
        ViewGroup.LayoutParams layoutParams = this.mSeekBar.getLayoutParams();
        int marginStart = iMin + (layoutParams instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams) : 0);
        TextView textView = this.mTvProgress;
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
        layoutParams3.setMarginStart(marginStart);
        textView.setLayoutParams(layoutParams3);
    }

    public static /* synthetic */ void setOnProgressChangedListener$default(RangeableLabelSeekbar rangeableLabelSeekbar, yf0.q qVar, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        rangeableLabelSeekbar.setOnProgressChangedListener(qVar, z11);
    }

    public static /* synthetic */ void setOnSeekBarChangeListener$default(RangeableLabelSeekbar rangeableLabelSeekbar, SeekBar.OnSeekBarChangeListener onSeekBarChangeListener, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        rangeableLabelSeekbar.setOnSeekBarChangeListener(onSeekBarChangeListener, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setVisibility$lambda$2(RangeableLabelSeekbar this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.f(this$0.getValue());
    }

    public final int getMaxValue() {
        return this.mTransformer.getMActualMax();
    }

    public final int getMinValue() {
        return this.mTransformer.getMActualMin();
    }

    public final int getValue() {
        return this.mTransformer.a(this.mSeekBar.getProgress());
    }

    public final void setMaxValue(int i11) {
        this.mTransformer.f(i11);
        this.mSeekBar.setMax(this.mTransformer.getMMaxProgress());
    }

    public final void setMinAndMaxValue(int i11, int i12) {
        this.mTransformer.h(i11, i12);
        this.mSeekBar.setMax(this.mTransformer.getMMaxProgress());
    }

    public final void setMinValue(int i11) {
        this.mTransformer.g(i11);
        this.mSeekBar.setMax(this.mTransformer.getMMaxProgress());
    }

    public final void setOnProgressChangedListener(yf0.q<? super SeekBar, ? super Integer, ? super Boolean, pf0.j> listener, boolean z11) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mListener = new c(listener);
        if (z11) {
            SeekBar seekBar = this.mSeekBar;
            listener.invoke(seekBar, Integer.valueOf(seekBar.getProgress()), Boolean.FALSE);
        }
    }

    public final void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener listener, boolean z11) {
        kotlin.jvm.internal.j.h(listener, "listener");
        if (z11) {
            SeekBar seekBar = this.mSeekBar;
            listener.onProgressChanged(seekBar, seekBar.getProgress(), false);
        }
        this.mListener = listener;
    }

    public final void setShowDivider(boolean z11) {
        this.mShowDivider = z11;
        View view = this.mBinding.f37436a;
        kotlin.jvm.internal.j.g(view, "mBinding.divider");
        view.setVisibility(z11 ? 0 : 8);
    }

    public final void setValue(int i11) {
        this.mSeekBar.setProgress(this.mTransformer.e(i11));
    }

    public final void setValueTextTransformer(yf0.l<? super Integer, String> transformer) {
        kotlin.jvm.internal.j.h(transformer, "transformer");
        this.mValueTextTransformer = transformer;
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        if (i11 == 0) {
            this.mSeekBar.post(new Runnable() { // from class: com.tplink.iot.widget.viewgroup.p
                @Override // java.lang.Runnable
                public final void run() {
                    RangeableLabelSeekbar.setVisibility$lambda$2(this.f64060a);
                }
            });
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RangeableLabelSeekbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RangeableLabelSeekbar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63999i = new LinkedHashMap();
        LayoutLabelSeekbarBinding layoutLabelSeekbarBindingD = LayoutLabelSeekbarBinding.d(LayoutInflater.from(context), this, true);
        kotlin.jvm.internal.j.g(layoutLabelSeekbarBindingD, "inflate(LayoutInflater.from(context), this, true)");
        this.mBinding = layoutLabelSeekbarBindingD;
        TextView textView = layoutLabelSeekbarBindingD.f37438c;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvProgress");
        this.mTvProgress = textView;
        SeekBar seekBar = layoutLabelSeekbarBindingD.f37437b;
        kotlin.jvm.internal.j.g(seekBar, "mBinding.seekBar");
        this.mSeekBar = seekBar;
        this.mTransformer = new b();
        this.mValueTextTransformer = new yf0.l<Integer, String>() { // from class: com.tplink.iot.widget.viewgroup.RangeableLabelSeekbar$mValueTextTransformer$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ String invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final String invoke(int i12) {
                kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i12)}, 1));
                kotlin.jvm.internal.j.g(str, "format(format, *args)");
                return str;
            }
        };
        this.mShowDivider = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.RangeableLabelSeekbar);
        setShowDivider(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
        seekBar.setOnSeekBarChangeListener(new a());
        setMaxValue(100);
        seekBar.post(new Runnable() { // from class: com.tplink.iot.widget.viewgroup.o
            @Override // java.lang.Runnable
            public final void run() {
                RangeableLabelSeekbar.c(this.f64059a);
            }
        });
    }

    /* JADX INFO: compiled from: RangeableLabelSeekbar.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/widget/viewgroup/RangeableLabelSeekbar$c", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "seekBar", "", NotificationCompat.CATEGORY_PROGRESS, "", "fromUser", "Lpf0/j;", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ yf0.q<SeekBar, Integer, Boolean, pf0.j> f64004a;

        /* JADX WARN: Multi-variable type inference failed */
        c(yf0.q<? super SeekBar, ? super Integer, ? super Boolean, pf0.j> qVar) {
            this.f64004a = qVar;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            kotlin.jvm.internal.j.h(seekBar, "seekBar");
            this.f64004a.invoke(seekBar, Integer.valueOf(i11), Boolean.valueOf(z11));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public /* synthetic */ RangeableLabelSeekbar(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
