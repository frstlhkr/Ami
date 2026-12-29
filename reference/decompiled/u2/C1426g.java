package u2;

import t2.EnumC1367c;

/* renamed from: u2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1426g implements InterfaceC1432m {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1367c f12759a;

    public C1426g(EnumC1367c enumC1367c) {
        this.f12759a = enumC1367c;
    }

    @Override // u2.InterfaceC1432m
    public final EnumC1367c a() {
        return this.f12759a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1426g) && this.f12759a == ((C1426g) obj).f12759a;
    }

    public final int hashCode() {
        return this.f12759a.hashCode();
    }

    public final String toString() {
        return "CancelLast(lang=" + this.f12759a + ")";
    }
}
