package v2;

import f3.AbstractC0864c;

/* renamed from: v2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1504w extends AbstractC0864c {
    public C1507z g;

    /* renamed from: h, reason: collision with root package name */
    public u2.e0 f13256h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f13257i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C1507z f13258j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1504w(C1507z c1507z, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f13258j = c1507z;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f13257i = obj;
        this.k |= Integer.MIN_VALUE;
        return C1507z.f(this.f13258j, null, this);
    }
}
