package y2;

import e.C0837a;
import f3.AbstractC0864c;
import m3.InterfaceC1086c;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class O extends AbstractC0864c {
    public C0837a g;

    /* renamed from: h, reason: collision with root package name */
    public EnumC1367c f14600h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC1086c f14601i;

    /* renamed from: j, reason: collision with root package name */
    public int f14602j;
    public /* synthetic */ Object k;
    public final /* synthetic */ C0837a l;

    /* renamed from: m, reason: collision with root package name */
    public int f14603m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(C0837a c0837a, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.l = c0837a;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.k = obj;
        this.f14603m |= Integer.MIN_VALUE;
        return this.l.d(null, 0, null, this);
    }
}
