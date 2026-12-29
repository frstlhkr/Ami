package s2;

import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class q extends AbstractC0864c {
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public Object f12077h;

    /* renamed from: i, reason: collision with root package name */
    public p2.e f12078i;

    /* renamed from: j, reason: collision with root package name */
    public long f12079j;
    public int k;
    public /* synthetic */ Object l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r f12080m;

    /* renamed from: n, reason: collision with root package name */
    public int f12081n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f12080m = rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.l = obj;
        this.f12081n |= Integer.MIN_VALUE;
        return this.f12080m.q(0L, 0, this);
    }
}
