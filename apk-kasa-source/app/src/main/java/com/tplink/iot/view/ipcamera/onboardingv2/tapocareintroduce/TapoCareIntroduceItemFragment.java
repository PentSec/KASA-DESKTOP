package com.tplink.iot.view.ipcamera.onboardingv2.tapocareintroduce;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.j;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraTapoCareIntroduceViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;

/* JADX INFO: loaded from: classes5.dex */
public class TapoCareIntroduceItemFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f52101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f52102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f52103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f52104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f52105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f52106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f52107g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f52108i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CameraTapoCareIntroduceViewModel f52109k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f52110o;

    class a extends ClickableSpan {
        a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            CameraAIDetectionExplainDialog.Pc().show(TapoCareIntroduceItemFragment.this.getParentFragmentManager(), CameraAIDetectionExplainDialog.f52097d);
        }
    }

    private void Jc(TextView textView) {
        ImageSpan imageSpan = new ImageSpan(textView.getContext(), Bitmap.createScaledBitmap(BitmapFactory.decodeResource(getResources(), R.mipmap.question), j.a(textView.getContext(), 16.0f), j.a(textView.getContext(), 16.0f), true));
        SpannableString spannableString = new SpannableString("1");
        spannableString.setSpan(imageSpan, 0, 1, 33);
        spannableString.setSpan(new a(), 0, 1, 33);
        textView.append(spannableString);
    }

    private void initView() {
        this.f52102b = this.f52101a.findViewById(R.id.rl_bg_content);
        this.f52105e = (TextView) this.f52101a.findViewById(R.id.tv_title);
        this.f52106f = (TextView) this.f52101a.findViewById(R.id.tv_tips);
        this.f52108i = (ImageView) this.f52101a.findViewById(R.id.image_introduce);
        this.f52107g = (TextView) this.f52101a.findViewById(R.id.tv_tips_note);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_camera_v2_tapo_care_onboarding_introduce_item, viewGroup, false);
        this.f52101a = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52109k = (CameraTapoCareIntroduceViewModel) new ViewModelProvider(this).get(CameraTapoCareIntroduceViewModel.class);
        if (getArguments() != null) {
            DeviceModel deviceModel = (DeviceModel) getArguments().get("CAMERA_CURRENT_MODEL");
            this.f52110o = getArguments().getString("CAMERA_DEVICEIDMD5");
            this.f52103c = getArguments().getInt("title_tag_index");
            this.f52104d = getArguments().getString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE);
            initView();
            this.f52105e.setText(this.f52109k.z(this.f52104d));
            this.f52106f.setText(this.f52109k.y(this.f52104d, deviceModel));
            if (this.f52104d.equals("ai_detection")) {
                Jc(this.f52106f);
            }
            if (this.f52104d.equals("video_summary")) {
                this.f52107g.setText(this.f52109k.w(this.f52104d, deviceModel));
            }
            this.f52102b.setBackgroundResource(this.f52109k.t(this.f52103c));
            this.f52108i.setImageResource(this.f52109k.v(this.f52104d, deviceModel));
            this.f52106f.setMovementMethod(LinkMovementMethod.getInstance());
            this.f52109k.D(this.f52107g, this.f52104d);
        }
    }
}
