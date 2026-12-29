package v2;

import P1.AbstractC0509w;
import android.os.Build;
import d.C0817f;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: v2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1484b extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0817f f13147h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q0 f13148i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S.Z f13149j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1484b(C0817f c0817f, q0 q0Var, S.Z z4, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13147h = c0817f;
        this.f13148i = q0Var;
        this.f13149j = z4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C1484b c1484b = (C1484b) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj);
        Z2.y yVar = Z2.y.f7513a;
        c1484b.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1484b(this.f13147h, this.f13148i, this.f13149j, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        p2.b bVar = (p2.b) this.f13149j.getValue();
        Z2.y yVar = Z2.y.f7513a;
        if (bVar != null && !bVar.f11492F) {
            if (Build.VERSION.SDK_INT >= 33) {
                this.f13147h.W("android.permission.POST_NOTIFICATIONS");
            }
            this.f13148i.g(new u2.N(4));
        }
        return yVar;
    }
}
