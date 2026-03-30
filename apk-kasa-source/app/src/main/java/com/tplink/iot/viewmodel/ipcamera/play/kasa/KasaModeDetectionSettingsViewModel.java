package com.tplink.iot.viewmodel.ipcamera.play.kasa;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtpmediaother.database.model.d;
import h80.b;
import io.reactivex.disposables.a;
import z70.o;

/* JADX INFO: loaded from: classes5.dex */
public class KasaModeDetectionSettingsViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f59565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f59566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f59567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f59568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f59569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableField<String> f59570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableField<String> f59571g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f59572i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableField<String> f59573k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableField<String> f59574o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ObservableBoolean f59575p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ObservableField<String> f59576q;

    public KasaModeDetectionSettingsViewModel(@NonNull Application application) {
        super(application);
        this.f59565a = new ObservableBoolean(false);
        this.f59569e = new a();
        this.f59570f = new ObservableField<>();
        this.f59571g = new ObservableField<>();
        this.f59572i = new ObservableBoolean(true);
        this.f59573k = new ObservableField<>();
        this.f59574o = new ObservableField<>();
        this.f59575p = new ObservableBoolean(true);
        this.f59576q = new ObservableField<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(d dVar) {
        this.f59571g.set(OptionSwitch.fromBoolean(dVar.x()).getRaw());
        this.f59573k.set(OptionSwitch.fromBoolean(dVar.z() || dVar.t()).getRaw());
        this.f59574o.set(OptionSwitch.fromBoolean(dVar.A() || dVar.w() || dVar.i() || dVar.v()).getRaw());
        this.f59576q.set(OptionSwitch.fromBoolean(dVar.y()).getRaw());
    }

    public void p(String str, String str2, boolean z11) {
        this.f59566b = str;
        this.f59568d = z11;
        this.f59567c = str2;
        this.f59572i.set(com.tplink.iot.view.ipcamera.preview.mode.kasa.d.d(str2) || com.tplink.iot.view.ipcamera.preview.mode.kasa.d.b(str2));
        this.f59575p.set(com.tplink.iot.view.ipcamera.preview.mode.kasa.d.a(str2));
    }

    public void r() {
        o.r(this.f59566b, this.f59568d, new b() { // from class: ry.a
            @Override // h80.b
            public final void a(Object obj) {
                this.f88500a.q((d) obj);
            }
        });
    }
}
