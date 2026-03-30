package com.tplink.iot.view.ipcamera.setting.firmware;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateSettingActivity;
import com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateTimePickerDialog;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.AutoUpdateSettingViewMode;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.v;
import com.tplink.libtapocameranetwork.model.AutoUpdateInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import oo.a;
import org.apache.commons.lang.b;

/* JADX INFO: compiled from: AutoUpdateSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b1\u00102J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0006\u0010\r\u001a\u00020\bJ\u0006\u0010\u000e\u001a\u00020\bJ\u0006\u0010\u000f\u001a\u00020\bJ\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0003H\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00180 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateSettingActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog$a;", "", "time", "jh", "", "nh", "Lpf0/j;", "oh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initData", "kh", "ph", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "startTimeIndex", "J2", "", "a", "Ljava/lang/String;", "deviceIdMD5", "Lcom/tplink/iot/viewmodel/ipcamera/setting/AutoUpdateSettingViewMode;", "b", "Lcom/tplink/iot/viewmodel/ipcamera/setting/AutoUpdateSettingViewMode;", "viewModel", "", "c", "[Ljava/lang/String;", "mTimeRangeArr", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog;", "d", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog;", "mTimePickerDialog", "e", "I", "mTime", "f", "Landroid/view/MenuItem;", "mMenuSave", "g", "Z", "is24HourFormat", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoUpdateSettingActivity extends BaseActivity implements AutoUpdateTimePickerDialog.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AutoUpdateSettingViewMode viewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String[] mTimeRangeArr;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private AutoUpdateTimePickerDialog mTimePickerDialog;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private MenuItem mMenuSave;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean is24HourFormat;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f54223i = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mTime = 180;

    private final int jh(int time) {
        return (time / 60) % 24;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(AutoUpdateSettingActivity this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        if (compoundButton.isPressed()) {
            MenuItem menuItem = this$0.mMenuSave;
            if (menuItem == null) {
                j.y("mMenuSave");
                menuItem = null;
            }
            menuItem.setEnabled(this$0.nh());
            ((LinearLayout) this$0._$_findCachedViewById(a.layout_auto_update_schedule)).setVisibility(z11 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(AutoUpdateSettingActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.oh();
    }

    private final boolean nh() {
        AutoUpdateSettingViewMode autoUpdateSettingViewMode = this.viewModel;
        AutoUpdateSettingViewMode autoUpdateSettingViewMode2 = null;
        if (autoUpdateSettingViewMode == null) {
            j.y("viewModel");
            autoUpdateSettingViewMode = null;
        }
        if (autoUpdateSettingViewMode.f59851g == null) {
            return true;
        }
        int i11 = a.auto_update_switch;
        if (((TPSwitchCompat) _$_findCachedViewById(i11)) == null) {
            return true;
        }
        OptionSwitch.Companion companion = OptionSwitch.INSTANCE;
        AutoUpdateSettingViewMode autoUpdateSettingViewMode3 = this.viewModel;
        if (autoUpdateSettingViewMode3 == null) {
            j.y("viewModel");
            autoUpdateSettingViewMode3 = null;
        }
        if (companion.isOn(autoUpdateSettingViewMode3.f59851g.getEnabled()) != ((TPSwitchCompat) _$_findCachedViewById(i11)).isChecked()) {
            return true;
        }
        AutoUpdateSettingViewMode autoUpdateSettingViewMode4 = this.viewModel;
        if (autoUpdateSettingViewMode4 == null) {
            j.y("viewModel");
            autoUpdateSettingViewMode4 = null;
        }
        AutoUpdateSettingViewMode autoUpdateSettingViewMode5 = this.viewModel;
        if (autoUpdateSettingViewMode5 == null) {
            j.y("viewModel");
        } else {
            autoUpdateSettingViewMode2 = autoUpdateSettingViewMode5;
        }
        return autoUpdateSettingViewMode4.B(autoUpdateSettingViewMode2.f59851g.getTime()) != this.mTime;
    }

    private final void oh() {
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialog = this.mTimePickerDialog;
        if (autoUpdateTimePickerDialog != null) {
            j.e(autoUpdateTimePickerDialog);
            if (autoUpdateTimePickerDialog.isVisible()) {
                return;
            }
        }
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialogJc = AutoUpdateTimePickerDialog.Jc(this.mTime, this.is24HourFormat);
        this.mTimePickerDialog = autoUpdateTimePickerDialogJc;
        if (autoUpdateTimePickerDialogJc != null) {
            autoUpdateTimePickerDialogJc.Lc(this);
        }
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialog2 = this.mTimePickerDialog;
        if (autoUpdateTimePickerDialog2 != null) {
            autoUpdateTimePickerDialog2.show(getSupportFragmentManager(), (String) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(AutoUpdateSettingActivity this$0, AutoUpdateInfo autoUpdateInfo) {
        j.h(this$0, "this$0");
        if (autoUpdateInfo != null) {
            AutoUpdateSettingViewMode autoUpdateSettingViewMode = this$0.viewModel;
            MenuItem menuItem = null;
            if (autoUpdateSettingViewMode == null) {
                j.y("viewModel");
                autoUpdateSettingViewMode = null;
            }
            this$0.mTime = autoUpdateSettingViewMode.B(autoUpdateInfo.getTime());
            boolean zIsOn = OptionSwitch.INSTANCE.isOn(autoUpdateInfo.getEnabled());
            ((TPSwitchCompat) this$0._$_findCachedViewById(a.auto_update_switch)).setChecked(zIsOn);
            int iJh = this$0.jh(this$0.mTime);
            TextView textView = (TextView) this$0._$_findCachedViewById(a.auto_update_time);
            String[] strArr = this$0.mTimeRangeArr;
            if (strArr == null) {
                j.y("mTimeRangeArr");
                strArr = null;
            }
            textView.setText(strArr[iJh]);
            ((LinearLayout) this$0._$_findCachedViewById(a.layout_auto_update_schedule)).setVisibility(zIsOn ? 0 : 8);
            MenuItem menuItem2 = this$0.mMenuSave;
            if (menuItem2 == null) {
                j.y("mMenuSave");
            } else {
                menuItem = menuItem2;
            }
            menuItem.setEnabled(this$0.nh());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(AutoUpdateSettingActivity this$0, Integer num) {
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
    public static final void sh(AutoUpdateSettingActivity this$0, Boolean bool) {
        j.h(this$0, "this$0");
        if (b.d(bool)) {
            ((CameraLoadingView) this$0._$_findCachedViewById(a.loading_view)).b();
        } else {
            ((CameraLoadingView) this$0._$_findCachedViewById(a.loading_view)).a();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateTimePickerDialog.a
    public void J2(int i11) {
        this.mTime = i11 * 60;
        TextView textView = (TextView) _$_findCachedViewById(a.auto_update_time);
        String[] strArr = this.mTimeRangeArr;
        MenuItem menuItem = null;
        if (strArr == null) {
            j.y("mTimeRangeArr");
            strArr = null;
        }
        textView.setText(strArr[i11]);
        MenuItem menuItem2 = this.mMenuSave;
        if (menuItem2 == null) {
            j.y("mMenuSave");
        } else {
            menuItem = menuItem2;
        }
        menuItem.setEnabled(nh());
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f54223i;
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
        this.viewModel = (AutoUpdateSettingViewMode) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(AutoUpdateSettingViewMode.class);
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

    public final void kh() {
        setContentView(R.layout.activity_auto_update);
        setToolbarTitle(R.string.firmware_auto_update);
        ((TPSwitchCompat) _$_findCachedViewById(a.auto_update_switch)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: iw.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                AutoUpdateSettingActivity.lh(this.f79614a, compoundButton, z11);
            }
        });
        int iJh = jh(this.mTime);
        int i11 = a.auto_update_time;
        TextView textView = (TextView) _$_findCachedViewById(i11);
        String[] strArr = this.mTimeRangeArr;
        AutoUpdateSettingViewMode autoUpdateSettingViewMode = null;
        if (strArr == null) {
            j.y("mTimeRangeArr");
            strArr = null;
        }
        textView.setText(strArr[iJh]);
        ((TextView) _$_findCachedViewById(i11)).setOnClickListener(new View.OnClickListener() { // from class: iw.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AutoUpdateSettingActivity.mh(this.f79615a, view);
            }
        });
        TextView tv_hub_tip = (TextView) _$_findCachedViewById(a.tv_hub_tip);
        j.g(tv_hub_tip, "tv_hub_tip");
        AutoUpdateSettingViewMode autoUpdateSettingViewMode2 = this.viewModel;
        if (autoUpdateSettingViewMode2 == null) {
            j.y("viewModel");
        } else {
            autoUpdateSettingViewMode = autoUpdateSettingViewMode2;
        }
        tv_hub_tip.setVisibility(autoUpdateSettingViewMode.C() ? 0 : 8);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        kh();
        ph();
        AutoUpdateSettingViewMode autoUpdateSettingViewMode = this.viewModel;
        if (autoUpdateSettingViewMode == null) {
            j.y("viewModel");
            autoUpdateSettingViewMode = null;
        }
        autoUpdateSettingViewMode.w();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        j.h(menu, "menu");
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_save);
        j.g(menuItemFindItem, "menu.findItem(R.id.common_save)");
        this.mMenuSave = menuItemFindItem;
        if (menuItemFindItem == null) {
            j.y("mMenuSave");
            menuItemFindItem = null;
        }
        menuItemFindItem.setEnabled(nh());
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        j.h(item, "item");
        if (item.getItemId() == R.id.common_save) {
            AutoUpdateSettingViewMode autoUpdateSettingViewMode = this.viewModel;
            if (autoUpdateSettingViewMode == null) {
                j.y("viewModel");
                autoUpdateSettingViewMode = null;
            }
            autoUpdateSettingViewMode.L(((TPSwitchCompat) _$_findCachedViewById(a.auto_update_switch)).isChecked(), this.mTime);
        }
        return super.onOptionsItemSelected(item);
    }

    public final void ph() {
        AutoUpdateSettingViewMode autoUpdateSettingViewMode = this.viewModel;
        AutoUpdateSettingViewMode autoUpdateSettingViewMode2 = null;
        if (autoUpdateSettingViewMode == null) {
            j.y("viewModel");
            autoUpdateSettingViewMode = null;
        }
        autoUpdateSettingViewMode.y().observe(this, new Observer() { // from class: iw.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoUpdateSettingActivity.qh(this.f79611a, (AutoUpdateInfo) obj);
            }
        });
        AutoUpdateSettingViewMode autoUpdateSettingViewMode3 = this.viewModel;
        if (autoUpdateSettingViewMode3 == null) {
            j.y("viewModel");
            autoUpdateSettingViewMode3 = null;
        }
        autoUpdateSettingViewMode3.A().observe(this, new Observer() { // from class: iw.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoUpdateSettingActivity.rh(this.f79612a, (Integer) obj);
            }
        });
        AutoUpdateSettingViewMode autoUpdateSettingViewMode4 = this.viewModel;
        if (autoUpdateSettingViewMode4 == null) {
            j.y("viewModel");
        } else {
            autoUpdateSettingViewMode2 = autoUpdateSettingViewMode4;
        }
        autoUpdateSettingViewMode2.z().observe(this, new Observer() { // from class: iw.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoUpdateSettingActivity.sh(this.f79613a, (Boolean) obj);
            }
        });
    }
}
