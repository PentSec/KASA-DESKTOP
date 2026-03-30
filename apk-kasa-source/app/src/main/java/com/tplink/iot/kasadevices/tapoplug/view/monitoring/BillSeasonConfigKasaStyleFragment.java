package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.FragmentBillSeasonConfigKasaStyleBinding;
import com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment;
import com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingActivity;
import com.tplink.iot.widget.plug.YearDatePicker;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.SeasonConfig;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: BillSeasonConfigKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b<\u0010=J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0007J\b\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0002J\u0012\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\f\u0010\u0015\u001a\u00020\u0005*\u00020\u0005H\u0002J\b\u0010\u0016\u001a\u00020\tH\u0002J\b\u0010\u0017\u001a\u00020\tH\u0016J\b\u0010\u0018\u001a\u00020\tH\u0017J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\tH\u0016J\b\u0010\u001b\u001a\u00020\tH\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\u0012\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016R\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010+\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0016\u00107\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00106R\u0016\u0010;\u001a\u0004\u0018\u0001088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006@"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSeasonConfigKasaStyleFragment;", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillBaseFragment;", "Lcom/tplink/iot/databinding/FragmentBillSeasonConfigKasaStyleBinding;", "", "bill", "", "re", "(Ljava/lang/Integer;)Ljava/lang/String;", "ve", "Lpf0/j;", "Fe", "", "changeCurrentStartData", "nf", "month", "day", "xe", "hasEdit", "Ze", "pos", "Ye", "jf", "pe", "kd", "initView", "getLayoutId", "onResume", "td", "jd", "Landroid/view/View;", "v", "onClick", "k", "I", "mPosition", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/SeasonConfig;", "o", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/SeasonConfig;", "mSeasonConfig", "p", "mOtherSeasonConfig", "q", "Ljava/lang/String;", "billUnit", "r", "Z", "isDivde", "Ljava/util/TimeZone;", "s", "Lpf0/f;", "De", "()Ljava/util/TimeZone;", "deviceTimeZone", "Ljava/util/Calendar;", "Ljava/util/Calendar;", "mCalendar", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Zc", "()Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "mOnMenuItemClickListener", "<init>", "()V", "x", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BillSeasonConfigKasaStyleFragment extends BillBaseFragment<FragmentBillSeasonConfigKasaStyleBinding> {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private SeasonConfig mSeasonConfig;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private SeasonConfig mOtherSeasonConfig;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private Calendar mCalendar;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f45180w = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String billUnit = "$";

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isDivde = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f deviceTimeZone = kotlin.b.b(new yf0.a<TimeZone>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSeasonConfigKasaStyleFragment$deviceTimeZone$2
        {
            super(0);
        }

        @Override // yf0.a
        public final TimeZone invoke() {
            return com.tplink.libbaseui.base.utils.z.d(this.this$0.cd().getDeviceRegion());
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSeasonConfigKasaStyleFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BillSeasonConfigKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSeasonConfigKasaStyleFragment$a;", "", "", "position", "", "deviceIdMD5", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSeasonConfigKasaStyleFragment;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final BillSeasonConfigKasaStyleFragment a(int position, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putInt("position", position);
            bundle.putString("device_id_md5", deviceIdMD5);
            BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment = new BillSeasonConfigKasaStyleFragment();
            billSeasonConfigKasaStyleFragment.setArguments(bundle);
            return billSeasonConfigKasaStyleFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: BillSeasonConfigKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSeasonConfigKasaStyleFragment$b", "Lcom/tplink/iot/widget/plug/YearDatePicker$a;", "", "currentMonth", "Lpf0/j;", "a", "currentDay", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements YearDatePicker.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentBillSeasonConfigKasaStyleBinding f45181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BillSeasonConfigKasaStyleFragment f45182b;

        b(FragmentBillSeasonConfigKasaStyleBinding fragmentBillSeasonConfigKasaStyleBinding, BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment) {
            this.f45181a = fragmentBillSeasonConfigKasaStyleBinding;
            this.f45182b = billSeasonConfigKasaStyleFragment;
        }

        @Override // com.tplink.iot.widget.plug.YearDatePicker.a
        public void a(int i11) {
            FragmentBillSeasonConfigKasaStyleBinding fragmentBillSeasonConfigKasaStyleBinding = this.f45181a;
            fragmentBillSeasonConfigKasaStyleBinding.X.setText(this.f45182b.xe(i11, fragmentBillSeasonConfigKasaStyleBinding.f31354y.getCurrentDay()));
            SeasonConfig seasonConfig = this.f45182b.mSeasonConfig;
            if (seasonConfig != null) {
                BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment = this.f45182b;
                seasonConfig.getPeriod().set(0, Integer.valueOf(i11));
                billSeasonConfigKasaStyleFragment.nf(true);
            }
            BillSeasonConfigKasaStyleFragment.ff(this.f45182b, false, 1, null);
            this.f45182b.Ye(0);
            this.f45182b.pe();
        }

        @Override // com.tplink.iot.widget.plug.YearDatePicker.a
        public void b(int i11) {
            FragmentBillSeasonConfigKasaStyleBinding fragmentBillSeasonConfigKasaStyleBinding = this.f45181a;
            fragmentBillSeasonConfigKasaStyleBinding.X.setText(this.f45182b.xe(fragmentBillSeasonConfigKasaStyleBinding.f31354y.getCurrentMonth(), i11));
            SeasonConfig seasonConfig = this.f45182b.mSeasonConfig;
            if (seasonConfig != null) {
                BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment = this.f45182b;
                seasonConfig.getPeriod().set(1, Integer.valueOf(i11));
                billSeasonConfigKasaStyleFragment.nf(true);
            }
            BillSeasonConfigKasaStyleFragment.ff(this.f45182b, false, 1, null);
            this.f45182b.Ye(0);
            this.f45182b.pe();
        }
    }

    /* JADX INFO: compiled from: BillSeasonConfigKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSeasonConfigKasaStyleFragment$c", "Lcom/tplink/iot/widget/plug/YearDatePicker$a;", "", "currentMonth", "Lpf0/j;", "a", "currentDay", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements YearDatePicker.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentBillSeasonConfigKasaStyleBinding f45183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BillSeasonConfigKasaStyleFragment f45184b;

        c(FragmentBillSeasonConfigKasaStyleBinding fragmentBillSeasonConfigKasaStyleBinding, BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment) {
            this.f45183a = fragmentBillSeasonConfigKasaStyleBinding;
            this.f45184b = billSeasonConfigKasaStyleFragment;
        }

        @Override // com.tplink.iot.widget.plug.YearDatePicker.a
        public void a(int i11) {
            FragmentBillSeasonConfigKasaStyleBinding fragmentBillSeasonConfigKasaStyleBinding = this.f45183a;
            fragmentBillSeasonConfigKasaStyleBinding.I.setText(this.f45184b.xe(i11, fragmentBillSeasonConfigKasaStyleBinding.f31340e.getCurrentDay()));
            SeasonConfig seasonConfig = this.f45184b.mSeasonConfig;
            if (seasonConfig != null) {
                BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment = this.f45184b;
                seasonConfig.getPeriod().set(2, Integer.valueOf(i11));
                BillSeasonConfigKasaStyleFragment.qf(billSeasonConfigKasaStyleFragment, false, 1, null);
            }
            BillSeasonConfigKasaStyleFragment.ff(this.f45184b, false, 1, null);
            this.f45184b.Ye(1);
            this.f45184b.pe();
        }

        @Override // com.tplink.iot.widget.plug.YearDatePicker.a
        public void b(int i11) {
            FragmentBillSeasonConfigKasaStyleBinding fragmentBillSeasonConfigKasaStyleBinding = this.f45183a;
            fragmentBillSeasonConfigKasaStyleBinding.I.setText(this.f45184b.xe(fragmentBillSeasonConfigKasaStyleBinding.f31340e.getCurrentMonth(), i11));
            SeasonConfig seasonConfig = this.f45184b.mSeasonConfig;
            if (seasonConfig != null) {
                BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment = this.f45184b;
                seasonConfig.getPeriod().set(3, Integer.valueOf(i11));
                BillSeasonConfigKasaStyleFragment.qf(billSeasonConfigKasaStyleFragment, false, 1, null);
            }
            BillSeasonConfigKasaStyleFragment.ff(this.f45184b, false, 1, null);
            this.f45184b.Ye(1);
            this.f45184b.pe();
        }
    }

    public BillSeasonConfigKasaStyleFragment() {
        Calendar calendar = Calendar.getInstance();
        kotlin.jvm.internal.j.g(calendar, "getInstance()");
        this.mCalendar = calendar;
    }

    private final TimeZone De() {
        Object value = this.deviceTimeZone.getValue();
        kotlin.jvm.internal.j.g(value, "<get-deviceTimeZone>(...)");
        return (TimeZone) value;
    }

    private final void Fe() {
        FragmentBillSeasonConfigKasaStyleBinding mBinding = getMBinding();
        mBinding.f31354y.setOnDatePickerValueChangeListener(new b(mBinding, this));
        mBinding.f31340e.setOnDatePickerValueChangeListener(new c(mBinding, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ke(FragmentBillSeasonConfigKasaStyleBinding this_apply, BillSeasonConfigKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_apply.f31342g.requestFocus();
        Object systemService = this$0.Wc().getSystemService("input_method");
        if (systemService == null || !(systemService instanceof InputMethodManager)) {
            return;
        }
        ((InputMethodManager) systemService).showSoftInput(this_apply.f31342g, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(FragmentBillSeasonConfigKasaStyleBinding this_apply, BillSeasonConfigKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_apply.f31341f.requestFocus();
        Object systemService = this$0.Wc().getSystemService("input_method");
        if (systemService == null || !(systemService instanceof InputMethodManager)) {
            return;
        }
        ((InputMethodManager) systemService).showSoftInput(this_apply.f31341f, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ve(FragmentBillSeasonConfigKasaStyleBinding this_apply, BillSeasonConfigKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_apply.f31343i.requestFocus();
        Object systemService = this$0.Wc().getSystemService("input_method");
        if (systemService == null || !(systemService instanceof InputMethodManager)) {
            return;
        }
        ((InputMethodManager) systemService).showSoftInput(this_apply.f31343i, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Ye(int r6) {
        /*
            r5 = this;
            com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.SeasonConfig r0 = r5.mSeasonConfig
            r1 = 0
            if (r0 == 0) goto L47
            kotlin.jvm.internal.j.e(r0)
            java.util.ArrayList r0 = r0.getPeriod()
            java.lang.Object r0 = r0.get(r1)
            com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.SeasonConfig r2 = r5.mSeasonConfig
            kotlin.jvm.internal.j.e(r2)
            java.util.ArrayList r2 = r2.getPeriod()
            r3 = 2
            java.lang.Object r2 = r2.get(r3)
            boolean r0 = kotlin.jvm.internal.j.c(r0, r2)
            if (r0 == 0) goto L47
            com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.SeasonConfig r0 = r5.mSeasonConfig
            kotlin.jvm.internal.j.e(r0)
            java.util.ArrayList r0 = r0.getPeriod()
            r2 = 1
            java.lang.Object r0 = r0.get(r2)
            com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.SeasonConfig r3 = r5.mSeasonConfig
            kotlin.jvm.internal.j.e(r3)
            java.util.ArrayList r3 = r3.getPeriod()
            r4 = 3
            java.lang.Object r3 = r3.get(r4)
            boolean r0 = kotlin.jvm.internal.j.c(r0, r3)
            if (r0 == 0) goto L47
            goto L48
        L47:
            r2 = r1
        L48:
            r0 = 2131101024(0x7f060560, float:1.7814446E38)
            r3 = 2131100098(0x7f0601c2, float:1.7812568E38)
            if (r6 != 0) goto L7a
            if (r2 == 0) goto L66
            androidx.databinding.ViewDataBinding r6 = r5.getMBinding()
            com.tplink.iot.databinding.FragmentBillSeasonConfigKasaStyleBinding r6 = (com.tplink.iot.databinding.FragmentBillSeasonConfigKasaStyleBinding) r6
            android.widget.TextView r6 = r6.X
            android.content.res.Resources r3 = r5.getResources()
            int r0 = r3.getColor(r0)
            r6.setTextColor(r0)
            goto La3
        L66:
            androidx.databinding.ViewDataBinding r6 = r5.getMBinding()
            com.tplink.iot.databinding.FragmentBillSeasonConfigKasaStyleBinding r6 = (com.tplink.iot.databinding.FragmentBillSeasonConfigKasaStyleBinding) r6
            android.widget.TextView r6 = r6.X
            android.content.res.Resources r0 = r5.getResources()
            int r0 = r0.getColor(r3)
            r6.setTextColor(r0)
            goto La3
        L7a:
            if (r2 == 0) goto L90
            androidx.databinding.ViewDataBinding r6 = r5.getMBinding()
            com.tplink.iot.databinding.FragmentBillSeasonConfigKasaStyleBinding r6 = (com.tplink.iot.databinding.FragmentBillSeasonConfigKasaStyleBinding) r6
            android.widget.TextView r6 = r6.I
            android.content.res.Resources r3 = r5.getResources()
            int r0 = r3.getColor(r0)
            r6.setTextColor(r0)
            goto La3
        L90:
            androidx.databinding.ViewDataBinding r6 = r5.getMBinding()
            com.tplink.iot.databinding.FragmentBillSeasonConfigKasaStyleBinding r6 = (com.tplink.iot.databinding.FragmentBillSeasonConfigKasaStyleBinding) r6
            android.widget.TextView r6 = r6.I
            android.content.res.Resources r0 = r5.getResources()
            int r0 = r0.getColor(r3)
            r6.setTextColor(r0)
        La3:
            if (r2 == 0) goto Laf
            android.view.View r6 = r5.getSaveItemView()
            if (r6 != 0) goto Lac
            goto Laf
        Lac:
            r6.setEnabled(r1)
        Laf:
            com.tplink.iot.view.iotplug.energymonitor.bill.BillSettingViewModel r6 = r5.cd()
            r6.f0(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSeasonConfigKasaStyleFragment.Ye(int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ze(boolean z11) {
        cd().e0(z11);
    }

    static /* synthetic */ void ff(BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        billSeasonConfigKasaStyleFragment.Ze(z11);
    }

    private final String jf(String str) {
        String strG0 = StringsKt__StringsKt.G0(str, '0');
        if (!(strG0.length() > 0) || Character.isDigit(kotlin.text.v.J0(strG0))) {
            return strG0;
        }
        String strSubstring = strG0.substring(0, strG0.length() - 1);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nf(boolean z11) {
        SeasonConfig seasonConfig = this.mSeasonConfig;
        if (seasonConfig == null || this.mOtherSeasonConfig == null) {
            return;
        }
        kotlin.jvm.internal.j.e(seasonConfig);
        SeasonConfig seasonConfig2 = this.mOtherSeasonConfig;
        kotlin.jvm.internal.j.e(seasonConfig2);
        Calendar calendar = Calendar.getInstance();
        if (!z11) {
            int i11 = this.mCalendar.get(1);
            int iIntValue = seasonConfig.getPeriod().get(2).intValue() - 1;
            Integer num = seasonConfig.getPeriod().get(3);
            kotlin.jvm.internal.j.g(num, "currentSeasonConfig.period[3]");
            calendar.set(i11, iIntValue, num.intValue());
            calendar.add(5, 1);
            seasonConfig2.getPeriod().set(0, Integer.valueOf(calendar.get(2) + 1));
            seasonConfig2.getPeriod().set(1, Integer.valueOf(calendar.get(5)));
            return;
        }
        int i12 = this.mCalendar.get(1);
        Integer num2 = seasonConfig.getPeriod().get(0);
        int iIntValue2 = (num2 == null || num2.intValue() != 0) ? seasonConfig.getPeriod().get(0).intValue() - 1 : 0;
        Integer num3 = seasonConfig.getPeriod().get(1);
        kotlin.jvm.internal.j.g(num3, "currentSeasonConfig.period[1]");
        calendar.set(i12, iIntValue2, num3.intValue());
        calendar.add(5, -1);
        seasonConfig2.getPeriod().set(2, Integer.valueOf(calendar.get(2) + 1));
        seasonConfig2.getPeriod().set(3, Integer.valueOf(calendar.get(5)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pe() {
        FragmentBillSeasonConfigKasaStyleBinding mBinding = getMBinding();
        mBinding.f31342g.clearFocus();
        mBinding.f31341f.clearFocus();
        mBinding.f31343i.clearFocus();
    }

    static /* synthetic */ void qf(BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        billSeasonConfigKasaStyleFragment.nf(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String re(Integer bill) {
        if (bill == null || bill.intValue() == 0) {
            return "";
        }
        String str = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(bill.intValue() / 1000.0f)}, 1));
        kotlin.jvm.internal.j.g(str, "format(this, *args)");
        return jf(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String ve(Integer bill) {
        if (bill == null) {
            return "";
        }
        String str = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(bill.intValue() / 1000.0f)}, 1));
        kotlin.jvm.internal.j.g(str, "format(this, *args)");
        return jf(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String xe(int month, int day) {
        if (month == 0 || day == 0) {
            String string = getString(R.string.set_time);
            kotlin.jvm.internal.j.g(string, "getString(R.string.set_time)");
            return string;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(this.mCalendar.get(1), month - 1, day);
        String str = new SimpleDateFormat("MMMM d", Locale.getDefault()).format(calendar.getTime());
        kotlin.jvm.internal.j.g(str, "SimpleDateFormat(\"MMMM d…format(tempCalendar.time)");
        return str;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public Toolbar.OnMenuItemClickListener Zc() {
        return null;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f45180w.clear();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_bill_season_config_kasa_style;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    @SuppressLint({"SetTextI18n"})
    public void initView() {
        final FragmentBillSeasonConfigKasaStyleBinding mBinding = getMBinding();
        mBinding.H.setText(this.mPosition == 0 ? R.string.title_summer_date_picker : R.string.title_winter_date_picker);
        mBinding.f31349r.setOnClickListener(this);
        mBinding.f31346p.setOnClickListener(this);
        mBinding.f31345o.setOnClickListener(this);
        mBinding.f31348q.setOnClickListener(this);
        mBinding.f31350s.setOnClickListener(this);
        mBinding.f31342g.setFilters(new jr.a[]{new jr.a(5, 3)});
        mBinding.f31341f.setFilters(new jr.a[]{new jr.a(5, 3)});
        mBinding.f31343i.setFilters(new jr.a[]{new jr.a(5, 3)});
        mBinding.f31342g.addTextChangedListener(new d(mBinding, this));
        mBinding.f31341f.addTextChangedListener(new e(mBinding, this));
        mBinding.f31343i.addTextChangedListener(new f(mBinding, this));
        mBinding.f31338c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSeasonConfigKasaStyleFragment.Ke(mBinding, this, view);
            }
        });
        mBinding.f31336a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSeasonConfigKasaStyleFragment.Le(mBinding, this, view);
            }
        });
        mBinding.f31337b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSeasonConfigKasaStyleFragment.Ve(mBinding, this, view);
            }
        });
        mBinding.f31355z.setText(this.billUnit + "/kWh");
        mBinding.A.setText(this.billUnit + "/kWh");
        mBinding.B.setText(this.billUnit + "/kWh");
        pe();
        Fe();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int jd() {
        return R.string.bill_settings;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void kd() {
        Bundle arguments = getArguments();
        this.mPosition = arguments != null ? arguments.getInt("position") : 0;
        String strA = yr.c.a(getContext());
        kotlin.jvm.internal.j.g(strA, "getLocationAndSetSymbol(context)");
        this.billUnit = strA;
        getMBinding().f31354y.setLeapYear(De());
        getMBinding().f31340e.setLeapYear(De());
        Calendar calendar = Calendar.getInstance(De());
        kotlin.jvm.internal.j.g(calendar, "getInstance(deviceTimeZone)");
        this.mCalendar = calendar;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        if (!(view != null && view.getId() == R.id.rl_date_start)) {
            getMBinding().f31354y.setVisibility(8);
        }
        if (!(view != null && view.getId() == R.id.rl_date_end)) {
            getMBinding().f31340e.setVisibility(8);
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.rl_period) {
            BillSettingActivity billSettingActivityWc = Wc();
            Bundle bundle = new Bundle();
            bundle.putInt("position", this.mPosition);
            pf0.j jVar = pf0.j.f86523a;
            billSettingActivityWc.Od("BillCustomizePeriodKasaStyleFragment", bundle);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.rl_date_start) {
            pe();
            FragmentBillSeasonConfigKasaStyleBinding mBinding = getMBinding();
            if (mBinding.f31354y.getVisibility() == 8) {
                mBinding.f31354y.setVisibility(0);
                return;
            }
            mBinding.f31354y.setVisibility(8);
            if (!kotlin.jvm.internal.j.c(mBinding.X.getText(), getString(R.string.set_time))) {
                mBinding.X.setText(xe(mBinding.f31354y.getCurrentMonth(), mBinding.f31354y.getCurrentDay()));
                return;
            } else {
                YearDatePicker yearDatePicker = mBinding.f31354y;
                yearDatePicker.setCurrentMonthAndDay(yearDatePicker.getCurrentMonth(), yearDatePicker.getCurrentDay());
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.rl_date_end) {
            pe();
            FragmentBillSeasonConfigKasaStyleBinding mBinding2 = getMBinding();
            if (mBinding2.f31340e.getVisibility() == 8) {
                mBinding2.f31340e.setVisibility(0);
                return;
            }
            mBinding2.f31340e.setVisibility(8);
            if (!kotlin.jvm.internal.j.c(mBinding2.I.getText(), getString(R.string.set_time))) {
                mBinding2.I.setText(xe(mBinding2.f31340e.getCurrentMonth(), mBinding2.f31340e.getCurrentDay()));
            } else {
                YearDatePicker yearDatePicker2 = mBinding2.f31340e;
                yearDatePicker2.setCurrentMonthAndDay(yearDatePicker2.getCurrentMonth(), yearDatePicker2.getCurrentDay());
            }
        }
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        cd().g0();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void td() {
        MediatorLiveData<ElectricityPriceConfig> mediatorLiveDataT = cd().T();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<ElectricityPriceConfig, pf0.j> lVar = new yf0.l<ElectricityPriceConfig, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSeasonConfigKasaStyleFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ElectricityPriceConfig electricityPriceConfig) {
                invoke2(electricityPriceConfig);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig r7) {
                /*
                    Method dump skipped, instruction units count: 441
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSeasonConfigKasaStyleFragment$subscribeToViewModel$1.invoke2(com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig):void");
            }
        };
        mediatorLiveDataT.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSeasonConfigKasaStyleFragment.tf(lVar, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataY = cd().Y();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSeasonConfigKasaStyleFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                billSeasonConfigKasaStyleFragment.isDivde = it.booleanValue();
                if (it.booleanValue()) {
                    this.this$0.getMBinding().f31348q.setVisibility(0);
                } else {
                    this.this$0.getMBinding().f31348q.setVisibility(8);
                }
            }
        };
        mutableLiveDataY.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSeasonConfigKasaStyleFragment.wf(lVar2, obj);
            }
        });
    }

    /* JADX INFO: compiled from: BillSeasonConfigKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSeasonConfigKasaStyleFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentBillSeasonConfigKasaStyleBinding f45185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BillSeasonConfigKasaStyleFragment f45186b;

        d(FragmentBillSeasonConfigKasaStyleBinding fragmentBillSeasonConfigKasaStyleBinding, BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment) {
            this.f45185a = fragmentBillSeasonConfigKasaStyleBinding;
            this.f45186b = billSeasonConfigKasaStyleFragment;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SeasonConfig seasonConfig = this.f45186b.mSeasonConfig;
            if (seasonConfig != null) {
                FragmentBillSeasonConfigKasaStyleBinding fragmentBillSeasonConfigKasaStyleBinding = this.f45185a;
                BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment = this.f45186b;
                Float fA = jr.a.INSTANCE.a(String.valueOf(editable));
                if (fA == null) {
                    fragmentBillSeasonConfigKasaStyleBinding.f31355z.setVisibility(8);
                    seasonConfig.setOffPeak(0);
                    billSeasonConfigKasaStyleFragment.Ze(false);
                } else {
                    fragmentBillSeasonConfigKasaStyleBinding.f31355z.setVisibility(0);
                    if (fA.floatValue() > 15000.0f) {
                        fragmentBillSeasonConfigKasaStyleBinding.f31342g.setText("15000");
                    } else {
                        seasonConfig.setOffPeak(Integer.valueOf(ag0.c.b(fA.floatValue() * 100.0f) * 10));
                        billSeasonConfigKasaStyleFragment.Ze(true);
                    }
                }
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            this.f45185a.f31355z.setVisibility(0);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* JADX INFO: compiled from: BillSeasonConfigKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSeasonConfigKasaStyleFragment$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentBillSeasonConfigKasaStyleBinding f45187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BillSeasonConfigKasaStyleFragment f45188b;

        e(FragmentBillSeasonConfigKasaStyleBinding fragmentBillSeasonConfigKasaStyleBinding, BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment) {
            this.f45187a = fragmentBillSeasonConfigKasaStyleBinding;
            this.f45188b = billSeasonConfigKasaStyleFragment;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SeasonConfig seasonConfig = this.f45188b.mSeasonConfig;
            if (seasonConfig != null) {
                FragmentBillSeasonConfigKasaStyleBinding fragmentBillSeasonConfigKasaStyleBinding = this.f45187a;
                BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment = this.f45188b;
                Float fA = jr.a.INSTANCE.a(String.valueOf(editable));
                if (fA == null) {
                    fragmentBillSeasonConfigKasaStyleBinding.A.setVisibility(8);
                    seasonConfig.setMidPeak(0);
                    billSeasonConfigKasaStyleFragment.Ze(false);
                } else {
                    fragmentBillSeasonConfigKasaStyleBinding.A.setVisibility(0);
                    if (fA.floatValue() > 15000.0f) {
                        fragmentBillSeasonConfigKasaStyleBinding.f31341f.setText("15000");
                    } else {
                        seasonConfig.setMidPeak(Integer.valueOf(ag0.c.b(fA.floatValue() * 100.0f) * 10));
                        billSeasonConfigKasaStyleFragment.Ze(true);
                    }
                }
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            this.f45187a.A.setVisibility(0);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* JADX INFO: compiled from: BillSeasonConfigKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSeasonConfigKasaStyleFragment$f", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentBillSeasonConfigKasaStyleBinding f45189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BillSeasonConfigKasaStyleFragment f45190b;

        f(FragmentBillSeasonConfigKasaStyleBinding fragmentBillSeasonConfigKasaStyleBinding, BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment) {
            this.f45189a = fragmentBillSeasonConfigKasaStyleBinding;
            this.f45190b = billSeasonConfigKasaStyleFragment;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SeasonConfig seasonConfig = this.f45190b.mSeasonConfig;
            if (seasonConfig != null) {
                FragmentBillSeasonConfigKasaStyleBinding fragmentBillSeasonConfigKasaStyleBinding = this.f45189a;
                BillSeasonConfigKasaStyleFragment billSeasonConfigKasaStyleFragment = this.f45190b;
                Float fA = jr.a.INSTANCE.a(String.valueOf(editable));
                if (fA == null) {
                    fragmentBillSeasonConfigKasaStyleBinding.B.setVisibility(8);
                    seasonConfig.setOnPeak(0);
                    billSeasonConfigKasaStyleFragment.Ze(false);
                } else {
                    fragmentBillSeasonConfigKasaStyleBinding.B.setVisibility(0);
                    if (fA.floatValue() > 15000.0f) {
                        fragmentBillSeasonConfigKasaStyleBinding.f31343i.setText("15000");
                    } else {
                        seasonConfig.setOnPeak(Integer.valueOf(ag0.c.b(fA.floatValue() * 100.0f) * 10));
                        billSeasonConfigKasaStyleFragment.Ze(true);
                    }
                }
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            this.f45189a.B.setVisibility(0);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
