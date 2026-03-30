package com.tplink.iot.widget.ths;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: THSComfortRangeControlView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0002\u0018\u0004B\u001b\u0012\u0006\u0010:\u001a\u00020\u0019\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>J\b\u0010\u0004\u001a\u00020\u0003H\u0002J&\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0005J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0006\u0010\u0018\u001a\u00020\u0003R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001dR\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010&\u001a\u0004\b2\u0010(\"\u0004\b3\u0010*R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010&\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*R\u0018\u00109\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006@"}, d2 = {"Lcom/tplink/iot/widget/ths/THSComfortRangeControlView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "b", "", "min", "max", "value", "", "unit", "setUnitAndRange", "Lcom/tplink/iot/widget/ths/THSComfortRangeControlView$a;", "clickListener", "setOnClickListener", "newMin", "setMinWithCheck", "newMax", "setMaxWithCheck", "newValue", "setValueWithCheck", "Landroid/view/View;", "v", "onClick", "a", "Landroid/content/Context;", "Landroid/content/Context;", "mContext", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "ivMinus", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "tvValue", "d", "ivAdd", "e", "I", "getValue", "()I", "setValue", "(I)V", "f", "Ljava/lang/String;", "getUnit", "()Ljava/lang/String;", "setUnit", "(Ljava/lang/String;)V", "g", "getMin", "setMin", "i", "getMax", "setMax", "k", "Lcom/tplink/iot/widget/ths/THSComfortRangeControlView$a;", "mCLickListener", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSComfortRangeControlView extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivMinus;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextView tvValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivAdd;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int value;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String unit;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int min;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int max;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private a mCLickListener;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f63609o;

    /* JADX INFO: compiled from: THSComfortRangeControlView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/widget/ths/THSComfortRangeControlView$a;", "", "Lpf0/j;", "b", "a", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();

        void b();

        void c();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public THSComfortRangeControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f63609o = new LinkedHashMap();
        this.mContext = context;
        this.unit = "";
        this.max = 200;
        LayoutInflater.from(context).inflate(R.layout.view_ths_comfort_range_control, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.iv_minus);
        j.g(viewFindViewById, "findViewById(R.id.iv_minus)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.ivMinus = imageView;
        View viewFindViewById2 = findViewById(R.id.tv_value);
        j.g(viewFindViewById2, "findViewById(R.id.tv_value)");
        TextView textView = (TextView) viewFindViewById2;
        this.tvValue = textView;
        View viewFindViewById3 = findViewById(R.id.iv_add);
        j.g(viewFindViewById3, "findViewById(R.id.iv_add)");
        ImageView imageView2 = (ImageView) viewFindViewById3;
        this.ivAdd = imageView2;
        imageView.setOnClickListener(this);
        imageView2.setOnClickListener(this);
        textView.setOnClickListener(this);
        if (m.i()) {
            imageView.setImageResource(R.drawable.bt_minus_kasa);
            imageView2.setImageResource(R.drawable.bt_add_kasa);
        }
    }

    private final void b() {
        TextView textView = this.tvValue;
        p pVar = p.f81172a;
        String str = String.format("%d%s", Arrays.copyOf(new Object[]{Integer.valueOf(this.value), this.unit}, 2));
        j.g(str, "format(format, *args)");
        textView.setText(str);
        if (this.value <= this.min) {
            this.ivMinus.setEnabled(false);
            this.ivMinus.setImageResource(R.mipmap.minus_disable);
        } else {
            this.ivMinus.setEnabled(true);
            this.ivMinus.setImageResource(m.i() ? R.drawable.bt_minus_kasa : R.mipmap.minus);
        }
        if (this.value >= this.max) {
            this.ivAdd.setEnabled(false);
            this.ivAdd.setImageResource(R.mipmap.add_disable);
        } else {
            this.ivAdd.setEnabled(true);
            this.ivAdd.setImageResource(m.i() ? R.drawable.bt_add_kasa : R.mipmap.add);
        }
    }

    public final void a() {
        int i11 = this.value;
        int i12 = this.max;
        if (i11 > i12) {
            this.value = i12;
        } else {
            int i13 = this.min;
            if (i11 < i13) {
                this.value = i13;
            }
        }
        b();
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    public final String getUnit() {
        return this.unit;
    }

    public final int getValue() {
        return this.value;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_minus) {
            this.value--;
            a aVar2 = this.mCLickListener;
            if (aVar2 != null) {
                aVar2.a();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_add) {
            this.value++;
            a aVar3 = this.mCLickListener;
            if (aVar3 != null) {
                aVar3.b();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_value && (aVar = this.mCLickListener) != null) {
            aVar.c();
        }
        b();
    }

    public final void setMax(int i11) {
        this.max = i11;
    }

    public final void setMaxWithCheck(int i11) {
        if (i11 >= this.min) {
            this.max = i11;
            a();
        }
    }

    public final void setMin(int i11) {
        this.min = i11;
    }

    public final void setMinWithCheck(int i11) {
        if (i11 <= this.max) {
            this.min = i11;
            a();
        }
    }

    public final void setOnClickListener(a clickListener) {
        j.h(clickListener, "clickListener");
        this.mCLickListener = clickListener;
    }

    public final void setUnit(String str) {
        j.h(str, "<set-?>");
        this.unit = str;
    }

    public final void setUnitAndRange(int i11, int i12, int i13, String unit) {
        j.h(unit, "unit");
        this.min = i11;
        this.max = i12;
        this.value = i13;
        this.unit = unit;
        b();
    }

    public final void setValue(int i11) {
        this.value = i11;
    }

    public final void setValueWithCheck(int i11) {
        int i12 = this.min;
        boolean z11 = false;
        if (i11 <= this.max && i12 <= i11) {
            z11 = true;
        }
        if (z11) {
            this.value = i11;
            a();
        }
    }
}
