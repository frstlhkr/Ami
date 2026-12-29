package w2;

import P1.AbstractC0509w;
import android.content.Context;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: w2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1614o extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public S.Z f14062h;

    /* renamed from: i, reason: collision with root package name */
    public int f14063i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f14064j;
    public final /* synthetic */ S.Z k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1614o(Context context, S.Z z4, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14064j = context;
        this.k = z4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1614o) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1614o(this.f14064j, this.k, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        S.Z z4;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f14063i;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            y2.J e4 = O3.b.H(this.f14064j).e();
            S.Z z5 = this.k;
            this.f14062h = z5;
            this.f14063i = 1;
            obj = e4.a(this);
            if (obj == aVar) {
                return aVar;
            }
            z4 = z5;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z4 = this.f14062h;
            AbstractC0509w.c0(obj);
        }
        z4.setValue((Boolean) obj);
        return Z2.y.f7513a;
    }
}
