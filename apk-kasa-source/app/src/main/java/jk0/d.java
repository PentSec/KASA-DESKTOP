package jk0;

import android.os.Build;
import jk0.b;

/* JADX INFO: compiled from: SystemLibraryLoader.java */
/* JADX INFO: loaded from: classes8.dex */
final class d implements b.InterfaceC0569b {
    d() {
    }

    @Override // jk0.b.InterfaceC0569b
    public String a(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // jk0.b.InterfaceC0569b
    public String[] b() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !e.a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // jk0.b.InterfaceC0569b
    public void c(String str) {
        System.load(str);
    }

    @Override // jk0.b.InterfaceC0569b
    public void d(String str) {
        System.loadLibrary(str);
    }

    @Override // jk0.b.InterfaceC0569b
    public String e(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }
}
