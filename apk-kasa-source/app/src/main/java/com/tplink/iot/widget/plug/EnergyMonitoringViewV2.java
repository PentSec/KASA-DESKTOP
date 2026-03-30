package com.tplink.iot.widget.plug;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.timepicker.TimeModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.tplink.iot.databinding.ViewEnergyMonitoringV2Binding;
import com.tplink.kasa_android.R;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyUsageResult;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.p;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.v;

/* JADX INFO: compiled from: EnergyMonitoringViewV2.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001dB'\b\u0007\u0012\u0006\u0010F\u001a\u00020E\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010G\u0012\b\b\u0002\u0010I\u001a\u00020\u000b¢\u0006\u0004\bJ\u0010KJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\f\u0010\n\u001a\u00020\u0004*\u00020\u0004H\u0002J\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015J\u0010\u0010\u0019\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u0018J\u000e\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0015R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u00103R\"\u0010;\u001a\u0002058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010A\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010,\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0018\u0010C\u001a\u00020\u0004*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010BR\u0018\u0010D\u001a\u00020\u0004*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010B¨\u0006L"}, d2 = {"Lcom/tplink/iot/widget/plug/EnergyMonitoringViewV2;", "Landroid/widget/RelativeLayout;", "", "data", "", "unit", "Landroid/text/SpannableString;", "j", "dataStr", "k", "l", "", "power", "Lpf0/j;", "n", "(Ljava/lang/Integer;)V", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyUsageResult;", "energyUsage", "o", FirebaseAnalytics.Param.CURRENCY, "m", "", "showCurrentPower", "g", "Lcom/tplink/iot/widget/plug/EnergyMonitoringViewV2$a;", "setClickListener", PreviewAudio.AUDIO_ENABLE, "setBillSettingEnable", "Lcom/tplink/iot/databinding/ViewEnergyMonitoringV2Binding;", "a", "Lcom/tplink/iot/databinding/ViewEnergyMonitoringV2Binding;", "mBinding", "Landroid/text/style/AbsoluteSizeSpan;", "b", "Landroid/text/style/AbsoluteSizeSpan;", "textSizeSpan", "Landroid/text/style/ForegroundColorSpan;", "c", "Landroid/text/style/ForegroundColorSpan;", "textColorSpan", "d", "I", "unitSize", "e", "Ljava/lang/String;", "unitPower", "f", "unitKwh", "unitH", "i", "Z", "Lcom/tplink/iot/widget/plug/EnergyMonitoringViewV2$a;", "mOnClickListener", "", "F", "getBill", "()F", "setBill", "(F)V", "bill", "p", "getMCurrency", "()Ljava/lang/String;", "setMCurrency", "(Ljava/lang/String;)V", "mCurrency", "(I)Ljava/lang/String;", "kWh", "h", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyMonitoringViewV2 extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewEnergyMonitoringV2Binding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AbsoluteSizeSpan textSizeSpan;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ForegroundColorSpan textColorSpan;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int unitSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String unitPower;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String unitKwh;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String unitH;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean showCurrentPower;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private a mOnClickListener;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private float bill;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String mCurrency;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f63468q;

    /* JADX INFO: compiled from: EnergyMonitoringViewV2.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/widget/plug/EnergyMonitoringViewV2$a;", "", "Lpf0/j;", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void d();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnergyMonitoringViewV2(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(EnergyMonitoringViewV2 this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        a aVar = this$0.mOnClickListener;
        if (aVar != null) {
            aVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(EnergyMonitoringViewV2 this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        a aVar = this$0.mOnClickListener;
        if (aVar != null) {
            aVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(EnergyMonitoringViewV2 this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        a aVar = this$0.mOnClickListener;
        if (aVar != null) {
            aVar.d();
        }
    }

    private final String h(int i11) {
        p pVar = p.f81172a;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i11 / 60.0f)}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        return l(str);
    }

    private final String i(int i11) {
        float f11 = i11 / 1000.0f;
        if (f11 >= 0.001f) {
            p pVar = p.f81172a;
            String str = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f11)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            return l(str);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('<');
        p pVar2 = p.f81172a;
        String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(0.001f)}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        sb2.append(str2);
        return sb2.toString();
    }

    private final SpannableString j(Number data, String unit) {
        String str;
        if (data.intValue() < 1) {
            p pVar = p.f81172a;
            str = String.format("%s%d", Arrays.copyOf(new Object[]{SimpleComparison.LESS_THAN_OPERATION, 1}, 2));
        } else {
            p pVar2 = p.f81172a;
            str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{data}, 1));
        }
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        return k(str, unit);
    }

    private final SpannableString k(String dataStr, String unit) {
        SpannableString spannableString = new SpannableString(dataStr + unit);
        spannableString.setSpan(this.textSizeSpan, 0, dataStr.length(), 33);
        spannableString.setSpan(this.textColorSpan, 0, spannableString.length(), 34);
        return spannableString;
    }

    private final String l(String str) {
        String strG0 = StringsKt__StringsKt.G0(str, '0');
        if (!(strG0.length() > 0) || Character.isDigit(v.J0(strG0))) {
            return strG0;
        }
        String strSubstring = strG0.substring(0, strG0.length() - 1);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final void g(boolean z11) {
        this.showCurrentPower = z11;
        ViewEnergyMonitoringV2Binding viewEnergyMonitoringV2Binding = this.mBinding;
        TextView tvTodayRuntime = viewEnergyMonitoringV2Binding.f38655g;
        kotlin.jvm.internal.j.g(tvTodayRuntime, "tvTodayRuntime");
        tvTodayRuntime.setVisibility(z11 ^ true ? 0 : 8);
        TextView tvMonthRuntime = viewEnergyMonitoringV2Binding.f38651c;
        kotlin.jvm.internal.j.g(tvMonthRuntime, "tvMonthRuntime");
        tvMonthRuntime.setVisibility(z11 ^ true ? 0 : 8);
        ImageView ivEdit = viewEnergyMonitoringV2Binding.f38649a;
        kotlin.jvm.internal.j.g(ivEdit, "ivEdit");
        ivEdit.setVisibility(z11 ^ true ? 0 : 8);
        if (z11) {
            viewEnergyMonitoringV2Binding.f38653e.setText(R.string.pem_current_power);
        } else {
            viewEnergyMonitoringV2Binding.f38653e.setText(R.string.bill_of_this_month);
        }
    }

    public final float getBill() {
        return this.bill;
    }

    public final String getMCurrency() {
        return this.mCurrency;
    }

    public final void m(String currency) {
        kotlin.jvm.internal.j.h(currency, "currency");
        if (this.showCurrentPower) {
            return;
        }
        this.mCurrency = currency;
        this.mBinding.f38652d.setText(j(Float.valueOf(this.bill), currency));
    }

    public final void n(Integer power) {
        if (power == null) {
            this.mBinding.f38652d.setText("--");
        } else {
            this.mBinding.f38652d.setText(j(power, this.unitPower));
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void o(EnergyUsageResult energyUsageResult) {
        String string;
        Double dValueOf = Double.valueOf(0.01d);
        if (energyUsageResult == null) {
            ViewEnergyMonitoringV2Binding viewEnergyMonitoringV2Binding = this.mBinding;
            viewEnergyMonitoringV2Binding.f38654f.setText(k(i(0), this.unitKwh));
            viewEnergyMonitoringV2Binding.f38650b.setText(k(i(0), this.unitKwh));
            viewEnergyMonitoringV2Binding.f38655g.setText(getContext().getString(R.string.plug_runtime) + ' ' + h(0) + this.unitH);
            viewEnergyMonitoringV2Binding.f38651c.setText(getContext().getString(R.string.plug_runtime) + ' ' + h(0) + this.unitH);
            if (this.showCurrentPower) {
                return;
            }
            this.bill = 0.0f;
            TextView textView = viewEnergyMonitoringV2Binding.f38652d;
            StringBuilder sb2 = new StringBuilder();
            sb2.append('<');
            p pVar = p.f81172a;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{dValueOf}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            sb2.append(str);
            textView.setText(k(sb2.toString(), this.mCurrency));
            return;
        }
        ViewEnergyMonitoringV2Binding viewEnergyMonitoringV2Binding2 = this.mBinding;
        viewEnergyMonitoringV2Binding2.f38654f.setText(k(i(energyUsageResult.getTodayEnergy()), this.unitKwh));
        viewEnergyMonitoringV2Binding2.f38650b.setText(k(i(energyUsageResult.getMonthEnergy()), this.unitKwh));
        viewEnergyMonitoringV2Binding2.f38655g.setText(getContext().getString(R.string.plug_runtime) + ' ' + h(energyUsageResult.getTodayRuntime()) + this.unitH);
        viewEnergyMonitoringV2Binding2.f38651c.setText(getContext().getString(R.string.plug_runtime) + ' ' + h(energyUsageResult.getMonthRuntime()) + this.unitH);
        if (this.showCurrentPower || energyUsageResult.getElectricityCharge() == null) {
            return;
        }
        float fFloatValue = energyUsageResult.getElectricityCharge().get(2).floatValue() / 1000.0f;
        this.bill = fFloatValue;
        TextView textView2 = viewEnergyMonitoringV2Binding2.f38652d;
        if (fFloatValue > 0.01f) {
            p pVar2 = p.f81172a;
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
            kotlin.jvm.internal.j.g(str2, "format(format, *args)");
            string = l(str2);
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append('<');
            p pVar3 = p.f81172a;
            String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{dValueOf}, 1));
            kotlin.jvm.internal.j.g(str3, "format(format, *args)");
            sb3.append(str3);
            string = sb3.toString();
        }
        textView2.setText(k(string, this.mCurrency));
    }

    public final void setBill(float f11) {
        this.bill = f11;
    }

    public final void setBillSettingEnable(boolean z11) {
        ViewEnergyMonitoringV2Binding viewEnergyMonitoringV2Binding = this.mBinding;
        viewEnergyMonitoringV2Binding.f38653e.setAlpha(z11 ? 1.0f : 0.4f);
        viewEnergyMonitoringV2Binding.f38652d.setAlpha(z11 ? 1.0f : 0.4f);
        viewEnergyMonitoringV2Binding.f38649a.setAlpha(z11 ? 1.0f : 0.4f);
    }

    public final void setClickListener(a aVar) {
        this.mOnClickListener = aVar;
    }

    public final void setMCurrency(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.mCurrency = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnergyMonitoringViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnergyMonitoringViewV2(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63468q = new LinkedHashMap();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.view_energy_monitoring_v2, this, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(LayoutInflater.f…  this,\n            true)");
        ViewEnergyMonitoringV2Binding viewEnergyMonitoringV2Binding = (ViewEnergyMonitoringV2Binding) viewDataBindingInflate;
        this.mBinding = viewEnergyMonitoringV2Binding;
        this.textSizeSpan = new AbsoluteSizeSpan(a30.d.a(20, context));
        this.textColorSpan = new ForegroundColorSpan(ContextCompat.getColor(context, R.color.common_black));
        this.unitSize = a30.d.a(16, context);
        String string = context.getString(R.string.power_unit_W);
        kotlin.jvm.internal.j.g(string, "context.getString(R.string.power_unit_W)");
        this.unitPower = string;
        String string2 = context.getString(R.string.power_unit);
        kotlin.jvm.internal.j.g(string2, "context.getString(R.string.power_unit)");
        this.unitKwh = string2;
        String string3 = context.getString(R.string.time_h);
        kotlin.jvm.internal.j.g(string3, "context.getString(R.string.time_h)");
        this.unitH = string3;
        this.mCurrency = "";
        viewEnergyMonitoringV2Binding.f38653e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.plug.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnergyMonitoringViewV2.d(this.f63490a, view);
            }
        });
        viewEnergyMonitoringV2Binding.f38652d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.plug.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnergyMonitoringViewV2.e(this.f63491a, view);
            }
        });
        viewEnergyMonitoringV2Binding.f38649a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.plug.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnergyMonitoringViewV2.f(this.f63492a, view);
            }
        });
    }

    public /* synthetic */ EnergyMonitoringViewV2(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
