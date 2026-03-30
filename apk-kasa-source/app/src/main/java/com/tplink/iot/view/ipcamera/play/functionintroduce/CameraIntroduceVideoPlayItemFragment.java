package com.tplink.iot.view.ipcamera.play.functionintroduce;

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
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import uo.z;

/* JADX INFO: loaded from: classes5.dex */
public class CameraIntroduceVideoPlayItemFragment extends Fragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f52595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f52597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f52598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f52599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f52600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CameraIntroduceItemViewModel f52601g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f52602i;

    private void initView() {
        this.f52597c = (TextView) this.f52595a.findViewById(R.id.tv_title);
        this.f52598d = (TextView) this.f52595a.findViewById(R.id.tv_tips);
        this.f52599e = (TextView) this.f52595a.findViewById(R.id.tv_learn_more_url);
        this.f52600f = (ImageView) this.f52595a.findViewById(R.id.image_introduce);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.tv_learn_more_url) {
            return;
        }
        this.f52601g.s(getActivity());
        z.V(this.f52602i);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_camera_v2_introduce_videoplay_item, viewGroup, false);
        this.f52595a = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52601g = (CameraIntroduceItemViewModel) new ViewModelProvider(this).get(CameraIntroduceItemViewModel.class);
        if (getArguments() != null) {
            DeviceModel deviceModel = (DeviceModel) getArguments().get("CAMERA_CURRENT_MODEL");
            this.f52602i = getArguments().getString("CAMERA_DEVICEIDMD5");
            this.f52596b = (String) getArguments().get(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE);
            initView();
            this.f52597c.setText(this.f52601g.r(this.f52596b, deviceModel));
            this.f52598d.setText(this.f52601g.q(this.f52596b, deviceModel));
            if (this.f52601g.t(this.f52596b)) {
                this.f52599e.setText(this.f52601g.p(this.f52596b));
                this.f52599e.setVisibility(0);
                this.f52599e.getPaint().setFlags(8);
                this.f52599e.setOnClickListener(this);
            }
            this.f52600f.setImageResource(this.f52601g.o(this.f52596b, deviceModel));
        }
    }
}
