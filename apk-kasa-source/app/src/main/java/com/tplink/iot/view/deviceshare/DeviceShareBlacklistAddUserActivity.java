package com.tplink.iot.view.deviceshare;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.share.result.ShareBlacklistItemResult;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.adapter.deviceshare.DeviceShareBlacklistRecordAdapter;
import com.tplink.iot.adapter.deviceshare.RecordUserBean;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.viewmodel.deviceshare.DeviceShareViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libcloud.bean.ShareBlacklistCacheBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import uo.q;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceShareBlacklistAddUserActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f49856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f49857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DrawableEditText f49858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f49859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceShareViewModel f49860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<ShareBlacklistCacheBean> f49861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f49862g = new e();

    class a implements DeviceShareBlacklistRecordAdapter.c {
        a() {
        }

        @Override // com.tplink.iot.adapter.deviceshare.DeviceShareBlacklistRecordAdapter.c
        public void a(ShareBlacklistItemResult shareBlacklistItemResult) {
            if (shareBlacklistItemResult.getEmail() != null) {
                DeviceShareBlacklistAddUserActivity.this.f49858c.setText(shareBlacklistItemResult.getEmail());
                DeviceShareBlacklistAddUserActivity.this.f49858c.setSelection(shareBlacklistItemResult.getEmail().length());
            }
        }
    }

    class b implements w0.i {
        b() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            WssAmazonInstrWebActivity.jh(DeviceShareBlacklistAddUserActivity.this, "https://www.tp-link.com/en/support/faq/1439/");
        }
    }

    class c implements Observer<n<Void>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<Void> nVar) {
            f0.j();
            if (nVar != null) {
                if (nVar.b() == 0) {
                    DeviceShareBlacklistAddUserActivity.this.setResult(-1);
                    DeviceShareBlacklistAddUserActivity.this.finish();
                } else if (nVar.b() == -20618) {
                    f0.A(DeviceShareBlacklistAddUserActivity.this, R.string.account_not_exist_tip);
                } else {
                    DeviceShareBlacklistAddUserActivity deviceShareBlacklistAddUserActivity = DeviceShareBlacklistAddUserActivity.this;
                    f0.C(deviceShareBlacklistAddUserActivity, deviceShareBlacklistAddUserActivity.getString(R.string.common_operation_failed));
                }
            }
        }
    }

    class e implements ViewTreeObserver.OnGlobalLayoutListener {
        e() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (DeviceShareBlacklistAddUserActivity.this.f49859d != null) {
                DeviceShareBlacklistAddUserActivity.this.f49859d.setVisibility(DeviceShareBlacklistAddUserActivity.this.mh() ? 0 : 8);
            }
        }
    }

    private List<RecordUserBean> ih(List<ShareBlacklistCacheBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (ShareBlacklistCacheBean shareBlacklistCacheBean : list) {
                arrayList.add(new RecordUserBean(shareBlacklistCacheBean.getEmail(), shareBlacklistCacheBean.getNickname()));
            }
        }
        return arrayList;
    }

    private void jh() {
        this.f49858c.setThreshold(1);
        this.f49858c.setAdapter(new hp.a(this, ih(this.f49861f), Arrays.asList(getResources().getStringArray(R.array.email))));
        this.f49858c.f(new d());
    }

    private void kh() {
        setToolbarTitle(R.string.share_device_blacklist);
        this.f49857b = (Button) findViewById(R.id.btn_bottom);
        this.f49858c = (DrawableEditText) findViewById(R.id.edit_name);
        this.f49859d = findViewById(R.id.ll_record);
        this.f49857b.setOnClickListener(this);
        this.f49857b.setEnabled(false);
        this.f49861f = this.f49860e.N();
        jh();
        DeviceShareBlacklistRecordAdapter deviceShareBlacklistRecordAdapter = new DeviceShareBlacklistRecordAdapter(this, this.f49861f);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(deviceShareBlacklistRecordAdapter);
        deviceShareBlacklistRecordAdapter.p(new a());
        List<ShareBlacklistCacheBean> list = this.f49861f;
        if (list == null || list.isEmpty()) {
            this.f49859d.setVisibility(8);
            this.f49858c.m();
        } else {
            this.f49859d.setVisibility(0);
        }
        w0.o((TextView) findViewById(R.id.tv_bottom_tip), getString(R.string.what_is_tp_link_id), ContextCompat.getColor(this, R.color.common_iot_purple), new b());
    }

    private boolean lh() {
        Rect rect = new Rect();
        getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return (getWindow().getDecorView().getHeight() * 2) / 3 > rect.bottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean mh() {
        List<ShareBlacklistCacheBean> list;
        return (lh() || (list = this.f49861f) == null || list.isEmpty()) ? false : true;
    }

    private void nh() {
        View viewFindViewById = getWindow().getDecorView().findViewById(android.R.id.content);
        this.f49856a = viewFindViewById;
        viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(this.f49862g);
    }

    private void oh() {
        this.f49860e.K().observe(this, new c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_bottom) {
            f0.w(this);
            this.f49860e.H(this.f49858c.getText().toString());
            q.w();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_device_share_blacklist_add_user);
        this.f49860e = (DeviceShareViewModel) ViewModelProviders.of(this).get(DeviceShareViewModel.class);
        kh();
        nh();
        oh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        j.O(this);
        View view = this.f49856a;
        if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f49862g);
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        j.O(this);
    }

    class d implements TextWatcher {
        d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            DeviceShareBlacklistAddUserActivity.this.f49857b.setEnabled(ac0.b.c(DeviceShareBlacklistAddUserActivity.this.f49858c.getText().toString().trim()));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
