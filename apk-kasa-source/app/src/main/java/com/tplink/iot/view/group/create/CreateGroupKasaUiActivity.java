package com.tplink.iot.view.group.create;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.group.CreateEditDeviceAdapter;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.group.common.GroupThingsInfo;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.view.group.info.GroupLocationSelectActivity;
import com.tplink.iot.view.group.info.GroupNameKasaUiActivity;
import com.tplink.iot.viewmodel.group.AllDeviceListViewModel;
import com.tplink.iot.viewmodel.home.j;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.viewmodel.KasaDataMigrationViewModel;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import java.util.ArrayList;
import java.util.List;
import uo.m;

/* JADX INFO: loaded from: classes5.dex */
public class CreateGroupKasaUiActivity extends BaseActivity implements CreateEditDeviceAdapter.b, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ItemSettingLayout2 f50235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ItemSettingLayout2 f50236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f50237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CreateEditDeviceAdapter f50238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AllDeviceListViewModel f50239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private KasaDataMigrationViewModel f50240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f50241g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f50242i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private GroupInfo f50243k;

    class a implements Observer<List<BaseALIoTDevice>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<BaseALIoTDevice> list) {
            CreateGroupKasaUiActivity.this.jh(list);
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
                CreateGroupKasaUiActivity.this.finish();
                m.a();
            } else if (num.intValue() == 15016) {
                CreateGroupKasaUiActivity.this.ph();
            } else {
                CreateGroupKasaUiActivity.this.oh();
            }
        }
    }

    private boolean hh() {
        List<BaseALIoTDevice> listX;
        GroupInfo groupInfo = this.f50243k;
        return (groupInfo == null || TextUtils.isEmpty(groupInfo.getName()) || TextUtils.isEmpty(this.f50243k.getFamilyId()) || TextUtils.isEmpty(this.f50243k.getRoomId()) || (listX = this.f50238d.x()) == null || listX.isEmpty()) ? false : true;
    }

    private void ih() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f50242i = intent.getStringExtra("device_id");
        }
    }

    private void initView() {
        this.f50239e = (AllDeviceListViewModel) ViewModelProviders.of(this).get(AllDeviceListViewModel.class);
        if (com.tplink.libbaseui.base.core.m.i()) {
            KasaDataMigrationViewModel kasaDataMigrationViewModel = (KasaDataMigrationViewModel) ViewModelProviders.of(this).get(KasaDataMigrationViewModel.class);
            this.f50240f = kasaDataMigrationViewModel;
            kasaDataMigrationViewModel.B(MigrationParams.Trait.GROUP);
        }
        setToolbarTitle(R.string.device_group_list_add_a_group);
        this.f50235a = (ItemSettingLayout2) findViewById(R.id.item_name);
        this.f50236b = (ItemSettingLayout2) findViewById(R.id.item_location);
        GroupInfo groupInfo = new GroupInfo();
        this.f50243k = groupInfo;
        groupInfo.setFamilyId(this.f50239e.v());
        this.f50243k.setCommon(Boolean.TRUE);
        this.f50243k.setAvatarUrl(EnumBulbAvatarType.BULB.getName());
        this.f50243k.setGroupType("TAPO_V2");
        lh();
        mh();
        this.f50235a.setOnClickListener(this);
        this.f50236b.setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.btn_bottom);
        this.f50241g = textView;
        textView.setText(getString(R.string.common_save));
        this.f50241g.setOnClickListener(this);
        this.f50241g.setEnabled(false);
        this.f50237c = findViewById(R.id.layout_available_device);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view_available_device);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        CreateEditDeviceAdapter createEditDeviceAdapter = new CreateEditDeviceAdapter(this);
        this.f50238d = createEditDeviceAdapter;
        createEditDeviceAdapter.A(this);
        this.f50238d.setHasStableIds(true);
        this.f50238d.z(this.f50242i);
        recyclerView.setAdapter(this.f50238d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh(List<BaseALIoTDevice> list) {
        if (list == null || list.isEmpty()) {
            this.f50237c.setVisibility(8);
        } else {
            j.k(list);
            this.f50238d.y(list);
        }
    }

    private void kh() {
        if (hh()) {
            f0.w(this);
            ArrayList arrayList = new ArrayList();
            List<BaseALIoTDevice> listX = this.f50238d.x();
            if (listX != null && !listX.isEmpty()) {
                for (BaseALIoTDevice baseALIoTDevice : listX) {
                    if (!TextUtils.isEmpty(baseALIoTDevice.getDeviceId())) {
                        arrayList.add(new GroupThingsInfo(baseALIoTDevice.getDeviceId(), baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getDeviceHwVer()));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.f50243k.setThings(arrayList);
            }
            this.f50239e.q(this.f50243k);
        }
    }

    private void lh() {
        String str = this.f50242i;
        if (str == null) {
            nh();
            return;
        }
        BaseALIoTDevice baseALIoTDeviceT = this.f50239e.t(str);
        if (baseALIoTDeviceT == null) {
            nh();
            return;
        }
        String familyId = baseALIoTDeviceT.getFamilyId();
        String roomId = baseALIoTDeviceT.getRoomId();
        if (TextUtils.isEmpty(familyId) || TextUtils.isEmpty(roomId)) {
            nh();
            return;
        }
        String strP0 = ((FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class)).p0(familyId, roomId);
        if (TextUtils.isEmpty(strP0)) {
            return;
        }
        this.f50243k.setFamilyId(familyId);
        this.f50243k.setRoomId(roomId);
        this.f50236b.setRightAnnotationTv(strP0);
    }

    private void mh() {
        List<GroupInfo> listS = this.f50239e.s();
        String str = "Group " + ((listS != null ? listS.size() : 0) + 1);
        this.f50243k.setName(str);
        this.f50235a.setRightAnnotationTv(str);
    }

    private void nh() {
        List<RoomInfo> listW = this.f50239e.w();
        if (listW == null || listW.isEmpty()) {
            return;
        }
        this.f50243k.setRoomId(listW.get(0).getId());
        this.f50236b.setRightAnnotationTv(listW.get(0).getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph() {
        f0.C(this, getString(R.string.groups_limit, "132"));
    }

    private void qh() {
        this.f50239e.r().observe(this, new a());
        this.f50239e.u().observe(this, new b());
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
        TextView textView = this.f50241g;
        if (textView != null) {
            textView.setEnabled(hh());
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
                    this.f50243k.setRoomId(stringExtra);
                    this.f50236b.setRightAnnotationTv(stringExtra2);
                }
            }
        } else if (intent != null) {
            String stringExtra3 = intent.getStringExtra("group_name");
            if (!TextUtils.isEmpty(stringExtra3)) {
                this.f50243k.setName(stringExtra3);
                this.f50235a.setRightAnnotationTv(stringExtra3);
            }
        }
        TextView textView = this.f50241g;
        if (textView != null) {
            textView.setEnabled(hh());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            kh();
        } else if (id2 == R.id.item_location) {
            GroupLocationSelectActivity.ph(this, 102, this.f50243k.getRoomId());
        } else {
            if (id2 != R.id.item_name) {
                return;
            }
            GroupNameKasaUiActivity.gh(this, 100, this.f50243k.getName());
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_create_group_kasaui);
        ih();
        initView();
        qh();
    }
}
