package p2;

import Z2.y;
import com.ami.assistant.data.AmiDatabase_Impl;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class f implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11548a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11549b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f11550c;

    public /* synthetic */ f(l lVar, Object obj, int i4) {
        this.f11548a = i4;
        this.f11550c = lVar;
        this.f11549b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        AmiDatabase_Impl amiDatabase_Impl;
        j jVar;
        g2.i a4;
        switch (this.f11548a) {
            case 0:
                l lVar = this.f11550c;
                amiDatabase_Impl = (AmiDatabase_Impl) lVar.f11561b;
                amiDatabase_Impl.b();
                try {
                    k kVar = (k) lVar.f11564e;
                    e eVar = (e) this.f11549b;
                    g2.i a5 = kVar.a();
                    try {
                        kVar.e(a5, eVar);
                        a5.b();
                        kVar.d(a5);
                        amiDatabase_Impl.m();
                        amiDatabase_Impl.j();
                        return y.f7513a;
                    } catch (Throwable th) {
                        kVar.d(a5);
                        throw th;
                    }
                } finally {
                }
            case 1:
                l lVar2 = this.f11550c;
                amiDatabase_Impl = (AmiDatabase_Impl) lVar2.f11561b;
                amiDatabase_Impl.b();
                try {
                    jVar = (j) lVar2.f11562c;
                    e eVar2 = (e) this.f11549b;
                    a4 = jVar.a();
                    try {
                        jVar.e(a4, eVar2);
                        long a6 = a4.a();
                        jVar.d(a4);
                        Long valueOf = Long.valueOf(a6);
                        amiDatabase_Impl.m();
                        return valueOf;
                    } finally {
                    }
                } finally {
                }
            default:
                l lVar3 = this.f11550c;
                amiDatabase_Impl = (AmiDatabase_Impl) lVar3.f11561b;
                amiDatabase_Impl.b();
                try {
                    jVar = (j) lVar3.f11563d;
                    c cVar = (c) this.f11549b;
                    a4 = jVar.a();
                    try {
                        jVar.e(a4, cVar);
                        long a7 = a4.a();
                        jVar.d(a4);
                        Long valueOf2 = Long.valueOf(a7);
                        amiDatabase_Impl.m();
                        return valueOf2;
                    } finally {
                    }
                } finally {
                }
        }
    }
}
