package y2;

import e.C0837a;
import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class N extends AbstractC0864c {
    public /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0837a f14598h;

    /* renamed from: i, reason: collision with root package name */
    public int f14599i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(C0837a c0837a, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f14598h = c0837a;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.g = obj;
        this.f14599i |= Integer.MIN_VALUE;
        return this.f14598h.b(null, 0, null, null, this);
    }
}
