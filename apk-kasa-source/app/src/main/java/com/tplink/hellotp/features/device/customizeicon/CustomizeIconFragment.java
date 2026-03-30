package com.tplink.hellotp.features.device.customizeicon;

import an.h;
import android.annotation.TargetApi;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.core.view.InputDeviceCompat;
import com.tplink.common.l;
import com.tplink.hellotp.features.device.deviceportrait.DevicePortraitRepository;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.i;
import com.tplink.hellotp.util.m;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.u;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.j;
import u7.p;
import yd0.a;

/* JADX INFO: loaded from: classes3.dex */
public class CustomizeIconFragment extends TPFragment implements View.OnClickListener {
    public static final String I = "CustomizeIconFragment";
    public static final String L;
    private static final String M;
    private com.tplink.hellotp.features.device.deviceportrait.c B;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f12710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f12711g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Uri f12712i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Uri f12713k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Uri f12714o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f12715p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f12716q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f12717r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private GridView f12718s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private yd0.a f12719v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f12720w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f12721x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f12722y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private DeviceContext f12723z;
    private List<a.b> A = new ArrayList();
    private i.c H = new g();

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            CustomizeIconFragment.this.f12719v.d(i11);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.b(CustomizeIconFragment.this.getActivity(), CustomizeIconFragment.this.getFragmentManager(), CustomizeIconFragment.this.getString(p.toast_processing), CustomizeIconFragment.M);
        }
    }

    class c implements h.c {
        c() {
        }

        @Override // an.h.c
        public void we() {
            CustomizeIconFragment.this.jf();
        }
    }

    class d implements TPMaterialDialogV2.d {
        d() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            CustomizeIconFragment.this.startActivityForResult(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + CustomizeIconFragment.this.requireActivity().getPackageName())), 5);
        }
    }

    class e implements TPMaterialDialogV2.d {
        e() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            CustomizeIconFragment.this.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + CustomizeIconFragment.this.requireActivity().getPackageName())));
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomizeIconFragment.this.f12718s.setSelection(CustomizeIconFragment.this.A.size() - 1);
        }
    }

    class g implements i.c {
        g() {
        }

        @Override // com.tplink.hellotp.util.i.c
        public void a(File file) {
            CustomizeIconFragment.this.ff(file.getAbsolutePath());
        }
    }

    private class h implements i.c {
        private h() {
        }

        @Override // com.tplink.hellotp.util.i.c
        public void a(@Nullable File file) {
            if (CustomizeIconFragment.this.getActivity() == null || file == null) {
                u.a(CustomizeIconFragment.this.getFragmentManager(), CustomizeIconFragment.M);
                return;
            }
            CustomizeIconFragment customizeIconFragment = CustomizeIconFragment.this;
            customizeIconFragment.f12714o = FileProvider.getUriForFile(customizeIconFragment.getActivity(), m.a(CustomizeIconFragment.this.getActivity()), file);
            if (CustomizeIconFragment.this.f12714o != null) {
                CustomizeIconFragment customizeIconFragment2 = CustomizeIconFragment.this;
                customizeIconFragment2.Bf(customizeIconFragment2.f12714o);
            }
        }

        /* synthetic */ h(CustomizeIconFragment customizeIconFragment, a aVar) {
            this();
        }
    }

    static {
        String simpleName = CustomizeIconFragment.class.getSimpleName();
        L = simpleName + ".EXTRA_SLOT_INDEX";
        M = simpleName + ".TAG_PROGRESS_DIALOG";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bf(Uri uri) {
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

    @TargetApi(23)
    private void De() {
        ArrayList arrayList = new ArrayList();
        if (r10.d.H0().I0()) {
            Od(arrayList, "android.permission.CAMERA");
            if (!z70.b.f()) {
                if (z70.b.e()) {
                    Od(arrayList, "android.permission.READ_MEDIA_IMAGES");
                } else {
                    Od(arrayList, "android.permission.READ_EXTERNAL_STORAGE");
                }
                if (bp.b.c()) {
                    Od(arrayList, "android.permission.WRITE_EXTERNAL_STORAGE");
                }
            }
        } else if (!Od(arrayList, "android.permission.CAMERA")) {
            tf();
            return;
        } else if (Fe(arrayList)) {
            wf();
            return;
        }
        if (arrayList.isEmpty()) {
            Ff();
        } else {
            requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), 4);
        }
    }

    private boolean Fe(List<String> list) {
        if (z70.b.f()) {
            return false;
        }
        return bp.b.c() ? z70.b.e() ? (Od(list, "android.permission.READ_MEDIA_IMAGES") && Od(list, "android.permission.WRITE_EXTERNAL_STORAGE")) ? false : true : (Od(list, "android.permission.READ_EXTERNAL_STORAGE") && Od(list, "android.permission.WRITE_EXTERNAL_STORAGE")) ? false : true : z70.b.e() ? !Od(list, "android.permission.READ_MEDIA_IMAGES") : !Od(list, "android.permission.READ_EXTERNAL_STORAGE");
    }

    private void Ff() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", ce());
        startActivityForResult(intent, 256);
    }

    private void Ke() {
        a.b bVarFe = this.f12723z != null ? fe(PortraitManager.D(getActivity())) : null;
        String strDe = this.f12723z != null ? de() : "";
        int size = 0;
        if (bVarFe == null) {
            if (!TextUtils.isEmpty(strDe) && com.tplink.hellotp.features.device.deviceportrait.c.l(strDe)) {
                a.b bVar = new a.b();
                bVar.f93272a = strDe;
                bVar.f93273b = false;
                this.A.add(bVar);
            }
            this.A = me();
        } else if (bVarFe.f93273b) {
            String str = this.f12710f + com.tplink.hellotp.features.device.deviceportrait.c.e(this.f12723z);
            if (!TextUtils.isEmpty(str) && com.tplink.hellotp.features.device.deviceportrait.c.l(str)) {
                a.b bVar2 = new a.b();
                bVar2.f93272a = str;
                bVar2.f93273b = false;
                this.A.add(bVar2);
            }
            this.A = me();
            int i11 = 0;
            while (true) {
                if (i11 >= this.A.size()) {
                    break;
                }
                if (bVarFe.f93272a.equals(this.A.get(i11).f93272a)) {
                    size = i11;
                    break;
                }
                i11++;
            }
        } else {
            this.A.add(bVarFe);
            size = this.A.size() - 1;
            this.A = me();
        }
        this.f12719v.e(this.A, size);
    }

    public static CustomizeIconFragment Le(Bundle bundle) {
        CustomizeIconFragment customizeIconFragment = new CustomizeIconFragment();
        customizeIconFragment.setArguments(bundle);
        return customizeIconFragment;
    }

    @TargetApi(23)
    private boolean Od(List<String> list, String str) {
        if (requireActivity().checkSelfPermission(str) == 0) {
            return true;
        }
        list.add(str);
        return shouldShowRequestPermissionRationale(str);
    }

    private DeviceContext Sd() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("EXTRA_KEY_DEVICE_CONTEXT")) {
            return (DeviceContextImpl) arguments.getSerializable("EXTRA_KEY_DEVICE_CONTEXT");
        }
        return null;
    }

    public static CustomizeIconFragment Ve(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("EXTRA_KEY_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
        CustomizeIconFragment customizeIconFragment = new CustomizeIconFragment();
        customizeIconFragment.setArguments(bundle);
        return customizeIconFragment;
    }

    private int Wd() {
        if (getArguments() == null) {
            return -1;
        }
        Bundle arguments = getArguments();
        String str = L;
        if (arguments.containsKey(str)) {
            return getArguments().getInt(str);
        }
        return -1;
    }

    public static CustomizeIconFragment Ye(DeviceContext deviceContext, int i11) {
        CustomizeIconFragment customizeIconFragmentVe = Ve(deviceContext);
        Bundle arguments = customizeIconFragmentVe.getArguments();
        if (arguments != null) {
            arguments.putInt(L, i11);
        }
        return customizeIconFragmentVe;
    }

    private void Ze() {
        this.B.o(this.f12723z, this.B.f(this.f12719v.b()));
    }

    private Uri ce() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            l.a(getActivity(), p.error_save_pic_sdcard_not_mount);
            return null;
        }
        File file = new File(this.f12715p);
        if (!file.exists() && !file.mkdirs()) {
            l.b(getActivity(), "Create file: " + this.f12715p + " failed!");
        }
        this.f12711g = this.f12715p + com.tplink.hellotp.features.device.deviceportrait.c.d(this.f12723z);
        File file2 = new File(this.f12711g);
        if (getActivity() == null) {
            r.a(I, "Activity is null returning...");
            return null;
        }
        Uri uriForFile = FileProvider.getUriForFile(getActivity(), m.a(getActivity()), file2);
        this.f12712i = uriForFile;
        this.f12713k = uriForFile;
        return uriForFile;
    }

    @Nullable
    private String de() {
        com.tplink.hellotp.features.device.deviceportrait.a aVarK = this.B.k(this.f12723z);
        return aVarK != null ? aVarK.c() : PortraitManager.r(je(this.f12723z));
    }

    @Nullable
    private a.b fe(PortraitManager portraitManager) {
        com.tplink.hellotp.features.device.deviceportrait.a aVarK = this.B.k(this.f12723z);
        return aVarK != null ? this.B.g(aVarK) : portraitManager.u(je(this.f12723z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ff(String str) {
        a.b bVar = new a.b();
        bVar.f93273b = false;
        bVar.f93272a = str;
        a.b bVar2 = this.A.get(r1.size() - 1);
        if (bVar2 == null || bVar2.f93273b) {
            this.A.add(bVar);
        } else {
            this.A.set(r1.size() - 1, bVar);
        }
        this.f12719v.d(this.A.size() - 1);
        this.f12718s.post(new f());
        Intent intent = new Intent();
        intent.setAction("com.tplink.smarthome.update_portrait_cache");
        intent.putExtra("fileName", str);
        getActivity().sendBroadcast(intent);
    }

    private String je(DeviceContext deviceContext) {
        return td0.c.e(deviceContext.getDeviceAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jf() {
        startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), InputDeviceCompat.SOURCE_KEYBOARD);
    }

    private Uri le(Uri uri) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            l.a(getActivity(), p.error_save_pic_sdcard_not_mount);
            return null;
        }
        File file = new File(this.f12710f);
        if (!file.exists()) {
            file.mkdirs();
        }
        String strE = com.tplink.hellotp.features.device.deviceportrait.c.e(this.f12723z);
        this.B.n(uri, this.f12723z, getActivity());
        this.f12711g = this.f12710f + strE;
        File file2 = new File(this.f12711g);
        if (getActivity() == null) {
            r.a(I, "Activity is null returning...");
            return null;
        }
        Uri uriForFile = FileProvider.getUriForFile(getActivity(), m.a(getActivity()), file2);
        this.f12712i = uriForFile;
        return uriForFile;
    }

    private List<a.b> me() {
        List<com.tplink.hellotp.features.device.deviceportrait.a> listJ = this.B.j(this.f12723z);
        if (this.A == null) {
            this.A = new ArrayList();
        }
        if (listJ != null) {
            Iterator<com.tplink.hellotp.features.device.deviceportrait.a> it = listJ.iterator();
            while (it.hasNext()) {
                this.A.add(this.B.g(it.next()));
            }
        }
        return this.A;
    }

    private void ne() {
        an.h.a(getActivity(), getResources().getString(p.alert_external_storage_allow_permission_title), getResources().getString(p.alert_external_storage_allow_permission_custom_icon_message), new c());
    }

    private void nf() {
        int iWd;
        String string = getResources().getString(p.customize_icon_message, DeviceType.getDeviceTypeFrom(this.f12723z).getDisplayString(getContext(), this.f12723z));
        if (td0.b.y(this.f12723z) && (iWd = Wd() + 1) > 0) {
            string = getResources().getString(p.plug_hs107_customize_icon_for_plug_n, Integer.valueOf(iWd));
        }
        this.f12721x.setText(string);
    }

    private void pe() {
        De();
    }

    private void re() {
        if (getActivity() == null) {
            return;
        }
        getActivity().onBackPressed();
    }

    private void tf() {
        new TPMaterialDialogV2.Builder(requireActivity()).setTitle(p.common_permissions).setMessage(p.login_deny_storage_permission_message).p(p.action_settings, new e()).g(8, 8).l(p.common_cancel, u7.f.common_iot_light_black, null).show();
    }

    private void ve() {
        Ze();
        com.tplink.hellotp.features.onboarding.settingsetup.a aVar = this.f12722y;
        if (aVar != null) {
            aVar.a(this.f12723z);
        }
    }

    private void wf() {
        new TPMaterialDialogV2.Builder(requireActivity()).setTitle(p.login_deny_storage_permission_title).setMessage(p.login_deny_storage_permission_message).p(p.action_settings, new d()).g(8, 8).l(p.common_cancel, u7.f.common_iot_light_black, null).show();
    }

    private void xe() {
        com.tplink.hellotp.features.device.deviceportrait.c cVar = new com.tplink.hellotp.features.device.deviceportrait.c(new DevicePortraitRepository(getActivity()));
        this.B = cVar;
        String strI = cVar.i(getActivity().getApplicationContext());
        this.f12710f = strI;
        this.f12715p = strI;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 258 && getActivity() != null) {
            u.a(getFragmentManager(), M);
            i.c(getActivity().getContentResolver(), this.f12714o);
        }
        if (i12 != -1) {
        }
        switch (i11) {
            case 256:
                Bf(this.f12713k);
                break;
            case InputDeviceCompat.SOURCE_KEYBOARD /* 257 */:
                if (getActivity() != null) {
                    i.h(getActivity(), intent.getData(), new h(this, null));
                    new Handler().postDelayed(new b(), 100L);
                    break;
                }
                break;
            case 258:
                String str = I;
                r.e(str, "result code: " + i12);
                if (-1 == i12) {
                    r.e(str, "save portrait...");
                    i.d(this.f12711g, getContext(), this.H);
                }
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == u7.i.image_nav_back) {
            re();
            return;
        }
        if (id2 == u7.i.layout_image_album_container) {
            ne();
            l00.a.b();
        } else if (id2 == u7.i.layout_image_camera_container) {
            pe();
            l00.a.c();
        } else if (id2 == u7.i.button_primary) {
            ve();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f12723z = Sd();
        return layoutInflater.inflate(j.fragment_setting_setup_customize_icon, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i11 != 4) {
            return;
        }
        boolean z11 = true;
        boolean z12 = true;
        for (int i12 = 0; i12 < strArr.length; i12++) {
            if ("android.permission.CAMERA".equals(strArr[i12])) {
                if (iArr[i12] != 0) {
                    z11 = false;
                }
            } else if (("android.permission.READ_MEDIA_IMAGES".equals(strArr[i12]) || "android.permission.READ_EXTERNAL_STORAGE".equals(strArr[i12]) || "android.permission.WRITE_EXTERNAL_STORAGE".equals(strArr[i12])) && iArr[i12] != 0) {
                z12 = false;
            }
        }
        if (z11 && z12) {
            try {
                Ff();
            } catch (Exception e11) {
                qb0.a.b("permission error --- " + e11.getMessage());
            }
        } else if (z11) {
            wf();
        } else {
            tf();
        }
        r10.d.H0().t1();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.findViewById(u7.i.image_nav_back).setOnClickListener(this);
        this.f12721x = (TextView) view.findViewById(u7.i.text_subtitle);
        View viewFindViewById = view.findViewById(u7.i.layout_image_album_container);
        this.f12716q = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        View viewFindViewById2 = view.findViewById(u7.i.layout_image_camera_container);
        this.f12717r = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.f12718s = (GridView) view.findViewById(u7.i.grid_image_icons);
        yd0.a aVar = new yd0.a(getActivity(), this.A, 3, j.item_customize_portrait, j.item_customize_portrait_circle);
        this.f12719v = aVar;
        this.f12718s.setAdapter((ListAdapter) aVar);
        this.f12718s.setOnItemClickListener(new a());
        View viewFindViewById3 = view.findViewById(u7.i.button_primary);
        this.f12720w = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this);
        xe();
        nf();
        Ke();
    }

    public void qf(com.tplink.hellotp.features.onboarding.settingsetup.a aVar) {
        this.f12722y = aVar;
    }
}
