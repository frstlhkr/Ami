package w2;

import P1.AbstractC0509w;
import S.C0551d0;
import com.sun.jna.Function;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import n2.C1115c;
import r1.AbstractC1300a;
import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;
import t2.EnumC1370f;
import y3.AbstractC1785z;
import y3.InterfaceC1783x;

/* renamed from: w2.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1597f0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13943h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f13944i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f13945j;
    public final /* synthetic */ EnumC1367c k;
    public final /* synthetic */ S.Z l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0551d0 f13946m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ S.Z f13947n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ S.Z f13948o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ S.Z f13949p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ S.Z f13950q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ S.Z f13951r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ S.Z f13952s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1084a f13953t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ String f13954u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ String f13955v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ S.Z f13956w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1597f0(v2.q0 q0Var, long j2, EnumC1367c enumC1367c, S.Z z4, C0551d0 c0551d0, S.Z z5, S.Z z6, S.Z z7, S.Z z8, S.Z z9, S.Z z10, InterfaceC1084a interfaceC1084a, String str, String str2, S.Z z11, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13944i = q0Var;
        this.f13945j = j2;
        this.k = enumC1367c;
        this.l = z4;
        this.f13946m = c0551d0;
        this.f13947n = z5;
        this.f13948o = z6;
        this.f13949p = z7;
        this.f13950q = z8;
        this.f13951r = z9;
        this.f13952s = z10;
        this.f13953t = interfaceC1084a;
        this.f13954u = str;
        this.f13955v = str2;
        this.f13956w = z11;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1597f0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        S.Z z4 = this.f13956w;
        return new C1597f0(this.f13944i, this.f13945j, this.k, this.l, this.f13946m, this.f13947n, this.f13948o, this.f13949p, this.f13950q, this.f13951r, this.f13952s, this.f13953t, this.f13954u, this.f13955v, z4, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        C1369e c1369e;
        EnumC1367c enumC1367c;
        Object e4;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13943h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            S.Z z4 = this.l;
            int ordinal = ((EnumC1370f) z4.getValue()).ordinal();
            S.Z z5 = this.f13948o;
            if (ordinal != 0) {
                C0551d0 c0551d0 = this.f13946m;
                c1369e = ordinal != 2 ? ordinal != 3 ? new C1369e((EnumC1370f) z4.getValue(), c0551d0.g(), 0, 0, 12) : new C1369e((EnumC1370f) z4.getValue(), c0551d0.g(), 0, ((LocalDate) z5.getValue()).getDayOfMonth(), 4) : new C1369e((EnumC1370f) z4.getValue(), c0551d0.g(), AbstractC1300a.E((Set) this.f13947n.getValue()), 0, 8);
            } else {
                c1369e = C1369e.f12257e;
            }
            String str = (String) this.f13949p.getValue();
            LocalDate localDate = (LocalDate) z5.getValue();
            n3.i.e("access$EditReminderScreen$lambda$50(...)", localDate);
            LocalTime localTime = (LocalTime) this.f13950q.getValue();
            n3.i.e("access$EditReminderScreen$lambda$53(...)", localTime);
            EnumC1365a enumC1365a = (EnumC1365a) this.f13951r.getValue();
            p2.b bVar = (p2.b) this.f13952s.getValue();
            if (bVar == null || (enumC1367c = bVar.f11498b) == null) {
                enumC1367c = this.k;
            }
            EnumC1367c enumC1367c2 = enumC1367c;
            this.f13943h = 1;
            v2.q0 q0Var = this.f13944i;
            ZoneId systemDefault = ZoneId.systemDefault();
            long j2 = this.f13945j;
            C1115c c1115c = q0Var.f13233b;
            if (j2 > 0) {
                s2.r b4 = c1115c.b();
                n3.i.c(systemDefault);
                e4 = b4.h(j2, str, localDate, localTime, systemDefault, c1369e, enumC1365a, this);
            } else {
                s2.r b5 = c1115c.b();
                n3.i.c(systemDefault);
                s2.c cVar = new s2.c(str, localDate, localTime, systemDefault, c1369e, enumC1365a, enumC1367c2, null, null, Function.USE_VARARGS);
                DateTimeFormatter dateTimeFormatter = s2.r.f12082e;
                e4 = b5.e(cVar, false, this);
            }
            if (e4 == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0509w.c0(obj);
                return Z2.y.f7513a;
            }
            AbstractC0509w.c0(obj);
            e4 = obj;
        }
        s2.v vVar = (s2.v) e4;
        F3.e eVar = y3.F.f14717a;
        z3.e eVar2 = D3.n.f1764a.f14848i;
        C1595e0 c1595e0 = new C1595e0(vVar, this.f13953t, this.f13954u, this.f13955v, this.f13956w, null);
        this.f13943h = 2;
        if (AbstractC1785z.A(eVar2, c1595e0, this) == aVar) {
            return aVar;
        }
        return Z2.y.f7513a;
    }
}
