package u2;

import t2.EnumC1365a;

/* loaded from: classes.dex */
public final class r implements InterfaceC1443y {

    /* renamed from: a, reason: collision with root package name */
    public final C1436q f12799a;

    /* renamed from: b, reason: collision with root package name */
    public final X f12800b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1365a f12801c;

    public r(C1436q c1436q, X x4, EnumC1365a enumC1365a) {
        n3.i.f("delivery", enumC1365a);
        this.f12799a = c1436q;
        this.f12800b = x4;
        this.f12801c = enumC1365a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return n3.i.a(this.f12799a, rVar.f12799a) && n3.i.a(this.f12800b, rVar.f12800b) && this.f12801c == rVar.f12801c;
    }

    public final int hashCode() {
        return this.f12801c.hashCode() + ((this.f12800b.hashCode() + (this.f12799a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "AwaitConfirm(p=" + this.f12799a + ", r=" + this.f12800b + ", delivery=" + this.f12801c + ")";
    }
}
