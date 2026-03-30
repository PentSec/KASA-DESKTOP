package com.tplink.iot.view.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.databinding.ActivityAlarmSoundV2Binding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmSoundViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapocameranetwork.model.AlarmSoundType;
import com.tplink.libtapocameranetwork.model.UsrDefAudioFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AlarmSoundV2Activity extends BaseActivity implements View.OnClickListener, SeekBarBindingAdapter.OnStopTrackingTouch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityAlarmSoundV2Binding f53228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AlarmSoundViewModel f53229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53231d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f53232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f53233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f53234g;

    class a implements f0.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f53235a;

        a(String str) {
            this.f53235a = str;
        }

        @Override // com.tplink.libbaseui.base.utils.f0.h
        public void a() {
            AlarmSoundV2Activity.this.Ih(this.f53235a);
        }

        @Override // com.tplink.libbaseui.base.utils.f0.h
        public void b() {
            AlarmSoundV2Activity.this.Jh(this.f53235a);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f53239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f53240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f53241c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f53242d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f53243e;

        public c(@NonNull UsrDefAudioFile usrDefAudioFile) {
            this.f53239a = usrDefAudioFile.getId();
            this.f53240b = usrDefAudioFile.getName();
            this.f53243e = usrDefAudioFile.getDuration();
        }
    }

    private static class d extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f53244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f53245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f53246c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        LottieAnimationView f53247d;

        public d(@NonNull View view) {
            super(view);
            this.f53244a = (ImageView) view.findViewById(R.id.custom_check);
            this.f53245b = (TextView) view.findViewById(R.id.custom_title);
            this.f53246c = (ImageView) view.findViewById(R.id.custom_play);
            this.f53247d = (LottieAnimationView) view.findViewById(R.id.custom_play_anim);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ah(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c cVar = new c((UsrDefAudioFile) it.next());
            if (cVar.f53239a.equals(this.f53234g)) {
                cVar.f53241c = true;
            }
            arrayList.add(cVar);
        }
        b bVar = this.f53233f;
        if (bVar != null) {
            bVar.y(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(String str) {
        this.f53229b.R(str);
    }

    public static void Ch(Activity activity, String str, int i11) {
        Intent intent = new Intent(activity, (Class<?>) AlarmSoundV2Activity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        activity.startActivity(intent);
    }

    public static Intent Dh(Activity activity, String str, int i11, @Nullable String str2) {
        Intent intent = new Intent(activity, (Class<?>) AlarmSoundV2Activity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        intent.putExtra("sound_type", str2);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh(String str) {
        this.f53229b.I0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh(String str, boolean z11) {
        if (str.equals(AlarmSoundType.ALARM.getRaw()) || str.equals(AlarmSoundType.NOTICE.getRaw()) || str.equals(AlarmSoundType.DOG.getRaw()) || str.equals(AlarmSoundType.EMERGENCY.getRaw()) || str.equals(AlarmSoundType.RED_ALERT.getRaw())) {
            return;
        }
        com.tplink.libbaseui.base.utils.f0.s(this, R.string.alert_sound_custom_record_again, true, !z11, new a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Gh(java.lang.String r3) {
        /*
            r2 = this;
            com.tplink.libtapocameranetwork.model.AlarmSoundType r0 = com.tplink.libtapocameranetwork.model.AlarmSoundType.ALARM
            java.lang.String r0 = r0.getRaw()
            boolean r0 = r3.equals(r0)
            r1 = 1
            if (r0 != 0) goto L47
            com.tplink.libtapocameranetwork.model.AlarmSoundType r0 = com.tplink.libtapocameranetwork.model.AlarmSoundType.NOTICE
            java.lang.String r0 = r0.getRaw()
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L47
            com.tplink.libtapocameranetwork.model.AlarmSoundType r0 = com.tplink.libtapocameranetwork.model.AlarmSoundType.DOG
            java.lang.String r0 = r0.getRaw()
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L47
            com.tplink.libtapocameranetwork.model.AlarmSoundType r0 = com.tplink.libtapocameranetwork.model.AlarmSoundType.EMERGENCY
            java.lang.String r0 = r0.getRaw()
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L47
            com.tplink.libtapocameranetwork.model.AlarmSoundType r0 = com.tplink.libtapocameranetwork.model.AlarmSoundType.RED_ALERT
            java.lang.String r0 = r0.getRaw()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L3e
            goto L47
        L3e:
            com.tplink.iot.view.ipcamera.setting.AlarmSoundV2Activity$b r0 = r2.f53233f
            if (r0 == 0) goto L50
            int r0 = r0.x(r3, r1)
            goto L52
        L47:
            com.tplink.iot.view.ipcamera.setting.AlarmSoundV2Activity$b r0 = r2.f53232e
            if (r0 == 0) goto L50
            int r0 = r0.x(r3, r1)
            goto L52
        L50:
            r0 = 1000(0x3e8, float:1.401E-42)
        L52:
            com.tplink.iot.viewmodel.ipcamera.setting.AlarmSoundViewModel r1 = r2.f53229b
            r1.E0(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.setting.AlarmSoundV2Activity.Gh(java.lang.String):void");
    }

    private void Hh() {
        if (TextUtils.isEmpty(this.f53234g)) {
            return;
        }
        Gh(this.f53234g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ih(String str) {
        c cVarR;
        b bVar = this.f53233f;
        if (bVar == null || (cVarR = bVar.r(str)) == null) {
            return;
        }
        CustomAlertActivity.oh(this, this.f53230c, cVarR.f53239a, cVarR.f53240b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jh(final String str) {
        new UniversalDialog.a().r(getString(R.string.alert_sound_custom_sound_delete)).v(getString(R.string.common_delete)).w(ContextCompat.getColor(this, R.color.color_FF2954)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.y
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f54820a.Bh(str);
            }
        }).t(getString(R.string.common_cancel)).m().show(getSupportFragmentManager(), "");
    }

    private void Kh(String str) {
        if (sh(str) <= 4) {
            b bVar = this.f53232e;
            if (bVar != null) {
                bVar.x(str, false);
                return;
            }
            return;
        }
        b bVar2 = this.f53233f;
        if (bVar2 != null) {
            bVar2.x(str, false);
        }
    }

    private void initData() {
        this.f53229b.W(this.f53231d, this.f53234g);
    }

    private int sh(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    private void th() {
        this.f53229b.f59770c.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54674a.vh((String) obj);
            }
        });
        this.f53229b.f59771d.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54691a.wh((String) obj);
            }
        });
        this.f53229b.f59768a.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54743a.xh((Boolean) obj);
            }
        });
        this.f53229b.f59769b.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54758a.yh((Boolean) obj);
            }
        });
        this.f53229b.f59783w.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54786a.zh((List) obj);
            }
        });
        this.f53229b.f59786z.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54803a.Ah((List) obj);
            }
        });
    }

    private void uh() {
        a aVar = null;
        this.f53232e = new b(this, aVar);
        this.f53228a.f25513f.setLayoutManager(new LinearLayoutManager(this));
        this.f53228a.f25513f.setAdapter(this.f53232e);
        this.f53233f = new b(this, aVar);
        this.f53228a.f25511d.setLayoutManager(new LinearLayoutManager(this));
        this.f53228a.f25511d.setAdapter(this.f53233f);
        if (this.f53231d == 4) {
            this.f53228a.f25523w.setContentInsetStartWithNavigation(0);
            this.f53228a.f25526z.setGravity(17);
            this.f53228a.f25526z.setText(R.string.alarm_type_sound);
            this.f53228a.f25518p.setBackgroundColor(ContextCompat.getColor(this, R.color.common_iot_bg));
            this.f53229b.f59776k.get();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void vh(String str) {
        if (str != null) {
            this.f53234g = str;
            if (str.equals(AlarmSoundType.ALARM.getRaw()) || str.equals(AlarmSoundType.NOTICE.getRaw()) || str.equals(AlarmSoundType.DOG.getRaw()) || str.equals(AlarmSoundType.EMERGENCY.getRaw()) || str.equals(AlarmSoundType.RED_ALERT.getRaw())) {
                this.f53229b.f59780r.set(true);
                this.f53232e.q(str, true);
                return;
            }
            this.f53229b.f59780r.set(!r0.Y());
            if (this.f53229b.Y()) {
                this.f53233f.q(str, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(String str) {
        if (str != null) {
            Kh(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.j();
        } else {
            com.tplink.libbaseui.base.utils.f0.w(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yh(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        TSnackbar.y(this, getString(R.string.general_failed), -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zh(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c cVar = new c((UsrDefAudioFile) it.next());
            if (cVar.f53239a.equals(this.f53234g)) {
                cVar.f53241c = true;
            }
            arrayList.add(cVar);
        }
        b bVar = this.f53232e;
        if (bVar != null) {
            bVar.y(arrayList);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.f53231d != 4) {
            super.finish();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("SmartExtra.CameraAlarmSoundType", this.f53234g);
        setResult(-1, intent);
        super.finish();
        overridePendingTransition(0, R.anim.translate_between_interface_bottom_out);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 1 && i12 == 11 && intent != null && intent.getBooleanExtra("refresh", false)) {
            this.f53229b.G0();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.alarm_sound_add_custom /* 2131362067 */:
                if (!this.f53229b.X()) {
                    CustomAlertActivity.nh(this, this.f53230c);
                } else {
                    TSnackbar.y(this, getString(R.string.alert_sound_custom_sound_maximum), -1).O();
                }
                break;
            case R.id.alarm_sound_custom_type /* 2131362071 */:
                this.f53229b.f59780r.set(false);
                if (this.f53233f.f53237a.isEmpty()) {
                    TSnackbar.y(this, getResources().getString(R.string.alert_sound_no_custom_tip), -1).O();
                }
                break;
            case R.id.alarm_sound_default_type /* 2131362073 */:
                this.f53229b.f59780r.set(true);
                break;
            case R.id.sensitivity_high_btn /* 2131367988 */:
                this.f53229b.L0(100);
                Hh();
                break;
            case R.id.sensitivity_low_btn /* 2131367991 */:
                this.f53229b.L0(0);
                Hh();
                break;
            case R.id.sensitivity_normal_btn /* 2131367992 */:
                this.f53229b.L0(50);
                Hh();
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f53230c = getIntent().getStringExtra("device_id_md5");
        this.f53231d = getIntent().getIntExtra("detection_home_mode", 3);
        this.f53234g = getIntent().getStringExtra("sound_type");
        this.f53228a = (ActivityAlarmSoundV2Binding) DataBindingUtil.setContentView(this, R.layout.activity_alarm_sound_v2);
        AlarmSoundViewModel alarmSoundViewModel = (AlarmSoundViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, this.f53230c)).get(AlarmSoundViewModel.class);
        this.f53229b = alarmSoundViewModel;
        this.f53228a.f(alarmSoundViewModel);
        this.f53228a.d(this);
        this.f53228a.e(this);
        uh();
        initData();
        th();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f53229b.J0();
    }

    @Override // androidx.databinding.adapters.SeekBarBindingAdapter.OnStopTrackingTouch
    @SuppressLint({"RestrictedApi"})
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.f53229b.L0(seekBar.getProgress());
        Hh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b extends RecyclerView.Adapter<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<c> f53237a;

        private b() {
            this.f53237a = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(View view) {
            c cVar = this.f53237a.get(((Integer) view.getTag()).intValue());
            AlarmSoundV2Activity.this.Gh(cVar != null ? cVar.f53239a : "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(View view) {
            c cVar = this.f53237a.get(((Integer) view.getTag()).intValue());
            AlarmSoundV2Activity.this.Eh(cVar != null ? cVar.f53239a : "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean u(View view) {
            c cVar = this.f53237a.get(((Integer) view.getTag()).intValue());
            if (cVar == null) {
                return true;
            }
            AlarmSoundV2Activity.this.Fh(cVar.f53239a, cVar.f53241c);
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f53237a.size();
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public void q(String str, boolean z11) {
            for (c cVar : this.f53237a) {
                if (cVar.f53239a.equals(str)) {
                    cVar.f53241c = z11;
                } else {
                    cVar.f53241c = false;
                }
            }
            notifyDataSetChanged();
        }

        public c r(String str) {
            for (c cVar : this.f53237a) {
                if (cVar.f53239a.equals(str)) {
                    return cVar;
                }
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull d dVar, int i11) {
            c cVar = this.f53237a.get(i11);
            dVar.f53245b.setText(cVar.f53240b);
            if (AlarmSoundV2Activity.this.f53231d == 4) {
                dVar.f53244a.setVisibility((AlarmSoundV2Activity.this.f53229b.f59776k.get() && cVar.f53241c) ? 0 : 4);
            } else {
                dVar.f53244a.setVisibility(cVar.f53241c ? 0 : 4);
            }
            dVar.f53246c.setVisibility(cVar.f53242d ? 4 : 0);
            dVar.f53247d.setVisibility(cVar.f53242d ? 0 : 4);
            if (cVar.f53242d) {
                dVar.f53247d.q();
            } else {
                dVar.f53247d.p();
            }
            dVar.f53246c.setTag(Integer.valueOf(i11));
            dVar.f53246c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f54834a.s(view);
                }
            });
            dVar.f53246c.setVisibility(AlarmSoundV2Activity.this.f53229b.f59776k.get() ? 0 : 4);
            dVar.itemView.setTag(Integer.valueOf(i11));
            dVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.a0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f53797a.t(view);
                }
            });
            dVar.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.b0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return this.f54091a.u(view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public d onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_item_custom_sound, viewGroup, false));
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public int x(String str, boolean z11) {
            int i11 = 500;
            for (c cVar : this.f53237a) {
                if (cVar.f53239a.equals(str)) {
                    cVar.f53242d = z11;
                    i11 = cVar.f53243e;
                } else {
                    cVar.f53242d = false;
                }
            }
            notifyDataSetChanged();
            return i11;
        }

        @SuppressLint({"NotifyDataSetChanged"})
        public void y(List<c> list) {
            this.f53237a.clear();
            this.f53237a.addAll(list);
            notifyDataSetChanged();
        }

        /* synthetic */ b(AlarmSoundV2Activity alarmSoundV2Activity, a aVar) {
            this();
        }
    }
}
