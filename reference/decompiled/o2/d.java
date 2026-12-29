package o2;

import android.content.Context;
import androidx.lifecycle.S;
import f3.AbstractC0864c;
import s2.r;

/* loaded from: classes.dex */
public final class d extends AbstractC0864c {
    public Context g;

    /* renamed from: h, reason: collision with root package name */
    public r f11451h;

    /* renamed from: i, reason: collision with root package name */
    public long f11452i;

    /* renamed from: j, reason: collision with root package name */
    public long f11453j;
    public /* synthetic */ Object k;
    public final /* synthetic */ S l;

    /* renamed from: m, reason: collision with root package name */
    public int f11454m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(S s4, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.l = s4;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.k = obj;
        this.f11454m |= Integer.MIN_VALUE;
        return this.l.j(null, null, 0L, 0, this);
    }
}
