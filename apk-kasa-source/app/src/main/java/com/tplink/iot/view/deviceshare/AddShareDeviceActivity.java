package com.tplink.iot.view.deviceshare;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.adapter.deviceshare.DeviceShareUserRecordAdapter;
import com.tplink.iot.adapter.deviceshare.RecordUserBean;
import com.tplink.iot.cloud.bean.share.params.DeviceShareListParams;
import com.tplink.iot.cloud.bean.share.params.DeviceShareParams;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.viewmodel.deviceshare.DeviceShareViewModel;
import com.tplink.iot.viewmodel.home.m;
import com.tplink.iot.widget.ListContentLongDialog;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import uo.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class AddShareDeviceActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f49829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DrawableEditText f49830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f49831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f49832d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceShareViewModel f49835g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<BaseALIoTDevice> f49833e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<TCDeviceUserInfoBean> f49834f = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<BaseALIoTDevice> f49836i = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f49837k = new a();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (AddShareDeviceActivity.this.f49832d != null) {
                AddShareDeviceActivity.this.f49832d.setVisibility(AddShareDeviceActivity.this.Bh() ? 0 : 8);
            }
        }
    }

    class b implements TPMaterialDialogV2.d {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AddShareDeviceActivity.this.finish();
        }
    }

    class c implements w0.i {
        c() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            WssAmazonInstrWebActivity.jh(AddShareDeviceActivity.this, "https://www.tp-link.com/en/support/faq/1439/");
        }
    }

    class d implements DeviceShareUserRecordAdapter.b {
        d() {
        }

        @Override // com.tplink.iot.adapter.deviceshare.DeviceShareUserRecordAdapter.b
        public void c(View view, int i11) {
            AddShareDeviceActivity addShareDeviceActivity = AddShareDeviceActivity.this;
            addShareDeviceActivity.Dh((TCDeviceUserInfoBean) addShareDeviceActivity.f49834f.get(i11));
        }
    }

    class f implements Observer<n<Void>> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<Void> nVar) {
            if (nVar == null || nVar.b() != 0) {
                AddShareDeviceActivity.this.sh();
            } else {
                AddShareDeviceActivity.this.uh();
            }
        }
    }

    class g implements Observer<List<BaseALIoTDevice>> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            AddShareDeviceActivity.this.f49836i = list;
        }
    }

    class h implements Observer<n<Void>> {
        h() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<Void> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                q.j(nVar);
                AddShareDeviceActivity.this.Hh(nVar);
            } else {
                q.k(AddShareDeviceActivity.this.f49833e);
                AddShareDeviceActivity.this.Kh();
            }
        }
    }

    class i implements ListContentLongDialog.e {
        i() {
        }

        @Override // com.tplink.iot.widget.ListContentLongDialog.e
        public void dismiss() {
            AddShareDeviceActivity.this.gotoActivity(ShareDeviceActivity.class);
        }
    }

    class j implements TPLongMaterialDialogV2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseALIoTDevice f49847a;

        j(BaseALIoTDevice baseALIoTDevice) {
            this.f49847a = baseALIoTDevice;
        }

        @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
        public void onClick(View view) {
            AddShareDeviceActivity.this.yh(this.f49847a);
        }
    }

    private boolean Ah() {
        Rect rect = new Rect();
        getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return (getWindow().getDecorView().getHeight() * 2) / 3 > rect.bottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Bh() {
        List<TCDeviceUserInfoBean> list;
        return (Ah() || (list = this.f49834f) == null || list.isEmpty()) ? false : true;
    }

    public static void Ch(Context context, List<BaseALIoTDevice> list) {
        Intent intent = new Intent(context, (Class<?>) AddShareDeviceActivity.class);
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator<BaseALIoTDevice> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getDeviceIdMD5());
            }
        }
        bundle.putSerializable("device_id_md5_list", arrayList);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dh(TCDeviceUserInfoBean tCDeviceUserInfoBean) {
        if (tCDeviceUserInfoBean.getCloudUserName() != null) {
            this.f49830b.setText(tCDeviceUserInfoBean.getCloudUserName());
            this.f49830b.setSelection(tCDeviceUserInfoBean.getCloudUserName().length());
        }
    }

    private void Eh() {
        View viewFindViewById = getWindow().getDecorView().findViewById(R.id.content);
        this.f49829a = viewFindViewById;
        viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(this.f49837k);
    }

    private void Fh() {
        this.f49835g.S().observe(this, new f());
        this.f49835g.U().observe(this, new g());
        this.f49835g.V().observe(this, new h());
    }

    private void Gh() {
        com.tplink.iot.view.quicksetup.base.j.O(this);
        String strTrim = this.f49830b.getText().toString().trim();
        if (TextUtils.equals(strTrim, u10.a.f())) {
            Ih();
            return;
        }
        f0.w(this);
        DeviceShareListParams deviceShareListParams = new DeviceShareListParams();
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : this.f49833e) {
            DeviceShareParams deviceShareParams = new DeviceShareParams();
            if (baseALIoTDevice.getCloudIoTDevice() != null) {
                deviceShareParams.setThingName(baseALIoTDevice.getCloudIoTDevice().getDeviceId());
                deviceShareParams.setSubThing(baseALIoTDevice.isTapoSubDevice());
                deviceShareParams.setDeviceType(baseALIoTDevice.getDeviceType());
            } else if (baseALIoTDevice.getThingDevice() != null) {
                deviceShareParams.setThingName(baseALIoTDevice.getThingDevice().getThingName());
                deviceShareParams.setSubThing(baseALIoTDevice.isTapoSubDevice());
                deviceShareParams.setDeviceType(baseALIoTDevice.getDeviceType());
            }
            deviceShareParams.setAppCategory("TP-Link_Tapo");
            deviceShareParams.setSharerUserName(strTrim);
            deviceShareParams.setShareExpires(432000L);
            arrayList.add(deviceShareParams);
        }
        deviceShareListParams.setShareList(arrayList);
        this.f49835g.f0(deviceShareListParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh(n<Void> nVar) {
        if (nVar == null) {
            f0.A(this, com.tplink.kasa_android.R.string.common_operation_failed);
            return;
        }
        int iB = nVar.b();
        if (iB == -20618) {
            f0.A(this, com.tplink.kasa_android.R.string.account_not_exist_tip);
            return;
        }
        if (iB != -20508) {
            f0.A(this, com.tplink.kasa_android.R.string.common_operation_failed);
        } else if (this.f49833e.size() == 1) {
            Lh(this.f49833e.get(0));
        } else {
            th();
        }
    }

    private void Ih() {
        new TPMaterialDialogV3.Builder(this).i(getString(com.tplink.kasa_android.R.string.device_share_is_current_account_tips_dialog_content)).setCancelable(false).c(false).l(null, com.tplink.kasa_android.R.color.common_iot_light_black, null).n(com.tplink.kasa_android.R.string.action_got_it, com.tplink.kasa_android.R.color.common_iot_main_blue, null).create().show();
    }

    private void Jh(List<BaseALIoTDevice> list) {
        m.B(this, list, new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh() {
        new TPMaterialDialogV2.Builder(this).setTitle(com.tplink.kasa_android.R.string.device_share_success_invitation_dialog_title).j(getString(com.tplink.kasa_android.R.string.device_share_success_invitation_dialog_content)).setCancelable(false).c(false).n(null, com.tplink.kasa_android.R.color.common_iot_light_black, null).o(com.tplink.kasa_android.R.string.action_got_it, com.tplink.kasa_android.R.color.common_iot_main_blue, new b()).g(8, 8).create().show();
    }

    private void Lh(BaseALIoTDevice baseALIoTDevice) {
        m.C(this, baseALIoTDevice.getDeviceType(), new j(baseALIoTDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Mh() {
        return ac0.b.c(this.f49830b.getText().toString().trim());
    }

    private void initView() {
        setToolbarTitle(com.tplink.kasa_android.R.string.share_device_share_device);
        ImageView imageView = (ImageView) findViewById(com.tplink.kasa_android.R.id.iv_plug);
        if (this.f49833e.size() == 1) {
            com.tplink.iot.Utils.iot.q.t(this, this.f49833e.get(0), imageView);
        } else if (this.f49833e.size() > 1) {
            imageView.setImageResource(com.tplink.kasa_android.R.mipmap.iot_devices_48);
        }
        this.f49832d = findViewById(com.tplink.kasa_android.R.id.ll_record);
        Button button = (Button) findViewById(com.tplink.kasa_android.R.id.btn_bottom);
        this.f49831c = button;
        button.setEnabled(false);
        this.f49831c.setOnClickListener(this);
        w0.o((TextView) findViewById(com.tplink.kasa_android.R.id.tv_bottom_tip), getString(com.tplink.kasa_android.R.string.what_is_tp_link_id), ContextCompat.getColor(this, com.tplink.kasa_android.R.color.common_iot_purple), new c());
        this.f49834f = this.f49835g.O();
        DrawableEditText drawableEditText = (DrawableEditText) findViewById(com.tplink.kasa_android.R.id.edit_name);
        this.f49830b = drawableEditText;
        drawableEditText.setThreshold(1);
        this.f49830b.setAdapter(new hp.a(this, rh(this.f49834f), Arrays.asList(getResources().getStringArray(com.tplink.kasa_android.R.array.email))));
        zh();
        DeviceShareUserRecordAdapter deviceShareUserRecordAdapter = new DeviceShareUserRecordAdapter(this, this.f49834f);
        RecyclerView recyclerView = (RecyclerView) findViewById(com.tplink.kasa_android.R.id.recycle_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(deviceShareUserRecordAdapter);
        deviceShareUserRecordAdapter.n(new d());
        if (!this.f49834f.isEmpty()) {
            this.f49832d.setVisibility(0);
            return;
        }
        this.f49832d.setVisibility(8);
        this.f49830b.getEditText().requestFocus();
        this.f49830b.getEditText().setFocusable(true);
        this.f49830b.getEditText().setFocusableInTouchMode(true);
    }

    private List<RecordUserBean> rh(List<TCDeviceUserInfoBean> list) {
        ArrayList arrayList = new ArrayList();
        for (TCDeviceUserInfoBean tCDeviceUserInfoBean : list) {
            arrayList.add(new RecordUserBean(tCDeviceUserInfoBean.getCloudUserName(), tCDeviceUserInfoBean.getNickname()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh() {
        f0.A(this, com.tplink.kasa_android.R.string.common_operation_failed);
    }

    private void th() {
        this.f49835g.R(this.f49833e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        List<BaseALIoTDevice> listWh = wh();
        if (listWh == null || listWh.size() == 0) {
            f0.A(this, com.tplink.kasa_android.R.string.common_operation_failed);
        } else if (listWh.size() == 1) {
            Lh(listWh.get(0));
        } else {
            Jh(listWh);
        }
    }

    private void vh() {
        Bundle extras;
        List list;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || (list = (List) extras.getSerializable("device_id_md5_list")) == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0((String) it.next());
            if (baseALIoTDeviceW0 != null) {
                this.f49833e.add(baseALIoTDeviceW0);
            }
        }
    }

    private List<BaseALIoTDevice> wh() {
        ArrayList arrayList = new ArrayList();
        Iterator<BaseALIoTDevice> it = this.f49833e.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceXh = xh(it.next().getDeviceId());
            if (baseALIoTDeviceXh != null && baseALIoTDeviceXh.getDeviceManagerInfo() != null && baseALIoTDeviceXh.getDeviceManagerInfo().getUserInfo() != null && baseALIoTDeviceXh.getDeviceManagerInfo().getUserInfo().size() > dv.a.d(baseALIoTDeviceXh.getDeviceType())) {
                arrayList.add(baseALIoTDeviceXh);
            }
        }
        return arrayList;
    }

    private BaseALIoTDevice xh(String str) {
        List<BaseALIoTDevice> list;
        if (!TextUtils.isEmpty(str) && (list = this.f49836i) != null) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                if (baseALIoTDevice != null && baseALIoTDevice.getCloudIoTDevice() != null && str.equals(baseALIoTDevice.getCloudIoTDevice().getDeviceId())) {
                    return baseALIoTDevice;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yh(BaseALIoTDevice baseALIoTDevice) {
        ShareDeviceUserListActivity.uh(this, baseALIoTDevice.getDeviceIdMD5());
    }

    private void zh() {
        this.f49830b.f(new e());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != com.tplink.kasa_android.R.id.btn_bottom) {
            return;
        }
        Gh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(com.tplink.kasa_android.R.layout.activity_add_device_share);
        this.f49835g = (DeviceShareViewModel) ViewModelProviders.of(this).get(DeviceShareViewModel.class);
        vh();
        initView();
        Eh();
        Fh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tplink.iot.view.quicksetup.base.j.O(this);
        View view = this.f49829a;
        if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f49837k);
        }
    }

    class e implements TextWatcher {
        e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AddShareDeviceActivity.this.f49831c.setEnabled(AddShareDeviceActivity.this.Mh());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
