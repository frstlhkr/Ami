package p2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: d, reason: collision with root package name */
    public static final r f11609d;

    /* renamed from: e, reason: collision with root package name */
    public static final r f11610e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f11611f;
    public static final /* synthetic */ r[] g;

    static {
        r rVar = new r("ALARM", 0);
        f11609d = rVar;
        r rVar2 = new r("NOTIFICATION", 1);
        f11610e = rVar2;
        r rVar3 = new r("MEDIA", 2);
        f11611f = rVar3;
        r[] rVarArr = {rVar, rVar2, rVar3};
        g = rVarArr;
        AbstractC0509w.A(rVarArr);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) g.clone();
    }
}
