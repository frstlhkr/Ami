package w2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y2.C1744j;
import y3.AbstractC1785z;
import y3.InterfaceC1783x;

/* renamed from: w2.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1621r0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f14085h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p2.e f14086i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S.Z f14087j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1621r0(p2.e eVar, S.Z z4, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14086i = eVar;
        this.f14087j = z4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1621r0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1621r0(this.f14086i, this.f14087j, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f14085h;
        S.Z z4 = this.f14087j;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            z4.setValue(Boolean.TRUE);
            String str = this.f14086i.f11547u;
            n3.i.c(str);
            this.f14085h = 1;
            F3.e eVar = y3.F.f14717a;
            if (AbstractC1785z.A(D3.n.f1764a, new C1744j(str, 1, 1.0f, null), this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        z4.setValue(Boolean.FALSE);
        return Z2.y.f7513a;
    }
}
