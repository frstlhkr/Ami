package v2;

import P1.AbstractC0509w;
import android.media.ToneGenerator;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.AbstractC1785z;
import y3.InterfaceC1783x;

/* renamed from: v2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1500s extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13246h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ToneGenerator f13247i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1500s(ToneGenerator toneGenerator, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13247i = toneGenerator;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1500s) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1500s(this.f13247i, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13246h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            this.f13246h = 1;
            if (AbstractC1785z.g(300L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        this.f13247i.release();
        return Z2.y.f7513a;
    }
}
