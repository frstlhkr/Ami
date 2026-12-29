package p2;

import Z2.y;
import com.ami.assistant.data.AmiDatabase_Impl;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class g implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f11551a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f11552b;

    public g(l lVar, long j2) {
        this.f11552b = lVar;
        this.f11551a = j2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        l lVar = this.f11552b;
        k kVar = (k) lVar.f11565f;
        AmiDatabase_Impl amiDatabase_Impl = (AmiDatabase_Impl) lVar.f11561b;
        g2.i a4 = kVar.a();
        a4.j(1, this.f11551a);
        try {
            amiDatabase_Impl.b();
            try {
                a4.b();
                amiDatabase_Impl.m();
                kVar.d(a4);
                return y.f7513a;
            } finally {
                amiDatabase_Impl.j();
            }
        } catch (Throwable th) {
            kVar.d(a4);
            throw th;
        }
    }
}
