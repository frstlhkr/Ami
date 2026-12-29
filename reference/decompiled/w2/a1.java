package w2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import r1.AbstractC1300a;
import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;
import t2.EnumC1370f;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class a1 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public C1369e f13786h;

    /* renamed from: i, reason: collision with root package name */
    public int f13787i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ LocalDateTime f13788j;
    public final /* synthetic */ v2.q0 k;
    public final /* synthetic */ File l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f13789m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f13790n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1084a f13791o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f13792p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ S.Z f13793q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ S.Z f13794r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f13795s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ S.Z f13796t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ S.Z f13797u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ S.Z f13798v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ S.Z f13799w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(LocalDateTime localDateTime, v2.q0 q0Var, File file, EnumC1367c enumC1367c, String str, InterfaceC1084a interfaceC1084a, String str2, S.Z z4, S.Z z5, String str3, S.Z z6, S.Z z7, S.Z z8, S.Z z9, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13788j = localDateTime;
        this.k = q0Var;
        this.l = file;
        this.f13789m = enumC1367c;
        this.f13790n = str;
        this.f13791o = interfaceC1084a;
        this.f13792p = str2;
        this.f13793q = z4;
        this.f13794r = z5;
        this.f13795s = str3;
        this.f13796t = z6;
        this.f13797u = z7;
        this.f13798v = z8;
        this.f13799w = z9;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((a1) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        S.Z z4 = this.f13799w;
        return new a1(this.f13788j, this.k, this.l, this.f13789m, this.f13790n, this.f13791o, this.f13792p, this.f13793q, this.f13794r, this.f13795s, this.f13796t, this.f13797u, this.f13798v, z4, interfaceC0829d);
    }

    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object, java.time.ZonedDateTime] */
    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        Object e4;
        C1369e c1369e;
        EnumC1367c enumC1367c;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13787i;
        EnumC1367c enumC1367c2 = this.f13789m;
        v2.q0 q0Var = this.k;
        LocalDateTime localDateTime = this.f13788j;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            S.Z z4 = this.f13793q;
            int ordinal = ((EnumC1370f) z4.getValue()).ordinal();
            C1369e c1369e2 = ordinal != 0 ? ordinal != 2 ? new C1369e((EnumC1370f) z4.getValue(), 0, 0, 0, 14) : new C1369e(EnumC1370f.g, 1, AbstractC1300a.E(O3.b.M(localDateTime.getDayOfWeek())), 0, 8) : C1369e.f12257e;
            String str = (String) this.f13794r.getValue();
            if (v3.n.a0(str)) {
                str = this.f13795s;
            }
            String str2 = str;
            LocalDate localDate = localDateTime.toLocalDate();
            n3.i.e("toLocalDate(...)", localDate);
            LocalTime localTime = localDateTime.toLocalTime();
            n3.i.e("toLocalTime(...)", localTime);
            EnumC1365a enumC1365a = (EnumC1365a) this.f13796t.getValue();
            if (enumC1365a == null) {
                enumC1365a = EnumC1365a.f12240e;
            }
            EnumC1365a enumC1365a2 = enumC1365a;
            p2.b bVar = (p2.b) this.f13797u.getValue();
            EnumC1367c enumC1367c3 = (bVar == null || (enumC1367c = bVar.f11498b) == null) ? enumC1367c2 : enumC1367c;
            this.f13786h = c1369e2;
            this.f13787i = 1;
            s2.r b4 = q0Var.f13233b.b();
            ZoneId systemDefault = ZoneId.systemDefault();
            n3.i.e("systemDefault(...)", systemDefault);
            C1369e c1369e3 = c1369e2;
            s2.c cVar = new s2.c(str2, localDate, localTime, systemDefault, c1369e2, enumC1365a2, enumC1367c3, null, this.l.getAbsolutePath(), 128);
            DateTimeFormatter dateTimeFormatter = s2.r.f12082e;
            e4 = b4.e(cVar, false, this);
            if (e4 == aVar) {
                return aVar;
            }
            c1369e = c1369e3;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1369e = this.f13786h;
            AbstractC0509w.c0(obj);
            e4 = obj;
        }
        s2.v vVar = (s2.v) e4;
        if (vVar instanceof s2.u) {
            this.f13798v.setValue(Boolean.TRUE);
            ?? atZone = localDateTime.atZone(ZoneId.systemDefault());
            n3.i.e("atZone(...)", atZone);
            ZonedDateTime now = ZonedDateTime.now();
            n3.i.e("now(...)", now);
            q0Var.f(this.f13790n + " " + AbstractC1300a.P(atZone, c1369e, enumC1367c2, now));
            this.f13791o.b();
        } else {
            boolean z5 = vVar instanceof s2.t;
            S.Z z6 = this.f13799w;
            String str3 = this.f13792p;
            if (z5) {
                z6.setValue(str3);
            } else {
                if (!(vVar instanceof s2.s)) {
                    throw new D3.z();
                }
                z6.setValue(str3);
            }
        }
        return Z2.y.f7513a;
    }
}
