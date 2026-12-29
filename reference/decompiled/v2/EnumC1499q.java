package v2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: v2.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1499q {

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1499q f13229d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1499q f13230e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1499q f13231f;
    public static final EnumC1499q g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumC1499q[] f13232h;

    static {
        EnumC1499q enumC1499q = new EnumC1499q("IDLE", 0);
        f13229d = enumC1499q;
        EnumC1499q enumC1499q2 = new EnumC1499q("LISTENING", 1);
        f13230e = enumC1499q2;
        EnumC1499q enumC1499q3 = new EnumC1499q("THINKING", 2);
        f13231f = enumC1499q3;
        EnumC1499q enumC1499q4 = new EnumC1499q("SPEAKING", 3);
        g = enumC1499q4;
        EnumC1499q[] enumC1499qArr = {enumC1499q, enumC1499q2, enumC1499q3, enumC1499q4};
        f13232h = enumC1499qArr;
        AbstractC0509w.A(enumC1499qArr);
    }

    public static EnumC1499q valueOf(String str) {
        return (EnumC1499q) Enum.valueOf(EnumC1499q.class, str);
    }

    public static EnumC1499q[] values() {
        return (EnumC1499q[]) f13232h.clone();
    }
}
