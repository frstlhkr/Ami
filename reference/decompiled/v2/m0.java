package v2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.util.List;
import m3.InterfaceC1088e;
import w2.C1608l;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class m0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13211h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q0 f13212i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C1608l f13213j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(q0 q0Var, C1608l c1608l, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13212i = q0Var;
        this.f13213j = c1608l;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((m0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new m0(this.f13212i, this.f13213j, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13211h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            s2.r b4 = this.f13212i.f13233b.b();
            this.f13211h = 1;
            obj = b4.o(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        this.f13213j.j(new Integer(((List) obj).size()));
        return Z2.y.f7513a;
    }
}
