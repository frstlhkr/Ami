package w2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import r2.AbstractC1305d;
import t2.EnumC1367c;
import y2.C1747m;
import y2.InterfaceC1749o;
import y2.InterfaceC1755v;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class e1 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13906h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1755v f13907i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p2.b f13908j;
    public final /* synthetic */ String k;
    public final /* synthetic */ S.Z l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f13909m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ S.Z f13910n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ S.Z f13911o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ S.Z f13912p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ S.Z f13913q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ S.Z f13914r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(InterfaceC1755v interfaceC1755v, p2.b bVar, String str, S.Z z4, EnumC1367c enumC1367c, S.Z z5, S.Z z6, S.Z z7, S.Z z8, S.Z z9, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13907i = interfaceC1755v;
        this.f13908j = bVar;
        this.k = str;
        this.l = z4;
        this.f13909m = enumC1367c;
        this.f13910n = z5;
        this.f13911o = z6;
        this.f13912p = z7;
        this.f13913q = z8;
        this.f13914r = z9;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((e1) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new e1(this.f13907i, this.f13908j, this.k, this.l, this.f13909m, this.f13910n, this.f13911o, this.f13912p, this.f13913q, this.f13914r, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13906h;
        S.Z z4 = this.l;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            z4.setValue(Boolean.TRUE);
            p2.b bVar = this.f13908j;
            u2.N n4 = new u2.N(17);
            this.f13906h = 1;
            obj = this.f13907i.b(bVar.f11498b, 6000, n4, new u2.N(19), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        InterfaceC1749o interfaceC1749o = (InterfaceC1749o) obj;
        z4.setValue(Boolean.FALSE);
        if (interfaceC1749o instanceof C1747m) {
            String str = ((C1747m) interfaceC1749o).f14675a;
            AbstractC1305d.m(this.f13909m, this.k, this.f13910n, this.f13911o, this.f13912p, this.f13913q, this.f13914r, str);
        } else {
            this.f13914r.setValue(this.k);
        }
        return Z2.y.f7513a;
    }
}
