package yy;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;

/* JADX INFO: compiled from: RegionListItemViewModel.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableField<String> f93488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ObservableField<String> f93489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f93490c;

    public a(String str, String str2, boolean z11) {
        ObservableField<String> observableField = new ObservableField<>();
        this.f93488a = observableField;
        ObservableField<String> observableField2 = new ObservableField<>();
        this.f93489b = observableField2;
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.f93490c = observableBoolean;
        observableField.set(str);
        observableField2.set(str2);
        observableBoolean.set(z11);
    }
}
