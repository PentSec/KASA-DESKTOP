package com.tplink.iot.view.ipcamera.widget.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.Utils.iot.m;
import com.tplink.iot.databinding.DialogCameraPlaybackFilterBinding;
import com.tplink.iot.view.ipcamera.play.playback.PlayBackEventType;
import com.tplink.iot.view.ipcamera.widget.dialog.PlaybackFilterListAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment;
import com.tplink.libbaseui.base.widget.InnerTimePicker;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.PushEventItem;
import com.tplink.libtapocameranetwork.model.Switch;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.List;
import pw.d;

/* JADX INFO: loaded from: classes5.dex */
public class PlayBackFilterSheetDialog extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f54945k = "com.tplink.iot.view.ipcamera.widget.dialog.PlayBackFilterSheetDialog";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f54946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DialogCameraPlaybackFilterBinding f54947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FilterBeans f54948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f54949g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PlaybackFilterListAdapter f54950i;

    class a implements InnerTimePicker.a {
        a() {
        }

        @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
        public void R1() {
            int minutesOfDay = PlayBackFilterSheetDialog.this.f54947e.f30768b.getMinutesOfDay();
            TextView textView = PlayBackFilterSheetDialog.this.f54947e.f30780s;
            PlayBackFilterSheetDialog playBackFilterSheetDialog = PlayBackFilterSheetDialog.this;
            textView.setText(playBackFilterSheetDialog.gd(minutesOfDay, playBackFilterSheetDialog.f54947e.f30768b.b()));
            FilterBeans filterBeans = PlayBackFilterSheetDialog.this.f54948f;
            boolean zB = PlayBackFilterSheetDialog.this.f54947e.f30768b.b();
            if (minutesOfDay > 720) {
                minutesOfDay -= 720;
            }
            filterBeans.setStart(new d(zB, minutesOfDay));
        }
    }

    class b implements InnerTimePicker.a {
        b() {
        }

        @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
        public void R1() {
            int minutesOfDay = PlayBackFilterSheetDialog.this.f54947e.f30767a.getMinutesOfDay();
            TextView textView = PlayBackFilterSheetDialog.this.f54947e.f30778q;
            PlayBackFilterSheetDialog playBackFilterSheetDialog = PlayBackFilterSheetDialog.this;
            textView.setText(playBackFilterSheetDialog.gd(minutesOfDay, playBackFilterSheetDialog.f54947e.f30767a.b()));
            FilterBeans filterBeans = PlayBackFilterSheetDialog.this.f54948f;
            boolean zB = PlayBackFilterSheetDialog.this.f54947e.f30767a.b();
            if (minutesOfDay > 720) {
                minutesOfDay -= 720;
            }
            filterBeans.setEnd(new d(zB, minutesOfDay));
        }
    }

    public interface c {
        void F2(FilterBeans filterBeans);
    }

    private List<Integer> Zc(ArrayList<PushEventItem> arrayList) {
        Integer numValueOf;
        ArrayList arrayList2 = new ArrayList();
        for (PushEventItem pushEventItem : arrayList) {
            if (OptionSwitch.isOn(pushEventItem.getEnabled()) && (numValueOf = Integer.valueOf(Integer.parseInt(pushEventItem.getName()))) != null) {
                arrayList2.add(numValueOf);
            }
        }
        return arrayList2;
    }

    private ArrayList<PushEventItem> cd(List<Integer> list, String str) {
        ArrayList<PushEventItem> arrayList = new ArrayList<>();
        for (PlayBackEventType playBackEventType : PlayBackEventType.values()) {
            ComponentType componentTypeFromValue = PlayBackEventType.getComponentTypeFromValue(playBackEventType.getValue());
            if (componentTypeFromValue != null && componentTypeFromValue != ComponentType.UNKNOWN && m.D(str, componentTypeFromValue)) {
                arrayList.add(new PushEventItem(playBackEventType.getName(), (list.contains(Integer.valueOf(playBackEventType.getValue())) ? Switch.ON : Switch.OFF).getValue()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String gd(int i11, boolean z11) {
        if (i11 > 720) {
            i11 -= 720;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(d.b(i11));
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append(z11 ? "AM" : "PM");
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(boolean z11, String str) {
        this.f54950i.n(str, (z11 ? Switch.ON : Switch.OFF).getValue());
        this.f54947e.f30779r.setClickable(true);
        this.f54947e.f30779r.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(View view) {
        if (this.f54950i.q()) {
            this.f54947e.f30779r.setClickable(true);
            this.f54947e.f30779r.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
        }
        this.f54950i.o();
    }

    public static PlayBackFilterSheetDialog pd(FilterBeans filterBeans, String str) {
        PlayBackFilterSheetDialog playBackFilterSheetDialog = new PlayBackFilterSheetDialog();
        Bundle bundle = new Bundle();
        bundle.putString("device_id_md5", str);
        bundle.putSerializable("FILTERS", filterBeans);
        playBackFilterSheetDialog.setArguments(bundle);
        return playBackFilterSheetDialog;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f54948f = (FilterBeans) arguments.getSerializable("FILTERS");
            this.f54949g = arguments.getString("device_id_md5");
        }
        setCancelable(false);
        DialogCameraPlaybackFilterBinding dialogCameraPlaybackFilterBinding = (DialogCameraPlaybackFilterBinding) DataBindingUtil.bind(view);
        this.f54947e = dialogCameraPlaybackFilterBinding;
        if (dialogCameraPlaybackFilterBinding != null) {
            dialogCameraPlaybackFilterBinding.f30777p.setOnClickListener(this);
            this.f54947e.f30779r.setOnClickListener(this);
            this.f54947e.f30779r.setClickable(false);
            this.f54947e.f30774i.setOnClickListener(this);
            this.f54947e.f30773g.setOnClickListener(this);
            if (this.f54948f.getStart() == null) {
                this.f54947e.f30780s.setText(R.string.set_time);
            } else {
                this.f54947e.f30780s.setText(gd(this.f54948f.getStart().a(), this.f54948f.getStart().c()));
            }
            if (this.f54948f.getEnd() == null) {
                this.f54947e.f30778q.setText(R.string.set_time);
            } else {
                this.f54947e.f30778q.setText(gd(this.f54948f.getEnd().a(), this.f54948f.getEnd().c()));
            }
            if (getContext() != null) {
                PlaybackFilterListAdapter playbackFilterListAdapter = new PlaybackFilterListAdapter(getContext(), cd(this.f54948f.getChosenTypes(), this.f54949g));
                this.f54950i = playbackFilterListAdapter;
                playbackFilterListAdapter.u(this.f54949g);
                this.f54947e.f30775k.setLayoutManager(new LinearLayoutManager(getContext()));
            }
            PlaybackFilterListAdapter playbackFilterListAdapter2 = this.f54950i;
            if (playbackFilterListAdapter2 != null) {
                this.f54947e.f30775k.setAdapter(playbackFilterListAdapter2);
                this.f54950i.v(new PlaybackFilterListAdapter.a() { // from class: pw.a
                    @Override // com.tplink.iot.view.ipcamera.widget.dialog.PlaybackFilterListAdapter.a
                    public final void a(boolean z11, String str) {
                        this.f86785a.jd(z11, str);
                    }
                });
            }
            this.f54947e.f30768b.setOnTimePickerChangeListener(new a());
            this.f54947e.f30767a.setOnTimePickerChangeListener(new b());
            this.f54947e.f30772f.setOnClickListener(new View.OnClickListener() { // from class: pw.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f86786a.kd(view2);
                }
            });
        }
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return R.layout.dialog_camera_playback_filter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.rl_end_time /* 2131367645 */:
                DialogCameraPlaybackFilterBinding dialogCameraPlaybackFilterBinding = this.f54947e;
                if (dialogCameraPlaybackFilterBinding != null) {
                    InnerTimePicker innerTimePicker = dialogCameraPlaybackFilterBinding.f30767a;
                    innerTimePicker.setVisibility(innerTimePicker.getVisibility() != 0 ? 0 : 8);
                }
                break;
            case R.id.rl_start_time /* 2131367686 */:
                DialogCameraPlaybackFilterBinding dialogCameraPlaybackFilterBinding2 = this.f54947e;
                if (dialogCameraPlaybackFilterBinding2 != null) {
                    InnerTimePicker innerTimePicker2 = dialogCameraPlaybackFilterBinding2.f30768b;
                    innerTimePicker2.setVisibility(innerTimePicker2.getVisibility() != 0 ? 0 : 8);
                }
                break;
            case R.id.tv_close /* 2131369062 */:
                Pc();
                break;
            case R.id.tv_save /* 2131369910 */:
                if (this.f54946d != null) {
                    this.f54948f.setChosenTypes(Zc(this.f54950i.p()));
                    this.f54946d.F2(this.f54948f);
                }
                Pc();
                break;
        }
    }

    public void qd(c cVar) {
        this.f54946d = cVar;
    }
}
