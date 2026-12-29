package r2;

import android.content.Context;
import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class y extends AbstractC0864c {
    public Context g;

    /* renamed from: h, reason: collision with root package name */
    public s2.b f11976h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f11977i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C1304c f11978j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(C1304c c1304c, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f11978j = c1304c;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f11977i = obj;
        this.k |= Integer.MIN_VALUE;
        return this.f11978j.c(null, null, this);
    }
}
