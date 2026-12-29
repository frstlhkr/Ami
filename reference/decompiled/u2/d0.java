package u2;

import com.sun.jna.Function;
import java.time.DayOfWeek;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Long f12737a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f12738b;

    /* renamed from: c, reason: collision with root package name */
    public final DayOfWeek f12739c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12740d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f12741e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f12742f;
    public final Integer g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f12743h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f12744i;

    /* renamed from: j, reason: collision with root package name */
    public final M f12745j;
    public final H k;
    public final Long l;

    public /* synthetic */ d0() {
        this(null, null, null, false, null, null, null, null, null, null, null, null);
    }

    public static d0 a(d0 d0Var, Integer num, DayOfWeek dayOfWeek, boolean z4, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, M m4, H h4, Long l, int i4) {
        Long l4 = (i4 & 1) != 0 ? d0Var.f12737a : null;
        Integer num7 = (i4 & 2) != 0 ? d0Var.f12738b : num;
        DayOfWeek dayOfWeek2 = (i4 & 4) != 0 ? d0Var.f12739c : dayOfWeek;
        boolean z5 = (i4 & 8) != 0 ? d0Var.f12740d : z4;
        Integer num8 = (i4 & 16) != 0 ? d0Var.f12741e : num2;
        Integer num9 = (i4 & 32) != 0 ? d0Var.f12742f : num3;
        Integer num10 = (i4 & 64) != 0 ? d0Var.g : num4;
        Integer num11 = (i4 & 128) != 0 ? d0Var.f12743h : num5;
        Integer num12 = (i4 & Function.MAX_NARGS) != 0 ? d0Var.f12744i : num6;
        M m5 = (i4 & 512) != 0 ? d0Var.f12745j : m4;
        H h5 = (i4 & 1024) != 0 ? d0Var.k : h4;
        Long l5 = (i4 & 2048) != 0 ? d0Var.l : l;
        d0Var.getClass();
        return new d0(l4, num7, dayOfWeek2, z5, num8, num9, num10, num11, num12, m5, h5, l5);
    }

    public final boolean b() {
        return equals(new d0());
    }

    public final d0 c(d0 d0Var) {
        Long l;
        Long l4;
        d0 a4;
        Long l5 = d0Var.f12737a;
        Long l6 = this.l;
        Long l7 = d0Var.l;
        if (l5 != null) {
            return a(d0Var, null, null, false, null, null, null, null, null, null, null, l7 == null ? l6 : l7, 2047);
        }
        Integer num = d0Var.f12738b;
        if (num == null && d0Var.f12739c == null && d0Var.f12741e == null) {
            l = l7;
            l4 = l6;
            a4 = this;
        } else {
            l = l7;
            l4 = l6;
            a4 = a(this, num, d0Var.f12739c, d0Var.f12740d, d0Var.f12741e, d0Var.f12742f, d0Var.g, null, null, null, null, null, 3968);
        }
        H h4 = d0Var.k;
        Integer num2 = d0Var.f12743h;
        if (num2 != null) {
            M m4 = d0Var.f12745j;
            if (h4 == null) {
                h4 = m4 == null ? a4.k : null;
            }
            a4 = a(a4, null, null, false, null, null, null, num2, d0Var.f12744i, m4, h4, null, 2174);
        } else if (h4 != null) {
            a4 = a(a4, null, null, false, null, null, null, null, null, null, h4, null, 2558);
        }
        return a(a4, null, null, false, null, null, null, null, null, null, null, l == null ? l4 : l, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return n3.i.a(this.f12737a, d0Var.f12737a) && n3.i.a(this.f12738b, d0Var.f12738b) && this.f12739c == d0Var.f12739c && this.f12740d == d0Var.f12740d && n3.i.a(this.f12741e, d0Var.f12741e) && n3.i.a(this.f12742f, d0Var.f12742f) && n3.i.a(this.g, d0Var.g) && n3.i.a(this.f12743h, d0Var.f12743h) && n3.i.a(this.f12744i, d0Var.f12744i) && this.f12745j == d0Var.f12745j && this.k == d0Var.k && n3.i.a(this.l, d0Var.l);
    }

    public final int hashCode() {
        Long l = this.f12737a;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.f12738b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        DayOfWeek dayOfWeek = this.f12739c;
        int d4 = f.e.d((hashCode2 + (dayOfWeek == null ? 0 : dayOfWeek.hashCode())) * 31, 31, this.f12740d);
        Integer num2 = this.f12741e;
        int hashCode3 = (d4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f12742f;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.g;
        int hashCode5 = (hashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.f12743h;
        int hashCode6 = (hashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f12744i;
        int hashCode7 = (hashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        M m4 = this.f12745j;
        int hashCode8 = (hashCode7 + (m4 == null ? 0 : m4.hashCode())) * 31;
        H h4 = this.k;
        int hashCode9 = (hashCode8 + (h4 == null ? 0 : h4.hashCode())) * 31;
        Long l4 = this.l;
        return hashCode9 + (l4 != null ? l4.hashCode() : 0);
    }

    public final String toString() {
        return "TimeSpec(offsetMinutes=" + this.f12737a + ", relativeDays=" + this.f12738b + ", weekday=" + this.f12739c + ", weekdayNext=" + this.f12740d + ", day=" + this.f12741e + ", month=" + this.f12742f + ", year=" + this.g + ", hour=" + this.f12743h + ", minute=" + this.f12744i + ", meridiem=" + this.f12745j + ", period=" + this.k + ", shiftMinutes=" + this.l + ")";
    }

    public d0(Long l, Integer num, DayOfWeek dayOfWeek, boolean z4, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, M m4, H h4, Long l4) {
        this.f12737a = l;
        this.f12738b = num;
        this.f12739c = dayOfWeek;
        this.f12740d = z4;
        this.f12741e = num2;
        this.f12742f = num3;
        this.g = num4;
        this.f12743h = num5;
        this.f12744i = num6;
        this.f12745j = m4;
        this.k = h4;
        this.l = l4;
    }
}
