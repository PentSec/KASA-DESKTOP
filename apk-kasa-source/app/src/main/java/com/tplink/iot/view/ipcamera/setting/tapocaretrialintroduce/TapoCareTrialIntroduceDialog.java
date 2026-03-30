package com.tplink.iot.view.ipcamera.setting.tapocaretrialintroduce;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import df0.g;
import java.util.ArrayList;
import java.util.List;
import ze0.q;

/* JADX INFO: loaded from: classes5.dex */
public class TapoCareTrialIntroduceDialog extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f54703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f54704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewPager2 f54705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout f54706g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f54707i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LinearLayout f54708k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Button f54709o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f54710p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DeviceCloudProductV2 f54711q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f54712r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f54713s = false;

    class a extends ViewPager2.OnPageChangeCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f54714a;

        a(List list) {
            this.f54714a = list;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            TapoCareTrialIntroduceDialog.this.td(i11 + 1);
            if (i11 != this.f54714a.size() - 1) {
                TapoCareTrialIntroduceDialog.this.f54704e.setVisibility(8);
                TapoCareTrialIntroduceDialog.this.f54713s = false;
                return;
            }
            TapoCareTrialIntroduceDialog.this.f54704e.setVisibility(0);
            if (TapoCareTrialIntroduceDialog.this.f54712r) {
                TapoCareTrialIntroduceDialog.this.f54704e.setVisibility(TapoCareTrialIntroduceDialog.this.sd() != 8 ? 8 : 0);
                TapoCareTrialIntroduceDialog.this.f54713s = true;
            }
        }
    }

    class b implements g<DeviceCloudProductV2> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DeviceCloudProductV2 deviceCloudProductV2) throws Exception {
            if (TapoCareTrialIntroduceDialog.this.f54712r && TapoCareTrialIntroduceDialog.this.f54713s) {
                TapoCareTrialIntroduceDialog.this.f54704e.setVisibility(TapoCareTrialIntroduceDialog.this.sd() == 8 ? 0 : 8);
            }
        }
    }

    class c implements g<DeviceCloudProductV2> {
        c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(DeviceCloudProductV2 deviceCloudProductV2) throws Exception {
            TapoCareTrialIntroduceDialog.this.f54711q = deviceCloudProductV2;
        }
    }

    private String gd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? "" : "Tapo Care" : "Event Alerts" : "Activity Zones" : "Realtime Call";
    }

    private String jd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : "Tapo Care" : "Event Alerts" : "Activity Zones" : "Look Around" : "Realtime Call";
    }

    private String kd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : "Tapo Care" : "Intruders Beware" : "Activity Zones" : "Person Detection" : "Event Alerts";
    }

    private String pd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "" : "Tapo Care" : "Activity Zones" : "Person Detection" : "Smart Night Vision Mode" : "Full Color Sight At Night" : "Event Alerts";
    }

    private int qd(DeviceModel deviceModel) {
        return vv.c.J(deviceModel) ? R.mipmap.smart_camera_outlook_c100 : (!vv.c.K(deviceModel) && vv.c.M(deviceModel)) ? R.mipmap.smart_camera_outlook_c310 : R.mipmap.smart_camera_outlook_c200;
    }

    private List<TapoCareTrialIntroduceItemFragment> rd(DeviceModel deviceModel) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (vv.c.J(deviceModel)) {
            while (i11 < 4) {
                TapoCareTrialIntroduceItemFragment tapoCareTrialIntroduceItemFragment = new TapoCareTrialIntroduceItemFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle.putString("CAMERA_DEVICEIDMD5", this.f54710p);
                bundle.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, gd(i11));
                tapoCareTrialIntroduceItemFragment.setArguments(bundle);
                arrayList.add(tapoCareTrialIntroduceItemFragment);
                i11++;
            }
        } else if (vv.c.K(deviceModel)) {
            while (i11 < 5) {
                TapoCareTrialIntroduceItemFragment tapoCareTrialIntroduceItemFragment2 = new TapoCareTrialIntroduceItemFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle2.putString("CAMERA_DEVICEIDMD5", this.f54710p);
                bundle2.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, jd(i11));
                tapoCareTrialIntroduceItemFragment2.setArguments(bundle2);
                arrayList.add(tapoCareTrialIntroduceItemFragment2);
                i11++;
            }
        } else if (DeviceModel.CAMERA_C310 == deviceModel || DeviceModel.CAMERA_TC65 == deviceModel) {
            while (i11 < 5) {
                TapoCareTrialIntroduceItemFragment tapoCareTrialIntroduceItemFragment3 = new TapoCareTrialIntroduceItemFragment();
                Bundle bundle3 = new Bundle();
                bundle3.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle3.putString("CAMERA_DEVICEIDMD5", this.f54710p);
                bundle3.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, kd(i11));
                tapoCareTrialIntroduceItemFragment3.setArguments(bundle3);
                arrayList.add(tapoCareTrialIntroduceItemFragment3);
                i11++;
            }
        } else if (deviceModel == DeviceModel.CAMERA_C320WS) {
            while (i11 < 6) {
                TapoCareTrialIntroduceItemFragment tapoCareTrialIntroduceItemFragment4 = new TapoCareTrialIntroduceItemFragment();
                Bundle bundle4 = new Bundle();
                bundle4.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle4.putString("CAMERA_DEVICEIDMD5", this.f54710p);
                bundle4.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, pd(i11));
                tapoCareTrialIntroduceItemFragment4.setArguments(bundle4);
                arrayList.add(tapoCareTrialIntroduceItemFragment4);
                i11++;
            }
        } else {
            while (i11 < 5) {
                TapoCareTrialIntroduceItemFragment tapoCareTrialIntroduceItemFragment5 = new TapoCareTrialIntroduceItemFragment();
                Bundle bundle5 = new Bundle();
                bundle5.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle5.putString("CAMERA_DEVICEIDMD5", this.f54710p);
                bundle5.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, jd(i11));
                tapoCareTrialIntroduceItemFragment5.setArguments(bundle5);
                arrayList.add(tapoCareTrialIntroduceItemFragment5);
                i11++;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void td(int i11) {
        for (int i12 = 0; i12 < this.f54706g.getChildCount(); i12++) {
            this.f54706g.getChildAt(i12).setBackground(getContext().getDrawable(R.drawable.common_dot_grey));
        }
        this.f54706g.getChildAt(i11).setBackground(getContext().getDrawable(R.drawable.common_ring_blue));
    }

    private void ud(List<TapoCareTrialIntroduceItemFragment> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            ImageView imageView = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i11 == 0) {
                layoutParams.setMargins(0, 0, 8, 0);
            } else {
                layoutParams.setMargins(8, 0, 8, 0);
            }
            imageView.setBackground(getContext().getDrawable(R.drawable.common_dot_grey));
            this.f54706g.addView(imageView, layoutParams);
        }
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        DeviceModel deviceModel;
        setCancelable(false);
        TextView textView = (TextView) view.findViewById(R.id.exit_introduce);
        this.f54704e = textView;
        textView.setOnClickListener(this);
        this.f54705f = (ViewPager2) view.findViewById(R.id.function_view_pager);
        this.f54706g = (LinearLayout) view.findViewById(R.id.position_dot);
        this.f54708k = (LinearLayout) view.findViewById(R.id.function_introduce_parent);
        this.f54707i = (LinearLayout) view.findViewById(R.id.function_welcome_parent);
        Button button = (Button) view.findViewById(R.id.btn_go);
        this.f54709o = button;
        button.setOnClickListener(this);
        this.f54703d = (ImageView) view.findViewById(R.id.welcome_icon);
        Bundle arguments = getArguments();
        if (arguments != null) {
            deviceModel = (DeviceModel) arguments.getSerializable("CAMERA_CURRENT_MODEL");
            this.f54710p = arguments.getString("CAMERA_DEVICEIDMD5");
        } else {
            deviceModel = null;
        }
        List<TapoCareTrialIntroduceItemFragment> listRd = rd(deviceModel);
        if (!m.b0(this.f54710p)) {
            listRd.remove(listRd.size() - 1);
            this.f54712r = false;
        }
        this.f54703d.setImageResource(qd(deviceModel));
        ud(listRd);
        this.f54705f.setAdapter(new TapoCareTrialIntroduceVP2Adapter(getChildFragmentManager(), getLifecycle(), listRd));
        View childAt = this.f54705f.getChildAt(0);
        if (childAt != null && (childAt instanceof RecyclerView)) {
            childAt.setOverScrollMode(2);
        }
        this.f54705f.registerOnPageChangeCallback(new a(listRd));
    }

    @SuppressLint({"CheckResult"})
    public q<DeviceCloudProductV2> cd(String str) {
        return m.n(str, false).R0(jf0.a.c()).o0(bf0.a.a()).G(new c());
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_camera_tapo_care_trial_function_guide;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_exit /* 2131362434 */:
            case R.id.exit_introduce /* 2131363949 */:
                Pc();
                break;
            case R.id.btn_go /* 2131362449 */:
                this.f54707i.setVisibility(8);
                this.f54708k.setVisibility(0);
                break;
            case R.id.tv_start_trial_url /* 2131370015 */:
                TrialDialogActivity.gh(getActivity(), v.q(m.o(this.f54710p), m.r(this.f54710p)));
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"CheckResult"})
    public void onResume() {
        super.onResume();
        cd(this.f54710p).M0(new b());
    }

    public int sd() {
        DeviceCloudProductV2 deviceCloudProductV2 = this.f54711q;
        return (deviceCloudProductV2 != null && deviceCloudProductV2.getTrialQualified()) ? 0 : 8;
    }
}
