package r2;

import android.content.Context;
import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class x extends AbstractC0864c {
    public C1304c g;

    /* renamed from: h, reason: collision with root package name */
    public Context f11972h;

    /* renamed from: i, reason: collision with root package name */
    public p2.e f11973i;

    /* renamed from: j, reason: collision with root package name */
    public p2.b f11974j;
    public /* synthetic */ Object k;
    public final /* synthetic */ C1304c l;

    /* renamed from: m, reason: collision with root package name */
    public int f11975m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(C1304c c1304c, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.l = c1304c;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.k = obj;
        this.f11975m |= Integer.MIN_VALUE;
        return this.l.b(null, null, this);
    }
}
