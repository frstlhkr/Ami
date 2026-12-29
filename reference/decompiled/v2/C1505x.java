package v2;

import P1.AbstractC0509w;
import com.ami.assistant.AmiApp;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import n2.C1115c;
import y2.InterfaceC1755v;
import y3.InterfaceC1783x;

/* renamed from: v2.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1505x extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13259h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C1507z f13260i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1505x(C1507z c1507z, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13260i = c1507z;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1505x) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1505x(this.f13260i, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        String str;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13259h;
        C1507z c1507z = this.f13260i;
        C1115c c1115c = c1507z.f13264b;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            p2.p d4 = c1115c.d();
            this.f13259h = 1;
            obj = B3.L.k(d4.f11606b, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        p2.b bVar = (p2.b) obj;
        AmiApp amiApp = AmiApp.f9008e;
        InterfaceC1755v A4 = r2.p.A(P1.x.z(), c1115c.c(), bVar.f11500d, bVar.f11498b);
        c1507z.f13280u = A4;
        if (A4 != null) {
            str = A4.c();
        } else {
            str = bVar.f11500d == p2.d.g ? "Google" : null;
        }
        c1507z.f13272m.j(str);
        Boolean valueOf = Boolean.valueOf(A4 != null ? A4.a() : false);
        B3.a0 a0Var = c1507z.f13274o;
        a0Var.getClass();
        a0Var.l(null, valueOf);
        return Z2.y.f7513a;
    }
}
