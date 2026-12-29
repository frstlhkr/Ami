package w2;

import P1.AbstractC0509w;
import S.C0551d0;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: w2.W, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1582W extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13719h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f13720i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ v2.q0 f13721j;
    public final /* synthetic */ S.Z k;
    public final /* synthetic */ S.Z l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.Z f13722m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ S.Z f13723n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ S.Z f13724o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0551d0 f13725p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ S.Z f13726q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ S.Z f13727r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1582W(long j2, v2.q0 q0Var, S.Z z4, S.Z z5, S.Z z6, S.Z z7, S.Z z8, C0551d0 c0551d0, S.Z z9, S.Z z10, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13720i = j2;
        this.f13721j = q0Var;
        this.k = z4;
        this.l = z5;
        this.f13722m = z6;
        this.f13723n = z7;
        this.f13724o = z8;
        this.f13725p = c0551d0;
        this.f13726q = z9;
        this.f13727r = z10;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1582W) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1582W(this.f13720i, this.f13721j, this.k, this.l, this.f13722m, this.f13723n, this.f13724o, this.f13725p, this.f13726q, this.f13727r, interfaceC0829d);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.time.ZonedDateTime] */
    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        LocalDate localDate;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13719h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            long j2 = this.f13720i;
            if (j2 > 0) {
                this.f13719h = 1;
                obj = this.f13721j.f13233b.a().b(j2, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            this.f13727r.setValue(Boolean.TRUE);
            return Z2.y.f7513a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC0509w.c0(obj);
        p2.e eVar = (p2.e) obj;
        if (eVar != null) {
            this.k.setValue(eVar.f11531b);
            LocalTime parse = LocalTime.parse(eVar.f11534e);
            n3.i.e("parse(...)", parse);
            this.l.setValue(parse);
            this.f13722m.setValue(eVar.c());
            if (eVar.h()) {
                localDate = eVar.b();
            } else {
                ZonedDateTime atZone = Instant.ofEpochMilli(eVar.f11532c).atZone(eVar.g());
                n3.i.e("atZone(...)", atZone);
                localDate = atZone.withZoneSameInstant(ZoneId.systemDefault()).toLocalDate();
            }
            this.f13723n.setValue(localDate);
            this.f13724o.setValue(eVar.e().f12259a);
            this.f13725p.h(eVar.e().f12260b);
            this.f13726q.setValue(eVar.e().a());
        }
        this.f13727r.setValue(Boolean.TRUE);
        return Z2.y.f7513a;
    }
}
