package com.tplink.smarthome;

import an.h;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.core.view.InputDeviceCompat;
import com.tplink.common.j;
import com.tplink.common.l;
import com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.i;
import com.tplink.hellotp.util.m;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.u;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.p;
import yd0.a;

/* JADX INFO: loaded from: classes6.dex */
public class CustomizeIconFragment extends TPFragment implements View.OnClickListener {
    public static final String H = "com.tplink.smarthome.CustomizeIconFragment";
    private static final String I = CustomizeIconFragment.class.getName() + ".TAG_PROGRESS_DIALOG";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private GridView f71694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private yd0.a f71695g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private zd0.c f71697k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f71698o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f71699p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Button f71700q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f71701r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Uri f71702s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Uri f71703v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Uri f71704w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private DeviceType f71705x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private DeviceContext f71706y;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<a.b> f71696i = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private i.c f71707z = new d();
    private h.c A = new e();
    private h.c B = new f();

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            CustomizeIconFragment.this.f71695g.d(i11);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomizeIconFragment.this.f71694f.setSelection(CustomizeIconFragment.this.f71696i.size() - 1);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.b(CustomizeIconFragment.this.getActivity(), CustomizeIconFragment.this.getFragmentManager(), CustomizeIconFragment.this.getString(p.toast_processing), CustomizeIconFragment.I);
        }
    }

    class d implements i.c {
        d() {
        }

        @Override // com.tplink.hellotp.util.i.c
        public void a(File file) {
            CustomizeIconFragment.this.ve(file.getAbsolutePath());
        }
    }

    class e implements h.c {
        e() {
        }

        @Override // an.h.c
        public void we() {
            CustomizeIconFragment.this.Ke();
        }
    }

    class f implements h.c {
        f() {
        }

        @Override // an.h.c
        public void we() {
            CustomizeIconFragment.this.xe();
        }
    }

    public interface g {
        void Va();
    }

    private class h implements i.c {
        private h() {
        }

        @Override // com.tplink.hellotp.util.i.c
        public void a(@Nullable File file) {
            if (CustomizeIconFragment.this.getActivity() == null || file == null) {
                u.a(CustomizeIconFragment.this.getFragmentManager(), CustomizeIconFragment.I);
                return;
            }
            CustomizeIconFragment customizeIconFragment = CustomizeIconFragment.this;
            customizeIconFragment.f71704w = FileProvider.getUriForFile(customizeIconFragment.getActivity(), m.a(CustomizeIconFragment.this.getActivity()), file);
            if (CustomizeIconFragment.this.f71704w != null) {
                CustomizeIconFragment customizeIconFragment2 = CustomizeIconFragment.this;
                customizeIconFragment2.Fe(customizeIconFragment2.f71704w);
            }
        }

        /* synthetic */ h(CustomizeIconFragment customizeIconFragment, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fe(Uri uri) {
        if (getActivity() == null) {
            return;
        }
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(uri, "image/*");
        Uri uriLe = le(uri);
        intent.putExtra("output", uriLe);
        Iterator<ResolveInfo> it = getActivity().getPackageManager().queryIntentActivities(intent, 65536).iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.packageName;
            getActivity().grantUriPermission(str, uri, 3);
            getActivity().grantUriPermission(str, uriLe, 3);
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
    public void Ke() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", Sd());
        startActivityForResult(intent, 256);
    }

    private Uri Sd() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            l.a(getActivity(), p.error_save_pic_sdcard_not_mount);
            return null;
        }
        File file = new File(getActivity().getApplicationContext().getExternalFilesDir("").getAbsolutePath() + "/DCIM/Camera/");
        if (!file.exists() && !file.mkdirs()) {
            l.b(getActivity(), "Create file: " + getActivity().getApplicationContext().getExternalFilesDir("").getAbsolutePath() + "/DCIM/Camera/ failed!");
        }
        this.f71701r = getActivity().getApplicationContext().getExternalFilesDir("").getAbsolutePath() + "/DCIM/Camera/" + PortraitManager.n();
        File file2 = new File(this.f71701r);
        if (getActivity() == null) {
            r.a(H, "Activity is null returning...");
            return null;
        }
        Uri uriForFile = FileProvider.getUriForFile(getActivity(), m.a(getActivity()), file2);
        this.f71702s = uriForFile;
        this.f71703v = uriForFile;
        return uriForFile;
    }

    private DeviceContext Wd() {
        if (getActivity() instanceof com.tplink.hellotp.features.setup.iotdevice.a) {
            return ((com.tplink.hellotp.features.setup.iotdevice.a) getActivity()).getDeviceContext();
        }
        if (getActivity() instanceof gm.g) {
            return ((gm.g) getActivity()).getDeviceContext();
        }
        if (getActivity() instanceof SmartREQuickSetupActivity) {
            return ((SmartREQuickSetupActivity) getActivity()).Dh();
        }
        return null;
    }

    private DeviceType ce() {
        return getActivity() instanceof gm.g ? ((gm.g) getActivity()).getDeviceType() : getActivity() instanceof com.tplink.hellotp.features.setup.iotdevice.a ? ((com.tplink.hellotp.features.setup.iotdevice.a) getActivity()).getDeviceType() : getActivity() instanceof SmartREQuickSetupActivity ? DeviceType.EXTENDER_SMART_PLUG : DeviceType.SMART_PLUG;
    }

    private void de() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("CustomizeIconFragment.ARG_DEVICE_TYPE")) {
            return;
        }
        this.f71705x = (DeviceType) arguments.getSerializable("CustomizeIconFragment.ARG_DEVICE_TYPE");
    }

    public static CustomizeIconFragment fe(DeviceType deviceType) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("CustomizeIconFragment.ARG_DEVICE_TYPE", deviceType);
        CustomizeIconFragment customizeIconFragment = new CustomizeIconFragment();
        customizeIconFragment.setArguments(bundle);
        return customizeIconFragment;
    }

    private String je(DeviceContext deviceContext) {
        return td0.c.e(deviceContext.getDeviceAddress());
    }

    private Uri le(Uri uri) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            l.a(getActivity(), p.error_save_pic_sdcard_not_mount);
            return null;
        }
        File file = new File(getActivity().getApplicationContext().getExternalFilesDir("").getAbsolutePath() + "/TPLINK/Portrait/");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f71701r = getActivity().getApplicationContext().getExternalFilesDir("").getAbsolutePath() + "/TPLINK/Portrait/" + PortraitManager.o(je(this.f71706y));
        File file2 = new File(this.f71701r);
        if (getActivity() == null) {
            r.a(H, "Activity is null returning...");
            return null;
        }
        Uri uriForFile = FileProvider.getUriForFile(getActivity(), m.a(getActivity()), file2);
        this.f71702s = uriForFile;
        return uriForFile;
    }

    private List<a.b> me() {
        return PortraitManager.B(this.f71696i, this.f71706y);
    }

    private void pe() {
        PortraitManager portraitManagerD = PortraitManager.D(x7.i.e());
        DeviceContext deviceContext = this.f71706y;
        a.b bVarU = deviceContext != null ? portraitManagerD.u(je(deviceContext)) : null;
        DeviceContext deviceContext2 = this.f71706y;
        String strR = deviceContext2 != null ? PortraitManager.r(je(deviceContext2)) : "";
        int size = 0;
        if (bVarU == null) {
            if (!strR.equals("") && PortraitManager.C(strR)) {
                a.b bVar = new a.b();
                bVar.f93272a = strR;
                bVar.f93273b = false;
                this.f71696i.add(bVar);
            }
            this.f71696i = me();
        } else if (bVarU.f93273b) {
            if (!strR.equals("") && PortraitManager.C(strR)) {
                a.b bVar2 = new a.b();
                bVar2.f93272a = strR;
                bVar2.f93273b = false;
                this.f71696i.add(bVar2);
            }
            this.f71696i = me();
            int i11 = 0;
            while (true) {
                if (i11 >= this.f71696i.size()) {
                    break;
                }
                if (bVarU.f93272a.equals(this.f71696i.get(i11).f93272a)) {
                    size = i11;
                    break;
                }
                i11++;
            }
        } else {
            this.f71696i.add(bVarU);
            size = this.f71696i.size() - 1;
            this.f71696i = me();
        }
        this.f71695g.e(this.f71696i, size);
    }

    private void re() {
        PortraitManager.D(getActivity()).E(je(this.f71706y), this.f71695g.b());
        if (getActivity() instanceof gm.g) {
            ((gm.g) getActivity()).e(false);
        } else if (getActivity() instanceof com.tplink.hellotp.features.setup.iotdevice.a) {
            ((com.tplink.hellotp.features.setup.iotdevice.a) getActivity()).Q();
        } else if (getActivity() instanceof g) {
            ((g) getActivity()).Va();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ve(String str) {
        a.b bVar = new a.b();
        bVar.f93273b = false;
        bVar.f93272a = str;
        a.b bVar2 = this.f71696i.get(r1.size() - 1);
        if (bVar2 == null || bVar2.f93273b) {
            this.f71696i.add(bVar);
        } else {
            this.f71696i.set(r1.size() - 1, bVar);
        }
        this.f71695g.d(this.f71696i.size() - 1);
        this.f71694f.post(new b());
        Intent intent = new Intent();
        intent.setAction("com.tplink.smarthome.update_portrait_cache");
        intent.putExtra("fileName", str);
        getActivity().sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xe() {
        startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), InputDeviceCompat.SOURCE_KEYBOARD);
    }

    public void De(DeviceType deviceType, View view) {
        TextView textView = (TextView) view.findViewById(u7.i.portrait_desc);
        textView.setText(getResources().getString(p.customize_icon_message, deviceType.getDisplayString(getContext())));
        if (deviceType == DeviceType.SMART_BULB) {
            this.f71700q.setText(p.button_next_uppercase);
            return;
        }
        if (deviceType == DeviceType.EXTENDER_SMART_PLUG) {
            this.f71700q.setText(p.button_save_uppercase);
        } else if (deviceType == DeviceType.CONTACT_SENSOR) {
            textView.setText(p.smart_sensor_set_icon_detail_text);
            this.f71700q.setText(p.button_next_uppercase);
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    public String Vc() {
        return getString(p.customize_icon_title);
    }

    public void ne(View view) {
        View viewFindViewById = view.findViewById(u7.i.portrait_photo);
        this.f71698o = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        View viewFindViewById2 = view.findViewById(u7.i.portrait_picture);
        this.f71699p = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.f71694f = (GridView) view.findViewById(u7.i.portrait_gridView);
        yd0.a aVar = new yd0.a(getActivity(), this.f71696i, 3);
        this.f71695g = aVar;
        this.f71694f.setAdapter((ListAdapter) aVar);
        this.f71694f.setOnItemClickListener(new a());
        this.f71700q = (Button) view.findViewById(u7.i.next_button);
        if (!this.f71697k.h()) {
            this.f71700q.setText(getString(p.button_save_device).toUpperCase());
        }
        this.f71700q.setOnClickListener(this);
        De(this.f71705x, view);
        pe();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 258 && getActivity() != null) {
            u.a(getFragmentManager(), I);
            i.c(getActivity().getContentResolver(), this.f71704w);
        }
        if (i12 != -1) {
        }
        switch (i11) {
            case 256:
                Fe(this.f71703v);
                break;
            case InputDeviceCompat.SOURCE_KEYBOARD /* 257 */:
                if (getActivity() != null) {
                    i.h(getActivity(), intent.getData(), new h(this, null));
                    new Handler().postDelayed(new c(), 100L);
                    break;
                }
                break;
            case 258:
                String str = H;
                j.d(str, "result code: " + i12);
                if (-1 == i12) {
                    j.d(str, "save portrait...");
                    i.d(this.f71701r, getContext(), this.f71707z);
                }
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == u7.i.back_btn) {
            return;
        }
        if (id2 == u7.i.portrait_photo) {
            an.h.a(getActivity(), getResources().getString(p.alert_external_storage_allow_permission_title), getResources().getString(p.alert_external_storage_allow_permission_custom_icon_message), this.A);
        } else if (id2 == u7.i.portrait_picture) {
            an.h.a(getActivity(), getResources().getString(p.alert_external_storage_allow_permission_title), getResources().getString(p.alert_external_storage_allow_permission_custom_icon_message), this.B);
        } else if (id2 == u7.i.next_button) {
            re();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f71697k = zd0.c.i();
        this.f71706y = Wd();
        de();
        if (this.f71705x == null) {
            this.f71705x = ce();
        }
        View viewInflate = layoutInflater.inflate(u7.j.fragment_customize_icon, viewGroup, false);
        ne(viewInflate);
        return viewInflate;
    }
}
