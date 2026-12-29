package v2;

import P1.AbstractC0509w;
import com.ami.assistant.data.AmiDatabase_Impl;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class c0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13154h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q0 f13155i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(q0 q0Var, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13155i = q0Var;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((c0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new c0(this.f13155i, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13154h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            p2.l a4 = this.f13155i.f13233b.a();
            this.f13154h = 1;
            a4.getClass();
            if (c2.g.b((AmiDatabase_Impl) a4.f11561b, new p2.h(a4, 1), this) == aVar) {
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
