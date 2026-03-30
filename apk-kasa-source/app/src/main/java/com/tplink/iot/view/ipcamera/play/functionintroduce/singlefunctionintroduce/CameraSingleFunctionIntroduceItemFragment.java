package com.tplink.iot.view.ipcamera.play.functionintroduce.singlefunctionintroduce;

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
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import uo.z;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSingleFunctionIntroduceItemFragment extends Fragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f52616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f52618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f52619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f52620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f52621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CameraSingleFunctionIntroduceItemViewModel f52622g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f52623i;

    private void initView() {
        this.f52618c = (TextView) this.f52616a.findViewById(R.id.tv_title);
        this.f52619d = (TextView) this.f52616a.findViewById(R.id.tv_tips);
        this.f52620e = (TextView) this.f52616a.findViewById(R.id.tv_learn_more_url);
        this.f52621f = (ImageView) this.f52616a.findViewById(R.id.image_introduce);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.tv_learn_more_url) {
            return;
        }
        this.f52622g.r(getActivity());
        z.V(this.f52623i);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_camera_v2_introduce_videoplay_item, viewGroup, false);
        this.f52616a = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52622g = (CameraSingleFunctionIntroduceItemViewModel) new ViewModelProvider(this).get(CameraSingleFunctionIntroduceItemViewModel.class);
        if (getArguments() != null) {
            String str = (String) getArguments().get("CAMERA_CURRENT_FUNCTION");
            this.f52623i = getArguments().getString("CAMERA_DEVICEIDMD5");
            this.f52617b = (String) getArguments().get(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE);
            initView();
            this.f52618c.setText(this.f52622g.q(this.f52617b, str));
            this.f52619d.setText(this.f52622g.p(this.f52617b, str));
            this.f52621f.setImageResource(this.f52622g.o(this.f52617b, str));
        }
    }
}
