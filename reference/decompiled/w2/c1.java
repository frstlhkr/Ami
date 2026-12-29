package w2;

import P1.AbstractC0509w;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.io.File;
import m3.InterfaceC1088e;
import y2.C1744j;
import y3.AbstractC1785z;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class c1 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13853h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ File f13854i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S.Z f13855j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(File file, S.Z z4, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13854i = file;
        this.f13855j = z4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((c1) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new c1(this.f13854i, this.f13855j, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13853h;
        S.Z z4 = this.f13855j;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            z4.setValue(Boolean.TRUE);
            String absolutePath = this.f13854i.getAbsolutePath();
            n3.i.e("getAbsolutePath(...)", absolutePath);
            this.f13853h = 1;
            F3.e eVar = y3.F.f14717a;
            if (AbstractC1785z.A(D3.n.f1764a, new C1744j(absolutePath, 1, 1.0f, null), this) == aVar) {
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
