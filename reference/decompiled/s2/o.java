package s2;

import f3.AbstractC0864c;
import java.time.Instant;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class o extends AbstractC0864c {
    public r g;

    /* renamed from: h, reason: collision with root package name */
    public G3.a f12066h;

    /* renamed from: i, reason: collision with root package name */
    public Instant f12067i;

    /* renamed from: j, reason: collision with root package name */
    public List f12068j;
    public Iterator k;
    public p2.e l;

    /* renamed from: m, reason: collision with root package name */
    public long f12069m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f12070n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r f12071o;

    /* renamed from: p, reason: collision with root package name */
    public int f12072p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f12071o = rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f12070n = obj;
        this.f12072p |= Integer.MIN_VALUE;
        return this.f12071o.o(this);
    }
}
