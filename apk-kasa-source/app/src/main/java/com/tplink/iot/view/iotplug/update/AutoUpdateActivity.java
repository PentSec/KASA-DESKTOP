package com.tplink.iot.view.iotplug.update;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.view.iotplug.update.AutoUpdateActivity;
import com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateTimePickerDialog;
import com.tplink.iot.viewmodel.iotplug.AutoUpdateViewMode;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.v;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AutoUpdateBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import oo.a;

/* JADX INFO: compiled from: AutoUpdateActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b1\u00102J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0006\u0010\r\u001a\u00020\bJ\u0006\u0010\u000e\u001a\u00020\bJ\u0006\u0010\u000f\u001a\u00020\bJ\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0003H\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00180 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/tplink/iot/view/iotplug/update/AutoUpdateActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog$a;", "", "time", "jh", "", "nh", "Lpf0/j;", "oh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initData", "kh", "ph", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "startTimeIndex", "J2", "", "a", "Ljava/lang/String;", "deviceIdMD5", "Lcom/tplink/iot/viewmodel/iotplug/AutoUpdateViewMode;", "b", "Lcom/tplink/iot/viewmodel/iotplug/AutoUpdateViewMode;", "viewModel", "", "c", "[Ljava/lang/String;", "mTimeRangeArr", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog;", "d", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog;", "mTimePickerDialog", "e", "I", "mTime", "f", "Landroid/view/MenuItem;", "mMenuSave", "g", "Z", "is24HourFormat", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoUpdateActivity extends BaseActivity implements AutoUpdateTimePickerDialog.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AutoUpdateViewMode viewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String[] mTimeRangeArr;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private AutoUpdateTimePickerDialog mTimePickerDialog;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private MenuItem mMenuSave;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean is24HourFormat;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f51701i = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mTime = 180;

    private final int jh(int time) {
        return (time / 60) % 24;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(AutoUpdateActivity this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        if (compoundButton.isPressed()) {
            MenuItem menuItem = this$0.mMenuSave;
            if (menuItem != null) {
                menuItem.setEnabled(this$0.nh());
            }
            ((LinearLayout) this$0._$_findCachedViewById(a.layout_auto_update_schedule)).setVisibility(z11 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(AutoUpdateActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.oh();
    }

    private final boolean nh() {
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
    public static final void qh(AutoUpdateActivity this$0, AutoUpdateBean autoUpdateBean) {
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
            int iJh = this$0.jh(this$0.mTime);
            TextView textView = (TextView) this$0._$_findCachedViewById(a.auto_update_time);
            String[] strArr2 = this$0.mTimeRangeArr;
            if (strArr2 == null) {
                j.y("mTimeRangeArr");
            } else {
                strArr = strArr2;
            }
            textView.setText(strArr[iJh]);
            ((LinearLayout) this$0._$_findCachedViewById(a.layout_auto_update_schedule)).setVisibility(autoUpdateBean.isEnable() ? 0 : 8);
            MenuItem menuItem = this$0.mMenuSave;
            if (menuItem == null) {
                return;
            }
            menuItem.setEnabled(this$0.nh());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(AutoUpdateActivity this$0, Integer num) {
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
    public static final void sh(AutoUpdateActivity this$0, Boolean bool) {
        j.h(this$0, "this$0");
        if (bool == null || !bool.booleanValue()) {
            ((CameraLoadingView) this$0._$_findCachedViewById(a.loading_view)).a();
        } else {
            ((CameraLoadingView) this$0._$_findCachedViewById(a.loading_view)).b();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateTimePickerDialog.a
    public void J2(int i11) {
        this.mTime = i11 * 60;
        TextView textView = (TextView) _$_findCachedViewById(a.auto_update_time);
        String[] strArr = this.mTimeRangeArr;
        if (strArr == null) {
            j.y("mTimeRangeArr");
            strArr = null;
        }
        textView.setText(strArr[i11]);
        MenuItem menuItem = this.mMenuSave;
        if (menuItem == null) {
            return;
        }
        menuItem.setEnabled(nh());
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f51701i;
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

    public final void kh() {
        setContentView(R.layout.activity_auto_update);
        setToolbarTitle(R.string.firmware_auto_update);
        MenuItem menuItem = this.mMenuSave;
        if (menuItem != null) {
            menuItem.setEnabled(false);
        }
        ((TPSwitchCompat) _$_findCachedViewById(a.auto_update_switch)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: tv.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                AutoUpdateActivity.lh(this.f90212a, compoundButton, z11);
            }
        });
        int iJh = jh(this.mTime);
        int i11 = a.auto_update_time;
        TextView textView = (TextView) _$_findCachedViewById(i11);
        String[] strArr = this.mTimeRangeArr;
        AutoUpdateViewMode autoUpdateViewMode = null;
        if (strArr == null) {
            j.y("mTimeRangeArr");
            strArr = null;
        }
        textView.setText(strArr[iJh]);
        ((TextView) _$_findCachedViewById(i11)).setOnClickListener(new View.OnClickListener() { // from class: tv.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AutoUpdateActivity.mh(this.f90213a, view);
            }
        });
        TextView tv_hub_tip = (TextView) _$_findCachedViewById(a.tv_hub_tip);
        j.g(tv_hub_tip, "tv_hub_tip");
        AutoUpdateViewMode autoUpdateViewMode2 = this.viewModel;
        if (autoUpdateViewMode2 == null) {
            j.y("viewModel");
        } else {
            autoUpdateViewMode = autoUpdateViewMode2;
        }
        tv_hub_tip.setVisibility(autoUpdateViewMode.z() ? 0 : 8);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        kh();
        ph();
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
            menuItemFindItem.setEnabled(nh());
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

    public final void ph() {
        AutoUpdateViewMode autoUpdateViewMode = this.viewModel;
        AutoUpdateViewMode autoUpdateViewMode2 = null;
        if (autoUpdateViewMode == null) {
            j.y("viewModel");
            autoUpdateViewMode = null;
        }
        autoUpdateViewMode.v().observe(this, new Observer() { // from class: tv.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoUpdateActivity.qh(this.f90214a, (AutoUpdateBean) obj);
            }
        });
        AutoUpdateViewMode autoUpdateViewMode3 = this.viewModel;
        if (autoUpdateViewMode3 == null) {
            j.y("viewModel");
            autoUpdateViewMode3 = null;
        }
        autoUpdateViewMode3.y().observe(this, new Observer() { // from class: tv.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoUpdateActivity.rh(this.f90215a, (Integer) obj);
            }
        });
        AutoUpdateViewMode autoUpdateViewMode4 = this.viewModel;
        if (autoUpdateViewMode4 == null) {
            j.y("viewModel");
        } else {
            autoUpdateViewMode2 = autoUpdateViewMode4;
        }
        autoUpdateViewMode2.w().observe(this, new Observer() { // from class: tv.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoUpdateActivity.sh(this.f90216a, (Boolean) obj);
            }
        });
    }
}
