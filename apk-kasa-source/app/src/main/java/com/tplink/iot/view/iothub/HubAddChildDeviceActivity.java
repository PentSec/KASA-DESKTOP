package com.tplink.iot.view.iothub;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.iothub.HubAddChildSelectAdapter;
import com.tplink.iot.adapter.quicksetup.DeviceCategoryBean;
import com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter;
import com.tplink.iot.cloud.bean.thing.common.SubThingCategoryBean;
import com.tplink.iot.view.quicksetup.sub.SubGOnBoardingActivity;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.iothub.HubChildDeviceViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGOnboardingEntry;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.enumerate.EnumSubDeviceCategory;
import java.util.ArrayList;
import java.util.List;
import uo.y;

/* JADX INFO: loaded from: classes5.dex */
public class HubAddChildDeviceActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RecyclerView f51041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f51042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HubChildDeviceViewModel f51043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SelectCategoryNewAdapter f51044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f51045e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f51047g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f51046f = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f51048i = null;

    class a implements Observer<List<SubThingCategoryBean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<SubThingCategoryBean> list) {
            f0.j();
            HubAddChildDeviceActivity.this.f51044d.r(HubAddChildDeviceActivity.this.lh(list));
        }
    }

    private void initData() {
        this.f51042b = getIntent().getStringExtra("device_id_md5");
        this.f51047g = getIntent().getBooleanExtra("show_sub_title", false);
        this.f51046f = getIntent().getBooleanExtra("IsFromOnboardingExtra", false);
        this.f51048i = getIntent().getStringExtra("Extra.ChildDeviceIdMD5");
        this.f51043c = (HubChildDeviceViewModel) new ViewModelProvider(this, new TPBaseDeviceViewModelFactory(this, this.f51042b)).get(HubChildDeviceViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh(final DeviceCategoryBean deviceCategoryBean) {
        uh();
        f0.w(this);
        this.f51043c.v(true, com.tplink.iot.devices.camerahub.utils.a.h(deviceCategoryBean.getDevice())).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.view.iothub.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f51094a.qh(deviceCategoryBean, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.view.iothub.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f51096a.rh((Throwable) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<DeviceCategoryBean> lh(@Nullable List<SubThingCategoryBean> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (SubThingCategoryBean subThingCategoryBean : list) {
            if (!EnumSubDeviceCategory.SUBG_TRV.getCategory().equals(subThingCategoryBean.getCategory())) {
                arrayList.addAll(SubDeviceModel.getOrEmptyModelList(subThingCategoryBean.getCategory()));
            }
        }
        return SelectCategoryNewAdapter.p(this, arrayList);
    }

    private void loadData() {
        f0.w(this);
        this.f51043c.H(true);
    }

    private void mh(DeviceCategoryBean deviceCategoryBean) {
        if (deviceCategoryBean.isCategory()) {
            return;
        }
        SubGOnBoardingActivity.qi(this, this.f51042b, deviceCategoryBean.getDevice(), this.f51046f ? SubGOnboardingEntry.FOLLOW_HUB_ONBOARDING : SubGOnboardingEntry.HUB_DETAIL_PAGE);
    }

    private void nh() {
        this.f51041a.setLayoutManager(new LinearLayoutManager(this));
        HubAddChildSelectAdapter hubAddChildSelectAdapter = new HubAddChildSelectAdapter(this, new ArrayList());
        this.f51044d = hubAddChildSelectAdapter;
        hubAddChildSelectAdapter.q(new SelectCategoryNewAdapter.c() { // from class: com.tplink.iot.view.iothub.c
            @Override // com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter.c
            public final void a(DeviceCategoryBean deviceCategoryBean) {
                this.f51093a.kh(deviceCategoryBean);
            }
        });
        this.f51041a.setAdapter(this.f51044d);
    }

    private void oh() {
        this.f51043c.I().observe(this, new a());
        this.f51043c.E().observe(this, new Observer() { // from class: com.tplink.iot.view.iothub.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f51092a.sh((p20.a) obj);
            }
        });
    }

    private void ph() {
        setToolbarTitle("");
        findViewById(R.id.tv_sub_title).setVisibility(this.f51047g ? 0 : 8);
        this.f51041a = (RecyclerView) findViewById(R.id.recycler_view);
        nh();
        Button button = (Button) findViewById(R.id.btn_later);
        this.f51045e = button;
        button.setOnClickListener(this);
        this.f51045e.setVisibility(this.f51046f ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh(DeviceCategoryBean deviceCategoryBean, Boolean bool) throws Exception {
        f0.j();
        if (bool.booleanValue()) {
            com.tplink.iot.Utils.iot.v.m(this);
        } else {
            mh(deviceCategoryBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(Throwable th2) throws Exception {
        f0.j();
        f0.A(this, R.string.common_operation_failed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh(p20.a aVar) {
        Integer num = aVar != null ? (Integer) aVar.a() : null;
        if (num != null) {
            f0.j();
            if (num.intValue() == 1) {
                com.tplink.iot.Utils.extension.l.k(this, null);
            }
        }
    }

    private void th() {
        if (this.f51046f && TextUtils.isEmpty(this.f51048i)) {
            uo.s.k(this.f51043c.D(), this.f51043c.C(), this.f51042b);
        }
    }

    private void uh() {
        if (this.f51046f) {
            if (TextUtils.isEmpty(this.f51048i)) {
                uo.s.B(this.f51043c.D(), this.f51043c.C(), this.f51042b);
                return;
            }
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.f51048i);
            if (baseALIoTDeviceW0 != null) {
                y.G(baseALIoTDeviceW0.getDeviceType(), baseALIoTDeviceW0.getDeviceModel(), baseALIoTDeviceW0.getDeviceIdMD5());
            }
        }
    }

    private void vh() {
        if (this.f51046f) {
            if (TextUtils.isEmpty(this.f51048i)) {
                uo.s.C(this.f51043c.D(), this.f51043c.C(), this.f51042b);
                return;
            }
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(this.f51048i);
            if (baseALIoTDeviceW0 != null) {
                y.j(baseALIoTDeviceW0.getDeviceType(), baseALIoTDeviceW0.getDeviceModel(), baseALIoTDeviceW0.getDeviceIdMD5());
            }
        }
    }

    public static void wh(Context context, String str, boolean z11, boolean z12) {
        xh(context, str, z11, z12, null);
    }

    public static void xh(Context context, String str, boolean z11, boolean z12, @Nullable String str2) {
        context.startActivity(yh(context, str, z11, z12, str2));
    }

    public static Intent yh(Context context, String str, boolean z11, boolean z12, @Nullable String str2) {
        Intent intent = new Intent(context, (Class<?>) HubAddChildDeviceActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("show_sub_title", z11);
        intent.putExtra("IsFromOnboardingExtra", z12);
        intent.putExtra("Extra.ChildDeviceIdMD5", str2);
        return intent;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_later) {
            vh();
            gotoMainActivity();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_hub_add_child_device);
        initData();
        ph();
        oh();
        loadData();
        th();
        uo.g.s();
    }
}
