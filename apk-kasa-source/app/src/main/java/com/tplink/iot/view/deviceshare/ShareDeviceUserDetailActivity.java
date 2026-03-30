package com.tplink.iot.view.deviceshare;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.viewmodel.deviceshare.DeviceShareViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import com.tplink.libtpcontrols.TPCircleMaskView;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import uo.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class ShareDeviceUserDetailActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceShareViewModel f49906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TCDeviceUserInfoBean f49907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f49908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f49909d = false;

    class a implements TPMaterialDialogV2.d {
        a() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            ShareDeviceUserDetailActivity.this.gh();
        }
    }

    class b implements Observer<n<CloudResult<Void>>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<CloudResult<Void>> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                ShareDeviceUserDetailActivity.this.jh();
            } else {
                ShareDeviceUserDetailActivity.this.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gh() {
        f0.w(this);
        new ArrayList().add(this.f49908c);
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.f49907b.getCloudUserName())) {
            arrayList.add(this.f49907b.getCloudUserName());
        }
        this.f49906a.i0(this.f49908c, arrayList, this.f49909d);
    }

    private void hh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f49908c = intent.getStringExtra("device_id");
            this.f49907b = (TCDeviceUserInfoBean) intent.getSerializableExtra("device_user");
            this.f49909d = intent.getBooleanExtra("sub_device", false);
        }
    }

    public static void ih(Context context, String str, TCDeviceUserInfoBean tCDeviceUserInfoBean, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) ShareDeviceUserDetailActivity.class);
        intent.putExtra("device_id", str);
        intent.putExtra("device_user", tCDeviceUserInfoBean);
        intent.putExtra("sub_device", z11);
        context.startActivity(intent);
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_close)).setOnClickListener(this);
        ((TPCircleMaskView) findViewById(R.id.img_icon)).setImageUrl(this.f49907b.getAvatarUrl(), R.mipmap.default_profile);
        ((TextView) findViewById(R.id.tv_nickname)).setText(dv.a.c(this.f49907b));
        ((TextView) findViewById(R.id.tv_username)).setText(this.f49907b.getCloudUserName());
        ((TextView) findViewById(R.id.tv_time)).setText(uv.a.c(this.f49907b.getBindingTime()) + SSLClient.WHITE_SPACE + getString(R.string._device_share_invite_accept));
        ((Button) findViewById(R.id.btn_delete)).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    private void kh() {
        this.f49906a.Y().observe(this, new b());
    }

    private void lh() {
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
        builder.setMessage(R.string.share_device_share_device_delete);
        builder.c(false);
        builder.setCancelable(false);
        builder.o(R.string.delete, R.color.common_iot_red, new a());
        builder.l(R.string.common_cancel, R.color.common_iot_light_black, null);
        builder.g(8, 8);
        builder.create().show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_delete) {
            lh();
            q.z();
        } else {
            if (id2 != R.id.img_close) {
                return;
            }
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_device_share_user_detail);
        this.f49906a = (DeviceShareViewModel) ViewModelProviders.of(this).get(DeviceShareViewModel.class);
        hh();
        initView();
        kh();
    }
}
