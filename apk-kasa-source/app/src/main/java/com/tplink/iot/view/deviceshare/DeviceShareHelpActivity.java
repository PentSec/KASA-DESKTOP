package com.tplink.iot.view.deviceshare;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.deviceshare.DeviceShareTroubleDeviceAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceShareHelpActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<BaseALIoTDevice> f49868a = new ArrayList();

    private String eh() {
        return getString(R.string.share_device_share_device_no_cloud);
    }

    private void fh() {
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
                this.f49868a.add(baseALIoTDeviceW0);
            }
        }
    }

    public static void gh(Context context, List<BaseALIoTDevice> list, int i11) {
        Intent intent = new Intent(context, (Class<?>) DeviceShareHelpActivity.class);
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

    private void initView() {
        ((TextView) findViewById(R.id.tv_help_tip)).setText(eh());
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.device_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new DeviceShareTroubleDeviceAdapter(this, this.f49868a));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_device_share_help);
        setToolbarTitle(R.string.share_device_troubleshooting);
        fh();
        initView();
    }
}
