package u2;

import A.AbstractC0016j;
import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;

/* renamed from: u2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1431l implements InterfaceC1432m {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1367c f12771a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12772b;

    /* renamed from: c, reason: collision with root package name */
    public final d0 f12773c;

    /* renamed from: d, reason: collision with root package name */
    public final C1369e f12774d;

    /* renamed from: e, reason: collision with root package name */
    public final EnumC1365a f12775e;

    /* renamed from: f, reason: collision with root package name */
    public final String f12776f;

    public C1431l(EnumC1367c enumC1367c, String str, d0 d0Var, C1369e c1369e, EnumC1365a enumC1365a, String str2) {
        n3.i.f("text", str);
        n3.i.f("recurrence", c1369e);
        n3.i.f("leftover", str2);
        this.f12771a = enumC1367c;
        this.f12772b = str;
        this.f12773c = d0Var;
        this.f12774d = c1369e;
        this.f12775e = enumC1365a;
        this.f12776f = str2;
    }

    @Override // u2.InterfaceC1432m
    public final EnumC1367c a() {
        return this.f12771a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1431l)) {
            return false;
        }
        C1431l c1431l = (C1431l) obj;
        return this.f12771a == c1431l.f12771a && n3.i.a(this.f12772b, c1431l.f12772b) && n3.i.a(this.f12773c, c1431l.f12773c) && n3.i.a(this.f12774d, c1431l.f12774d) && this.f12775e == c1431l.f12775e && n3.i.a(this.f12776f, c1431l.f12776f);
    }

    public final int hashCode() {
        int hashCode = (this.f12774d.hashCode() + ((this.f12773c.hashCode() + AbstractC0016j.f(this.f12772b, this.f12771a.hashCode() * 31, 31)) * 31)) * 31;
        EnumC1365a enumC1365a = this.f12775e;
        return this.f12776f.hashCode() + ((hashCode + (enumC1365a == null ? 0 : enumC1365a.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unknown(lang=");
        sb.append(this.f12771a);
        sb.append(", text=");
        sb.append(this.f12772b);
        sb.append(", time=");
        sb.append(this.f12773c);
        sb.append(", recurrence=");
        sb.append(this.f12774d);
        sb.append(", delivery=");
        sb.append(this.f12775e);
        sb.append(", leftover=");
        return AbstractC0016j.n(sb, this.f12776f, ")");
    }
}
