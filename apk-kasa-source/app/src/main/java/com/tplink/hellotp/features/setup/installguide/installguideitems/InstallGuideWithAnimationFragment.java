package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.media.TPVideoView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonPlus;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideWithAnimationFragment extends TPFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f20736i = "InstallGuideWithAnimationFragment";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f20737k = f20736i + "EXTRA_TITLE_ID";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f20738o = f20736i + "EXTRA_MESSAGE_ID";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f20739p = f20736i + "EXTRA_BTN_TEXT_ID";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f20740q = f20736i + "EXTRA_MEDIA_SOURCE";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static String f20741r = f20736i + "EXTRA_IMAGE_ID";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f20742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ButtonPlus f20743g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (InstallGuideWithAnimationFragment.this.f20742f == null || !InstallGuideWithAnimationFragment.this.f20743g.isEnabled()) {
                return;
            }
            InstallGuideWithAnimationFragment.this.f20742f.a();
        }
    }

    public interface b {
        void a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof b)) {
            throw new IllegalArgumentException("fragment must implement StartConfigListener");
        }
        this.f20742f = (b) activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(u7.j.layout_installguide_with_animation, viewGroup, false);
        this.f21518b = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(u7.i.guide_title);
        TextView textView2 = (TextView) this.f21518b.findViewById(u7.i.guide_text);
        ButtonPlus buttonPlus = (ButtonPlus) this.f21518b.findViewById(u7.i.install_guide_next_button);
        this.f20743g = buttonPlus;
        buttonPlus.setEnabled(false);
        if (getArguments() != null) {
            if (getArguments().containsKey(f20737k)) {
                textView.setText(getArguments().getInt(f20737k));
            }
            if (getArguments().containsKey(f20738o)) {
                textView2.setText(getArguments().getInt(f20738o));
            }
            if (getArguments().containsKey(f20740q)) {
                String str = "android.resource://" + getActivity().getPackageName() + MqttTopic.TOPIC_LEVEL_SEPARATOR + getArguments().getInt(f20740q);
                TPVideoView tPVideoView = (TPVideoView) this.f21518b.findViewById(u7.i.tp_video_view);
                tPVideoView.setDefaultImageResId(getArguments().getInt(f20740q));
                tPVideoView.setVideoPath(str);
                tPVideoView.b();
            }
            if (getArguments().containsKey(f20739p)) {
                this.f20743g.setVisibility(0);
                this.f20743g.setText(getArguments().getInt(f20739p));
                this.f20743g.setOnClickListener(new a());
            }
        }
        return this.f21518b;
    }
}
