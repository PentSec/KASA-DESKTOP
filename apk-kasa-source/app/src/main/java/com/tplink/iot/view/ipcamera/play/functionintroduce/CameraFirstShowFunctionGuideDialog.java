package com.tplink.iot.view.ipcamera.play.functionintroduce;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.view.tapocare.TrialDialogActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.h;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.List;
import vv.c;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/tapocamera/play/cameraIntroduce")
public class CameraFirstShowFunctionGuideDialog extends BaseBottomSheetDialogFragment implements View.OnClickListener {
    public static final String I = "com.tplink.iot.view.ipcamera.play.functionintroduce.CameraFirstShowFunctionGuideDialog";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f52577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f52578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f52579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f52580g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f52581i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f52582k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ViewPager2 f52583o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LinearLayout f52584p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private LinearLayout f52585q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private LinearLayout f52586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Button f52587s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Button f52588v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f52589w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private b f52590x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private DeviceCloudProductV2 f52592z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f52591y = false;
    private boolean A = true;
    private boolean B = false;
    private final int H = 5;

    class a extends ViewPager2.OnPageChangeCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f52593a;

        a(List list) {
            this.f52593a = list;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            CameraFirstShowFunctionGuideDialog.this.de(i11 + 1);
            if (i11 != this.f52593a.size() - 1) {
                CameraFirstShowFunctionGuideDialog.this.f52578e.setVisibility(4);
                CameraFirstShowFunctionGuideDialog.this.f52579f.setVisibility(8);
                CameraFirstShowFunctionGuideDialog.this.B = false;
                return;
            }
            CameraFirstShowFunctionGuideDialog.this.f52578e.setVisibility(0);
            CameraFirstShowFunctionGuideDialog.this.f52580g.setVisibility(8);
            if (CameraFirstShowFunctionGuideDialog.this.A) {
                CameraFirstShowFunctionGuideDialog.this.f52579f.setVisibility(CameraFirstShowFunctionGuideDialog.this.Wd());
                CameraFirstShowFunctionGuideDialog.this.f52578e.setVisibility(CameraFirstShowFunctionGuideDialog.this.Wd() == 8 ? 0 : 8);
                CameraFirstShowFunctionGuideDialog.this.B = true;
                CameraFirstShowFunctionGuideDialog.this.f52580g.setVisibility(CameraFirstShowFunctionGuideDialog.this.Wd() == 8 ? 8 : 0);
            }
        }
    }

    public interface b {
        void onFinish();
    }

    private int Ad(DeviceModel deviceModel) {
        return c.J(deviceModel) ? R.mipmap.smart_camera_outlook_c100 : c.K(deviceModel) ? R.mipmap.smart_camera_outlook_c200 : c.L(deviceModel) ? R.mipmap.smart_camera_outlook_c225 : (c.M(deviceModel) || c.N(deviceModel)) ? R.mipmap.smart_camera_outlook_c310 : c.P(deviceModel) ? R.mipmap.smart_camera_outlook_c420 : c.O(deviceModel) ? R.mipmap.smart_camera_outlook_c400 : c.Q(deviceModel) ? R.mipmap.smart_camera_outlook_c500 : c.R(deviceModel) ? R.mipmap.smart_camera_outlook_c720 : c.S(deviceModel) ? R.mipmap.smart_camera_outlook_d230 : h.b(deviceModel) ? R.mipmap.smart_camera_outlook_kc110 : h.d(deviceModel) ? R.mipmap.smart_camera_outlook_kc120 : h.c(deviceModel) ? R.mipmap.smart_camera_outlook_kc110 : h.e(deviceModel) ? R.mipmap.smart_camera_outlook_kc200 : h.h(deviceModel) ? R.mipmap.smart_camera_outlook_kc420ws : h.f(deviceModel) ? R.mipmap.smart_camera_outlook_kc300 : h.g(deviceModel) ? R.mipmap.smart_camera_outlook_kc310 : h.i(deviceModel) ? R.mipmap.smart_camera_outlook_kd110 : R.mipmap.smart_camera_outlook_c200;
    }

    private List<CameraIntroduceVideoPlayItemFragment> Cd(DeviceModel deviceModel) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (c.J(deviceModel)) {
            while (i11 < 4) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, cd(i11));
                cameraIntroduceVideoPlayItemFragment.setArguments(bundle);
                arrayList.add(cameraIntroduceVideoPlayItemFragment);
                i11++;
            }
        } else if (c.K(deviceModel)) {
            while (i11 < 5) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment2 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle2.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle2.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, gd(i11));
                cameraIntroduceVideoPlayItemFragment2.setArguments(bundle2);
                arrayList.add(cameraIntroduceVideoPlayItemFragment2);
                i11++;
            }
        } else if (c.L(deviceModel)) {
            while (i11 < 5) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment3 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle3 = new Bundle();
                bundle3.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle3.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle3.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, jd(i11));
                cameraIntroduceVideoPlayItemFragment3.setArguments(bundle3);
                arrayList.add(cameraIntroduceVideoPlayItemFragment3);
                i11++;
            }
        } else if (DeviceModel.CAMERA_C310 == deviceModel || DeviceModel.CAMERA_TC65 == deviceModel) {
            while (i11 < 5) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment4 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle4 = new Bundle();
                bundle4.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle4.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle4.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, kd(i11));
                cameraIntroduceVideoPlayItemFragment4.setArguments(bundle4);
                arrayList.add(cameraIntroduceVideoPlayItemFragment4);
                i11++;
            }
        } else if (deviceModel == DeviceModel.CAMERA_C320WS) {
            while (i11 < 6) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment5 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle5 = new Bundle();
                bundle5.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle5.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle5.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, pd(i11));
                cameraIntroduceVideoPlayItemFragment5.setArguments(bundle5);
                arrayList.add(cameraIntroduceVideoPlayItemFragment5);
                i11++;
            }
        } else if (deviceModel == DeviceModel.CAMERA_C420) {
            while (i11 < 5) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment6 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle6 = new Bundle();
                bundle6.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle6.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle6.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, sd(i11));
                cameraIntroduceVideoPlayItemFragment6.setArguments(bundle6);
                arrayList.add(cameraIntroduceVideoPlayItemFragment6);
                i11++;
            }
        } else if (deviceModel == DeviceModel.CAMERA_C500) {
            while (i11 < 5) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment7 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle7 = new Bundle();
                bundle7.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle7.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle7.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, td(i11));
                cameraIntroduceVideoPlayItemFragment7.setArguments(bundle7);
                arrayList.add(cameraIntroduceVideoPlayItemFragment7);
                i11++;
            }
        } else if (deviceModel == DeviceModel.CAMERA_C720) {
            while (i11 < 5) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment8 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle8 = new Bundle();
                bundle8.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle8.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle8.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, ud(i11));
                cameraIntroduceVideoPlayItemFragment8.setArguments(bundle8);
                arrayList.add(cameraIntroduceVideoPlayItemFragment8);
                i11++;
            }
        } else if (deviceModel == DeviceModel.CAMERA_C400) {
            while (i11 < 4) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment9 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle9 = new Bundle();
                bundle9.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle9.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle9.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, rd(i11));
                cameraIntroduceVideoPlayItemFragment9.setArguments(bundle9);
                arrayList.add(cameraIntroduceVideoPlayItemFragment9);
                i11++;
            }
        } else if (deviceModel == DeviceModel.CAMERA_DOORBELL_D230) {
            while (i11 < 5) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment10 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle10 = new Bundle();
                bundle10.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle10.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle10.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, yd(i11));
                cameraIntroduceVideoPlayItemFragment10.setArguments(bundle10);
                arrayList.add(cameraIntroduceVideoPlayItemFragment10);
                i11++;
            }
        } else if (deviceModel == DeviceModel.CAMERA_C325WB) {
            while (i11 < 5) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment11 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle11 = new Bundle();
                bundle11.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle11.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle11.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, qd(i11));
                cameraIntroduceVideoPlayItemFragment11.setArguments(bundle11);
                arrayList.add(cameraIntroduceVideoPlayItemFragment11);
                i11++;
            }
        } else if (h.b(deviceModel) || h.d(deviceModel)) {
            while (i11 < 4) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment12 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle12 = new Bundle();
                bundle12.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle12.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle12.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, Dd(i11));
                cameraIntroduceVideoPlayItemFragment12.setArguments(bundle12);
                arrayList.add(cameraIntroduceVideoPlayItemFragment12);
                i11++;
            }
        } else if (h.c(deviceModel)) {
            while (i11 < 5) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment13 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle13 = new Bundle();
                bundle13.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle13.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle13.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, Ed(i11));
                cameraIntroduceVideoPlayItemFragment13.setArguments(bundle13);
                arrayList.add(cameraIntroduceVideoPlayItemFragment13);
                i11++;
            }
        } else if (h.e(deviceModel) || h.h(deviceModel)) {
            while (i11 < 5) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment14 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle14 = new Bundle();
                bundle14.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle14.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle14.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, Gd(i11));
                cameraIntroduceVideoPlayItemFragment14.setArguments(bundle14);
                arrayList.add(cameraIntroduceVideoPlayItemFragment14);
                i11++;
            }
        } else if (h.f(deviceModel)) {
            while (i11 < 6) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment15 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle15 = new Bundle();
                bundle15.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle15.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle15.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, Ld(i11));
                cameraIntroduceVideoPlayItemFragment15.setArguments(bundle15);
                arrayList.add(cameraIntroduceVideoPlayItemFragment15);
                i11++;
            }
        } else if (h.g(deviceModel)) {
            while (i11 < 5) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment16 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle16 = new Bundle();
                bundle16.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle16.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle16.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, Od(i11));
                cameraIntroduceVideoPlayItemFragment16.setArguments(bundle16);
                arrayList.add(cameraIntroduceVideoPlayItemFragment16);
                i11++;
            }
        } else if (h.i(deviceModel)) {
            while (i11 < 3) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment17 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle17 = new Bundle();
                bundle17.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle17.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle17.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, Sd(i11));
                cameraIntroduceVideoPlayItemFragment17.setArguments(bundle17);
                arrayList.add(cameraIntroduceVideoPlayItemFragment17);
                i11++;
            }
        } else {
            while (i11 < 5) {
                CameraIntroduceVideoPlayItemFragment cameraIntroduceVideoPlayItemFragment18 = new CameraIntroduceVideoPlayItemFragment();
                Bundle bundle18 = new Bundle();
                bundle18.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
                bundle18.putString("CAMERA_DEVICEIDMD5", this.f52589w);
                bundle18.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, gd(i11));
                cameraIntroduceVideoPlayItemFragment18.setArguments(bundle18);
                arrayList.add(cameraIntroduceVideoPlayItemFragment18);
                i11++;
            }
        }
        return arrayList;
    }

    private String Dd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? "" : "Tapo Care" : "Event Alerts" : "Activity Zones" : "Realtime Call";
    }

    private String Ed(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : "Tapo Care" : "Event Alerts" : "Activity Zones" : "Look Around" : "Realtime Call";
    }

    private String Gd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : "Tapo Care" : "Intruders Beware" : "Activity Zones" : "Person Detection" : "Event Alerts";
    }

    private String Ld(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "" : "Tapo Care" : "Intruders Beware" : "Scare Away" : "Activity Zones" : "Maximize Battery Life" : "Realtime Call";
    }

    private String Od(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : "Tapo Care" : "Intruders Beware" : "Activity Zones" : "Maximize Battery Life" : "Realtime Call";
    }

    private String Sd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? "" : "Tapo Care" : "Do not disturb" : "Quick Response";
    }

    private String cd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? "" : "Tapo Care" : "Event Alerts" : "Activity Zones" : "Realtime Call";
    }

    public static CameraFirstShowFunctionGuideDialog ce(DeviceModel deviceModel, String str, b bVar) {
        CameraFirstShowFunctionGuideDialog cameraFirstShowFunctionGuideDialog = new CameraFirstShowFunctionGuideDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("CAMERA_CURRENT_MODEL", deviceModel);
        bundle.putString("CAMERA_DEVICEIDMD5", str);
        cameraFirstShowFunctionGuideDialog.setArguments(bundle);
        cameraFirstShowFunctionGuideDialog.je(bVar);
        return cameraFirstShowFunctionGuideDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de(int i11) {
        for (int i12 = 0; i12 < this.f52584p.getChildCount(); i12++) {
            this.f52584p.getChildAt(i12).setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.common_dot_grey));
        }
        this.f52584p.getChildAt(i11).setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.common_ring_blue));
    }

    private void fe(List<CameraIntroduceVideoPlayItemFragment> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            ImageView imageView = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i11 == 0) {
                layoutParams.setMargins(0, 0, 8, 0);
            } else {
                layoutParams.setMargins(8, 0, 8, 0);
            }
            imageView.setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.common_dot_grey));
            this.f52584p.addView(imageView, layoutParams);
        }
    }

    private String gd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : "Tapo Care" : "Event Alerts" : "Activity Zones" : "Look Around" : "Realtime Call";
    }

    private String jd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : "Tapo Care" : "Smart Motion Tracking" : "Smart AI Detection" : "Look Around" : "High Resolution";
    }

    private String kd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : "Tapo Care" : "Intruders Beware" : "Activity Zones" : "Person Detection" : "Event Alerts";
    }

    private String pd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "" : "Tapo Care" : "Activity Zones" : "Person Detection" : "Smart Night Vision Mode" : "Full Color Sight At Night" : "Event Alerts";
    }

    private String qd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : "Tapo Care" : "Customizable Sound And Light Alarm" : "Customizable AI Detection" : "Spotlights at Night" : "High Resolution";
    }

    private String rd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? "" : "Tapo Care" : "Power Saving Mode" : "Customizable AI Detection" : "High Resolution";
    }

    private String sd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : "Tapo Care" : "Power Saving Mode" : "Smart Night Vision Mode" : "Customizable AI Detection" : "High Resolution";
    }

    private String td(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : "Tapo Care" : "Realtime Call" : "Customizable Sound And Light Alarm" : "Person Detection" : "Visual Coverage with Motion Tracking";
    }

    private String ud(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? "" : "Smart AI Detection" : "Full Color" : "Motion Activated" : "Ultra Bright";
    }

    private String yd(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "" : "Tapo Care" : "Power Saving Mode" : "Full Color Sight At Night" : "Customizable AI Detection" : "High Resolution";
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        DeviceModel deviceModel;
        setCancelable(false);
        TextView textView = (TextView) view.findViewById(R.id.exit_introduce);
        this.f52578e = textView;
        textView.setOnClickListener(this);
        view.findViewById(R.id.tv_dialog_quit).setOnClickListener(this);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_start_trial_url);
        this.f52579f = textView2;
        textView2.setText(String.format(getActivity().getString(R.string.tapo_care_cloud_stroage_trial_bt_V2), "30"));
        this.f52579f.setOnClickListener(this);
        TextView textView3 = (TextView) view.findViewById(R.id.btn_exit);
        this.f52580g = textView3;
        textView3.setOnClickListener(this);
        this.f52580g.getPaint().setFlags(8);
        this.f52583o = (ViewPager2) view.findViewById(R.id.function_view_pager);
        this.f52584p = (LinearLayout) view.findViewById(R.id.position_dot);
        this.f52586r = (LinearLayout) view.findViewById(R.id.function_introduce_parent);
        this.f52585q = (LinearLayout) view.findViewById(R.id.function_welcome_parent);
        this.f52587s = (Button) view.findViewById(R.id.btn_go);
        this.f52588v = (Button) view.findViewById(R.id.btn_go_icon);
        this.f52587s.setOnClickListener(this);
        this.f52588v.setOnClickListener(this);
        this.f52577d = (ImageView) view.findViewById(R.id.welcome_icon);
        this.f52581i = (TextView) view.findViewById(R.id.welcome_hi_text);
        this.f52582k = (TextView) view.findViewById(R.id.welcome_introduce_text);
        Bundle arguments = getArguments();
        if (arguments != null) {
            deviceModel = (DeviceModel) arguments.getSerializable("CAMERA_CURRENT_MODEL");
            String string = arguments.getString("CAMERA_DEVICEIDMD5");
            this.f52589w = string;
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(string);
            if (baseALIoTDeviceW0 != null) {
                boolean zIsKasaCamera = baseALIoTDeviceW0.isKasaCamera();
                this.f52591y = zIsKasaCamera;
                if (zIsKasaCamera) {
                    this.f52587s.setVisibility(8);
                    this.f52588v.setVisibility(0);
                    this.f52580g.setText(R.string.action_exit);
                    this.f52578e.setText(R.string.action_exit);
                } else {
                    this.f52581i.setText(R.string.camera_welcome);
                    this.f52582k.setText(R.string.camera_welcome_words);
                }
            }
        } else {
            deviceModel = null;
        }
        List<CameraIntroduceVideoPlayItemFragment> listCd = Cd(deviceModel);
        listCd.remove(listCd.size() - 1);
        this.A = false;
        this.f52577d.setImageResource(Ad(deviceModel));
        fe(listCd);
        this.f52583o.setAdapter(new CameraIntroduceVideoPlayPager2Adapter(getChildFragmentManager(), getLifecycle(), listCd));
        View childAt = this.f52583o.getChildAt(0);
        if (childAt != null && (childAt instanceof RecyclerView)) {
            childAt.setOverScrollMode(2);
        }
        this.f52583o.registerOnPageChangeCallback(new a(listCd));
    }

    public int Wd() {
        DeviceCloudProductV2 deviceCloudProductV2 = this.f52592z;
        return (deviceCloudProductV2 != null && deviceCloudProductV2.getTrialQualified()) ? 0 : 8;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_camera_first_show_function_guide_sheet;
    }

    public void je(b bVar) {
        this.f52590x = bVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_exit /* 2131362434 */:
            case R.id.exit_introduce /* 2131363949 */:
            case R.id.tv_dialog_quit /* 2131369196 */:
                Pc();
                b bVar = this.f52590x;
                if (bVar != null) {
                    bVar.onFinish();
                }
                break;
            case R.id.btn_go /* 2131362449 */:
            case R.id.btn_go_icon /* 2131362451 */:
                this.f52585q.setVisibility(8);
                this.f52586r.setVisibility(0);
                break;
            case R.id.tv_start_trial_url /* 2131370015 */:
                TrialDialogActivity.gh(getActivity(), v.q(m.x(this.f52589w), m.y(this.f52589w)));
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"CheckResult"})
    public void onResume() {
        super.onResume();
    }
}
