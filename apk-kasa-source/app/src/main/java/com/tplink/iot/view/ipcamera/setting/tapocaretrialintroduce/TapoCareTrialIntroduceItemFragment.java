package com.tplink.iot.view.ipcamera.setting.tapocaretrialintroduce;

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
public class TapoCareTrialIntroduceItemFragment extends Fragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f54718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f54720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f54721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f54722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f54723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TapoCareTrialIntroduceItemViewModel f54724g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f54725i;

    private void initView() {
        this.f54720c = (TextView) this.f54718a.findViewById(R.id.tv_title);
        this.f54721d = (TextView) this.f54718a.findViewById(R.id.tv_tips);
        this.f54722e = (TextView) this.f54718a.findViewById(R.id.tv_learn_more_url);
        this.f54723f = (ImageView) this.f54718a.findViewById(R.id.image_introduce);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.tv_learn_more_url) {
            return;
        }
        this.f54724g.s(getActivity());
        z.V(this.f54725i);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_camera_v2_tapo_care_introduce_item, viewGroup, false);
        this.f54718a = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f54724g = (TapoCareTrialIntroduceItemViewModel) new ViewModelProvider(this).get(TapoCareTrialIntroduceItemViewModel.class);
        if (getArguments() != null) {
            DeviceModel deviceModel = (DeviceModel) getArguments().get("CAMERA_CURRENT_MODEL");
            this.f54725i = getArguments().getString("CAMERA_DEVICEIDMD5");
            this.f54719b = (String) getArguments().get(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE);
            initView();
            this.f54720c.setText(this.f54724g.r(this.f54719b));
            this.f54721d.setText(this.f54724g.q(this.f54719b, deviceModel));
            if (this.f54724g.t(this.f54719b)) {
                this.f54722e.setText(this.f54724g.p(this.f54719b));
                this.f54722e.setVisibility(0);
                this.f54722e.getPaint().setFlags(8);
                this.f54722e.setOnClickListener(this);
            }
            this.f54723f.setImageResource(this.f54724g.o(this.f54719b, deviceModel));
        }
    }
}
