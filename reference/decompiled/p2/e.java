package p2;

import A.AbstractC0016j;
import P1.AbstractC0509w;
import androidx.lifecycle.S;
import com.sun.jna.Function;
import java.io.File;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Iterator;
import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1370f;
import t2.EnumC1371g;
import u.AbstractC1395i;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final long f11530a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11531b;

    /* renamed from: c, reason: collision with root package name */
    public final long f11532c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11533d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11534e;

    /* renamed from: f, reason: collision with root package name */
    public final String f11535f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final String f11536h;

    /* renamed from: i, reason: collision with root package name */
    public final int f11537i;

    /* renamed from: j, reason: collision with root package name */
    public final int f11538j;
    public final int k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f11539m;

    /* renamed from: n, reason: collision with root package name */
    public final String f11540n;

    /* renamed from: o, reason: collision with root package name */
    public final long f11541o;

    /* renamed from: p, reason: collision with root package name */
    public final long f11542p;

    /* renamed from: q, reason: collision with root package name */
    public final Long f11543q;

    /* renamed from: r, reason: collision with root package name */
    public final Long f11544r;

    /* renamed from: s, reason: collision with root package name */
    public final Long f11545s;

    /* renamed from: t, reason: collision with root package name */
    public final int f11546t;

    /* renamed from: u, reason: collision with root package name */
    public final String f11547u;

    public e(long j2, String str, long j4, String str2, String str3, String str4, boolean z4, String str5, int i4, int i5, int i6, String str6, String str7, String str8, long j5, long j6, Long l, Long l4, Long l5, int i7, String str9) {
        n3.i.f("text", str);
        n3.i.f("localDate", str2);
        n3.i.f("localTime", str3);
        n3.i.f("zoneId", str4);
        n3.i.f("recurrenceType", str5);
        n3.i.f("deliveryMode", str6);
        n3.i.f("status", str7);
        n3.i.f("language", str8);
        this.f11530a = j2;
        this.f11531b = str;
        this.f11532c = j4;
        this.f11533d = str2;
        this.f11534e = str3;
        this.f11535f = str4;
        this.g = z4;
        this.f11536h = str5;
        this.f11537i = i4;
        this.f11538j = i5;
        this.k = i6;
        this.l = str6;
        this.f11539m = str7;
        this.f11540n = str8;
        this.f11541o = j5;
        this.f11542p = j6;
        this.f11543q = l;
        this.f11544r = l4;
        this.f11545s = l5;
        this.f11546t = i7;
        this.f11547u = str9;
    }

    public static e a(e eVar, long j2, String str, long j4, String str2, String str3, String str4, String str5, int i4, int i5, int i6, String str6, String str7, long j5, Long l, Long l4, Long l5, int i7, int i8) {
        long j6;
        long j7;
        long j8 = (i8 & 1) != 0 ? eVar.f11530a : j2;
        String str8 = (i8 & 2) != 0 ? eVar.f11531b : str;
        long j9 = (i8 & 4) != 0 ? eVar.f11532c : j4;
        String str9 = (i8 & 8) != 0 ? eVar.f11533d : str2;
        String str10 = (i8 & 16) != 0 ? eVar.f11534e : str3;
        String str11 = (i8 & 32) != 0 ? eVar.f11535f : str4;
        boolean z4 = (i8 & 64) != 0 ? eVar.g : false;
        String str12 = (i8 & 128) != 0 ? eVar.f11536h : str5;
        int i9 = (i8 & Function.MAX_NARGS) != 0 ? eVar.f11537i : i4;
        int i10 = (i8 & 512) != 0 ? eVar.f11538j : i5;
        int i11 = (i8 & 1024) != 0 ? eVar.k : i6;
        String str13 = (i8 & 2048) != 0 ? eVar.l : str6;
        String str14 = (i8 & 4096) != 0 ? eVar.f11539m : str7;
        String str15 = eVar.f11540n;
        long j10 = j9;
        long j11 = eVar.f11541o;
        if ((i8 & 32768) != 0) {
            j6 = j11;
            j7 = eVar.f11542p;
        } else {
            j6 = j11;
            j7 = j5;
        }
        Long l6 = (65536 & i8) != 0 ? eVar.f11543q : l;
        Long l7 = (131072 & i8) != 0 ? eVar.f11544r : l4;
        Long l8 = (262144 & i8) != 0 ? eVar.f11545s : l5;
        int i12 = (i8 & 524288) != 0 ? eVar.f11546t : i7;
        String str16 = eVar.f11547u;
        eVar.getClass();
        n3.i.f("text", str8);
        n3.i.f("localDate", str9);
        n3.i.f("localTime", str10);
        n3.i.f("zoneId", str11);
        n3.i.f("recurrenceType", str12);
        n3.i.f("deliveryMode", str13);
        n3.i.f("status", str14);
        n3.i.f("language", str15);
        return new e(j8, str8, j10, str9, str10, str11, z4, str12, i9, i10, i11, str13, str14, str15, j6, j7, l6, l7, l8, i12, str16);
    }

    public final LocalDate b() {
        LocalDate parse = LocalDate.parse(this.f11533d);
        n3.i.e("parse(...)", parse);
        return parse;
    }

    public final EnumC1365a c() {
        EnumC1365a.f12239d.getClass();
        return S.g(this.l);
    }

    public final boolean d() {
        String str = this.f11547u;
        return str != null && new File(str).exists();
    }

    public final C1369e e() {
        Object obj;
        EnumC1370f.f12263d.getClass();
        Iterator it = EnumC1370f.k.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (n3.i.a(((EnumC1370f) obj).name(), this.f11536h)) {
                break;
            }
        }
        EnumC1370f enumC1370f = (EnumC1370f) obj;
        if (enumC1370f == null) {
            enumC1370f = EnumC1370f.f12264e;
        }
        return new C1369e(enumC1370f, this.f11537i, this.f11538j, this.k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f11530a == eVar.f11530a && n3.i.a(this.f11531b, eVar.f11531b) && this.f11532c == eVar.f11532c && n3.i.a(this.f11533d, eVar.f11533d) && n3.i.a(this.f11534e, eVar.f11534e) && n3.i.a(this.f11535f, eVar.f11535f) && this.g == eVar.g && n3.i.a(this.f11536h, eVar.f11536h) && this.f11537i == eVar.f11537i && this.f11538j == eVar.f11538j && this.k == eVar.k && n3.i.a(this.l, eVar.l) && n3.i.a(this.f11539m, eVar.f11539m) && n3.i.a(this.f11540n, eVar.f11540n) && this.f11541o == eVar.f11541o && this.f11542p == eVar.f11542p && n3.i.a(this.f11543q, eVar.f11543q) && n3.i.a(this.f11544r, eVar.f11544r) && n3.i.a(this.f11545s, eVar.f11545s) && this.f11546t == eVar.f11546t && n3.i.a(this.f11547u, eVar.f11547u);
    }

    public final EnumC1371g f() {
        Object obj;
        EnumC1371g.f12269d.getClass();
        Iterator it = EnumC1371g.f12272h.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (n3.i.a(((EnumC1371g) obj).name(), this.f11539m)) {
                break;
            }
        }
        EnumC1371g enumC1371g = (EnumC1371g) obj;
        return enumC1371g == null ? EnumC1371g.f12270e : enumC1371g;
    }

    public final ZoneId g() {
        Object t4;
        try {
            t4 = ZoneId.of(this.f11535f);
        } catch (Throwable th) {
            t4 = AbstractC0509w.t(th);
        }
        ZoneId systemDefault = ZoneId.systemDefault();
        if (t4 instanceof Z2.k) {
            t4 = systemDefault;
        }
        n3.i.e("getOrDefault(...)", t4);
        return (ZoneId) t4;
    }

    public final boolean h() {
        return e().b();
    }

    public final int hashCode() {
        int c4 = f.e.c(f.e.c(AbstractC0016j.f(this.f11540n, AbstractC0016j.f(this.f11539m, AbstractC0016j.f(this.l, AbstractC1395i.a(this.k, AbstractC1395i.a(this.f11538j, AbstractC1395i.a(this.f11537i, AbstractC0016j.f(this.f11536h, f.e.d(AbstractC0016j.f(this.f11535f, AbstractC0016j.f(this.f11534e, AbstractC0016j.f(this.f11533d, f.e.c(AbstractC0016j.f(this.f11531b, Long.hashCode(this.f11530a) * 31, 31), 31, this.f11532c), 31), 31), 31), 31, this.g), 31), 31), 31), 31), 31), 31), 31), 31, this.f11541o), 31, this.f11542p);
        Long l = this.f11543q;
        int hashCode = (c4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l4 = this.f11544r;
        int hashCode2 = (hashCode + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.f11545s;
        int a4 = AbstractC1395i.a(this.f11546t, (hashCode2 + (l5 == null ? 0 : l5.hashCode())) * 31, 31);
        String str = this.f11547u;
        return a4 + (str != null ? str.hashCode() : 0);
    }

    public final e i(C1369e c1369e) {
        n3.i.f("r", c1369e);
        return a(this, 0L, null, 0L, null, null, null, c1369e.f12259a.name(), c1369e.f12260b, c1369e.f12261c, c1369e.f12262d, null, null, 0L, null, null, null, 0, 2095231);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Reminder(id=");
        sb.append(this.f11530a);
        sb.append(", text=");
        sb.append(this.f11531b);
        sb.append(", triggerAt=");
        sb.append(this.f11532c);
        sb.append(", localDate=");
        sb.append(this.f11533d);
        sb.append(", localTime=");
        sb.append(this.f11534e);
        sb.append(", zoneId=");
        sb.append(this.f11535f);
        sb.append(", fixedInstant=");
        sb.append(this.g);
        sb.append(", recurrenceType=");
        sb.append(this.f11536h);
        sb.append(", recurrenceInterval=");
        sb.append(this.f11537i);
        sb.append(", daysOfWeekMask=");
        sb.append(this.f11538j);
        sb.append(", dayOfMonth=");
        sb.append(this.k);
        sb.append(", deliveryMode=");
        sb.append(this.l);
        sb.append(", status=");
        sb.append(this.f11539m);
        sb.append(", language=");
        sb.append(this.f11540n);
        sb.append(", createdAt=");
        sb.append(this.f11541o);
        sb.append(", updatedAt=");
        sb.append(this.f11542p);
        sb.append(", completedAt=");
        sb.append(this.f11543q);
        sb.append(", lastFiredAt=");
        sb.append(this.f11544r);
        sb.append(", snoozeUntil=");
        sb.append(this.f11545s);
        sb.append(", snoozeCount=");
        sb.append(this.f11546t);
        sb.append(", audioPath=");
        return AbstractC0016j.n(sb, this.f11547u, ")");
    }

    public e(String str, long j2, String str2, String str3, String str4, boolean z4, String str5, int i4, int i5, int i6, String str6, String str7, String str8, long j4, long j5, String str9, int i7) {
        this(0L, str, j2, str2, str3, str4, z4, (i7 & 128) != 0 ? "NONE" : str5, (i7 & Function.MAX_NARGS) != 0 ? 1 : i4, (i7 & 512) != 0 ? 0 : i5, (i7 & 1024) != 0 ? 0 : i6, str6, (i7 & 4096) != 0 ? "ACTIVE" : str7, str8, j4, j5, null, null, null, 0, str9);
    }
}
