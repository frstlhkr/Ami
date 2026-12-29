package u2;

import t2.EnumC1367c;

/* renamed from: u2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1429j implements InterfaceC1432m {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1367c f12768a;

    public C1429j(EnumC1367c enumC1367c) {
        this.f12768a = enumC1367c;
    }

    @Override // u2.InterfaceC1432m
    public final EnumC1367c a() {
        return this.f12768a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1429j) && this.f12768a == ((C1429j) obj).f12768a;
    }

    public final int hashCode() {
        return this.f12768a.hashCode();
    }

    public final String toString() {
        return "ListReminders(lang=" + this.f12768a + ")";
    }
}
