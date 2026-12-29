package p2;

import B3.C0086t;
import d3.InterfaceC0829d;
import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class n extends AbstractC0864c {
    public /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public int f11600h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0086t f11601i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(C0086t c0086t, InterfaceC0829d interfaceC0829d) {
        super(interfaceC0829d);
        this.f11601i = c0086t;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.g = obj;
        this.f11600h |= Integer.MIN_VALUE;
        return this.f11601i.k(null, this);
    }
}
