package t2;

import P1.AbstractC0509w;
import androidx.lifecycle.S;
import g3.C0898a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: t2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1371g {

    /* renamed from: d, reason: collision with root package name */
    public static final S f12269d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1371g f12270e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1371g f12271f;
    public static final /* synthetic */ EnumC1371g[] g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ C0898a f12272h;

    static {
        EnumC1371g enumC1371g = new EnumC1371g("ACTIVE", 0);
        f12270e = enumC1371g;
        EnumC1371g enumC1371g2 = new EnumC1371g("FIRED", 1);
        f12271f = enumC1371g2;
        EnumC1371g[] enumC1371gArr = {enumC1371g, enumC1371g2, new EnumC1371g("DONE", 2), new EnumC1371g("CANCELLED", 3), new EnumC1371g("MISSED", 4)};
        g = enumC1371gArr;
        f12272h = AbstractC0509w.A(enumC1371gArr);
        f12269d = new S(21);
    }

    public static EnumC1371g valueOf(String str) {
        return (EnumC1371g) Enum.valueOf(EnumC1371g.class, str);
    }

    public static EnumC1371g[] values() {
        return (EnumC1371g[]) g.clone();
    }
}
