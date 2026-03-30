package com.tplink.iot.kasadevices.kasahub.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.base.BaseDeviceSectionedAdapter;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.deviceavailability.device.AddDeviceAdapter;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplink.hellotp.ui.adapter.decoration.PartDividerItemDecoration;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.iot.cloud.bean.thing.common.SubThingCategoryBean;
import com.tplink.iot.kasadevices.onboarding.subg.view.KasaSubGOnBoardingActivity;
import com.tplink.iot.view.quicksetup.sub.SubGOnBoardingActivity;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.iothub.HubChildDeviceViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGOnboardingEntry;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.enumerate.EnumSubDeviceCategory;
import en.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class KasaHubAddChildDeviceActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecyclerView f42509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PartDividerItemDecoration f42510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f42511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HubChildDeviceViewModel f42512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f42513e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f42514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f42515g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f42516i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TitleBarView f42517k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f42518o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f42519p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f42520q;

    private void Ah(@NonNull List<od.k> list) {
        final AddDeviceAdapter addDeviceAdapter = new AddDeviceAdapter(list);
        final BaseDeviceSectionedAdapter baseDeviceSectionedAdapter = new BaseDeviceSectionedAdapter(this, R.layout.view_add_device_header, addDeviceAdapter);
        a aVar = new a(getResources());
        aVar.e(list);
        List<SimpleSectionedRecyclerViewAdapter.c> listB = aVar.b();
        try {
            if (listB.size() > 1) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator<SimpleSectionedRecyclerViewAdapter.c> it = listB.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    int iA = it.next().a();
                    arrayList.add(Integer.valueOf(iA));
                    if (iA > 0) {
                        arrayList2.add(Integer.valueOf(iA + i11));
                        i11++;
                    }
                }
                addDeviceAdapter.q(arrayList);
                this.f42510b.b(arrayList2);
            }
        } catch (Exception unused) {
        }
        baseDeviceSectionedAdapter.r((SimpleSectionedRecyclerViewAdapter.c[]) listB.toArray(new SimpleSectionedRecyclerViewAdapter.c[listB.size()]));
        this.f42509a.setAdapter(baseDeviceSectionedAdapter);
        en.a.f(this.f42509a).g(new a.d() { // from class: com.tplink.iot.kasadevices.kasahub.view.d
            @Override // en.a.d
            public final void W9(RecyclerView recyclerView, int i12, View view) {
                this.f42586a.sh(baseDeviceSectionedAdapter, addDeviceAdapter, recyclerView, i12, view);
            }
        });
    }

    private void initData() {
        this.f42511c = getIntent().getStringExtra("device_id_md5");
        this.f42514f = getIntent().getBooleanExtra("show_sub_title", false);
        this.f42513e = getIntent().getBooleanExtra("IsFromOnboardingExtra", false);
        this.f42515g = getIntent().getBooleanExtra("is_from_temp_correction", false);
        this.f42516i = getIntent().getBooleanExtra("is_from_window_open_detect", false);
        this.f42520q = getIntent().getStringExtra("trv_device_id_md5");
        this.f42512d = (HubChildDeviceViewModel) new ViewModelProvider(this, new TPBaseDeviceViewModelFactory(this, this.f42511c)).get(HubChildDeviceViewModel.class);
    }

    private void jh(final String str) {
        com.tplink.libbaseui.base.utils.f0.w(this);
        this.f42512d.v(true, DeviceLoadInfo.LoadType.IOT).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasahub.view.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f42590a.oh(str, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.kasadevices.kasahub.view.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f42593a.ph((Throwable) obj);
            }
        }).L0();
    }

    @NonNull
    private List<od.k> kh(@Nullable List<SubThingCategoryBean> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        List<SubThingCategoryBean> listZh = zh();
        ArrayList<String> arrayList = new ArrayList();
        Iterator<SubThingCategoryBean> it = listZh.iterator();
        while (it.hasNext()) {
            arrayList.addAll(SubDeviceModel.getOrEmptyModelListForKasa(it.next().getCategory()));
        }
        ArrayList<od.k> arrayList2 = new ArrayList();
        for (String str : arrayList) {
            AddDeviceViewType addDeviceViewTypeF = yr.d.f(SubDeviceModel.fromValue(str));
            String strA = yr.d.a(SubDeviceModel.fromValue(str));
            if (addDeviceViewTypeF != null) {
                arrayList2.add(new od.k(strA, addDeviceViewTypeF));
            }
        }
        if (this.f42515g) {
            ArrayList arrayList3 = new ArrayList();
            for (od.k kVar : arrayList2) {
                if (rr.a.f(kVar.getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String())) {
                    arrayList3.add(kVar);
                }
            }
            return arrayList3;
        }
        if (!this.f42516i) {
            return arrayList2;
        }
        ArrayList arrayList4 = new ArrayList();
        for (od.k kVar2 : arrayList2) {
            if (cs.a.c(kVar2.getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String())) {
                arrayList4.add(kVar2);
            }
        }
        return arrayList4;
    }

    private void lh(String str) {
        SubGOnboardingEntry subGOnboardingEntry = this.f42513e ? SubGOnboardingEntry.FOLLOW_HUB_ONBOARDING : SubGOnboardingEntry.HUB_DETAIL_PAGE;
        if (this.f42515g) {
            subGOnboardingEntry = SubGOnboardingEntry.TEMPERATURE_CORRECTION;
        }
        if (this.f42516i) {
            subGOnboardingEntry = SubGOnboardingEntry.WINDOW_OPEN_DETECTION;
        }
        String strC = yr.d.c(str);
        if (!SubDeviceModel.isKasaSupportedTapoSensorModel(strC)) {
            KasaSubGOnBoardingActivity.Eh(this, this.f42511c, strC, subGOnboardingEntry);
        } else if (this.f42515g || this.f42516i) {
            SubGOnBoardingActivity.ri(this, this.f42511c, strC, subGOnboardingEntry, this.f42520q);
        } else {
            SubGOnBoardingActivity.qi(this, this.f42511c, strC, subGOnboardingEntry);
        }
    }

    private void mh() {
        this.f42512d.I().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f42582a.qh((List) obj);
            }
        });
        this.f42512d.E().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f42584a.rh((p20.a) obj);
            }
        });
    }

    private void nh() {
        StatusBarUtils.m(this, R.color.kasa_common_background);
        findViewById(R.id.tv_sub_title).setVisibility(this.f42514f ? 0 : 8);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.f42509a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        PartDividerItemDecoration partDividerItemDecoration = new PartDividerItemDecoration(this, 1, R.drawable.add_device_divider, false);
        this.f42510b = partDividerItemDecoration;
        this.f42509a.addItemDecoration(partDividerItemDecoration);
        Button button = (Button) findViewById(R.id.btn_later);
        button.setOnClickListener(this);
        button.setVisibility(this.f42513e ? 0 : 8);
        this.f42517k = (TitleBarView) findViewById(R.id.titleBarView);
        this.f42519p = (TextView) findViewById(R.id.tv_sub_title);
        this.f42518o = (TextView) findViewById(R.id.tv_title);
        if (this.f42515g) {
            this.f42519p.setText(getString(R.string.temp_correction_add_sensor_note, com.tplink.iot.Utils.iot.q.f(this, TPIoTClientManager.W0(this.f42511c))));
            this.f42518o.setVisibility(8);
            this.f42517k.setTitleText(getString(R.string.add_device_sensor));
        }
        if (this.f42516i) {
            this.f42519p.setText(getString(R.string.window_open_add_sensor_note, com.tplink.iot.Utils.iot.q.f(this, TPIoTClientManager.W0(this.f42511c))));
            this.f42518o.setVisibility(8);
            this.f42517k.setTitleText(getString(R.string.smart_action_add_device_button));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh(String str, Boolean bool) throws Exception {
        com.tplink.libbaseui.base.utils.f0.j();
        if (bool.booleanValue()) {
            com.tplink.iot.Utils.iot.v.m(this);
        } else {
            lh(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(Throwable th2) throws Exception {
        com.tplink.libbaseui.base.utils.f0.j();
        com.tplink.libbaseui.base.utils.f0.A(this, R.string.common_operation_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(List list) {
        com.tplink.libbaseui.base.utils.f0.j();
        Ah(kh(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(p20.a aVar) {
        Integer num = aVar != null ? (Integer) aVar.a() : null;
        if (num != null) {
            com.tplink.libbaseui.base.utils.f0.j();
            if (num.intValue() == 1) {
                com.tplink.iot.Utils.extension.l.k(this, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(BaseDeviceSectionedAdapter baseDeviceSectionedAdapter, AddDeviceAdapter addDeviceAdapter, RecyclerView recyclerView, int i11, View view) {
        int iQ = baseDeviceSectionedAdapter.q(i11);
        if (iQ == -1) {
            return;
        }
        ld.a<?> aVarN = addDeviceAdapter.n(iQ);
        if (aVarN instanceof od.k) {
            jh(((od.k) aVarN).getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String());
        }
    }

    public static void th(Context context, String str, boolean z11, boolean z12, boolean z13, String str2) {
        context.startActivity(xh(context, str, z11, z12, z13, str2));
    }

    public static void uh(Context context, String str, boolean z11, boolean z12, boolean z13, String str2) {
        context.startActivity(yh(context, str, z11, z12, z13, str2));
    }

    public static void vh(Context context, String str, boolean z11, boolean z12) {
        context.startActivity(wh(context, str, z11, z12));
    }

    public static Intent wh(Context context, String str, boolean z11, boolean z12) {
        Intent intent = new Intent(context, (Class<?>) KasaHubAddChildDeviceActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("show_sub_title", z11);
        intent.putExtra("IsFromOnboardingExtra", z12);
        return intent;
    }

    public static Intent xh(Context context, String str, boolean z11, boolean z12, boolean z13, String str2) {
        Intent intent = new Intent(context, (Class<?>) KasaHubAddChildDeviceActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("show_sub_title", z11);
        intent.putExtra("IsFromOnboardingExtra", z12);
        intent.putExtra("is_from_temp_correction", z13);
        intent.putExtra("trv_device_id_md5", str2);
        return intent;
    }

    public static Intent yh(Context context, String str, boolean z11, boolean z12, boolean z13, String str2) {
        Intent intent = new Intent(context, (Class<?>) KasaHubAddChildDeviceActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("show_sub_title", z11);
        intent.putExtra("IsFromOnboardingExtra", z12);
        intent.putExtra("is_from_window_open_detect", z13);
        intent.putExtra("trv_device_id_md5", str2);
        return intent;
    }

    private List<SubThingCategoryBean> zh() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SubThingCategoryBean(EnumSubDeviceCategory.SUBG_TRIGGER.getCategory()));
        arrayList.add(new SubThingCategoryBean(EnumSubDeviceCategory.SUBG_TRV.getCategory()));
        arrayList.add(new SubThingCategoryBean(EnumSubDeviceCategory.SUBG_PLUGSWITCH.getCategory()));
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_later) {
            gotoMainActivity();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_kasa_hub_add_child_device);
        initData();
        nh();
        mh();
        com.tplink.libbaseui.base.utils.f0.w(this);
        this.f42512d.H(true);
    }
}
