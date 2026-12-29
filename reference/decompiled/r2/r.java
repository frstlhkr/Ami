package r2;

import G1.C0225y;
import d3.InterfaceC0829d;
import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class r extends AbstractC0864c {
    public /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public int f11957h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0225y f11958i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C0225y c0225y, InterfaceC0829d interfaceC0829d) {
        super(interfaceC0829d);
        this.f11958i = c0225y;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.g = obj;
        this.f11957h |= Integer.MIN_VALUE;
        return this.f11958i.k(null, this);
    }
}
