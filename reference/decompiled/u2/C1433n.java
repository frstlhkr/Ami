package u2;

import A.AbstractC0016j;
import t2.C1369e;
import t2.EnumC1365a;

/* renamed from: u2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1433n {

    /* renamed from: a, reason: collision with root package name */
    public final d0 f12777a;

    /* renamed from: b, reason: collision with root package name */
    public final C1369e f12778b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1365a f12779c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12780d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f12781e;

    /* renamed from: f, reason: collision with root package name */
    public final String f12782f;
    public final String g;

    public C1433n(d0 d0Var, C1369e c1369e, EnumC1365a enumC1365a, boolean z4, boolean z5, String str, String str2) {
        n3.i.f("recurrence", c1369e);
        n3.i.f("leftover", str);
        n3.i.f("rawTask", str2);
        this.f12777a = d0Var;
        this.f12778b = c1369e;
        this.f12779c = enumC1365a;
        this.f12780d = z4;
        this.f12781e = z5;
        this.f12782f = str;
        this.g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1433n)) {
            return false;
        }
        C1433n c1433n = (C1433n) obj;
        return n3.i.a(this.f12777a, c1433n.f12777a) && n3.i.a(this.f12778b, c1433n.f12778b) && this.f12779c == c1433n.f12779c && this.f12780d == c1433n.f12780d && this.f12781e == c1433n.f12781e && n3.i.a(this.f12782f, c1433n.f12782f) && n3.i.a(this.g, c1433n.g);
    }

    public final int hashCode() {
        int hashCode = (this.f12778b.hashCode() + (this.f12777a.hashCode() * 31)) * 31;
        EnumC1365a enumC1365a = this.f12779c;
        return this.g.hashCode() + AbstractC0016j.f(this.f12782f, f.e.d(f.e.d((hashCode + (enumC1365a == null ? 0 : enumC1365a.hashCode())) * 31, 31, this.f12780d), 31, this.f12781e), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Fragment(time=");
        sb.append(this.f12777a);
        sb.append(", recurrence=");
        sb.append(this.f12778b);
        sb.append(", delivery=");
        sb.append(this.f12779c);
        sb.append(", affirm=");
        sb.append(this.f12780d);
        sb.append(", deny=");
        sb.append(this.f12781e);
        sb.append(", leftover=");
        sb.append(this.f12782f);
        sb.append(", rawTask=");
        return AbstractC0016j.n(sb, this.g, ")");
    }
}
