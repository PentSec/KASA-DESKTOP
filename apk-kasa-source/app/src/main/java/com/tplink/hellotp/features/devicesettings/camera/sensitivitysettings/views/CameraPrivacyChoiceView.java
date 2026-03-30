package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CameraPrivacyChoiceView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ListItemViewWithCheckBox f16689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListItemViewWithCheckBox f16690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ListItemViewWithCheckBox f16691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f16692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ImageView f16693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ImageView f16694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ImageView f16695g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Resources f16696i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PrivacyMode f16697k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public b f16698o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f16699p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f16700q;

    public enum PrivacyMode {
        RECORD_VIDEO_ONLY,
        RECORD,
        NO_RECORD
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CameraPrivacyChoiceView.this.f()) {
                CameraPrivacyChoiceView.a(CameraPrivacyChoiceView.this);
                return;
            }
            if (view.getId() == i.record_video_only) {
                CameraPrivacyChoiceView.this.j();
            } else if (view.getId() == i.record_video_and_audio) {
                CameraPrivacyChoiceView.this.i();
            } else if (view.getId() == i.not_record_video_and_audio) {
                CameraPrivacyChoiceView.this.h();
            }
        }
    }

    public interface b {
        void a(PrivacyMode privacyMode);
    }

    public interface c {
    }

    public CameraPrivacyChoiceView(Context context) {
        super(context);
        this.f16699p = false;
        this.f16700q = new a();
    }

    static /* synthetic */ c a(CameraPrivacyChoiceView cameraPrivacyChoiceView) {
        cameraPrivacyChoiceView.getClass();
        return null;
    }

    private void e() {
        this.f16689a.setItemTitle(this.f16696i.getString(p.kc_camera_privacy_setting_video_only));
        this.f16690b.setItemTitle(this.f16696i.getString(p.kc_camera_privacy_setting_video_and_audio));
        this.f16691c.setItemTitle(this.f16696i.getString(p.kc_camera_privacy_setting_no_video_and_audio));
        this.f16689a.setOnClickListener(this.f16700q);
        this.f16690b.setOnClickListener(this.f16700q);
        this.f16691c.setOnClickListener(this.f16700q);
        i();
    }

    private void g(boolean z11) {
        if (z11) {
            ImageView imageView = this.f16693e;
            if (imageView != null) {
                imageView.setImageResource(h.ic_view_more_lock);
            }
            ImageView imageView2 = this.f16694f;
            if (imageView2 != null) {
                imageView2.setImageResource(h.ic_view_more_lock);
            }
            ImageView imageView3 = this.f16695g;
            if (imageView3 != null) {
                imageView3.setImageResource(h.ic_view_more_lock);
                return;
            }
            return;
        }
        ImageView imageView4 = this.f16693e;
        if (imageView4 != null) {
            imageView4.setImageResource(h.radio_button_teal);
        }
        ImageView imageView5 = this.f16694f;
        if (imageView5 != null) {
            imageView5.setImageResource(h.radio_button_teal);
        }
        ImageView imageView6 = this.f16695g;
        if (imageView6 != null) {
            imageView6.setImageResource(h.radio_button_teal);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.f16689a.setChecked(false);
        this.f16690b.setChecked(false);
        this.f16691c.setChecked(true);
        this.f16697k = PrivacyMode.NO_RECORD;
        this.f16692d.setText(p.kc_camera_no_video_or_audio_detail);
        b bVar = this.f16698o;
        if (bVar != null) {
            bVar.a(this.f16697k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.f16689a.setChecked(false);
        this.f16690b.setChecked(true);
        this.f16691c.setChecked(false);
        this.f16697k = PrivacyMode.RECORD;
        this.f16692d.setText(p.kc_camera_privacy_setting_video_and_audio_detail);
        b bVar = this.f16698o;
        if (bVar != null) {
            bVar.a(this.f16697k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f16689a.setChecked(true);
        this.f16690b.setChecked(false);
        this.f16691c.setChecked(false);
        this.f16697k = PrivacyMode.RECORD_VIDEO_ONLY;
        this.f16692d.setText(p.kc_camera_privacy_setting_video_only_detail);
        b bVar = this.f16698o;
        if (bVar != null) {
            bVar.a(this.f16697k);
        }
    }

    public boolean f() {
        return this.f16699p;
    }

    public PrivacyMode getMode() {
        return this.f16697k;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        this.f16689a = (ListItemViewWithCheckBox) findViewById(i.record_video_only);
        this.f16690b = (ListItemViewWithCheckBox) findViewById(i.record_video_and_audio);
        this.f16691c = (ListItemViewWithCheckBox) findViewById(i.not_record_video_and_audio);
        ListItemViewWithCheckBox listItemViewWithCheckBox = this.f16689a;
        int i11 = i.checkbox;
        this.f16693e = (ImageView) listItemViewWithCheckBox.findViewById(i11);
        this.f16694f = (ImageView) this.f16690b.findViewById(i11);
        this.f16695g = (ImageView) this.f16691c.findViewById(i11);
        this.f16692d = (TextView) findViewById(i.detail_text);
        this.f16696i = getResources();
        e();
    }

    public void setLockedMode(boolean z11) {
        this.f16699p = z11;
        g(z11);
    }

    public void setMode(PrivacyMode privacyMode) {
        if (privacyMode == PrivacyMode.RECORD_VIDEO_ONLY) {
            j();
        } else if (privacyMode == PrivacyMode.RECORD) {
            i();
        } else {
            h();
        }
    }

    public void setOnModeChangeListener(b bVar) {
        this.f16698o = bVar;
    }

    public CameraPrivacyChoiceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16699p = false;
        this.f16700q = new a();
    }

    public CameraPrivacyChoiceView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16699p = false;
        this.f16700q = new a();
    }

    public void setShowKasaCarePlanDelegate(@Nullable c cVar) {
    }
}
