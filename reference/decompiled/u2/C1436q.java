package u2;

import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;

/* renamed from: u2.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1436q {

    /* renamed from: a, reason: collision with root package name */
    public final String f12794a;

    /* renamed from: b, reason: collision with root package name */
    public final d0 f12795b;

    /* renamed from: c, reason: collision with root package name */
    public final C1369e f12796c;

    /* renamed from: d, reason: collision with root package name */
    public final EnumC1365a f12797d;

    /* renamed from: e, reason: collision with root package name */
    public final EnumC1367c f12798e;

    public C1436q(String str, EnumC1365a enumC1365a, EnumC1367c enumC1367c, C1369e c1369e, d0 d0Var) {
        n3.i.f("recurrence", c1369e);
        this.f12794a = str;
        this.f12795b = d0Var;
        this.f12796c = c1369e;
        this.f12797d = enumC1365a;
        this.f12798e = enumC1367c;
    }

    public static C1436q a(C1436q c1436q, String str, d0 d0Var, C1369e c1369e, EnumC1365a enumC1365a, int i4) {
        if ((i4 & 1) != 0) {
            str = c1436q.f12794a;
        }
        String str2 = str;
        if ((i4 & 2) != 0) {
            d0Var = c1436q.f12795b;
        }
        d0 d0Var2 = d0Var;
        if ((i4 & 4) != 0) {
            c1369e = c1436q.f12796c;
        }
        C1369e c1369e2 = c1369e;
        if ((i4 & 8) != 0) {
            enumC1365a = c1436q.f12797d;
        }
        EnumC1367c enumC1367c = c1436q.f12798e;
        c1436q.getClass();
        n3.i.f("spec", d0Var2);
        n3.i.f("recurrence", c1369e2);
        return new C1436q(str2, enumC1365a, enumC1367c, c1369e2, d0Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1436q)) {
            return false;
        }
        C1436q c1436q = (C1436q) obj;
        return n3.i.a(this.f12794a, c1436q.f12794a) && n3.i.a(this.f12795b, c1436q.f12795b) && n3.i.a(this.f12796c, c1436q.f12796c) && this.f12797d == c1436q.f12797d && this.f12798e == c1436q.f12798e;
    }

    public final int hashCode() {
        String str = this.f12794a;
        int hashCode = (this.f12796c.hashCode() + ((this.f12795b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31;
        EnumC1365a enumC1365a = this.f12797d;
        return this.f12798e.hashCode() + ((hashCode + (enumC1365a != null ? enumC1365a.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Pending(task=" + this.f12794a + ", spec=" + this.f12795b + ", recurrence=" + this.f12796c + ", delivery=" + this.f12797d + ", lang=" + this.f12798e + ")";
    }
}
