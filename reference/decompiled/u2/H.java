package u2;

import P1.AbstractC0509w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class H {

    /* renamed from: d, reason: collision with root package name */
    public static final H f12643d;

    /* renamed from: e, reason: collision with root package name */
    public static final H f12644e;

    /* renamed from: f, reason: collision with root package name */
    public static final H f12645f;
    public static final H g;

    /* renamed from: h, reason: collision with root package name */
    public static final H f12646h;

    /* renamed from: i, reason: collision with root package name */
    public static final H f12647i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ H[] f12648j;

    static {
        H h4 = new H("MORNING", 0);
        f12643d = h4;
        H h5 = new H("NOON", 1);
        f12644e = h5;
        H h6 = new H("AFTERNOON", 2);
        f12645f = h6;
        H h7 = new H("EVENING", 3);
        g = h7;
        H h8 = new H("NIGHT", 4);
        f12646h = h8;
        H h9 = new H("MIDNIGHT", 5);
        f12647i = h9;
        H[] hArr = {h4, h5, h6, h7, h8, h9};
        f12648j = hArr;
        AbstractC0509w.A(hArr);
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f12648j.clone();
    }
}
