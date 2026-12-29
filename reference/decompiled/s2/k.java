package s2;

import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class k extends AbstractC0864c {
    public String g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f12043h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r f12044i;

    /* renamed from: j, reason: collision with root package name */
    public int f12045j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f12044i = rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f12043h = obj;
        this.f12045j |= Integer.MIN_VALUE;
        return this.f12044i.i(null, 0L, this);
    }
}
