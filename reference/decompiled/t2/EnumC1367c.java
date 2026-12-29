package t2;

import P1.AbstractC0509w;
import androidx.lifecycle.S;
import g3.C0898a;
import java.util.Locale;
import n3.i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: t2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1367c {

    /* renamed from: e, reason: collision with root package name */
    public static final S f12250e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1367c f12251f;
    public static final EnumC1367c g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC1367c f12252h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumC1367c[] f12253i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ C0898a f12254j;

    /* renamed from: d, reason: collision with root package name */
    public final String f12255d;

    static {
        EnumC1367c enumC1367c = new EnumC1367c(0, "EN", "en");
        f12251f = enumC1367c;
        EnumC1367c enumC1367c2 = new EnumC1367c(1, "FR", "fr");
        g = enumC1367c2;
        EnumC1367c enumC1367c3 = new EnumC1367c(2, "AR", "ar");
        f12252h = enumC1367c3;
        EnumC1367c[] enumC1367cArr = {enumC1367c, enumC1367c2, enumC1367c3};
        f12253i = enumC1367cArr;
        f12254j = AbstractC0509w.A(enumC1367cArr);
        f12250e = new S(19);
    }

    public EnumC1367c(int i4, String str, String str2) {
        this.f12255d = str2;
    }

    public static EnumC1367c valueOf(String str) {
        return (EnumC1367c) Enum.valueOf(EnumC1367c.class, str);
    }

    public static EnumC1367c[] values() {
        return (EnumC1367c[]) f12253i.clone();
    }

    public final Locale a() {
        Locale forLanguageTag = Locale.forLanguageTag(this.f12255d);
        i.e("forLanguageTag(...)", forLanguageTag);
        return forLanguageTag;
    }
}
