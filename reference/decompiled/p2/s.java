package p2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final s f11612d;

    /* renamed from: e, reason: collision with root package name */
    public static final s f11613e;

    /* renamed from: f, reason: collision with root package name */
    public static final s f11614f;
    public static final /* synthetic */ s[] g;

    static {
        s sVar = new s("SYSTEM", 0);
        f11612d = sVar;
        s sVar2 = new s("LIGHT", 1);
        f11613e = sVar2;
        s sVar3 = new s("DARK", 2);
        f11614f = sVar3;
        s[] sVarArr = {sVar, sVar2, sVar3};
        g = sVarArr;
        AbstractC0509w.A(sVarArr);
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) g.clone();
    }
}
