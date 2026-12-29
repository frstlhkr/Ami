package u2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class M {

    /* renamed from: d, reason: collision with root package name */
    public static final M f12674d;

    /* renamed from: e, reason: collision with root package name */
    public static final M f12675e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ M[] f12676f;

    static {
        M m4 = new M("AM", 0);
        f12674d = m4;
        M m5 = new M("PM", 1);
        f12675e = m5;
        M[] mArr = {m4, m5};
        f12676f = mArr;
        AbstractC0509w.A(mArr);
    }

    public static M valueOf(String str) {
        return (M) Enum.valueOf(M.class, str);
    }

    public static M[] values() {
        return (M[]) f12676f.clone();
    }
}
