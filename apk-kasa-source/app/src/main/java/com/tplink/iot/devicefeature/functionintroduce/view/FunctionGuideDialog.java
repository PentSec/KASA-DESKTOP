package com.tplink.iot.devicefeature.functionintroduce.view;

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
import com.tplink.iot.devicefeature.functionintroduce.adapter.FunctionIntroducePager2Adapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FunctionGuideDialog extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f39418v = "com.tplink.iot.devicefeature.functionintroduce.view.FunctionGuideDialog";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f39419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f39420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f39421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f39422g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f39423i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ViewPager2 f39424k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LinearLayout f39425o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LinearLayout f39426p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private LinearLayout f39427q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Button f39428r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f39429s;

    class a extends ViewPager2.OnPageChangeCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f39430a;

        a(List list) {
            this.f39430a = list;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            FunctionGuideDialog.this.gd(i11 + 1);
            if (i11 == this.f39430a.size() - 1) {
                FunctionGuideDialog.this.f39420e.setVisibility(0);
            } else {
                FunctionGuideDialog.this.f39420e.setVisibility(4);
                FunctionGuideDialog.this.f39421f.setVisibility(8);
            }
        }
    }

    public interface b {
    }

    private int Wc(String str) {
        nq.a.a(str);
        return R.mipmap.smart_device_outlook_p135;
    }

    private List<FunctionIntroduceItemFragment> Yc(String str) {
        ArrayList arrayList = new ArrayList();
        if (nq.a.a(str)) {
            for (int i11 = 0; i11 < 2; i11++) {
                FunctionIntroduceItemFragment functionIntroduceItemFragment = new FunctionIntroduceItemFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable("CAMERA_CURRENT_DEVICEMODEL", str);
                bundle.putString("CAMERA_DEVICEIDMD5", this.f39429s);
                bundle.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, Zc(i11));
                functionIntroduceItemFragment.setArguments(bundle);
                arrayList.add(functionIntroduceItemFragment);
            }
        }
        return arrayList;
    }

    private String Zc(int i11) {
        return i11 != 0 ? i11 != 1 ? "" : "PAIRED_DIMMER_BUTTON" : "EASY_AND_REMOTE_CONTROL";
    }

    public static FunctionGuideDialog cd(String str, String str2, b bVar) {
        FunctionGuideDialog functionGuideDialog = new FunctionGuideDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("CAMERA_CURRENT_DEVICEMODEL", str);
        bundle.putString("CAMERA_DEVICEIDMD5", str2);
        functionGuideDialog.setArguments(bundle);
        functionGuideDialog.kd(bVar);
        return functionGuideDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd(int i11) {
        for (int i12 = 0; i12 < this.f39425o.getChildCount(); i12++) {
            this.f39425o.getChildAt(i12).setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.common_dot_grey));
        }
        this.f39425o.getChildAt(i11).setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.common_ring_blue));
    }

    private void jd(List<FunctionIntroduceItemFragment> list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            ImageView imageView = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i11 == 0) {
                layoutParams.setMargins(0, 0, 8, 0);
            } else {
                layoutParams.setMargins(8, 0, 8, 0);
            }
            imageView.setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.common_dot_grey));
            this.f39425o.addView(imageView, layoutParams);
        }
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        String str;
        setCancelable(false);
        TextView textView = (TextView) view.findViewById(R.id.exit_introduce);
        this.f39420e = textView;
        textView.setOnClickListener(this);
        view.findViewById(R.id.tv_dialog_quit).setOnClickListener(this);
        TextView textView2 = (TextView) view.findViewById(R.id.btn_exit);
        this.f39421f = textView2;
        textView2.setOnClickListener(this);
        this.f39421f.getPaint().setFlags(8);
        this.f39424k = (ViewPager2) view.findViewById(R.id.function_view_pager);
        this.f39425o = (LinearLayout) view.findViewById(R.id.position_dot);
        this.f39427q = (LinearLayout) view.findViewById(R.id.function_introduce_parent);
        this.f39426p = (LinearLayout) view.findViewById(R.id.function_welcome_parent);
        this.f39422g = (TextView) view.findViewById(R.id.welcome_hi_text);
        this.f39423i = (TextView) view.findViewById(R.id.welcome_introduce_text);
        Button button = (Button) view.findViewById(R.id.btn_go);
        this.f39428r = button;
        button.setOnClickListener(this);
        this.f39419d = (ImageView) view.findViewById(R.id.welcome_icon);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = (String) arguments.getSerializable("CAMERA_CURRENT_DEVICEMODEL");
            this.f39429s = arguments.getString("CAMERA_DEVICEIDMD5");
        } else {
            str = null;
        }
        this.f39419d.setImageResource(Wc(str));
        this.f39422g.setText(R.string.p135_function_intro_welcome_title);
        this.f39423i.setText(R.string.p135_function_intro_welcome_content);
        List<FunctionIntroduceItemFragment> listYc = Yc(str);
        jd(listYc);
        this.f39424k.setAdapter(new FunctionIntroducePager2Adapter(getChildFragmentManager(), getLifecycle(), listYc));
        View childAt = this.f39424k.getChildAt(0);
        if (childAt != null && (childAt instanceof RecyclerView)) {
            childAt.setOverScrollMode(2);
        }
        this.f39424k.registerOnPageChangeCallback(new a(listYc));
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
                this.f39426p.setVisibility(8);
                this.f39427q.setVisibility(0);
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"CheckResult"})
    public void onResume() {
        super.onResume();
    }

    public void kd(b bVar) {
    }
}
