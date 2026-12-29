package u2;

import t2.EnumC1367c;

/* renamed from: u2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1425f implements InterfaceC1432m {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1367c f12756a;

    public C1425f(EnumC1367c enumC1367c) {
        this.f12756a = enumC1367c;
    }

    @Override // u2.InterfaceC1432m
    public final EnumC1367c a() {
        return this.f12756a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1425f) && this.f12756a == ((C1425f) obj).f12756a;
    }

    public final int hashCode() {
        return this.f12756a.hashCode();
    }

    public final String toString() {
        return "Affirm(lang=" + this.f12756a + ")";
    }
}
