package s2;

import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class p extends AbstractC0864c {
    public r g;

    /* renamed from: h, reason: collision with root package name */
    public Object f12073h;

    /* renamed from: i, reason: collision with root package name */
    public Object f12074i;

    /* renamed from: j, reason: collision with root package name */
    public long f12075j;
    public /* synthetic */ Object k;
    public final /* synthetic */ r l;

    /* renamed from: m, reason: collision with root package name */
    public int f12076m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.l = rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.k = obj;
        this.f12076m |= Integer.MIN_VALUE;
        return this.l.p(0L, null, this);
    }
}
