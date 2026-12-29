package w2;

import P1.AbstractC0509w;
import android.content.Context;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.util.List;
import m3.InterfaceC1088e;
import t2.EnumC1367c;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class L0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13622h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f13623i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f13624j;
    public final /* synthetic */ p2.b k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(Context context, EnumC1367c enumC1367c, p2.b bVar, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13623i = context;
        this.f13624j = enumC1367c;
        this.k = bVar;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((L0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new L0(this.f13623i, this.f13624j, this.k, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13622h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            y2.J e4 = O3.b.H(this.f13623i).e();
            List list = u2.O.f12678a;
            EnumC1367c enumC1367c = this.f13624j;
            String a4 = u2.O.a(enumC1367c);
            p2.b bVar = this.k;
            String str = bVar.f11488B;
            if (v3.n.a0(str)) {
                str = null;
            }
            String b4 = u2.O.b(a4, enumC1367c, bVar.f11487A, str, q3.d.f11640d);
            String e5 = bVar.e(enumC1367c);
            p2.r rVar = p2.r.f11611f;
            this.f13622h = 1;
            if (e4.d(b4, enumC1367c, e5, bVar.f11505j, bVar.f11507n, rVar, this) == aVar) {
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
