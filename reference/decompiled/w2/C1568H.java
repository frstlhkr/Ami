package w2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.util.List;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: w2.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1568H extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13580h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ B.G f13581i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S.Z f13582j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1568H(B.G g, S.Z z4, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13581i = g;
        this.f13582j = z4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1568H) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1568H(this.f13581i, this.f13582j, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13580h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            S.Z z4 = this.f13582j;
            if (!((List) z4.getValue()).isEmpty()) {
                int size = ((List) z4.getValue()).size();
                this.f13580h = 1;
                if (B.G.f(this.f13581i, size, this) == aVar) {
                    return aVar;
                }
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
