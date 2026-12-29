package w2;

import P1.AbstractC0509w;
import d.C0817f;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import v2.C1507z;
import y3.InterfaceC1783x;

/* renamed from: w2.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1565E extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13559h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C1507z f13560i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f13561j;
    public final /* synthetic */ C0817f k;
    public final /* synthetic */ v2.q0 l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f13562m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1565E(C1507z c1507z, String str, C0817f c0817f, v2.q0 q0Var, String str2, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13560i = c1507z;
        this.f13561j = str;
        this.k = c0817f;
        this.l = q0Var;
        this.f13562m = str2;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1565E) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1565E(this.f13560i, this.f13561j, this.k, this.l, this.f13562m, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13559h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            C1507z c1507z = this.f13560i;
            C3.m mVar = new C3.m(this.f13561j, this.k, this.l, this.f13562m, 4);
            this.f13559h = 1;
            if (c1507z.f13278s.d(mVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        return Z2.y.f7513a;
    }
}
