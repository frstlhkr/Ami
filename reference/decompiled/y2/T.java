package y2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class T {

    /* renamed from: d, reason: collision with root package name */
    public static final T f14615d;

    /* renamed from: e, reason: collision with root package name */
    public static final T f14616e;

    /* renamed from: f, reason: collision with root package name */
    public static final T f14617f;
    public static final T g;

    /* renamed from: h, reason: collision with root package name */
    public static final T f14618h;

    /* renamed from: i, reason: collision with root package name */
    public static final T f14619i;

    /* renamed from: j, reason: collision with root package name */
    public static final T f14620j;
    public static final /* synthetic */ T[] k;

    static {
        T t4 = new T("STOPPED", 0);
        f14615d = t4;
        T t5 = new T("STARTING", 1);
        f14616e = t5;
        T t6 = new T("WAITING_FOR_PHRASE", 2);
        f14617f = t6;
        T t7 = new T("ACTIVATED", 3);
        g = t7;
        T t8 = new T("SPEAKING", 4);
        f14618h = t8;
        T t9 = new T("PAUSED", 5);
        f14619i = t9;
        T t10 = new T("ERROR", 6);
        f14620j = t10;
        T[] tArr = {t4, t5, t6, t7, t8, t9, t10};
        k = tArr;
        AbstractC0509w.A(tArr);
    }

    public static T valueOf(String str) {
        return (T) Enum.valueOf(T.class, str);
    }

    public static T[] values() {
        return (T[]) k.clone();
    }
}
