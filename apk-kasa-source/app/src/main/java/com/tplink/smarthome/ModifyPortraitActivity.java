package com.tplink.smarthome;

import an.h;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.core.view.InputDeviceCompat;
import com.tplink.common.l;
import com.tplink.hellotp.model.BaseDevice;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.i;
import com.tplink.hellotp.util.m;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.u;
import com.tplink.smarthome.model.PortraitManager;
import com.tplink.smarthome.model.SmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.p;
import yd0.a;

/* JADX INFO: loaded from: classes6.dex */
public class ModifyPortraitActivity extends BaseActivity {
    private static final String B = "com.tplink.smarthome.ModifyPortraitActivity";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private GridView f71783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private yd0.a f71784g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BaseDevice f71786k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private zd0.c f71787o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceType f71788p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DeviceContext f71789q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f71790r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f71791s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f71792v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f71793w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Uri f71794x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Uri f71795y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Uri f71796z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<a.b> f71785i = new ArrayList();
    private i.c A = new i();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ModifyPortraitActivity.this.handleClick(view);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ModifyPortraitActivity.this.handleClick(view);
        }
    }

    class c implements AdapterView.OnItemClickListener {
        c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            ModifyPortraitActivity.this.f71784g.d(i11);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ModifyPortraitActivity.this.Gh();
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ModifyPortraitActivity.this.f71783f.setSelection(ModifyPortraitActivity.this.f71785i.size() - 1);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ModifyPortraitActivity modifyPortraitActivity = ModifyPortraitActivity.this;
            u.b(modifyPortraitActivity, modifyPortraitActivity.getSupportFragmentManager(), ModifyPortraitActivity.this.getString(p.toast_processing), "ModifyPortraitActivity.TAG_PROGRESS_DIALOG");
        }
    }

    class g implements h.c {
        g() {
        }

        @Override // an.h.c
        public void we() {
            ModifyPortraitActivity.this.Mh();
        }
    }

    class h implements h.c {
        h() {
        }

        @Override // an.h.c
        public void we() {
            ModifyPortraitActivity.this.Ih();
        }
    }

    class i implements i.c {
        i() {
        }

        @Override // com.tplink.hellotp.util.i.c
        public void a(File file) {
            ModifyPortraitActivity.this.Hh(file.getAbsolutePath());
        }
    }

    private class j implements i.c {
        private j() {
        }

        @Override // com.tplink.hellotp.util.i.c
        public void a(@Nullable File file) {
            if (file == null) {
                u.a(ModifyPortraitActivity.this.getSupportFragmentManager(), "ModifyPortraitActivity.TAG_PROGRESS_DIALOG");
                return;
            }
            ModifyPortraitActivity modifyPortraitActivity = ModifyPortraitActivity.this;
            modifyPortraitActivity.f71796z = FileProvider.getUriForFile(modifyPortraitActivity, m.a(modifyPortraitActivity), file);
            if (ModifyPortraitActivity.this.f71796z != null) {
                ModifyPortraitActivity modifyPortraitActivity2 = ModifyPortraitActivity.this;
                modifyPortraitActivity2.Lh(modifyPortraitActivity2.f71796z);
            }
        }

        /* synthetic */ j(ModifyPortraitActivity modifyPortraitActivity, a aVar) {
            this();
        }
    }

    private Uri Ah() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            l.a(this, p.error_save_pic_sdcard_not_mount);
            return null;
        }
        File file = new File(getApplicationContext().getExternalFilesDir("").getAbsolutePath() + "/DCIM/Camera/");
        if (!file.exists() && !file.mkdirs()) {
            l.b(this, "Create file: " + getApplicationContext().getExternalFilesDir("").getAbsolutePath() + "/DCIM/Camera/ failed!");
        }
        this.f71793w = getApplicationContext().getExternalFilesDir("").getAbsolutePath() + "/DCIM/Camera/" + PortraitManager.n();
        File file2 = new File(this.f71793w);
        r.a(B, "Cam tmp file = " + file2.getAbsolutePath());
        Uri uriForFile = FileProvider.getUriForFile(this, m.a(this), file2);
        this.f71794x = uriForFile;
        this.f71795y = uriForFile;
        return uriForFile;
    }

    private Uri Bh(Uri uri) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            l.a(this, p.error_save_pic_sdcard_not_mount);
            return null;
        }
        File file = new File(getApplicationContext().getExternalFilesDir("").getAbsolutePath() + "/TPLINK/Portrait/");
        if (!file.exists()) {
            file.mkdirs();
        }
        BaseDevice baseDevice = this.f71786k;
        this.f71793w = getApplicationContext().getExternalFilesDir("").getAbsolutePath() + "/TPLINK/Portrait/" + (baseDevice != null ? PortraitManager.o(baseDevice.getMac()) : PortraitManager.o(td0.c.e(this.f71789q.getDeviceAddress())));
        File file2 = new File(this.f71793w);
        r.a(B, "Portrait file (crop) = " + file2.getAbsolutePath());
        Uri uriForFile = FileProvider.getUriForFile(this, m.a(this), file2);
        this.f71794x = uriForFile;
        return uriForFile;
    }

    private List<a.b> Ch() {
        DeviceContext deviceContext = this.f71789q;
        if (deviceContext == null) {
            BaseDevice baseDevice = this.f71786k;
            deviceContext = baseDevice != null ? baseDevice.getDeviceContext() : null;
        }
        return PortraitManager.B(this.f71785i, deviceContext);
    }

    private void Eh() {
        PortraitManager portraitManagerD = PortraitManager.D(this);
        BaseDevice baseDevice = this.f71786k;
        a.b bVarU = baseDevice != null ? portraitManagerD.u(baseDevice.getMac()) : portraitManagerD.u(Fh(this.f71789q));
        BaseDevice baseDevice2 = this.f71786k;
        String strR = baseDevice2 != null ? PortraitManager.r(baseDevice2.getMac()) : PortraitManager.r(Fh(this.f71789q));
        int size = 0;
        if (bVarU == null) {
            if (!strR.equals("") && PortraitManager.C(strR)) {
                a.b bVar = new a.b();
                bVar.f93272a = strR;
                bVar.f93273b = false;
                this.f71785i.add(bVar);
            }
            this.f71785i = Ch();
        } else if (bVarU.f93273b) {
            if (!strR.equals("") && PortraitManager.C(strR)) {
                a.b bVar2 = new a.b();
                bVar2.f93272a = strR;
                bVar2.f93273b = false;
                this.f71785i.add(bVar2);
            }
            this.f71785i = Ch();
            int i11 = 0;
            while (true) {
                if (i11 >= this.f71785i.size()) {
                    break;
                }
                if (bVarU.f93272a.equals(this.f71785i.get(i11).f93272a)) {
                    size = i11;
                    break;
                }
                i11++;
            }
        } else {
            this.f71785i.add(bVarU);
            size = this.f71785i.size() - 1;
            this.f71785i = Ch();
        }
        this.f71784g.e(this.f71785i, size);
    }

    private String Fh(DeviceContext deviceContext) {
        return td0.c.e(deviceContext.getDeviceAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gh() {
        PortraitManager portraitManagerD = PortraitManager.D(this);
        BaseDevice baseDevice = this.f71786k;
        if (baseDevice != null) {
            portraitManagerD.E(baseDevice.getMac(), this.f71784g.b());
        } else {
            portraitManagerD.E(Fh(this.f71789q), this.f71784g.b());
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh(String str) {
        a.b bVar = new a.b();
        bVar.f93273b = false;
        bVar.f93272a = str;
        if (this.f71785i.size() < 1) {
            return;
        }
        List<a.b> list = this.f71785i;
        a.b bVar2 = list.get(list.size() - 1);
        if (bVar2 == null || bVar2.f93273b) {
            this.f71785i.add(bVar);
        } else {
            List<a.b> list2 = this.f71785i;
            list2.set(list2.size() - 1, bVar);
        }
        this.f71784g.d(this.f71785i.size() - 1);
        this.f71783f.post(new e());
        Intent intent = new Intent();
        intent.setAction("com.tplink.smarthome.update_portrait_cache");
        intent.putExtra("fileName", str);
        sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ih() {
        startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), InputDeviceCompat.SOURCE_KEYBOARD);
    }

    private void Jh() {
        getSupportActionBar().setTitle(p.customize_icon_title);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeAsUpIndicator(getResources().getDrawable(u7.h.icon_back));
    }

    private void Kh() {
        if (this.f71788p != null) {
            ((TextView) findViewById(u7.i.portrait_desc)).setText(getResources().getString(p.customize_icon_message, this.f71788p.getDisplayString(this)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lh(Uri uri) {
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(uri, "image/*");
        Uri uriBh = Bh(uri);
        intent.putExtra("output", uriBh);
        Iterator<ResolveInfo> it = getPackageManager().queryIntentActivities(intent, 65536).iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.packageName;
            grantUriPermission(str, uri, 3);
            grantUriPermission(str, uriBh, 3);
        }
        intent.putExtra("crop", "true");
        intent.putExtra("aspectX", 1);
        intent.putExtra("aspectY", 1);
        intent.putExtra("outputX", 100);
        intent.putExtra("outputY", 100);
        intent.putExtra("scale", true);
        intent.putExtra("scaleUpIfNeeded", true);
        startActivityForResult(intent, 258);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", Ah());
        startActivityForResult(intent, 256);
    }

    private DeviceType getDeviceType() {
        BaseDevice baseDevice = this.f71786k;
        if (!(baseDevice instanceof SmartDevice)) {
            return null;
        }
        SmartDevice smartDevice = (SmartDevice) baseDevice;
        return smartDevice.isSmartSwitch() ? DeviceType.SMART_SWITCH : smartDevice.isSmartPlugMini() ? DeviceType.SMART_PLUG_MINI : DeviceType.SMART_PLUG;
    }

    private void yh() {
        if (getIntent().getSerializableExtra("extra_type") != null) {
            this.f71788p = (DeviceType) getIntent().getSerializableExtra("extra_type");
        }
        if (getIntent().getStringExtra("extra_device_id") != null) {
            this.f71789q = td0.c.h(this.f10589a.c(), getIntent().getStringExtra("extra_device_id"));
        }
    }

    public static Intent zh(Context context, DeviceType deviceType, String str) {
        Intent intent = new Intent(context, (Class<?>) ModifyPortraitActivity.class);
        intent.putExtra("extra_type", deviceType);
        intent.putExtra("extra_device_id", str);
        return intent;
    }

    @Override // com.tplink.smarthome.BaseActivity
    public void handleClick(View view) {
        int id2 = view.getId();
        if (id2 == u7.i.back_btn) {
            finish();
            return;
        }
        if (id2 == u7.i.oper_txt) {
            Gh();
        } else if (id2 == u7.i.portrait_photo) {
            an.h.a(this, getResources().getString(p.alert_external_storage_allow_permission_title), getResources().getString(p.alert_external_storage_allow_permission_custom_icon_message), new g());
        } else if (id2 == u7.i.portrait_picture) {
            an.h.a(this, getResources().getString(p.alert_external_storage_allow_permission_title), getResources().getString(p.alert_external_storage_allow_permission_custom_icon_message), new h());
        }
    }

    public void initView() {
        Dh();
        View viewFindViewById = findViewById(u7.i.portrait_photo);
        this.f71790r = viewFindViewById;
        viewFindViewById.setOnClickListener(new a());
        View viewFindViewById2 = findViewById(u7.i.portrait_picture);
        this.f71791s = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new b());
        this.f71783f = (GridView) findViewById(u7.i.portrait_gridView);
        yd0.a aVar = new yd0.a(this, this.f71785i, 3);
        this.f71784g = aVar;
        this.f71783f.setAdapter((ListAdapter) aVar);
        this.f71783f.setOnItemClickListener(new c());
        View viewFindViewById3 = findViewById(u7.i.next_button);
        this.f71792v = viewFindViewById3;
        viewFindViewById3.setOnClickListener(new d());
        Jh();
        Kh();
        Eh();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 258) {
            u.a(getSupportFragmentManager(), "ModifyPortraitActivity.TAG_PROGRESS_DIALOG");
            com.tplink.hellotp.util.i.c(getContentResolver(), this.f71796z);
        }
        if (i12 != -1) {
        }
        switch (i11) {
            case 256:
                Lh(this.f71795y);
                break;
            case InputDeviceCompat.SOURCE_KEYBOARD /* 257 */:
                com.tplink.hellotp.util.i.h(this, intent.getData(), new j(this, null));
                new Handler().postDelayed(new f(), 100L);
                break;
            case 258:
                String str = B;
                com.tplink.common.j.d(str, "result code: " + i12);
                if (-1 == i12) {
                    com.tplink.common.j.d(str, "save portrait...");
                    com.tplink.hellotp.util.i.d(this.f71793w, this, this.A);
                }
                break;
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_modify_portrait);
        yh();
        this.f71787o = zd0.c.i();
        this.f71786k = SmartDevice.getSmartDevice(this.f71789q);
        this.f71788p = getDeviceType();
        initView();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    public void Dh() {
    }
}
