package p2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f11526d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f11527e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f11528f;
    public static final d g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ d[] f11529h;

    static {
        d dVar = new d("AUTO", 0);
        f11526d = dVar;
        d dVar2 = new d("VOSK", 1);
        f11527e = dVar2;
        d dVar3 = new d("SYSTEM", 2);
        f11528f = dVar3;
        d dVar4 = new d("DIALOG", 3);
        g = dVar4;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4};
        f11529h = dVarArr;
        AbstractC0509w.A(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f11529h.clone();
    }
}
