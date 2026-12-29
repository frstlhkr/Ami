package v2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class S {

    /* renamed from: d, reason: collision with root package name */
    public static final S f13121d;

    /* renamed from: e, reason: collision with root package name */
    public static final S f13122e;

    /* renamed from: f, reason: collision with root package name */
    public static final S f13123f;
    public static final /* synthetic */ S[] g;

    static {
        S s4 = new S("OK", 0);
        f13121d = s4;
        S s5 = new S("WARN", 1);
        f13122e = s5;
        S s6 = new S("ERROR", 2);
        f13123f = s6;
        S[] sArr = {s4, s5, s6};
        g = sArr;
        AbstractC0509w.A(sArr);
    }

    public static S valueOf(String str) {
        return (S) Enum.valueOf(S.class, str);
    }

    public static S[] values() {
        return (S[]) g.clone();
    }
}
