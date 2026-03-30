package com.tplink.iot.view.quicksetup.camera.c720installguide.pages;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.databinding.FragmentCameraInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.iot.view.quicksetup.camera.c720installguide.viewmodel.CameraC720InstallGuideViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import jx.CameraC720InstallGuideViewData;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraC720InstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720InstallGuideFragment;", "Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720InstallGuideCommonFragment;", "Lpf0/j;", "initView", "pd", "Ljx/a;", "yd", "()Ljx/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraC720InstallGuideFragment extends CameraC720InstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56095q = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56095q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        int i11;
        int i12;
        super.initView();
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).B.setText(gd().getMHangUpOrHoisting() ? R.string.camera_before_install_ways_select_next : R.string.camera_before_install_ways_select_third);
        boolean mHasLinesBox = gd().getMHasLinesBox();
        int i13 = R.id.iv_content;
        ViewGroup viewGroup = null;
        if (!mHasLinesBox) {
            View viewInflate = View.inflate(getContext(), R.layout.fragment_camera_install_guide_equipment_item_layout, null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.install_guide_page_title);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_content);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_equipment);
            textView.setText(requireContext().getString(R.string.camera_before_install_mount_no_line_box_title_bracket));
            textView2.setText(requireContext().getString(R.string.camera_before_install_mount_no_line_box_content_1));
            imageView.setImageResource(R.mipmap.c720_equipment_no_line_box_1);
            ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate);
            if (gd().getMHangUpOrHoisting()) {
                for (int i14 = 1; i14 < 6; i14++) {
                    View viewInflate2 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_item_layout, null);
                    TextView textView3 = (TextView) viewInflate2.findViewById(R.id.install_guide_page_no);
                    TextView textView4 = (TextView) viewInflate2.findViewById(R.id.tv_title);
                    TextView textView5 = (TextView) viewInflate2.findViewById(R.id.tv_content);
                    ImageView imageView2 = (ImageView) viewInflate2.findViewById(R.id.iv_content);
                    textView3.setText("" + i14);
                    textView4.setVisibility(8);
                    CameraC720InstallGuideViewModel cameraC720InstallGuideViewModelGd = gd();
                    FragmentActivity fragmentActivityRequireActivity = requireActivity();
                    kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
                    textView5.setText(cameraC720InstallGuideViewModelGd.v(i14, fragmentActivityRequireActivity));
                    imageView2.setImageResource(gd().A(i14));
                    ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate2);
                }
                View viewInflate3 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_equipment_item_layout, null);
                TextView textView6 = (TextView) viewInflate3.findViewById(R.id.install_guide_page_title);
                TextView textView7 = (TextView) viewInflate3.findViewById(R.id.tv_content);
                ImageView imageView3 = (ImageView) viewInflate3.findViewById(R.id.iv_equipment);
                textView6.setText(requireContext().getString(R.string.c500_install_camera));
                textView7.setText(requireContext().getString(R.string.camera_before_install_mount_has_line_box_content_2));
                imageView3.setImageResource(R.mipmap.c720_equipment_has_line_box_2);
                ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate3);
                for (int i15 = 6; i15 < 9; i15++) {
                    View viewInflate4 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_item_layout, null);
                    TextView textView8 = (TextView) viewInflate4.findViewById(R.id.install_guide_page_no);
                    TextView textView9 = (TextView) viewInflate4.findViewById(R.id.tv_title);
                    TextView textView10 = (TextView) viewInflate4.findViewById(R.id.tv_content);
                    ImageView imageView4 = (ImageView) viewInflate4.findViewById(R.id.iv_content);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("");
                    sb2.append(i15 - 5);
                    textView8.setText(sb2.toString());
                    textView9.setVisibility(8);
                    CameraC720InstallGuideViewModel cameraC720InstallGuideViewModelGd2 = gd();
                    FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                    kotlin.jvm.internal.j.g(fragmentActivityRequireActivity2, "requireActivity()");
                    textView10.setText(cameraC720InstallGuideViewModelGd2.v(i15, fragmentActivityRequireActivity2));
                    imageView4.setImageResource(gd().A(i15));
                    ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate4);
                }
                return;
            }
            for (int i16 = 1; i16 < 6; i16++) {
                View viewInflate5 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_item_layout, null);
                TextView textView11 = (TextView) viewInflate5.findViewById(R.id.install_guide_page_no);
                TextView textView12 = (TextView) viewInflate5.findViewById(R.id.tv_title);
                TextView textView13 = (TextView) viewInflate5.findViewById(R.id.tv_content);
                ImageView imageView5 = (ImageView) viewInflate5.findViewById(R.id.iv_content);
                textView11.setText("" + i16);
                textView12.setVisibility(8);
                CameraC720InstallGuideViewModel cameraC720InstallGuideViewModelGd3 = gd();
                FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                kotlin.jvm.internal.j.g(fragmentActivityRequireActivity3, "requireActivity()");
                textView13.setText(cameraC720InstallGuideViewModelGd3.w(i16, fragmentActivityRequireActivity3));
                imageView5.setImageResource(gd().B(i16));
                ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate5);
            }
            View viewInflate6 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_equipment_item_layout, null);
            TextView textView14 = (TextView) viewInflate6.findViewById(R.id.install_guide_page_title);
            TextView textView15 = (TextView) viewInflate6.findViewById(R.id.tv_content);
            ImageView imageView6 = (ImageView) viewInflate6.findViewById(R.id.iv_equipment);
            textView14.setText(requireContext().getString(R.string.c500_install_camera));
            textView15.setText(requireContext().getString(R.string.camera_before_install_mount_has_line_box_content_2));
            imageView6.setImageResource(R.mipmap.c720_equipment_has_line_box_2);
            ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate6);
            int i17 = 6;
            while (i17 < 8) {
                View viewInflate7 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_item_layout, viewGroup);
                TextView textView16 = (TextView) viewInflate7.findViewById(R.id.install_guide_page_no);
                TextView textView17 = (TextView) viewInflate7.findViewById(R.id.tv_title);
                TextView textView18 = (TextView) viewInflate7.findViewById(R.id.tv_content);
                ImageView imageView7 = (ImageView) viewInflate7.findViewById(R.id.iv_content);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("");
                sb3.append(i17 - 5);
                textView16.setText(sb3.toString());
                textView17.setVisibility(8);
                CameraC720InstallGuideViewModel cameraC720InstallGuideViewModelGd4 = gd();
                FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
                kotlin.jvm.internal.j.g(fragmentActivityRequireActivity4, "requireActivity()");
                textView18.setText(cameraC720InstallGuideViewModelGd4.w(i17, fragmentActivityRequireActivity4));
                imageView7.setImageResource(gd().B(i17));
                ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate7);
                i17++;
                viewGroup = null;
            }
            return;
        }
        View viewInflate8 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_equipment_item_layout, null);
        TextView textView19 = (TextView) viewInflate8.findViewById(R.id.install_guide_page_title);
        TextView textView20 = (TextView) viewInflate8.findViewById(R.id.tv_content);
        ImageView imageView8 = (ImageView) viewInflate8.findViewById(R.id.iv_equipment);
        textView19.setText(requireContext().getString(R.string.camera_before_install_mount_has_line_box_title_bracket));
        textView20.setText(requireContext().getString(R.string.camera_before_install_mount_has_line_box_content_1));
        imageView8.setImageResource(R.mipmap.c720_equipment_has_line_box_1);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate8);
        if (!gd().getMHangUpOrHoisting()) {
            int i18 = 1;
            while (true) {
                if (i18 >= 3) {
                    break;
                }
                View viewInflate9 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_item_layout, null);
                TextView textView21 = (TextView) viewInflate9.findViewById(R.id.install_guide_page_no);
                TextView textView22 = (TextView) viewInflate9.findViewById(R.id.tv_title);
                TextView textView23 = (TextView) viewInflate9.findViewById(R.id.tv_content);
                ImageView imageView9 = (ImageView) viewInflate9.findViewById(R.id.iv_content);
                textView21.setText("" + i18);
                textView22.setVisibility(8);
                CameraC720InstallGuideViewModel cameraC720InstallGuideViewModelGd5 = gd();
                FragmentActivity fragmentActivityRequireActivity5 = requireActivity();
                kotlin.jvm.internal.j.g(fragmentActivityRequireActivity5, "requireActivity()");
                textView23.setText(cameraC720InstallGuideViewModelGd5.u(i18, fragmentActivityRequireActivity5));
                imageView9.setImageResource(gd().z(i18));
                ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate9);
                i18++;
            }
            View viewInflate10 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_equipment_item_layout, null);
            TextView textView24 = (TextView) viewInflate10.findViewById(R.id.install_guide_page_title);
            TextView textView25 = (TextView) viewInflate10.findViewById(R.id.tv_content);
            ImageView imageView10 = (ImageView) viewInflate10.findViewById(R.id.iv_equipment);
            textView24.setText(requireContext().getString(R.string.c500_install_camera));
            textView25.setText(requireContext().getString(R.string.camera_before_install_mount_has_line_box_content_2));
            imageView10.setImageResource(R.mipmap.c720_equipment_has_line_box_2);
            ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate10);
            for (i11 = 3; i11 < 5; i11++) {
                View viewInflate11 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_item_layout, null);
                TextView textView26 = (TextView) viewInflate11.findViewById(R.id.install_guide_page_no);
                TextView textView27 = (TextView) viewInflate11.findViewById(R.id.tv_title);
                TextView textView28 = (TextView) viewInflate11.findViewById(R.id.tv_content);
                ImageView imageView11 = (ImageView) viewInflate11.findViewById(R.id.iv_content);
                StringBuilder sb4 = new StringBuilder();
                sb4.append("");
                sb4.append(i11 - 2);
                textView26.setText(sb4.toString());
                textView27.setVisibility(8);
                CameraC720InstallGuideViewModel cameraC720InstallGuideViewModelGd6 = gd();
                FragmentActivity fragmentActivityRequireActivity6 = requireActivity();
                kotlin.jvm.internal.j.g(fragmentActivityRequireActivity6, "requireActivity()");
                textView28.setText(cameraC720InstallGuideViewModelGd6.u(i11, fragmentActivityRequireActivity6));
                imageView11.setImageResource(gd().z(i11));
                ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate11);
            }
            return;
        }
        int i19 = 1;
        while (true) {
            if (i19 >= 4) {
                break;
            }
            View viewInflate12 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_item_layout, null);
            TextView textView29 = (TextView) viewInflate12.findViewById(R.id.install_guide_page_no);
            TextView textView30 = (TextView) viewInflate12.findViewById(R.id.tv_title);
            TextView textView31 = (TextView) viewInflate12.findViewById(R.id.tv_content);
            ImageView imageView12 = (ImageView) viewInflate12.findViewById(i13);
            textView29.setText("" + i19);
            textView30.setVisibility(8);
            CameraC720InstallGuideViewModel cameraC720InstallGuideViewModelGd7 = gd();
            FragmentActivity fragmentActivityRequireActivity7 = requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity7, "requireActivity()");
            textView31.setText(cameraC720InstallGuideViewModelGd7.t(i19, fragmentActivityRequireActivity7));
            imageView12.setImageResource(gd().y(i19));
            ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate12);
            i19++;
            i13 = R.id.iv_content;
        }
        View viewInflate13 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_equipment_item_layout, null);
        TextView textView32 = (TextView) viewInflate13.findViewById(R.id.install_guide_page_title);
        TextView textView33 = (TextView) viewInflate13.findViewById(R.id.tv_content);
        ImageView imageView13 = (ImageView) viewInflate13.findViewById(R.id.iv_equipment);
        textView32.setText(requireContext().getString(R.string.c500_install_camera));
        textView33.setText(requireContext().getString(R.string.camera_before_install_mount_has_line_box_content_2));
        imageView13.setImageResource(R.mipmap.c720_equipment_has_line_box_2);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate13);
        for (i12 = 4; i12 < 6; i12++) {
            View viewInflate14 = View.inflate(getContext(), R.layout.fragment_camera_install_guide_item_layout, null);
            TextView textView34 = (TextView) viewInflate14.findViewById(R.id.install_guide_page_no);
            TextView textView35 = (TextView) viewInflate14.findViewById(R.id.tv_title);
            TextView textView36 = (TextView) viewInflate14.findViewById(R.id.tv_content);
            ImageView imageView14 = (ImageView) viewInflate14.findViewById(R.id.iv_content);
            StringBuilder sb5 = new StringBuilder();
            sb5.append("");
            sb5.append(i12 - 3);
            textView34.setText(sb5.toString());
            textView35.setVisibility(8);
            CameraC720InstallGuideViewModel cameraC720InstallGuideViewModelGd8 = gd();
            FragmentActivity fragmentActivityRequireActivity8 = requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity8, "requireActivity()");
            textView36.setText(cameraC720InstallGuideViewModelGd8.t(i12, fragmentActivityRequireActivity8));
            imageView14.setImageResource(gd().y(i12));
            ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate14);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    public void pd() {
        BasePageFragment.Vc(this, CameraC720PowerOnFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    /* JADX INFO: renamed from: yd */
    protected CameraC720InstallGuideViewData getMViewData() {
        return new CameraC720InstallGuideViewData(R.string.camera_before_install_ways_select_next, null, null, 0, null, null, 62, null);
    }
}
