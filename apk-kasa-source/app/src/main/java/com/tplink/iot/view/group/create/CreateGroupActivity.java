package com.tplink.iot.view.group.create;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.group.CreateEditDeviceAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.group.common.GroupThingsInfo;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.view.group.info.GroupLocationSelectActivity;
import com.tplink.iot.view.group.info.GroupNameActivity;
import com.tplink.iot.viewmodel.group.AllDeviceListViewModel;
import com.tplink.iot.viewmodel.home.j;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libbaseui.viewmodel.KasaDataMigrationViewModel;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import java.util.ArrayList;
import java.util.List;
import uo.m;

/* JADX INFO: loaded from: classes5.dex */
public class CreateGroupActivity extends BaseActivity implements CreateEditDeviceAdapter.b, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ItemSettingLayout f50224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ItemSettingLayout f50225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f50226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CreateEditDeviceAdapter f50227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AllDeviceListViewModel f50228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private KasaDataMigrationViewModel f50229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Button f50230g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f50231i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private GroupInfo f50232k;

    class a implements Observer<List<BaseALIoTDevice>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<BaseALIoTDevice> list) {
            CreateGroupActivity.this.jh(list);
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            f0.j();
            if (num.intValue() == 0) {
                CreateGroupActivity.this.finish();
                m.a();
            } else if (num.intValue() == 15016) {
                CreateGroupActivity.this.qh();
            } else {
                CreateGroupActivity.this.ph();
            }
        }
    }

    private boolean hh() {
        List<BaseALIoTDevice> listX;
        GroupInfo groupInfo = this.f50232k;
        return (groupInfo == null || TextUtils.isEmpty(groupInfo.getName()) || TextUtils.isEmpty(this.f50232k.getFamilyId()) || TextUtils.isEmpty(this.f50232k.getRoomId()) || (listX = this.f50227d.x()) == null || listX.isEmpty()) ? false : true;
    }

    private void ih() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f50231i = intent.getStringExtra("device_id");
        }
    }

    private void initView() {
        this.f50228e = (AllDeviceListViewModel) ViewModelProviders.of(this).get(AllDeviceListViewModel.class);
        if (com.tplink.libbaseui.base.core.m.i()) {
            KasaDataMigrationViewModel kasaDataMigrationViewModel = (KasaDataMigrationViewModel) ViewModelProviders.of(this).get(KasaDataMigrationViewModel.class);
            this.f50229f = kasaDataMigrationViewModel;
            kasaDataMigrationViewModel.B(MigrationParams.Trait.GROUP);
        }
        setToolbarTitle(R.string.device_group_list_add_a_group);
        this.f50224a = (ItemSettingLayout) findViewById(R.id.item_name);
        this.f50225b = (ItemSettingLayout) findViewById(R.id.item_location);
        GroupInfo groupInfo = new GroupInfo();
        this.f50232k = groupInfo;
        groupInfo.setFamilyId(this.f50228e.v());
        this.f50232k.setCommon(Boolean.TRUE);
        this.f50232k.setAvatarUrl(EnumBulbAvatarType.BULB.getName());
        this.f50232k.setGroupType("TAPO_V2");
        mh();
        nh();
        this.f50224a.setOnClickListener(this);
        this.f50225b.setOnClickListener(this);
        Button button = (Button) findViewById(R.id.btn_bottom);
        this.f50230g = button;
        button.setText(getString(R.string.common_save));
        this.f50230g.setOnClickListener(this);
        this.f50230g.setEnabled(false);
        this.f50226c = findViewById(R.id.layout_available_device);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view_available_device);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        CreateEditDeviceAdapter createEditDeviceAdapter = new CreateEditDeviceAdapter(this);
        this.f50227d = createEditDeviceAdapter;
        createEditDeviceAdapter.A(this);
        this.f50227d.setHasStableIds(true);
        this.f50227d.z(this.f50231i);
        recyclerView.setAdapter(this.f50227d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh(List<BaseALIoTDevice> list) {
        if (list == null || list.isEmpty()) {
            this.f50226c.setVisibility(8);
        } else {
            j.k(list);
            this.f50227d.y(list);
        }
    }

    public static void kh(Context context, String str) {
        Intent intent = com.tplink.libbaseui.base.core.m.i() ? new Intent(context, (Class<?>) CreateGroupKasaUiActivity.class) : new Intent(context, (Class<?>) CreateGroupActivity.class);
        intent.putExtra("device_id", str);
        context.startActivity(intent);
    }

    private void lh() {
        if (hh()) {
            f0.w(this);
            ArrayList arrayList = new ArrayList();
            List<BaseALIoTDevice> listX = this.f50227d.x();
            if (listX != null && !listX.isEmpty()) {
                for (BaseALIoTDevice baseALIoTDevice : listX) {
                    if (!TextUtils.isEmpty(baseALIoTDevice.getDeviceId())) {
                        arrayList.add(new GroupThingsInfo(baseALIoTDevice.getDeviceId(), baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getDeviceHwVer()));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.f50232k.setThings(arrayList);
            }
            this.f50228e.q(this.f50232k);
        }
    }

    private void mh() {
        String str = this.f50231i;
        if (str == null) {
            oh();
            return;
        }
        BaseALIoTDevice baseALIoTDeviceT = this.f50228e.t(str);
        if (baseALIoTDeviceT == null) {
            oh();
            return;
        }
        String familyId = baseALIoTDeviceT.getFamilyId();
        String roomId = baseALIoTDeviceT.getRoomId();
        if (TextUtils.isEmpty(familyId) || TextUtils.isEmpty(roomId)) {
            oh();
            return;
        }
        String strP0 = ((FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class)).p0(familyId, roomId);
        if (TextUtils.isEmpty(strP0)) {
            return;
        }
        this.f50232k.setFamilyId(familyId);
        this.f50232k.setRoomId(roomId);
        this.f50225b.setItemInfo(strP0);
    }

    private void nh() {
        List<GroupInfo> listS = this.f50228e.s();
        String str = "Group " + ((listS != null ? listS.size() : 0) + 1);
        this.f50232k.setName(str);
        this.f50224a.setItemInfo(str);
    }

    private void oh() {
        List<RoomInfo> listW = this.f50228e.w();
        if (listW == null || listW.isEmpty()) {
            return;
        }
        this.f50232k.setRoomId(listW.get(0).getId());
        this.f50225b.setItemInfo(listW.get(0).getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qh() {
        f0.C(this, getString(R.string.groups_limit, "132"));
    }

    private void rh() {
        this.f50228e.r().observe(this, new a());
        this.f50228e.u().observe(this, new b());
    }

    @Override // com.tplink.iot.adapter.group.CreateEditDeviceAdapter.b
    public void hb(boolean z11) {
        if (z11) {
            f0.C(this, getString(R.string.trv_group_devices_limit, "10"));
        } else {
            f0.C(this, getString(R.string.group_devices_limit, "32"));
        }
    }

    @Override // com.tplink.iot.adapter.group.CreateEditDeviceAdapter.b
    public void k(int i11) {
        Button button = this.f50230g;
        if (button != null) {
            button.setEnabled(hh());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        if (i12 != -1) {
            super.onActivityResult(i11, i12, intent);
            return;
        }
        if (i11 != 100) {
            if (i11 == 102 && intent != null) {
                String stringExtra = intent.getStringExtra("room_id");
                String stringExtra2 = intent.getStringExtra("room_name");
                if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
                    this.f50232k.setRoomId(stringExtra);
                    this.f50225b.setItemInfo(stringExtra2);
                }
            }
        } else if (intent != null) {
            String stringExtra3 = intent.getStringExtra("group_name");
            if (!TextUtils.isEmpty(stringExtra3)) {
                this.f50232k.setName(stringExtra3);
                this.f50224a.setItemInfo(stringExtra3);
            }
        }
        Button button = this.f50230g;
        if (button != null) {
            button.setEnabled(hh());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            lh();
        } else if (id2 == R.id.item_location) {
            GroupLocationSelectActivity.ph(this, 102, this.f50232k.getRoomId());
        } else {
            if (id2 != R.id.item_name) {
                return;
            }
            GroupNameActivity.ih(this, 100, this.f50232k.getName());
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_create_group);
        ih();
        initView();
        rh();
    }
}
