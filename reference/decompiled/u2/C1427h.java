package u2;

import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;

/* renamed from: u2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1427h implements InterfaceC1432m {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1367c f12760a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12761b;

    /* renamed from: c, reason: collision with root package name */
    public final d0 f12762c;

    /* renamed from: d, reason: collision with root package name */
    public final C1369e f12763d;

    /* renamed from: e, reason: collision with root package name */
    public final EnumC1365a f12764e;

    public C1427h(String str, EnumC1365a enumC1365a, EnumC1367c enumC1367c, C1369e c1369e, d0 d0Var) {
        n3.i.f("recurrence", c1369e);
        this.f12760a = enumC1367c;
        this.f12761b = str;
        this.f12762c = d0Var;
        this.f12763d = c1369e;
        this.f12764e = enumC1365a;
    }

    @Override // u2.InterfaceC1432m
    public final EnumC1367c a() {
        return this.f12760a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1427h)) {
            return false;
        }
        C1427h c1427h = (C1427h) obj;
        return this.f12760a == c1427h.f12760a && n3.i.a(this.f12761b, c1427h.f12761b) && n3.i.a(this.f12762c, c1427h.f12762c) && n3.i.a(this.f12763d, c1427h.f12763d) && this.f12764e == c1427h.f12764e;
    }

    public final int hashCode() {
        int hashCode = this.f12760a.hashCode() * 31;
        String str = this.f12761b;
        int hashCode2 = (this.f12763d.hashCode() + ((this.f12762c.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31;
        EnumC1365a enumC1365a = this.f12764e;
        return hashCode2 + (enumC1365a != null ? enumC1365a.hashCode() : 0);
    }

    public final String toString() {
        return "CreateReminder(lang=" + this.f12760a + ", task=" + this.f12761b + ", time=" + this.f12762c + ", recurrence=" + this.f12763d + ", delivery=" + this.f12764e + ")";
    }
}
