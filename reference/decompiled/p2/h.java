package p2;

import Z2.y;
import com.ami.assistant.data.AmiDatabase_Impl;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class h implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11553a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f11554b;

    public /* synthetic */ h(l lVar, int i4) {
        this.f11553a = i4;
        this.f11554b = lVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        k kVar;
        AmiDatabase_Impl amiDatabase_Impl;
        g2.i a4;
        switch (this.f11553a) {
            case 0:
                l lVar = this.f11554b;
                kVar = (k) lVar.g;
                amiDatabase_Impl = (AmiDatabase_Impl) lVar.f11561b;
                a4 = kVar.a();
                try {
                    amiDatabase_Impl.b();
                    try {
                        a4.b();
                        amiDatabase_Impl.m();
                        kVar.d(a4);
                        return y.f7513a;
                    } finally {
                    }
                } finally {
                }
            default:
                l lVar2 = this.f11554b;
                kVar = (k) lVar2.f11566h;
                amiDatabase_Impl = (AmiDatabase_Impl) lVar2.f11561b;
                a4 = kVar.a();
                try {
                    amiDatabase_Impl.b();
                    try {
                        a4.b();
                        amiDatabase_Impl.m();
                        kVar.d(a4);
                        return y.f7513a;
                    } finally {
                    }
                } finally {
                }
        }
    }
}
