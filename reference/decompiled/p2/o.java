package p2;

import P1.AbstractC0509w;
import Z2.y;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class o extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f11602h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f11603i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1086c f11604j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, InterfaceC1086c interfaceC1086c, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f11603i = pVar;
        this.f11604j = interfaceC1086c;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        o oVar = (o) l((InterfaceC0829d) obj2, (K1.b) obj);
        y yVar = y.f7513a;
        oVar.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        o oVar = new o(this.f11603i, this.f11604j, interfaceC0829d);
        oVar.f11602h = obj;
        return oVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        String str;
        K1.d dVar = m.f11577a;
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        K1.b bVar = (K1.b) this.f11602h;
        b bVar2 = (b) this.f11604j.j(p.a(this.f11603i, bVar));
        bVar.d(dVar, bVar2.f11497a);
        bVar.d(m.f11578b, bVar2.f11498b.f12255d);
        K1.d dVar2 = m.f11579c;
        EnumC1367c enumC1367c = bVar2.f11499c;
        if (enumC1367c == null || (str = enumC1367c.f12255d) == null) {
            str = "";
        }
        bVar.d(dVar2, str);
        bVar.d(m.f11580d, bVar2.f11500d.name());
        bVar.d(m.f11581e, bVar2.f11501e);
        bVar.d(m.f11582f, Boolean.valueOf(bVar2.f11502f));
        bVar.d(m.g, bVar2.g);
        bVar.d(m.f11583h, bVar2.f11503h);
        bVar.d(m.f11584i, bVar2.f11504i);
        bVar.d(m.f11585j, new Float(bVar2.f11505j));
        bVar.d(m.k, bVar2.k.name());
        bVar.d(m.l, Boolean.valueOf(bVar2.l));
        bVar.d(m.f11586m, new Integer(bVar2.f11506m));
        bVar.d(m.f11587n, new Float(bVar2.f11507n));
        bVar.d(m.f11588o, bVar2.f11508o.name());
        bVar.d(m.f11589p, Boolean.valueOf(bVar2.f11509p));
        bVar.d(m.f11590q, new Integer(bVar2.f11510q));
        bVar.d(m.f11591r, Boolean.valueOf(bVar2.f11511r));
        bVar.d(m.f11592s, Boolean.valueOf(bVar2.f11512s));
        bVar.d(m.f11593t, Boolean.valueOf(bVar2.f11513t));
        bVar.d(m.f11594u, bVar2.f11514u);
        bVar.d(m.f11595v, bVar2.f11515v);
        bVar.d(m.f11596w, bVar2.f11516w);
        bVar.d(m.f11597x, bVar2.f11517x);
        bVar.d(m.f11598y, Boolean.valueOf(bVar2.f11518y));
        bVar.d(m.f11599z, bVar2.f11519z.name());
        bVar.d(m.f11567A, bVar2.f11487A.name());
        bVar.d(m.f11568B, bVar2.f11488B);
        bVar.d(m.f11569C, Boolean.valueOf(bVar2.f11489C));
        bVar.d(m.f11570D, Boolean.valueOf(bVar2.f11490D));
        bVar.d(m.f11571E, Boolean.valueOf(bVar2.f11491E));
        bVar.d(m.f11572F, Boolean.valueOf(bVar2.f11492F));
        bVar.d(m.f11573G, Boolean.valueOf(bVar2.f11493G));
        bVar.d(m.f11574H, Boolean.valueOf(bVar2.f11494H));
        bVar.d(m.f11575I, Boolean.valueOf(bVar2.f11495I));
        bVar.d(m.f11576J, Boolean.valueOf(bVar2.f11496J));
        return y.f7513a;
    }
}
