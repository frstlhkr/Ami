package u2;

import t2.EnumC1365a;
import t2.EnumC1367c;

/* renamed from: u2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1428i implements InterfaceC1432m {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1367c f12765a;

    /* renamed from: b, reason: collision with root package name */
    public final d0 f12766b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1365a f12767c;

    public C1428i(EnumC1367c enumC1367c, d0 d0Var, EnumC1365a enumC1365a) {
        this.f12765a = enumC1367c;
        this.f12766b = d0Var;
        this.f12767c = enumC1365a;
    }

    @Override // u2.InterfaceC1432m
    public final EnumC1367c a() {
        return this.f12765a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1428i)) {
            return false;
        }
        C1428i c1428i = (C1428i) obj;
        return this.f12765a == c1428i.f12765a && n3.i.a(this.f12766b, c1428i.f12766b) && this.f12767c == c1428i.f12767c;
    }

    public final int hashCode() {
        int hashCode = (this.f12766b.hashCode() + (this.f12765a.hashCode() * 31)) * 31;
        EnumC1365a enumC1365a = this.f12767c;
        return hashCode + (enumC1365a == null ? 0 : enumC1365a.hashCode());
    }

    public final String toString() {
        return "Deny(lang=" + this.f12765a + ", time=" + this.f12766b + ", delivery=" + this.f12767c + ")";
    }
}
