package qa;

import com.tplink.hellotp.features.cloudlocalesetting.model.CloudLocaleModel;

/* JADX INFO: compiled from: LocalePickerItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements un.b<CloudLocaleModel> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CloudLocaleModel f87067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f87068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f87069c = true;

    public d(CloudLocaleModel cloudLocaleModel) {
        this.f87067a = cloudLocaleModel;
    }

    @Override // un.b
    public void b(boolean z11) {
        this.f87068b = z11;
    }

    @Override // un.b
    public boolean c() {
        return this.f87068b;
    }

    @Override // un.b
    public boolean d() {
        return this.f87069c;
    }

    @Override // un.b
    public String getId() {
        return this.f87067a.getLocaleId();
    }

    @Override // un.b
    public String getName() {
        return this.f87067a.getDisplayName();
    }

    public CloudLocaleModel h() {
        return this.f87067a;
    }
}
