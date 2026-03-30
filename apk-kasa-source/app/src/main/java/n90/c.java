package n90;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: RandomUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Random f83246a = new Random();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<String, String> f83251f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f83247b = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f83248c = "abcdefghijklmnopqrstuvwxyz";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f83249d = "0123456789";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f83250e = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public static int a(int max, int min) {
        return (f83246a.nextInt(max) % ((max - min) + 1)) + min;
    }
}
