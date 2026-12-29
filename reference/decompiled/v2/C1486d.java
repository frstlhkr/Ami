package v2;

import P.T3;
import P.V3;
import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: v2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1486d extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public q0 f13156h;

    /* renamed from: i, reason: collision with root package name */
    public int f13157i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S.Z f13158j;
    public final /* synthetic */ V3 k;
    public final /* synthetic */ q0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1486d(S.Z z4, V3 v32, q0 q0Var, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13158j = z4;
        this.k = v32;
        this.l = q0Var;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1486d) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1486d(this.f13158j, this.k, this.l, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        q0 q0Var;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13157i;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            String str = (String) this.f13158j.getValue();
            if (str != null) {
                q0 q0Var2 = this.l;
                this.f13156h = q0Var2;
                this.f13157i = 1;
                V3 v32 = this.k;
                v32.getClass();
                if (v32.a(new T3(str, null, false, 1), this) == aVar) {
                    return aVar;
                }
                q0Var = q0Var2;
            }
            return Z2.y.f7513a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        q0Var = this.f13156h;
        AbstractC0509w.c0(obj);
        q0Var.g.j(null);
        return Z2.y.f7513a;
    }
}
