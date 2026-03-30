package com.tplink.iot.view.ipcamera.sound;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.QuickRespViewModel;
import org.apache.commons.lang.b;
import p20.a;

/* JADX INFO: loaded from: classes5.dex */
public class CustomSoundActivity extends FragmentPagerBaseActivity {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f54867i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f54868k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private QuickRespViewModel f54869o;

    private void initData() {
        if (getIntent() != null) {
            this.f54867i = getIntent().getStringExtra("device_id_md5");
            this.f54868k = getIntent().getBooleanExtra("ADD_QUICK_RESP_MODE", false);
        }
        String str = this.f54867i;
        if (str == null) {
            str = "";
        }
        this.f54869o = (QuickRespViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(QuickRespViewModel.class);
        Bundle bundle = new Bundle();
        if (!this.f54868k) {
            bundle.putString("device_id_md5", this.f54867i);
            Od("CustomSoundListFragment", bundle);
        } else {
            bundle.putString("device_id_md5", this.f54867i);
            bundle.putBoolean("add_quick_resp", true);
            bundle.putInt("record_index", -1);
            Od("CustomSoundEditFragment", bundle);
        }
    }

    private void qh() {
        this.f54869o.f59361q.observe(this, new Observer() { // from class: nw.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83671a.rh((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh(a aVar) {
        Pair pair = (Pair) aVar.a();
        if (pair == null) {
            return;
        }
        Object obj = pair.second;
        int iIntValue = obj == null ? -1 : ((Integer) obj).intValue();
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", this.f54867i);
        bundle.putBoolean("add_quick_resp", b.d((Boolean) pair.first));
        bundle.putInt("record_index", iIntValue);
        Od("CustomSoundEditFragment", bundle);
    }

    public static void sh(Activity activity, String str, boolean z11) {
        Intent intent = new Intent(activity, (Class<?>) CustomSoundActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("ADD_QUICK_RESP_MODE", z11);
        activity.startActivity(intent);
    }

    @Override // com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity
    protected void kh() {
        jh("CustomSoundListFragment", QuickRespListFragment.class);
        jh("CustomSoundEditFragment", QuickRespEditFragment.class);
    }

    @Override // com.tplink.iot.devicecommon.view.pager.FragmentPagerBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        qh();
    }
}
