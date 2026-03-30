package com.tplink.iot.kasadevices.tapoplug.view.update;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.kasadevices.tapoplug.view.update.TapoAutoUpdateKasaStyleActivity;
import com.tplink.iot.viewmodel.iotplug.AutoUpdateViewMode;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libbaseui.base.widget.v;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AutoUpdateBean;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import oo.a;

/* JADX INFO: compiled from: TapoAutoUpdateKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0012\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b2\u00103J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\u0006\u0010\f\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\nJ\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\"\u0010\u0019\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0016R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/update/TapoAutoUpdateKasaStyleActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/libbaseui/base/widget/NumberPickerView$d;", "", "time", "ih", "", "lh", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "initData", "jh", "mh", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "picker", "oldVal", "newVal", "j7", "", "a", "Ljava/lang/String;", "deviceIdMD5", "Lcom/tplink/iot/viewmodel/iotplug/AutoUpdateViewMode;", "b", "Lcom/tplink/iot/viewmodel/iotplug/AutoUpdateViewMode;", "viewModel", "", "c", "[Ljava/lang/String;", "mTimeRangeArr", "d", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "numberPickerView", "e", "I", "mTime", "f", "Landroid/view/MenuItem;", "mMenuSave", "g", "Z", "is24HourFormat", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoAutoUpdateKasaStyleActivity extends BaseActivity implements NumberPickerView.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AutoUpdateViewMode viewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String[] mTimeRangeArr;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private NumberPickerView numberPickerView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private MenuItem mMenuSave;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean is24HourFormat;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f45376i = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mTime = 180;

    private final int ih(int time) {
        return (time / 60) % 24;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(TapoAutoUpdateKasaStyleActivity this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        if (compoundButton.isPressed()) {
            MenuItem menuItem = this$0.mMenuSave;
            if (menuItem != null) {
                menuItem.setEnabled(this$0.lh());
            }
            ((LinearLayout) this$0._$_findCachedViewById(a.layout_auto_update_schedule)).setVisibility(z11 ? 0 : 8);
        }
    }

    private final boolean lh() {
        AutoUpdateViewMode autoUpdateViewMode = this.viewModel;
        AutoUpdateViewMode autoUpdateViewMode2 = null;
        if (autoUpdateViewMode == null) {
            j.y("viewModel");
            autoUpdateViewMode = null;
        }
        if (autoUpdateViewMode.f58778g == null) {
            return true;
        }
        int i11 = a.auto_update_switch;
        if (((TPSwitchCompat) _$_findCachedViewById(i11)) == null) {
            return true;
        }
        AutoUpdateViewMode autoUpdateViewMode3 = this.viewModel;
        if (autoUpdateViewMode3 == null) {
            j.y("viewModel");
            autoUpdateViewMode3 = null;
        }
        if (autoUpdateViewMode3.f58778g.isEnable() != ((TPSwitchCompat) _$_findCachedViewById(i11)).isChecked()) {
            return true;
        }
        AutoUpdateViewMode autoUpdateViewMode4 = this.viewModel;
        if (autoUpdateViewMode4 == null) {
            j.y("viewModel");
        } else {
            autoUpdateViewMode2 = autoUpdateViewMode4;
        }
        return autoUpdateViewMode2.f58778g.getTime() != this.mTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(TapoAutoUpdateKasaStyleActivity this$0, AutoUpdateBean autoUpdateBean) {
        j.h(this$0, "this$0");
        AutoUpdateViewMode autoUpdateViewMode = this$0.viewModel;
        String[] strArr = null;
        if (autoUpdateViewMode == null) {
            j.y("viewModel");
            autoUpdateViewMode = null;
        }
        if (j.c(autoUpdateViewMode.f58778g, autoUpdateBean)) {
            return;
        }
        AutoUpdateViewMode autoUpdateViewMode2 = this$0.viewModel;
        if (autoUpdateViewMode2 == null) {
            j.y("viewModel");
            autoUpdateViewMode2 = null;
        }
        autoUpdateViewMode2.f58778g = autoUpdateBean;
        if (autoUpdateBean != null) {
            this$0.mTime = autoUpdateBean.getTime();
            ((TPSwitchCompat) this$0._$_findCachedViewById(a.auto_update_switch)).setChecked(autoUpdateBean.isEnable());
            int iIh = this$0.ih(this$0.mTime);
            NumberPickerView numberPickerView = this$0.numberPickerView;
            if (numberPickerView != null) {
                numberPickerView.setValue(iIh);
            }
            TextView textView = (TextView) this$0._$_findCachedViewById(a.auto_update_time);
            String[] strArr2 = this$0.mTimeRangeArr;
            if (strArr2 == null) {
                j.y("mTimeRangeArr");
            } else {
                strArr = strArr2;
            }
            textView.setText(strArr[iIh]);
            ((LinearLayout) this$0._$_findCachedViewById(a.layout_auto_update_schedule)).setVisibility(autoUpdateBean.isEnable() ? 0 : 8);
            MenuItem menuItem = this$0.mMenuSave;
            if (menuItem == null) {
                return;
            }
            menuItem.setEnabled(this$0.lh());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(TapoAutoUpdateKasaStyleActivity this$0, Integer num) {
        j.h(this$0, "this$0");
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == -1) {
                f0.C(this$0, this$0.getString(R.string.common_operation_failed));
            } else {
                if (iIntValue != 0) {
                    return;
                }
                this$0.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(TapoAutoUpdateKasaStyleActivity this$0, Boolean bool) {
        j.h(this$0, "this$0");
        if (bool == null || !bool.booleanValue()) {
            ((CameraLoadingView) this$0._$_findCachedViewById(a.loading_view)).a();
        } else {
            ((CameraLoadingView) this$0._$_findCachedViewById(a.loading_view)).b();
        }
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f45376i;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    public final void initData() {
        String[] strArrE;
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        String str = this.deviceIdMD5;
        if (str == null) {
            j.y("deviceIdMD5");
            str = null;
        }
        this.viewModel = (AutoUpdateViewMode) ViewModelProviders.of(this, new IoTViewModelFactory(this, str)).get(AutoUpdateViewMode.class);
        boolean zU = y.u(this);
        this.is24HourFormat = zU;
        if (zU) {
            strArrE = v.f();
            j.g(strArrE, "getAutoUpdateTimeRangeList24Hour()");
        } else {
            strArrE = v.e();
            j.g(strArrE, "getAutoUpdateTimeRangeList()");
        }
        this.mTimeRangeArr = strArrE;
    }

    @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
    public void j7(NumberPickerView numberPickerView, int i11, int i12) {
        this.mTime = i12 * 60;
        TextView textView = (TextView) _$_findCachedViewById(a.auto_update_time);
        String[] strArr = this.mTimeRangeArr;
        if (strArr == null) {
            j.y("mTimeRangeArr");
            strArr = null;
        }
        textView.setText(strArr[i12]);
        MenuItem menuItem = this.mMenuSave;
        if (menuItem == null) {
            return;
        }
        menuItem.setEnabled(lh());
    }

    public final void jh() {
        setContentView(R.layout.activity_auto_update_kasa_style);
        setToolbarTitle(R.string.firmware_auto_update);
        AutoUpdateViewMode autoUpdateViewMode = this.viewModel;
        AutoUpdateViewMode autoUpdateViewMode2 = null;
        if (autoUpdateViewMode == null) {
            j.y("viewModel");
            autoUpdateViewMode = null;
        }
        if (autoUpdateViewMode.A()) {
            this.mTime = TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS;
        }
        ((TextView) _$_findCachedViewById(a.camera_note)).setVisibility(8);
        MenuItem menuItem = this.mMenuSave;
        if (menuItem != null) {
            menuItem.setEnabled(false);
        }
        ((TPSwitchCompat) _$_findCachedViewById(a.auto_update_switch)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: rs.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                TapoAutoUpdateKasaStyleActivity.kh(this.f88439a, compoundButton, z11);
            }
        });
        int iIh = ih(this.mTime);
        TextView textView = (TextView) _$_findCachedViewById(a.auto_update_time);
        String[] strArr = this.mTimeRangeArr;
        if (strArr == null) {
            j.y("mTimeRangeArr");
            strArr = null;
        }
        textView.setText(strArr[iIh]);
        NumberPickerView numberPickerView = (NumberPickerView) findViewById(R.id.time_picker);
        this.numberPickerView = numberPickerView;
        if (numberPickerView != null) {
            numberPickerView.S(this.is24HourFormat ? v.f() : v.e());
            numberPickerView.setValue((this.mTime / 60) % 24);
            numberPickerView.setOnValueChangedListener(this);
        }
        TextView tv_hub_tip = (TextView) _$_findCachedViewById(a.tv_hub_tip);
        j.g(tv_hub_tip, "tv_hub_tip");
        AutoUpdateViewMode autoUpdateViewMode3 = this.viewModel;
        if (autoUpdateViewMode3 == null) {
            j.y("viewModel");
        } else {
            autoUpdateViewMode2 = autoUpdateViewMode3;
        }
        tv_hub_tip.setVisibility(autoUpdateViewMode2.z() ? 0 : 8);
    }

    public final void mh() {
        AutoUpdateViewMode autoUpdateViewMode = this.viewModel;
        AutoUpdateViewMode autoUpdateViewMode2 = null;
        if (autoUpdateViewMode == null) {
            j.y("viewModel");
            autoUpdateViewMode = null;
        }
        autoUpdateViewMode.v().observe(this, new Observer() { // from class: rs.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoAutoUpdateKasaStyleActivity.nh(this.f88436a, (AutoUpdateBean) obj);
            }
        });
        AutoUpdateViewMode autoUpdateViewMode3 = this.viewModel;
        if (autoUpdateViewMode3 == null) {
            j.y("viewModel");
            autoUpdateViewMode3 = null;
        }
        autoUpdateViewMode3.y().observe(this, new Observer() { // from class: rs.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoAutoUpdateKasaStyleActivity.oh(this.f88437a, (Integer) obj);
            }
        });
        AutoUpdateViewMode autoUpdateViewMode4 = this.viewModel;
        if (autoUpdateViewMode4 == null) {
            j.y("viewModel");
        } else {
            autoUpdateViewMode2 = autoUpdateViewMode4;
        }
        autoUpdateViewMode2.w().observe(this, new Observer() { // from class: rs.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoAutoUpdateKasaStyleActivity.ph(this.f88438a, (Boolean) obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.toolbar));
        initData();
        jh();
        mh();
        AutoUpdateViewMode autoUpdateViewMode = this.viewModel;
        if (autoUpdateViewMode == null) {
            j.y("viewModel");
            autoUpdateViewMode = null;
        }
        autoUpdateViewMode.u();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        j.h(menu, "menu");
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        this.mMenuSave = menuItemFindItem;
        if (menuItemFindItem != null) {
            menuItemFindItem.setEnabled(lh());
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        j.h(item, "item");
        if (item.getItemId() == R.id.common_save) {
            AutoUpdateViewMode autoUpdateViewMode = this.viewModel;
            if (autoUpdateViewMode == null) {
                j.y("viewModel");
                autoUpdateViewMode = null;
            }
            autoUpdateViewMode.H(((TPSwitchCompat) _$_findCachedViewById(a.auto_update_switch)).isChecked(), this.mTime);
        }
        return super.onOptionsItemSelected(item);
    }
}
