package f20;

import com.tplink.libmediaapi.common.apicallback.OnConnectionTypeChangeListener;
import com.tplink.libtpmediamanager.ConnectionTypeManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements ConnectionTypeManager.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OnConnectionTypeChangeListener f75628a;

    @Override // com.tplink.libtpmediamanager.ConnectionTypeManager.a
    public final void onChange(String str, int i11) {
        this.f75628a.onChange(str, i11);
    }
}
