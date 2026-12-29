package s2;

import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class i extends AbstractC0864c {
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public G3.a f12031h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f12032i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ r f12033j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(r rVar, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f12033j = rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f12032i = obj;
        this.k |= Integer.MIN_VALUE;
        return this.f12033j.g(this);
    }
}
