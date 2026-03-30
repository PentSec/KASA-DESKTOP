package com.tplink.iot.view.quicksetup.camera.installguide.pages;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.databinding.FragmentCameraInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kx.CameraInstallGuideViewData;

/* JADX INFO: compiled from: CameraInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/installguide/pages/CameraMountToTheWallFragment;", "Lcom/tplink/iot/view/quicksetup/camera/installguide/pages/CameraInstallGuideCommonFragment;", "Lpf0/j;", "initView", "jd", "Lkx/a;", "td", "()Lkx/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraMountToTheWallFragment extends CameraInstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56137q = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(CameraMountToTheWallFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        g0.f(this$0.requireActivity(), "saLrhG94Fmg");
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56137q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(gd().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String());
        if (!vv.c.K(deviceModelFromValue)) {
            ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31740x.setVisibility(8);
        }
        boolean zJ = vv.c.J(deviceModelFromValue);
        int i11 = R.id.iv_content;
        int i12 = 1;
        if (zJ || vv.c.K(deviceModelFromValue)) {
            while (i12 < 5) {
                View viewInflate = View.inflate(requireContext(), R.layout.fragment_camera_v2_install_guide_item_layout, null);
                TextView textView = (TextView) viewInflate.findViewById(R.id.install_guide_page_no);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_content);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_content);
                textView.setText("" + i12);
                textView2.setText(gd().U(i12, deviceModelFromValue));
                imageView.setImageResource(gd().T(i12, deviceModelFromValue));
                ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate);
                i12++;
            }
            return;
        }
        if (vv.c.M(deviceModelFromValue) || vv.c.N(deviceModelFromValue)) {
            while (i12 < 4) {
                View viewInflate2 = View.inflate(requireContext(), R.layout.fragment_camera_v2_install_guide_item_layout, null);
                TextView textView3 = (TextView) viewInflate2.findViewById(R.id.install_guide_page_no);
                TextView textView4 = (TextView) viewInflate2.findViewById(R.id.tv_content);
                ImageView imageView2 = (ImageView) viewInflate2.findViewById(R.id.iv_content);
                textView3.setText("" + i12);
                textView4.setText(gd().U(i12, deviceModelFromValue));
                imageView2.setImageResource(gd().T(i12, deviceModelFromValue));
                ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate2);
                i12++;
            }
            View viewInflate3 = View.inflate(requireContext(), R.layout.fragment_camera_v2_install_guide_waterproof_layout, null);
            TextView textView5 = (TextView) viewInflate3.findViewById(R.id.camera_install_watch_video);
            textView5.getPaint().setFlags(8);
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.pages.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CameraMountToTheWallFragment.Ad(this.f56145a, view);
                }
            });
            ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate3);
            return;
        }
        if (vv.c.Q(deviceModelFromValue)) {
            int mC500MountOption = gd().getMC500MountOption();
            int i13 = R.layout.fragment_camera_install_guide_item_layout;
            if (mC500MountOption == 1) {
                ((FragmentCameraInstallGuideCommonBinding) getMBinding()).B.setText(R.string.camera_before_install_ways_select_next);
                while (i12 < 4) {
                    View viewInflate4 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_item_layout, null);
                    TextView textView6 = (TextView) viewInflate4.findViewById(R.id.install_guide_page_no);
                    TextView textView7 = (TextView) viewInflate4.findViewById(R.id.tv_title);
                    TextView textView8 = (TextView) viewInflate4.findViewById(R.id.tv_content);
                    ImageView imageView3 = (ImageView) viewInflate4.findViewById(R.id.iv_content);
                    textView6.setText("" + i12);
                    textView7.setText(gd().J(i12));
                    textView8.setText(gd().I(i12));
                    imageView3.setImageResource(gd().H(i12));
                    ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate4);
                    i12++;
                }
                View viewInflate5 = View.inflate(requireContext(), R.layout.fragment_camera_v2_c500_install_guide_connect_power_layout, null);
                TextView textView9 = (TextView) viewInflate5.findViewById(R.id.install_guide_page_no);
                TextView textView10 = (TextView) viewInflate5.findViewById(R.id.tv_title);
                TextView textView11 = (TextView) viewInflate5.findViewById(R.id.tv_content);
                textView9.setText("4");
                textView10.setText(requireContext().getString(R.string.c500_connect_to_power));
                textView11.setText(requireContext().getString(R.string.c500_connect_to_power_hint));
                ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate5);
            } else if (mC500MountOption != 2) {
                int i14 = 3;
                if (mC500MountOption == 3) {
                    ((FragmentCameraInstallGuideCommonBinding) getMBinding()).B.setText(R.string.c500_mounting_option_2);
                    while (i12 < i14) {
                        View viewInflate6 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_item_layout, null);
                        TextView textView12 = (TextView) viewInflate6.findViewById(R.id.install_guide_page_no);
                        TextView textView13 = (TextView) viewInflate6.findViewById(R.id.tv_title);
                        TextView textView14 = (TextView) viewInflate6.findViewById(R.id.tv_content);
                        ImageView imageView4 = (ImageView) viewInflate6.findViewById(i11);
                        textView12.setText("" + i12);
                        textView13.setText(gd().G(i12));
                        textView14.setText(gd().F(i12));
                        imageView4.setImageResource(gd().E(i12));
                        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate6);
                        i12++;
                        i14 = 3;
                        i11 = R.id.iv_content;
                    }
                    View viewInflate7 = View.inflate(requireContext(), R.layout.fragment_camera_v2_c500_install_guide_connect_power_layout, null);
                    TextView textView15 = (TextView) viewInflate7.findViewById(R.id.install_guide_page_no);
                    TextView textView16 = (TextView) viewInflate7.findViewById(R.id.tv_title);
                    TextView textView17 = (TextView) viewInflate7.findViewById(R.id.tv_content);
                    textView15.setText(ExifInterface.GPS_MEASUREMENT_3D);
                    textView16.setText(requireContext().getString(R.string.c500_connect_to_power));
                    textView17.setText(requireContext().getString(R.string.c500_connect_to_power_hint));
                    ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate7);
                }
            } else {
                ((FragmentCameraInstallGuideCommonBinding) getMBinding()).B.setText(R.string.c500_mounting_option_3);
                for (int i15 = 4; i12 < i15; i15 = 4) {
                    View viewInflate8 = View.inflate(getContext(), i13, null);
                    TextView textView18 = (TextView) viewInflate8.findViewById(R.id.install_guide_page_no);
                    TextView textView19 = (TextView) viewInflate8.findViewById(R.id.tv_title);
                    TextView textView20 = (TextView) viewInflate8.findViewById(R.id.tv_content);
                    ImageView imageView5 = (ImageView) viewInflate8.findViewById(R.id.iv_content);
                    textView18.setText("" + i12);
                    textView19.setText(gd().D(i12));
                    textView20.setText(gd().C(i12));
                    imageView5.setImageResource(gd().B(i12));
                    ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate8);
                    i12++;
                    i13 = R.layout.fragment_camera_install_guide_item_layout;
                }
                View viewInflate9 = View.inflate(requireContext(), R.layout.fragment_camera_v2_c500_install_guide_connect_power_layout, null);
                TextView textView21 = (TextView) viewInflate9.findViewById(R.id.install_guide_page_no);
                TextView textView22 = (TextView) viewInflate9.findViewById(R.id.tv_title);
                TextView textView23 = (TextView) viewInflate9.findViewById(R.id.tv_content);
                textView21.setText("4");
                textView22.setText(requireContext().getString(R.string.c500_connect_to_power));
                textView23.setText(requireContext().getString(R.string.c500_connect_to_power_hint));
                ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate9);
            }
        }
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment
    public void jd() {
        BasePageFragment.Vc(this, CameraPreviewFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment
    /* JADX INFO: renamed from: td */
    protected CameraInstallGuideViewData getMViewData() {
        return new CameraInstallGuideViewData(R.string.camera_install_mount_to_the_wall, Integer.valueOf(R.string.camera_install_c210_pre_note), null, R.string.camera_preview_title, null, null, 52, null);
    }
}
