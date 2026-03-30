package pub.devrel.easypermissions;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes8.dex */
public class AppSettingsDialog implements Parcelable, DialogInterface.OnClickListener {

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final Parcelable.Creator<AppSettingsDialog> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f86758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f86759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f86760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f86761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f86762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f86763f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f86764g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DialogInterface.OnClickListener f86765i;

    static class a implements Parcelable.Creator<AppSettingsDialog> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AppSettingsDialog createFromParcel(Parcel parcel) {
            return new AppSettingsDialog(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AppSettingsDialog[] newArray(int i11) {
            return new AppSettingsDialog[i11];
        }
    }

    /* synthetic */ AppSettingsDialog(Parcel parcel, a aVar) {
        this(parcel);
    }

    @RequiresApi(api = 11)
    private void f(Intent intent) {
        Object obj = this.f86764g;
        if (obj instanceof Activity) {
            ((Activity) obj).startActivityForResult(intent, this.f86762e);
        } else if (obj instanceof Fragment) {
            ((Fragment) obj).startActivityForResult(intent, this.f86762e);
        } else if (obj instanceof android.app.Fragment) {
            ((android.app.Fragment) obj).startActivityForResult(intent, this.f86762e);
        }
    }

    void a(Object obj) {
        this.f86764g = obj;
    }

    void b(Context context) {
        this.f86763f = context;
    }

    void c(DialogInterface.OnClickListener onClickListener) {
        this.f86765i = onClickListener;
    }

    public void d() {
        if (this.f86765i == null) {
            f(AppSettingsDialogHolderActivity.eh(this.f86763f, this));
        } else {
            e();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    void e() {
        new AlertDialog.Builder(this.f86763f).setCancelable(false).setTitle(this.f86759b).setMessage(this.f86758a).setPositiveButton(this.f86760c, this).setNegativeButton(this.f86761d, this.f86765i).create().show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i11) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", this.f86763f.getPackageName(), null));
        f(intent);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.f86758a);
        parcel.writeString(this.f86759b);
        parcel.writeString(this.f86760c);
        parcel.writeString(this.f86761d);
        parcel.writeInt(this.f86762e);
    }

    /* synthetic */ AppSettingsDialog(Object obj, Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, int i11, a aVar) {
        this(obj, context, str, str2, str3, str4, onClickListener, i11);
    }

    private AppSettingsDialog(Parcel parcel) {
        this.f86758a = parcel.readString();
        this.f86759b = parcel.readString();
        this.f86760c = parcel.readString();
        this.f86761d = parcel.readString();
        this.f86762e = parcel.readInt();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f86766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f86767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f86768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f86769d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f86770e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f86771f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private DialogInterface.OnClickListener f86772g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f86773h = -1;

        public b(@NonNull Activity activity) {
            this.f86766a = activity;
            this.f86767b = activity;
        }

        public AppSettingsDialog a() {
            this.f86768c = TextUtils.isEmpty(this.f86768c) ? this.f86767b.getString(xk0.b.rationale_ask_again) : this.f86768c;
            this.f86769d = TextUtils.isEmpty(this.f86769d) ? this.f86767b.getString(xk0.b.title_settings_dialog) : this.f86769d;
            this.f86770e = TextUtils.isEmpty(this.f86770e) ? this.f86767b.getString(R.string.ok) : this.f86770e;
            this.f86771f = TextUtils.isEmpty(this.f86771f) ? this.f86767b.getString(R.string.cancel) : this.f86771f;
            int i11 = this.f86773h;
            if (i11 <= 0) {
                i11 = 16061;
            }
            this.f86773h = i11;
            return new AppSettingsDialog(this.f86766a, this.f86767b, this.f86768c, this.f86769d, this.f86770e, this.f86771f, this.f86772g, this.f86773h, null);
        }

        public b b(@StringRes int i11) {
            this.f86771f = this.f86767b.getString(i11);
            return this;
        }

        public b c(@StringRes int i11) {
            this.f86770e = this.f86767b.getString(i11);
            return this;
        }

        public b d(@StringRes int i11) {
            this.f86768c = this.f86767b.getString(i11);
            return this;
        }

        public b e(int i11) {
            this.f86773h = i11;
            return this;
        }

        public b(@NonNull Fragment fragment) {
            this.f86766a = fragment;
            this.f86767b = fragment.getContext();
        }
    }

    private AppSettingsDialog(@NonNull Object obj, @NonNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DialogInterface.OnClickListener onClickListener, int i11) {
        this.f86764g = obj;
        this.f86763f = context;
        this.f86758a = str;
        this.f86759b = str2;
        this.f86760c = str3;
        this.f86761d = str4;
        this.f86765i = onClickListener;
        this.f86762e = i11;
    }
}
