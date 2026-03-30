package com.tplink.iot.devicefeature.functionintroduce.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.devicefeature.functionintroduce.viewmodel.FunctionIntroduceItemViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;

/* JADX INFO: loaded from: classes4.dex */
public class FunctionIntroduceItemFragment extends Fragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f39432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f39433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f39434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f39435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f39436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f39437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private FunctionIntroduceItemViewModel f39438g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f39439i;

    private void initView() {
        this.f39434c = (TextView) this.f39432a.findViewById(R.id.tv_title);
        this.f39435d = (TextView) this.f39432a.findViewById(R.id.tv_tips);
        this.f39436e = (TextView) this.f39432a.findViewById(R.id.tv_learn_more_url);
        this.f39437f = (ImageView) this.f39432a.findViewById(R.id.image_introduce);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.tv_learn_more_url) {
            return;
        }
        this.f39438g.r(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_camera_v2_introduce_videoplay_item, viewGroup, false);
        this.f39432a = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f39438g = (FunctionIntroduceItemViewModel) new ViewModelProvider(this).get(FunctionIntroduceItemViewModel.class);
        if (getArguments() != null) {
            String str = (String) getArguments().get("CAMERA_CURRENT_DEVICEMODEL");
            this.f39439i = getArguments().getString("CAMERA_DEVICEIDMD5");
            this.f39433b = (String) getArguments().get(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE);
            initView();
            this.f39434c.setText(this.f39438g.q(this.f39433b, str));
            this.f39435d.setText(this.f39438g.p(this.f39433b, str));
            this.f39437f.setImageResource(this.f39438g.o(this.f39433b, str));
        }
    }
}
