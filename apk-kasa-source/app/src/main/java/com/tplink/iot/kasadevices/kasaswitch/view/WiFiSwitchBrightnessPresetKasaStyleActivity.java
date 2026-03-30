package com.tplink.iot.kasadevices.kasaswitch.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.home.ItemTouchHelperCallback2;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.kasadevices.kasaswitch.adapter.BrightnessPresetKasaStyleAdapter;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WiFiSwitchBrightnessPresetKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b;\u0010<J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0016\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J!\u0010\u001d\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0016\u0010#\u001a\u00020\u00052\f\u0010\"\u001a\b\u0018\u00010 R\u00020!H\u0016R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/WiFiSwitchBrightnessPresetKasaStyleActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/kasadevices/kasaswitch/adapter/BrightnessPresetKasaStyleAdapter$i;", "Lcom/tplink/iot/kasadevices/kasaswitch/adapter/BrightnessPresetKasaStyleAdapter$k;", "Lcom/tplink/iot/kasadevices/kasaswitch/adapter/BrightnessPresetKasaStyleAdapter$j;", "Lpf0/j;", "jh", "ih", "", "", "presetList", "hh", "lh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "onPrepareOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "itemCount", "y1", "onBackPressed", EnumAutoLightControlType.TYPE_PRESET, "position", "l5", "(Ljava/lang/Integer;I)V", "sg", "Lcom/tplink/iot/kasadevices/kasaswitch/adapter/BrightnessPresetKasaStyleAdapter$ItemViewHolder;", "Lcom/tplink/iot/kasadevices/kasaswitch/adapter/BrightnessPresetKasaStyleAdapter;", "viewHolder", "Z9", "", "a", "Ljava/lang/String;", "deviceIdMD5", "b", "Lcom/tplink/iot/kasadevices/kasaswitch/adapter/BrightnessPresetKasaStyleAdapter;", "mAdapter", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "c", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "d", "Landroid/view/MenuItem;", "mMenuEdit", "e", "Z", "mForbidSort", "f", "isEdit", "Landroidx/recyclerview/widget/ItemTouchHelper;", "g", "Landroidx/recyclerview/widget/ItemTouchHelper;", "mItemTouchHelper", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchBrightnessPresetKasaStyleActivity extends BaseActivity implements BrightnessPresetKasaStyleAdapter.i, BrightnessPresetKasaStyleAdapter.k, BrightnessPresetKasaStyleAdapter.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private BrightnessPresetKasaStyleAdapter mAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private WiFiSwitchSettingsViewModel mViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private MenuItem mMenuEdit;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mForbidSort;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isEdit;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ItemTouchHelper mItemTouchHelper;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f42997i = new LinkedHashMap();

    private final void hh(List<Integer> list) {
        com.google.gson.e eVar = new com.google.gson.e();
        if (!list.isEmpty()) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                eVar.p(Integer.valueOf(it.next().intValue()));
            }
        }
    }

    private final void ih() {
        List<Integer> listS;
        BrightnessPresetKasaStyleAdapter brightnessPresetKasaStyleAdapter = this.mAdapter;
        if (brightnessPresetKasaStyleAdapter == null || (listS = brightnessPresetKasaStyleAdapter.s()) == null) {
            return;
        }
        hh(listS);
        WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModel = this.mViewModel;
        if (wiFiSwitchSettingsViewModel != null) {
            wiFiSwitchSettingsViewModel.e1(listS);
        }
    }

    private final void jh() {
        LiveData<List<Integer>> liveDataB0;
        WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModel = this.mViewModel;
        if (wiFiSwitchSettingsViewModel == null || (liveDataB0 = wiFiSwitchSettingsViewModel.B0()) == null) {
            return;
        }
        final yf0.l<List<? extends Integer>, pf0.j> lVar = new yf0.l<List<? extends Integer>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.WiFiSwitchBrightnessPresetKasaStyleActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends Integer> list) {
                invoke2((List<Integer>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<Integer> list) {
                BrightnessPresetKasaStyleAdapter brightnessPresetKasaStyleAdapter = this.this$0.mAdapter;
                if (brightnessPresetKasaStyleAdapter != null) {
                    WiFiSwitchBrightnessPresetKasaStyleActivity wiFiSwitchBrightnessPresetKasaStyleActivity = this.this$0;
                    brightnessPresetKasaStyleAdapter.u(list);
                    wiFiSwitchBrightnessPresetKasaStyleActivity.mForbidSort = list.isEmpty();
                }
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.k1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WiFiSwitchBrightnessPresetKasaStyleActivity.kh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void lh() {
        WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModel = this.mViewModel;
        kotlin.jvm.internal.j.e(wiFiSwitchSettingsViewModel);
        BrightnessPresetKasaStyleAdapter brightnessPresetKasaStyleAdapter = this.mAdapter;
        kotlin.jvm.internal.j.e(brightnessPresetKasaStyleAdapter);
        List<Integer> listS = brightnessPresetKasaStyleAdapter.s();
        kotlin.jvm.internal.j.g(listS, "mAdapter!!.dataList");
        wiFiSwitchSettingsViewModel.e1(listS);
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.adapter.BrightnessPresetKasaStyleAdapter.j
    public void Z9(BrightnessPresetKasaStyleAdapter.ItemViewHolder itemViewHolder) {
        ItemTouchHelper itemTouchHelper = this.mItemTouchHelper;
        kotlin.jvm.internal.j.e(itemTouchHelper);
        kotlin.jvm.internal.j.e(itemViewHolder);
        itemTouchHelper.startDrag(itemViewHolder);
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.adapter.BrightnessPresetKasaStyleAdapter.k
    public void l5(Integer preset, int position) {
        BrightnessPresetKasaStyleAdapter brightnessPresetKasaStyleAdapter = this.mAdapter;
        boolean z11 = false;
        if (brightnessPresetKasaStyleAdapter != null && brightnessPresetKasaStyleAdapter.t() == 0) {
            z11 = true;
        }
        if (z11) {
            ih();
            if (preset != null) {
                qb0.a.d("cc", "position=" + position + " preset=" + preset);
                String str = this.deviceIdMD5;
                if (str != null) {
                    BrightnessPickerKasaUIFragment brightnessPickerKasaUIFragmentA = BrightnessPickerKasaUIFragment.INSTANCE.a(str, preset.intValue(), position);
                    FragmentManager supportFragmentManager = getSupportFragmentManager();
                    kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
                    brightnessPickerKasaUIFragmentA.showSingle(supportFragmentManager);
                }
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BrightnessPresetKasaStyleAdapter brightnessPresetKasaStyleAdapter = this.mAdapter;
        boolean z11 = false;
        if (brightnessPresetKasaStyleAdapter != null && brightnessPresetKasaStyleAdapter.t() == 0) {
            z11 = true;
        }
        if (z11) {
            ih();
        }
        super.onBackPressed();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_switch_brightness_preset_kasa_style);
        this.deviceIdMD5 = getIntent().getStringExtra("device_id_md5");
        this.mViewModel = (WiFiSwitchSettingsViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.deviceIdMD5)).get(WiFiSwitchSettingsViewModel.class);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        BrightnessPresetKasaStyleAdapter brightnessPresetKasaStyleAdapter = new BrightnessPresetKasaStyleAdapter();
        this.mAdapter = brightnessPresetKasaStyleAdapter;
        brightnessPresetKasaStyleAdapter.w(this);
        brightnessPresetKasaStyleAdapter.x(this);
        brightnessPresetKasaStyleAdapter.y(this);
        brightnessPresetKasaStyleAdapter.v(0);
        setToolbarTitle(getString(R.string.bulb_settings_brightness_preset));
        recyclerView.setAdapter(brightnessPresetKasaStyleAdapter);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelperCallback2(this.mAdapter));
        this.mItemTouchHelper = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(recyclerView);
        jh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        kotlin.jvm.internal.j.h(menu, "menu");
        getMenuInflater().inflate(R.menu.menu_edit, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.item_edit);
        kotlin.jvm.internal.j.g(menuItemFindItem, "menu.findItem(R.id.item_edit)");
        this.mMenuEdit = menuItemFindItem;
        if (menuItemFindItem == null) {
            kotlin.jvm.internal.j.y("mMenuEdit");
            menuItemFindItem = null;
        }
        menuItemFindItem.setVisible(!this.mForbidSort);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            ih();
        } else if (itemId == R.id.action_done) {
            lh();
            BrightnessPresetKasaStyleAdapter brightnessPresetKasaStyleAdapter = this.mAdapter;
            if (brightnessPresetKasaStyleAdapter != null) {
                brightnessPresetKasaStyleAdapter.v(0);
            }
            this.isEdit = false;
            invalidateOptionsMenu();
        } else if (itemId == R.id.item_edit) {
            BrightnessPresetKasaStyleAdapter brightnessPresetKasaStyleAdapter2 = this.mAdapter;
            if (brightnessPresetKasaStyleAdapter2 != null) {
                brightnessPresetKasaStyleAdapter2.v(1);
            }
            this.isEdit = true;
            invalidateOptionsMenu();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        kotlin.jvm.internal.j.h(menu, "menu");
        menu.clear();
        if (this.isEdit) {
            getMenuInflater().inflate(R.menu.menu_done, menu);
        } else {
            getMenuInflater().inflate(R.menu.menu_edit, menu);
            MenuItem menuItemFindItem = menu.findItem(R.id.item_edit);
            kotlin.jvm.internal.j.g(menuItemFindItem, "menu.findItem(R.id.item_edit)");
            this.mMenuEdit = menuItemFindItem;
            if (menuItemFindItem == null) {
                kotlin.jvm.internal.j.y("mMenuEdit");
                menuItemFindItem = null;
            }
            menuItemFindItem.setVisible(!this.mForbidSort);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.adapter.BrightnessPresetKasaStyleAdapter.k
    public void sg(Integer preset, int position) {
        BrightnessPresetKasaStyleAdapter brightnessPresetKasaStyleAdapter;
        List<Integer> dataList;
        if (preset != null) {
            qb0.a.d("cc", "position=" + position + " preset=" + preset);
            String str = this.deviceIdMD5;
            if (str == null || (brightnessPresetKasaStyleAdapter = this.mAdapter) == null || (dataList = brightnessPresetKasaStyleAdapter.s()) == null) {
                return;
            }
            kotlin.jvm.internal.j.g(dataList, "dataList");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(dataList);
            arrayList.add(position, preset);
            BrightnessPickerKasaUIFragment brightnessPickerKasaUIFragmentB = BrightnessPickerKasaUIFragment.INSTANCE.b(str, preset.intValue(), position, arrayList);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            brightnessPickerKasaUIFragmentB.showSingle(supportFragmentManager);
        }
    }

    @Override // com.tplink.iot.kasadevices.kasaswitch.adapter.BrightnessPresetKasaStyleAdapter.i
    public void y1(int i11) {
        ih();
        BrightnessPresetKasaStyleAdapter brightnessPresetKasaStyleAdapter = this.mAdapter;
        if (brightnessPresetKasaStyleAdapter != null && brightnessPresetKasaStyleAdapter.t() == 0) {
            MenuItem menuItem = this.mMenuEdit;
            if (menuItem == null) {
                kotlin.jvm.internal.j.y("mMenuEdit");
                menuItem = null;
            }
            menuItem.setVisible(i11 != 0);
        }
    }
}
