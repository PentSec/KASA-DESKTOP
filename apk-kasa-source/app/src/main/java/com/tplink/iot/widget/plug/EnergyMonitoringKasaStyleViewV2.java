package com.tplink.iot.widget.plug;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.databinding.ViewEnergyMonitoringV2KasaStyleBinding;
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

/* JADX INFO: compiled from: EnergyMonitoringKasaStyleViewV2.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0013B'\b\u0007\u0012\u0006\u0010<\u001a\u00020;\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=\u0012\b\b\u0002\u0010?\u001a\u00020\u001e¢\u0006\u0004\b@\u0010AJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\f\u0010\u0007\u001a\u00020\u0002*\u00020\u0002H\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J\u0010\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fR\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010(\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010#R\u0016\u0010*\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00107\u001a\n 5*\u0004\u0018\u00010\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010#R\u0018\u0010:\u001a\u00020\u0002*\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0018\u00108\u001a\u00020\u0002*\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u00109¨\u0006B"}, d2 = {"Lcom/tplink/iot/widget/plug/EnergyMonitoringKasaStyleViewV2;", "Landroid/widget/RelativeLayout;", "", "dataStr", "unit", "Landroid/text/SpannableString;", "i", "j", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyUsageResult;", "energyUsage", "Lpf0/j;", "k", "Lcom/tplink/iot/widget/plug/EnergyMonitoringKasaStyleViewV2$a;", "l", "setClickListener", "", PreviewAudio.AUDIO_ENABLE, "setBillSettingEnable", "Lcom/tplink/iot/databinding/ViewEnergyMonitoringV2KasaStyleBinding;", "a", "Lcom/tplink/iot/databinding/ViewEnergyMonitoringV2KasaStyleBinding;", "mBinding", "Landroid/text/style/AbsoluteSizeSpan;", "b", "Landroid/text/style/AbsoluteSizeSpan;", "textSizeSpan", "Landroid/text/style/ForegroundColorSpan;", "c", "Landroid/text/style/ForegroundColorSpan;", "textColorSpan", "", "d", "I", "unitSize", "e", "Ljava/lang/String;", "unitPower", "f", "unitKwh", "g", "unitH", "Z", "showCurrentPower", "Lcom/tplink/iot/widget/plug/EnergyMonitoringKasaStyleViewV2$a;", "mOnClickListener", "", "o", "F", "getBill", "()F", "setBill", "(F)V", "bill", "kotlin.jvm.PlatformType", "p", "symbol", "h", "(I)Ljava/lang/String;", "kWh", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyMonitoringKasaStyleViewV2 extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewEnergyMonitoringV2KasaStyleBinding mBinding;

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
    private String symbol;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f63456q;

    /* JADX INFO: compiled from: EnergyMonitoringKasaStyleViewV2.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/widget/plug/EnergyMonitoringKasaStyleViewV2$a;", "", "Lpf0/j;", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void d();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnergyMonitoringKasaStyleViewV2(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(EnergyMonitoringKasaStyleViewV2 this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        a aVar = this$0.mOnClickListener;
        if (aVar != null) {
            aVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(EnergyMonitoringKasaStyleViewV2 this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        a aVar = this$0.mOnClickListener;
        if (aVar != null) {
            aVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(EnergyMonitoringKasaStyleViewV2 this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        a aVar = this$0.mOnClickListener;
        if (aVar != null) {
            aVar.d();
        }
    }

    private final String g(int i11) {
        p pVar = p.f81172a;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(i11 / 60.0f)}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        return j(str);
    }

    private final String h(int i11) {
        float f11 = i11 / 1000.0f;
        if (f11 >= 0.001f) {
            p pVar = p.f81172a;
            String str = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f11)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            return j(str);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('<');
        p pVar2 = p.f81172a;
        String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(0.001f)}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        sb2.append(str2);
        return sb2.toString();
    }

    private final SpannableString i(String dataStr, String unit) {
        SpannableString spannableString = new SpannableString(dataStr + unit);
        spannableString.setSpan(this.textSizeSpan, 0, dataStr.length(), 33);
        spannableString.setSpan(this.textColorSpan, 0, spannableString.length(), 34);
        return spannableString;
    }

    private final String j(String str) {
        String strG0 = StringsKt__StringsKt.G0(str, '0');
        if (!(strG0.length() > 0) || Character.isDigit(v.J0(strG0))) {
            return strG0;
        }
        String strSubstring = strG0.substring(0, strG0.length() - 1);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final float getBill() {
        return this.bill;
    }

    @SuppressLint({"SetTextI18n"})
    public final void k(EnergyUsageResult energyUsageResult) {
        String string;
        Double dValueOf = Double.valueOf(0.01d);
        if (energyUsageResult == null) {
            ViewEnergyMonitoringV2KasaStyleBinding viewEnergyMonitoringV2KasaStyleBinding = this.mBinding;
            viewEnergyMonitoringV2KasaStyleBinding.f38667i.setText(i(h(0), this.unitKwh));
            viewEnergyMonitoringV2KasaStyleBinding.f38662c.setText(i(h(0), this.unitKwh));
            viewEnergyMonitoringV2KasaStyleBinding.f38668k.setText(getContext().getString(R.string.plug_runtime) + ' ' + g(0) + this.unitH);
            viewEnergyMonitoringV2KasaStyleBinding.f38663d.setText(getContext().getString(R.string.plug_runtime) + ' ' + g(0) + this.unitH);
            if (this.showCurrentPower) {
                return;
            }
            this.bill = 0.0f;
            TextView textView = viewEnergyMonitoringV2KasaStyleBinding.f38664e;
            StringBuilder sb2 = new StringBuilder();
            sb2.append('<');
            p pVar = p.f81172a;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{dValueOf}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            sb2.append(str);
            String string2 = sb2.toString();
            String symbol = this.symbol;
            kotlin.jvm.internal.j.g(symbol, "symbol");
            textView.setText(i(string2, symbol));
            return;
        }
        ViewEnergyMonitoringV2KasaStyleBinding viewEnergyMonitoringV2KasaStyleBinding2 = this.mBinding;
        viewEnergyMonitoringV2KasaStyleBinding2.f38667i.setText(i(h(energyUsageResult.getTodayEnergy()), this.unitKwh));
        viewEnergyMonitoringV2KasaStyleBinding2.f38662c.setText(i(h(energyUsageResult.getMonthEnergy()), this.unitKwh));
        viewEnergyMonitoringV2KasaStyleBinding2.f38668k.setText(getContext().getString(R.string.plug_runtime) + ' ' + g(energyUsageResult.getTodayRuntime()) + this.unitH);
        viewEnergyMonitoringV2KasaStyleBinding2.f38663d.setText(getContext().getString(R.string.plug_runtime) + ' ' + g(energyUsageResult.getMonthRuntime()) + this.unitH);
        if (this.showCurrentPower || energyUsageResult.getElectricityCharge() == null) {
            return;
        }
        float fFloatValue = energyUsageResult.getElectricityCharge().get(2).floatValue() / 1000.0f;
        this.bill = fFloatValue;
        TextView textView2 = viewEnergyMonitoringV2KasaStyleBinding2.f38664e;
        if (fFloatValue > 0.01f) {
            p pVar2 = p.f81172a;
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
            kotlin.jvm.internal.j.g(str2, "format(format, *args)");
            string = j(str2);
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append('<');
            p pVar3 = p.f81172a;
            String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{dValueOf}, 1));
            kotlin.jvm.internal.j.g(str3, "format(format, *args)");
            sb3.append(str3);
            string = sb3.toString();
        }
        String symbol2 = this.symbol;
        kotlin.jvm.internal.j.g(symbol2, "symbol");
        textView2.setText(i(string, symbol2));
    }

    public final void setBill(float f11) {
        this.bill = f11;
    }

    public final void setBillSettingEnable(boolean z11) {
        ViewEnergyMonitoringV2KasaStyleBinding viewEnergyMonitoringV2KasaStyleBinding = this.mBinding;
        viewEnergyMonitoringV2KasaStyleBinding.f38665f.setAlpha(z11 ? 1.0f : 0.4f);
        viewEnergyMonitoringV2KasaStyleBinding.f38664e.setAlpha(z11 ? 1.0f : 0.4f);
        viewEnergyMonitoringV2KasaStyleBinding.f38660a.setAlpha(z11 ? 1.0f : 0.4f);
    }

    public final void setClickListener(a aVar) {
        this.mOnClickListener = aVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnergyMonitoringKasaStyleViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnergyMonitoringKasaStyleViewV2(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63456q = new LinkedHashMap();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.view_energy_monitoring_v2_kasa_style, this, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(LayoutInflater.f…  this,\n            true)");
        ViewEnergyMonitoringV2KasaStyleBinding viewEnergyMonitoringV2KasaStyleBinding = (ViewEnergyMonitoringV2KasaStyleBinding) viewDataBindingInflate;
        this.mBinding = viewEnergyMonitoringV2KasaStyleBinding;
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
        this.symbol = yr.c.a(context);
        viewEnergyMonitoringV2KasaStyleBinding.f38665f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.plug.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnergyMonitoringKasaStyleViewV2.d(this.f63487a, view);
            }
        });
        viewEnergyMonitoringV2KasaStyleBinding.f38664e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.plug.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnergyMonitoringKasaStyleViewV2.e(this.f63488a, view);
            }
        });
        viewEnergyMonitoringV2KasaStyleBinding.f38660a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.plug.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnergyMonitoringKasaStyleViewV2.f(this.f63489a, view);
            }
        });
    }

    public /* synthetic */ EnergyMonitoringKasaStyleViewV2(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
