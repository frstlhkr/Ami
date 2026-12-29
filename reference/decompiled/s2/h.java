package s2;

import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class h extends AbstractC0864c {
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public G3.a f12027h;

    /* renamed from: i, reason: collision with root package name */
    public p2.e f12028i;

    /* renamed from: j, reason: collision with root package name */
    public long f12029j;
    public /* synthetic */ Object k;
    public final /* synthetic */ r l;

    /* renamed from: m, reason: collision with root package name */
    public int f12030m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(r rVar, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.l = rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.k = obj;
        this.f12030m |= Integer.MIN_VALUE;
        return this.l.f(0L, this);
    }
}
