package com.tplink.iot.view.ipcamera.play.functionintroduce.singlefunctionintroduce;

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
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSingleFunctionGuideDialog extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f52604r = "com.tplink.iot.view.ipcamera.play.functionintroduce.singlefunctionintroduce.CameraSingleFunctionGuideDialog";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f52605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f52606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f52607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ViewPager2 f52608g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f52609i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LinearLayout f52610k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LinearLayout f52611o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Button f52612p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f52613q;

    class a extends ViewPager2.OnPageChangeCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f52614a;

        a(List list) {
            this.f52614a = list;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            CameraSingleFunctionGuideDialog.this.cd(i11 + 1);
            if (i11 == this.f52614a.size() - 1) {
                CameraSingleFunctionGuideDialog.this.f52606e.setVisibility(0);
            } else {
                CameraSingleFunctionGuideDialog.this.f52606e.setVisibility(4);
                CameraSingleFunctionGuideDialog.this.f52607f.setVisibility(8);
            }
        }
    }

    public interface b {
    }

    private String Wc(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? "" : "PAGE_AUTO_MODE" : "PAGE_DAY_MODE" : "PAGE_NIGHT_MODE" : "PAGE_SWITCH_DAY_NIGHT_MODE";
    }

    private List<CameraSingleFunctionIntroduceItemFragment> Yc(String str) {
        ArrayList arrayList = new ArrayList();
        if ("C420_DAY_NIGHT_MODE".equals(str)) {
            for (int i11 = 0; i11 < 4; i11++) {
                CameraSingleFunctionIntroduceItemFragment cameraSingleFunctionIntroduceItemFragment = new CameraSingleFunctionIntroduceItemFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable("CAMERA_CURRENT_FUNCTION", str);
                bundle.putString("CAMERA_DEVICEIDMD5", this.f52613q);
                bundle.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, Wc(i11));
                cameraSingleFunctionIntroduceItemFragment.setArguments(bundle);
                arrayList.add(cameraSingleFunctionIntroduceItemFragment);
            }
        }
        return arrayList;
    }

    public static CameraSingleFunctionGuideDialog Zc(String str, String str2, b bVar) {
        CameraSingleFunctionGuideDialog cameraSingleFunctionGuideDialog = new CameraSingleFunctionGuideDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("CAMERA_CURRENT_FUNCTION", str);
        bundle.putString("CAMERA_DEVICEIDMD5", str2);
        cameraSingleFunctionGuideDialog.setArguments(bundle);
        cameraSingleFunctionGuideDialog.jd(bVar);
        return cameraSingleFunctionGuideDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cd(int i11) {
        for (int i12 = 0; i12 < this.f52609i.getChildCount(); i12++) {
            this.f52609i.getChildAt(i12).setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.common_dot_grey));
        }
        this.f52609i.getChildAt(i11).setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.common_ring_blue));
    }

    private void gd(List<CameraSingleFunctionIntroduceItemFragment> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            ImageView imageView = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i11 == 0) {
                layoutParams.setMargins(0, 0, 8, 0);
            } else {
                layoutParams.setMargins(8, 0, 8, 0);
            }
            imageView.setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.common_dot_grey));
            this.f52609i.addView(imageView, layoutParams);
        }
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        String str;
        setCancelable(false);
        TextView textView = (TextView) view.findViewById(R.id.exit_introduce);
        this.f52606e = textView;
        textView.setOnClickListener(this);
        view.findViewById(R.id.tv_dialog_quit).setOnClickListener(this);
        TextView textView2 = (TextView) view.findViewById(R.id.btn_exit);
        this.f52607f = textView2;
        textView2.setOnClickListener(this);
        this.f52607f.getPaint().setFlags(8);
        this.f52608g = (ViewPager2) view.findViewById(R.id.function_view_pager);
        this.f52609i = (LinearLayout) view.findViewById(R.id.position_dot);
        this.f52611o = (LinearLayout) view.findViewById(R.id.function_introduce_parent);
        this.f52610k = (LinearLayout) view.findViewById(R.id.function_welcome_parent);
        Button button = (Button) view.findViewById(R.id.btn_go);
        this.f52612p = button;
        button.setOnClickListener(this);
        this.f52605d = (ImageView) view.findViewById(R.id.welcome_icon);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = (String) arguments.getSerializable("CAMERA_CURRENT_FUNCTION");
            this.f52613q = arguments.getString("CAMERA_DEVICEIDMD5");
        } else {
            str = null;
        }
        List<CameraSingleFunctionIntroduceItemFragment> listYc = Yc(str);
        gd(listYc);
        this.f52608g.setAdapter(new CameraSingleFunctionIntroducePager2Adapter(getChildFragmentManager(), getLifecycle(), listYc));
        View childAt = this.f52608g.getChildAt(0);
        if (childAt != null && (childAt instanceof RecyclerView)) {
            childAt.setOverScrollMode(2);
        }
        this.f52608g.registerOnPageChangeCallback(new a(listYc));
        this.f52610k.setVisibility(8);
        this.f52611o.setVisibility(0);
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_camera_first_show_function_guide_sheet;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_exit /* 2131362434 */:
            case R.id.exit_introduce /* 2131363949 */:
            case R.id.tv_dialog_quit /* 2131369196 */:
                Pc();
                break;
            case R.id.btn_go /* 2131362449 */:
                this.f52610k.setVisibility(8);
                this.f52611o.setVisibility(0);
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"CheckResult"})
    public void onResume() {
        super.onResume();
    }

    public void jd(b bVar) {
    }
}
