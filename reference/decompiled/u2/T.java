package u2;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public final String f12691a;

    /* renamed from: b, reason: collision with root package name */
    public final ZonedDateTime f12692b;

    /* renamed from: c, reason: collision with root package name */
    public final LocalTime f12693c;

    /* renamed from: d, reason: collision with root package name */
    public final LocalDate f12694d;

    /* renamed from: e, reason: collision with root package name */
    public final ZoneId f12695e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f12696f;
    public final C1369e g;

    /* renamed from: h, reason: collision with root package name */
    public final EnumC1365a f12697h;

    /* renamed from: i, reason: collision with root package name */
    public final EnumC1367c f12698i;

    public T(String str, ZonedDateTime zonedDateTime, LocalTime localTime, LocalDate localDate, ZoneId zoneId, boolean z4, C1369e c1369e, EnumC1365a enumC1365a, EnumC1367c enumC1367c) {
        n3.i.f("recurrence", c1369e);
        n3.i.f("delivery", enumC1365a);
        this.f12691a = str;
        this.f12692b = zonedDateTime;
        this.f12693c = localTime;
        this.f12694d = localDate;
        this.f12695e = zoneId;
        this.f12696f = z4;
        this.g = c1369e;
        this.f12697h = enumC1365a;
        this.f12698i = enumC1367c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t4 = (T) obj;
        return n3.i.a(this.f12691a, t4.f12691a) && n3.i.a(this.f12692b, t4.f12692b) && n3.i.a(this.f12693c, t4.f12693c) && n3.i.a(this.f12694d, t4.f12694d) && n3.i.a(this.f12695e, t4.f12695e) && this.f12696f == t4.f12696f && n3.i.a(this.g, t4.g) && this.f12697h == t4.f12697h && this.f12698i == t4.f12698i;
    }

    public final int hashCode() {
        return this.f12698i.hashCode() + ((this.f12697h.hashCode() + ((this.g.hashCode() + f.e.d((this.f12695e.hashCode() + ((this.f12694d.hashCode() + ((this.f12693c.hashCode() + ((this.f12692b.hashCode() + (this.f12691a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f12696f)) * 31)) * 31);
    }

    public final String toString() {
        return "ReminderDraft(task=" + this.f12691a + ", at=" + this.f12692b + ", localTime=" + this.f12693c + ", anchorDate=" + this.f12694d + ", zone=" + this.f12695e + ", fixedInstant=" + this.f12696f + ", recurrence=" + this.g + ", delivery=" + this.f12697h + ", lang=" + this.f12698i + ")";
    }
}
