package com.tplink.iot.view.iotplug.energymonitor.bill;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.FragmentBillSeasonConfigBinding;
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
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: BillSeasonConfigFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b)\u0010*J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0002J\u0012\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\nH\u0002J\f\u0010\u0012\u001a\u00020\u0005*\u00020\u0005H\u0002J\b\u0010\u0013\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\u0012\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016R\u0016\u0010\u001e\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010(\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSeasonConfigFragment;", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillBaseFragment;", "Lcom/tplink/iot/databinding/FragmentBillSeasonConfigBinding;", "", "bill", "", "fe", "(Ljava/lang/Integer;)Ljava/lang/String;", "Lpf0/j;", "le", "", "changeCurrentStartData", "De", "month", "day", "je", "hasEdit", "re", "xe", "kd", "initView", "getLayoutId", "onResume", "td", "jd", "Landroid/view/View;", "v", "onClick", "k", "I", "mPosition", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/SeasonConfig;", "o", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/SeasonConfig;", "mSeasonConfig", "p", "mOtherSeasonConfig", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Zc", "()Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "mOnMenuItemClickListener", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BillSeasonConfigFragment extends BillBaseFragment<FragmentBillSeasonConfigBinding> {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private SeasonConfig mSeasonConfig;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private SeasonConfig mOtherSeasonConfig;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f51315q = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.iotplug.energymonitor.bill.BillSeasonConfigFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BillSeasonConfigFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSeasonConfigFragment$a;", "", "", "position", "", "deviceIdMD5", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSeasonConfigFragment;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final BillSeasonConfigFragment a(int position, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putInt("position", position);
            bundle.putString("device_id_md5", deviceIdMD5);
            BillSeasonConfigFragment billSeasonConfigFragment = new BillSeasonConfigFragment();
            billSeasonConfigFragment.setArguments(bundle);
            return billSeasonConfigFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: BillSeasonConfigFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/bill/BillSeasonConfigFragment$b", "Lcom/tplink/iot/widget/plug/YearDatePicker$a;", "", "currentMonth", "Lpf0/j;", "a", "currentDay", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements YearDatePicker.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentBillSeasonConfigBinding f51316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BillSeasonConfigFragment f51317b;

        b(FragmentBillSeasonConfigBinding fragmentBillSeasonConfigBinding, BillSeasonConfigFragment billSeasonConfigFragment) {
            this.f51316a = fragmentBillSeasonConfigBinding;
            this.f51317b = billSeasonConfigFragment;
        }

        @Override // com.tplink.iot.widget.plug.YearDatePicker.a
        public void a(int i11) {
            FragmentBillSeasonConfigBinding fragmentBillSeasonConfigBinding = this.f51316a;
            fragmentBillSeasonConfigBinding.M.setText(this.f51317b.je(i11, fragmentBillSeasonConfigBinding.f31331w.getCurrentDay()));
            SeasonConfig seasonConfig = this.f51317b.mSeasonConfig;
            if (seasonConfig != null) {
                BillSeasonConfigFragment billSeasonConfigFragment = this.f51317b;
                seasonConfig.getPeriod().set(0, Integer.valueOf(i11));
                billSeasonConfigFragment.De(true);
            }
            BillSeasonConfigFragment.ve(this.f51317b, false, 1, null);
        }

        @Override // com.tplink.iot.widget.plug.YearDatePicker.a
        public void b(int i11) {
            FragmentBillSeasonConfigBinding fragmentBillSeasonConfigBinding = this.f51316a;
            fragmentBillSeasonConfigBinding.M.setText(this.f51317b.je(fragmentBillSeasonConfigBinding.f31331w.getCurrentMonth(), i11));
            SeasonConfig seasonConfig = this.f51317b.mSeasonConfig;
            if (seasonConfig != null) {
                BillSeasonConfigFragment billSeasonConfigFragment = this.f51317b;
                seasonConfig.getPeriod().set(1, Integer.valueOf(i11));
                billSeasonConfigFragment.De(true);
            }
            BillSeasonConfigFragment.ve(this.f51317b, false, 1, null);
        }
    }

    /* JADX INFO: compiled from: BillSeasonConfigFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/bill/BillSeasonConfigFragment$c", "Lcom/tplink/iot/widget/plug/YearDatePicker$a;", "", "currentMonth", "Lpf0/j;", "a", "currentDay", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements YearDatePicker.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentBillSeasonConfigBinding f51318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BillSeasonConfigFragment f51319b;

        c(FragmentBillSeasonConfigBinding fragmentBillSeasonConfigBinding, BillSeasonConfigFragment billSeasonConfigFragment) {
            this.f51318a = fragmentBillSeasonConfigBinding;
            this.f51319b = billSeasonConfigFragment;
        }

        @Override // com.tplink.iot.widget.plug.YearDatePicker.a
        public void a(int i11) {
            FragmentBillSeasonConfigBinding fragmentBillSeasonConfigBinding = this.f51318a;
            fragmentBillSeasonConfigBinding.A.setText(this.f51319b.je(i11, fragmentBillSeasonConfigBinding.f31320e.getCurrentDay()));
            SeasonConfig seasonConfig = this.f51319b.mSeasonConfig;
            if (seasonConfig != null) {
                BillSeasonConfigFragment billSeasonConfigFragment = this.f51319b;
                seasonConfig.getPeriod().set(2, Integer.valueOf(i11));
                BillSeasonConfigFragment.Fe(billSeasonConfigFragment, false, 1, null);
            }
            BillSeasonConfigFragment.ve(this.f51319b, false, 1, null);
        }

        @Override // com.tplink.iot.widget.plug.YearDatePicker.a
        public void b(int i11) {
            FragmentBillSeasonConfigBinding fragmentBillSeasonConfigBinding = this.f51318a;
            fragmentBillSeasonConfigBinding.A.setText(this.f51319b.je(fragmentBillSeasonConfigBinding.f31320e.getCurrentMonth(), i11));
            SeasonConfig seasonConfig = this.f51319b.mSeasonConfig;
            if (seasonConfig != null) {
                BillSeasonConfigFragment billSeasonConfigFragment = this.f51319b;
                seasonConfig.getPeriod().set(3, Integer.valueOf(i11));
                BillSeasonConfigFragment.Fe(billSeasonConfigFragment, false, 1, null);
            }
            BillSeasonConfigFragment.ve(this.f51319b, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void De(boolean z11) {
        SeasonConfig seasonConfig = this.mSeasonConfig;
        if (seasonConfig == null || this.mOtherSeasonConfig == null) {
            return;
        }
        kotlin.jvm.internal.j.e(seasonConfig);
        SeasonConfig seasonConfig2 = this.mOtherSeasonConfig;
        kotlin.jvm.internal.j.e(seasonConfig2);
        Calendar calendar = Calendar.getInstance();
        if (!z11) {
            int iIntValue = seasonConfig.getPeriod().get(2).intValue() - 1;
            Integer num = seasonConfig.getPeriod().get(3);
            kotlin.jvm.internal.j.g(num, "currentSeasonConfig.period[3]");
            calendar.set(2012, iIntValue, num.intValue());
            calendar.add(5, 1);
            seasonConfig2.getPeriod().set(0, Integer.valueOf(calendar.get(2) + 1));
            seasonConfig2.getPeriod().set(1, Integer.valueOf(calendar.get(5)));
            return;
        }
        Integer num2 = seasonConfig.getPeriod().get(0);
        int iIntValue2 = (num2 == null || num2.intValue() != 0) ? seasonConfig.getPeriod().get(0).intValue() - 1 : 0;
        Integer num3 = seasonConfig.getPeriod().get(1);
        kotlin.jvm.internal.j.g(num3, "currentSeasonConfig.period[1]");
        calendar.set(2012, iIntValue2, num3.intValue());
        calendar.add(5, -1);
        seasonConfig2.getPeriod().set(2, Integer.valueOf(calendar.get(2) + 1));
        seasonConfig2.getPeriod().set(3, Integer.valueOf(calendar.get(5)));
    }

    static /* synthetic */ void Fe(BillSeasonConfigFragment billSeasonConfigFragment, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        billSeasonConfigFragment.De(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ke(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String fe(Integer bill) {
        if (bill == null || bill.intValue() == 0) {
            return "";
        }
        String str = String.format("%s", Arrays.copyOf(new Object[]{Float.valueOf(bill.intValue() / 1000.0f)}, 1));
        kotlin.jvm.internal.j.g(str, "format(this, *args)");
        return xe(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String je(int month, int day) {
        if (month == 0 || day == 0) {
            String string = getString(R.string.set_time);
            kotlin.jvm.internal.j.g(string, "getString(R.string.set_time)");
            return string;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(2012, month - 1, day);
        String str = new SimpleDateFormat("MMMM d", Locale.getDefault()).format(calendar.getTime());
        kotlin.jvm.internal.j.g(str, "SimpleDateFormat(\"MMMM d…format(tempCalendar.time)");
        return str;
    }

    private final void le() {
        FragmentBillSeasonConfigBinding mBinding = getMBinding();
        mBinding.f31331w.setOnDatePickerValueChangeListener(new b(mBinding, this));
        mBinding.f31320e.setOnDatePickerValueChangeListener(new c(mBinding, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(FragmentBillSeasonConfigBinding this_apply, BillSeasonConfigFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_apply.f31322g.requestFocus();
        Object systemService = this$0.Wc().getSystemService("input_method");
        if (systemService == null || !(systemService instanceof InputMethodManager)) {
            return;
        }
        ((InputMethodManager) systemService).showSoftInput(this_apply.f31322g, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(FragmentBillSeasonConfigBinding this_apply, BillSeasonConfigFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_apply.f31321f.requestFocus();
        Object systemService = this$0.Wc().getSystemService("input_method");
        if (systemService == null || !(systemService instanceof InputMethodManager)) {
            return;
        }
        ((InputMethodManager) systemService).showSoftInput(this_apply.f31321f, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(FragmentBillSeasonConfigBinding this_apply, BillSeasonConfigFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this_apply.f31323i.requestFocus();
        Object systemService = this$0.Wc().getSystemService("input_method");
        if (systemService == null || !(systemService instanceof InputMethodManager)) {
            return;
        }
        ((InputMethodManager) systemService).showSoftInput(this_apply.f31323i, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void re(boolean z11) {
        cd().e0(z11);
    }

    static /* synthetic */ void ve(BillSeasonConfigFragment billSeasonConfigFragment, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        billSeasonConfigFragment.re(z11);
    }

    private final String xe(String str) {
        String strG0 = StringsKt__StringsKt.G0(str, '0');
        if (!(strG0.length() > 0) || Character.isDigit(kotlin.text.v.J0(strG0))) {
            return strG0;
        }
        String strSubstring = strG0.substring(0, strG0.length() - 1);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public Toolbar.OnMenuItemClickListener Zc() {
        return null;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f51315q.clear();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_bill_season_config;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void initView() {
        final FragmentBillSeasonConfigBinding mBinding = getMBinding();
        mBinding.f31327q.setOnClickListener(this);
        mBinding.f31326p.setOnClickListener(this);
        mBinding.f31325o.setOnClickListener(this);
        mBinding.f31322g.setFilters(new jr.a[]{new jr.a(5, 3)});
        mBinding.f31321f.setFilters(new jr.a[]{new jr.a(5, 3)});
        mBinding.f31323i.setFilters(new jr.a[]{new jr.a(5, 3)});
        mBinding.f31322g.addTextChangedListener(new d(mBinding));
        mBinding.f31321f.addTextChangedListener(new e(mBinding));
        mBinding.f31323i.addTextChangedListener(new f(mBinding));
        mBinding.f31318c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSeasonConfigFragment.me(mBinding, this, view);
            }
        });
        mBinding.f31316a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSeasonConfigFragment.ne(mBinding, this, view);
            }
        });
        mBinding.f31317b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillSeasonConfigFragment.pe(mBinding, this, view);
            }
        });
        if (!TextUtils.isEmpty(cd().J())) {
            mBinding.f31332x.setText(cd().J() + "/kWh");
            mBinding.f31333y.setText(cd().J() + "/kWh");
            mBinding.f31334z.setText(cd().J() + "/kWh");
        }
        le();
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public int jd() {
        return R.string.bill_settings;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment
    public void kd() {
        Bundle arguments = getArguments();
        this.mPosition = arguments != null ? arguments.getInt("position") : 0;
    }

    @Override // com.tplink.iot.view.iotplug.energymonitor.bill.BillBaseFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.rl_period) {
            BillSettingActivity billSettingActivityWc = Wc();
            Bundle bundle = new Bundle();
            bundle.putInt("position", this.mPosition);
            pf0.j jVar = pf0.j.f86523a;
            billSettingActivityWc.Od("BillCustomizePeriodFragment", bundle);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.rl_date_start) {
            FragmentBillSeasonConfigBinding mBinding = getMBinding();
            if (mBinding.f31331w.getVisibility() == 8) {
                mBinding.f31331w.setVisibility(0);
                return;
            }
            mBinding.f31331w.setVisibility(8);
            if (!kotlin.jvm.internal.j.c(mBinding.M.getText(), getString(R.string.set_time))) {
                mBinding.M.setText(je(mBinding.f31331w.getCurrentMonth(), mBinding.f31331w.getCurrentDay()));
                return;
            } else {
                YearDatePicker yearDatePicker = mBinding.f31331w;
                yearDatePicker.setCurrentMonthAndDay(yearDatePicker.getCurrentMonth(), yearDatePicker.getCurrentDay());
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.rl_date_end) {
            FragmentBillSeasonConfigBinding mBinding2 = getMBinding();
            if (mBinding2.f31320e.getVisibility() == 8) {
                mBinding2.f31320e.setVisibility(0);
                return;
            }
            mBinding2.f31320e.setVisibility(8);
            if (!kotlin.jvm.internal.j.c(mBinding2.A.getText(), getString(R.string.set_time))) {
                mBinding2.A.setText(je(mBinding2.f31320e.getCurrentMonth(), mBinding2.f31320e.getCurrentDay()));
            } else {
                YearDatePicker yearDatePicker2 = mBinding2.f31320e;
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
        final yf0.l<ElectricityPriceConfig, pf0.j> lVar = new yf0.l<ElectricityPriceConfig, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSeasonConfigFragment$subscribeToViewModel$1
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
                    Method dump skipped, instruction units count: 364
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.iotplug.energymonitor.bill.BillSeasonConfigFragment$subscribeToViewModel$1.invoke2(com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig):void");
            }
        };
        mediatorLiveDataT.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSeasonConfigFragment.Ke(lVar, obj);
            }
        });
        MediatorLiveData<String> mediatorLiveDataK = cd().K();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.BillSeasonConfigFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                if (str != null) {
                    BillSeasonConfigFragment billSeasonConfigFragment = this.this$0;
                    billSeasonConfigFragment.getMBinding().f31332x.setText(str + "/kWh");
                    billSeasonConfigFragment.getMBinding().f31333y.setText(str + "/kWh");
                    billSeasonConfigFragment.getMBinding().f31334z.setText(str + "/kWh");
                }
            }
        };
        mediatorLiveDataK.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.bill.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BillSeasonConfigFragment.Le(lVar2, obj);
            }
        });
    }

    /* JADX INFO: compiled from: BillSeasonConfigFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/bill/BillSeasonConfigFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FragmentBillSeasonConfigBinding f51321b;

        d(FragmentBillSeasonConfigBinding fragmentBillSeasonConfigBinding) {
            this.f51321b = fragmentBillSeasonConfigBinding;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SeasonConfig seasonConfig = BillSeasonConfigFragment.this.mSeasonConfig;
            if (seasonConfig != null) {
                FragmentBillSeasonConfigBinding fragmentBillSeasonConfigBinding = this.f51321b;
                BillSeasonConfigFragment billSeasonConfigFragment = BillSeasonConfigFragment.this;
                Float fA = jr.a.INSTANCE.a(String.valueOf(editable));
                if (fA == null) {
                    fragmentBillSeasonConfigBinding.f31332x.setVisibility(8);
                    seasonConfig.setOffPeak(0);
                    billSeasonConfigFragment.re(false);
                } else {
                    fragmentBillSeasonConfigBinding.f31332x.setVisibility(0);
                    if (fA.floatValue() > 15000.0f) {
                        fragmentBillSeasonConfigBinding.f31322g.setText("15000");
                    } else {
                        seasonConfig.setOffPeak(Integer.valueOf(ag0.c.b(fA.floatValue() * 100.0f) * 10));
                        billSeasonConfigFragment.re(true);
                    }
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* JADX INFO: compiled from: BillSeasonConfigFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/bill/BillSeasonConfigFragment$e", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TextWatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FragmentBillSeasonConfigBinding f51323b;

        e(FragmentBillSeasonConfigBinding fragmentBillSeasonConfigBinding) {
            this.f51323b = fragmentBillSeasonConfigBinding;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SeasonConfig seasonConfig = BillSeasonConfigFragment.this.mSeasonConfig;
            if (seasonConfig != null) {
                FragmentBillSeasonConfigBinding fragmentBillSeasonConfigBinding = this.f51323b;
                BillSeasonConfigFragment billSeasonConfigFragment = BillSeasonConfigFragment.this;
                Float fA = jr.a.INSTANCE.a(String.valueOf(editable));
                if (fA == null) {
                    fragmentBillSeasonConfigBinding.f31333y.setVisibility(8);
                    seasonConfig.setMidPeak(0);
                    billSeasonConfigFragment.re(false);
                } else {
                    fragmentBillSeasonConfigBinding.f31333y.setVisibility(0);
                    if (fA.floatValue() > 15000.0f) {
                        fragmentBillSeasonConfigBinding.f31321f.setText("15000");
                    } else {
                        seasonConfig.setMidPeak(Integer.valueOf(ag0.c.b(fA.floatValue() * 100.0f) * 10));
                        billSeasonConfigFragment.re(true);
                    }
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* JADX INFO: compiled from: BillSeasonConfigFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/bill/BillSeasonConfigFragment$f", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f implements TextWatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FragmentBillSeasonConfigBinding f51325b;

        f(FragmentBillSeasonConfigBinding fragmentBillSeasonConfigBinding) {
            this.f51325b = fragmentBillSeasonConfigBinding;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SeasonConfig seasonConfig = BillSeasonConfigFragment.this.mSeasonConfig;
            if (seasonConfig != null) {
                FragmentBillSeasonConfigBinding fragmentBillSeasonConfigBinding = this.f51325b;
                BillSeasonConfigFragment billSeasonConfigFragment = BillSeasonConfigFragment.this;
                Float fA = jr.a.INSTANCE.a(String.valueOf(editable));
                if (fA == null) {
                    fragmentBillSeasonConfigBinding.f31334z.setVisibility(8);
                    seasonConfig.setOnPeak(0);
                    billSeasonConfigFragment.re(false);
                } else {
                    fragmentBillSeasonConfigBinding.f31334z.setVisibility(0);
                    if (fA.floatValue() > 15000.0f) {
                        fragmentBillSeasonConfigBinding.f31323i.setText("15000");
                    } else {
                        seasonConfig.setOnPeak(Integer.valueOf(ag0.c.b(fA.floatValue() * 100.0f) * 10));
                        billSeasonConfigFragment.re(true);
                    }
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
