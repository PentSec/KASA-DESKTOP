package com.tplink.iot.view.account;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.andexert.library.RippleView;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.NotificationUtils;
import com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity;
import com.tplink.iot.viewmodel.account.AccountInfoViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpcontrols.TPCircleMaskView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import uo.p;

/* JADX INFO: loaded from: classes5.dex */
public class AccountActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinearLayout f49296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f49297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f49298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPCircleMaskView f49299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f49300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private File f49301f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AccountInfoViewModel f49302g = null;

    class a implements TPMaterialDialogV2.d {
        a() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AccountActivity.this.f49302g.G();
        }
    }

    class b implements TPMaterialDialogV2.c {
        b() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.c
        public void a(TPMaterialDialogV2 tPMaterialDialogV2, View view) {
            TextView textView = (TextView) view.findViewById(R.id.dialog_message_tv);
            textView.setText(R.string.account_logout_tip);
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.mipmap.ill_log_out, 0, 0);
        }
    }

    class c implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f49305a;

        c(List list) {
            this.f49305a = list;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AccountActivity accountActivity = AccountActivity.this;
            List list = this.f49305a;
            accountActivity.requestPermissions((String[]) list.toArray(new String[list.size()]), 13);
        }
    }

    class d implements TPMaterialDialogV2.d {
        d() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AccountActivity.this.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + AccountActivity.this.getPackageName())));
        }
    }

    class e implements RippleView.b {
        e() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            AccountActivity.this.gotoActivity(AccountChangeNameActivity.class);
            p.d();
        }
    }

    class f implements RippleView.b {
        f() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            AccountActivity.this.gotoActivity(AccountPasswordVerifyActivity.class);
            p.e();
        }
    }

    class g implements RippleView.b {
        g() {
        }

        @Override // com.andexert.library.RippleView.b
        public void Kb(RippleView rippleView) {
            AccountActivity.this.gotoActivity(LoginSecurityActivity.class);
            p.m();
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AccountActivity.this.finish();
        }
    }

    class i implements Observer<TCAccountBean> {
        i() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TCAccountBean tCAccountBean) {
            AccountActivity.this.rh(tCAccountBean);
        }
    }

    class j implements Observer<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                com.tplink.iot.Utils.i.a(AccountActivity.this);
            } else {
                AccountActivity.this.th();
            }
        }
    }

    class k implements Observer<AccountInfoViewModel.h> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable AccountInfoViewModel.h hVar) {
            AccountActivity.this.sh(hVar);
        }
    }

    class l implements Observer<Boolean> {
        l() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool == null) {
                f0.w(AccountActivity.this);
                return;
            }
            f0.j();
            NotificationUtils.z(AccountActivity.this);
            kt.c.d();
            vo.a.a(AppContext.f64084c);
            AccountActivity.this.setResult(-1);
            AccountActivity.this.finish();
        }
    }

    class m implements TPMaterialDialogV2.c {

        class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPMaterialDialogV2 f49317a;

            a(TPMaterialDialogV2 tPMaterialDialogV2) {
                this.f49317a = tPMaterialDialogV2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f49317a.dismiss();
                AccountActivity.this.wh();
            }
        }

        class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ TPMaterialDialogV2 f49319a;

            b(TPMaterialDialogV2 tPMaterialDialogV2) {
                this.f49319a = tPMaterialDialogV2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f49319a.dismiss();
                AccountActivity.this.xh();
            }
        }

        m() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.c
        public void a(TPMaterialDialogV2 tPMaterialDialogV2, View view) {
            View viewFindViewById = view.findViewById(R.id.dlg_take_photo);
            View viewFindViewById2 = view.findViewById(R.id.dlg_chose_album);
            viewFindViewById.setOnClickListener(new a(tPMaterialDialogV2));
            viewFindViewById2.setOnClickListener(new b(tPMaterialDialogV2));
        }
    }

    private void initView() {
        this.f49296a = (LinearLayout) findViewById(R.id.activity_account_container);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f49299d = (TPCircleMaskView) findViewById(R.id.account_icon);
        this.f49297b = (TextView) findViewById(R.id.account_nickname_tv);
        this.f49298c = (TextView) findViewById(R.id.account_email_tv);
        RippleView rippleView = (RippleView) findViewById(R.id.account_info_nickname_panel);
        RippleView rippleView2 = (RippleView) findViewById(R.id.account_info_change_password_panel);
        this.f49300e = (TextView) findViewById(R.id.account_info_nickname_tv);
        setSupportActionBar(toolbar);
        toolbar.setTitle(R.string.drawer_account);
        rippleView.setOnRippleCompleteListener(new e());
        rippleView2.setOnRippleCompleteListener(new f());
        ((RippleView) findViewById(R.id.account_info_login_security_panel)).setOnRippleCompleteListener(new g());
        findViewById(R.id.account_info_logout_bt).setOnClickListener(this);
        this.f49299d.setOnClickListener(this);
        toolbar.setNavigationOnClickListener(new h());
    }

    @TargetApi(23)
    private boolean kh(List<String> list, String str) {
        if (checkSelfPermission(str) == 0) {
            return true;
        }
        list.add(str);
        return shouldShowRequestPermissionRationale(str);
    }

    public static File lh(@NonNull Context context) {
        File externalStoragePublicDirectory;
        if (Build.VERSION.SDK_INT >= 29) {
            externalStoragePublicDirectory = context.getApplicationContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        } else {
            if (!Environment.getExternalStorageState().equals("mounted")) {
                return null;
            }
            externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        }
        if (externalStoragePublicDirectory != null && !externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        return externalStoragePublicDirectory;
    }

    @TargetApi(23)
    private void mh() {
        ArrayList arrayList = new ArrayList();
        if (r10.d.H0().I0()) {
            kh(arrayList, "android.permission.READ_EXTERNAL_STORAGE");
            if (bp.b.c()) {
                kh(arrayList, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
        } else if (nh(arrayList)) {
            uh();
            return;
        }
        if (arrayList.isEmpty()) {
            yh();
        } else {
            new TPMaterialDialogV2.Builder(this).s(R.string.common_permissions, R.color.common_black).setMessage(R.string.account_avatar_permission_tip).o(R.string.common_allow, R.color.common_iot_main_blue, new c(arrayList)).l(R.string.common_cancel, R.color.common_iot_light_black, null).g(8, 8).show();
        }
    }

    private boolean nh(List<String> list) {
        return bp.b.c() ? (kh(list, "android.permission.READ_EXTERNAL_STORAGE") && kh(list, "android.permission.WRITE_EXTERNAL_STORAGE")) ? false : true : !kh(list, "android.permission.READ_EXTERNAL_STORAGE");
    }

    private void oh(Intent intent) {
        this.f49302g.J(intent.getData(), null);
    }

    private void ph() {
        this.f49302g.K(this.f49301f);
    }

    private void qh(String str) {
        if (str.isEmpty()) {
            this.f49299d.setStrokeWidth(0.0f);
        } else {
            this.f49299d.setImageUrl(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rh(TCAccountBean tCAccountBean) {
        if (tCAccountBean != null) {
            String displayUserName = tCAccountBean.getDisplayUserName();
            this.f49297b.setText(displayUserName);
            this.f49300e.setText(displayUserName);
            if (TextUtils.isEmpty(tCAccountBean.getEmail())) {
                this.f49298c.setText(tCAccountBean.getCloudUserName());
            } else {
                this.f49298c.setText(tCAccountBean.getEmail());
            }
            String avatarUrl = tCAccountBean.getAvatarUrl();
            if (avatarUrl == null) {
                qh(this.f49302g.D());
            } else {
                this.f49299d.setImageUrl(avatarUrl);
                this.f49302g.I(avatarUrl);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh(AccountInfoViewModel.h hVar) {
        if (hVar == null) {
            com.tplink.iot.Utils.i.a(this);
            return;
        }
        int iA = hVar.a();
        if (iA == -1) {
            this.f49299d.setImageBitmap(hVar.b());
            f0.w(this);
        } else if (iA != 0) {
            f0.j();
            f0.C(this, getString(R.string.common_operation_failed));
        } else {
            f0.j();
            f0.Q(this, "", null);
        }
    }

    private void subscribeToViewModel() {
        this.f49302g.z().observe(this, new i());
        this.f49302g.C().observe(this, new j());
        this.f49302g.B().observe(this, new k());
        this.f49302g.E().observe(this, new l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        new TPMaterialDialogV2.Builder(this).d(R.layout.layout_change_avatar_dlg).f(new m()).g(8, 8).show();
    }

    private void uh() {
        new TPMaterialDialogV2.Builder(this).s(R.string.common_permissions, R.color.common_black).setMessage(R.string.account_avatar_storage_permission_deny_tip).o(R.string.open_settings, R.color.common_iot_main_blue, new d()).l(R.string.common_cancel, R.color.common_iot_light_black, null).g(8, 8).show();
    }

    private void vh() {
        new TPMaterialDialogV2.Builder(this).setView(R.layout.layout_dialog_image_and_message).x(new b()).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_logout, R.color.common_iot_main_blue, new a()).c(true).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wh() {
        mh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xh() {
        Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
        startActivityForResult(intent, 10);
    }

    private void yh() {
        File fileLh = lh(this);
        if (fileLh == null) {
            f0.C(this, getString(R.string.common_operation_failed));
            return;
        }
        this.f49301f = new File(fileLh, System.currentTimeMillis() + ".jpg");
        Uri uriForFile = FileProvider.getUriForFile(this, getApplicationContext().getPackageName() + ".provider", this.f49301f);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 11);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i12 != -1) {
            return;
        }
        if (i11 == 10) {
            oh(intent);
        } else if (i11 != 11) {
            super.onActivityResult(i11, i12, intent);
        } else {
            ph();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.account_icon) {
            this.f49302g.H();
            p.b();
        } else {
            if (id2 != R.id.account_info_logout_bt) {
                return;
            }
            p.o();
            vh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_account);
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        this.f49302g = (AccountInfoViewModel) ViewModelProviders.of(this).get(AccountInfoViewModel.class);
        initView();
        subscribeToViewModel();
        this.f49302g.A();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i11 != 13) {
            super.onRequestPermissionsResult(i11, strArr, iArr);
            return;
        }
        boolean z11 = true;
        for (int i12 = 0; i12 < strArr.length; i12++) {
            if (("android.permission.READ_EXTERNAL_STORAGE".equals(strArr[i12]) || "android.permission.WRITE_EXTERNAL_STORAGE".equals(strArr[i12])) && iArr[i12] != 0) {
                z11 = false;
            }
        }
        if (z11) {
            yh();
        } else {
            uh();
        }
        r10.d.H0().t1();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
