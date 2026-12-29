package u2;

import java.time.ZonedDateTime;
import t2.EnumC1367c;

/* renamed from: u2.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1438t implements InterfaceC1443y {

    /* renamed from: a, reason: collision with root package name */
    public final U f12803a;

    /* renamed from: b, reason: collision with root package name */
    public final ZonedDateTime f12804b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1367c f12805c;

    public C1438t(U u4, ZonedDateTime zonedDateTime, EnumC1367c enumC1367c) {
        this.f12803a = u4;
        this.f12804b = zonedDateTime;
        this.f12805c = enumC1367c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1438t)) {
            return false;
        }
        C1438t c1438t = (C1438t) obj;
        return n3.i.a(this.f12803a, c1438t.f12803a) && n3.i.a(this.f12804b, c1438t.f12804b) && this.f12805c == c1438t.f12805c;
    }

    public final int hashCode() {
        return this.f12805c.hashCode() + ((this.f12804b.hashCode() + (this.f12803a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "AwaitMoveConfirm(target=" + this.f12803a + ", newAt=" + this.f12804b + ", lang=" + this.f12805c + ")";
    }
}
