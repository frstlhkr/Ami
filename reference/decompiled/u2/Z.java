package u2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Z {

    /* renamed from: d, reason: collision with root package name */
    public static final Z f12711d;

    /* renamed from: e, reason: collision with root package name */
    public static final Z f12712e;

    /* renamed from: f, reason: collision with root package name */
    public static final Z f12713f;
    public static final /* synthetic */ Z[] g;

    static {
        Z z4 = new Z("FRIENDLY", 0);
        f12711d = z4;
        Z z5 = new Z("SHORT", 1);
        f12712e = z5;
        Z z6 = new Z("CUSTOM", 2);
        f12713f = z6;
        Z[] zArr = {z4, z5, z6};
        g = zArr;
        AbstractC0509w.A(zArr);
    }

    public static Z valueOf(String str) {
        return (Z) Enum.valueOf(Z.class, str);
    }

    public static Z[] values() {
        return (Z[]) g.clone();
    }
}
