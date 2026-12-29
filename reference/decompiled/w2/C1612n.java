package w2;

import A.AbstractC0008e;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import m3.InterfaceC1084a;

/* renamed from: w2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1612n implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.Z f14058e;

    public /* synthetic */ C1612n(S.Z z4, int i4) {
        this.f14057d = i4;
        this.f14058e = z4;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f14057d) {
            case 0:
                this.f14058e.setValue(Boolean.TRUE);
                break;
            case 1:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case 2:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case 3:
                this.f14058e.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                break;
            case 4:
                this.f14058e.setValue(Boolean.TRUE);
                break;
            case 5:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case 6:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case 7:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case 8:
                this.f14058e.setValue(Boolean.TRUE);
                break;
            case 9:
                this.f14058e.setValue(Boolean.TRUE);
                break;
            case 10:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case Platform.NETBSD /* 11 */:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case 12:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case 13:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case 14:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case AbstractC0008e.g /* 15 */:
                this.f14058e.setValue(Boolean.TRUE);
                break;
            case DLLCallback.DLL_FPTRS /* 16 */:
                this.f14058e.setValue(null);
                break;
            case 17:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case 18:
                r2.F.n(this.f14058e, true);
                break;
            case 19:
                r2.F.n(this.f14058e, false);
                break;
            case 20:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case 21:
                this.f14058e.setValue(null);
                break;
            case 22:
                this.f14058e.setValue(null);
                break;
            case 23:
                this.f14058e.setValue(Boolean.TRUE);
                break;
            case 24:
                this.f14058e.setValue(Boolean.TRUE);
                break;
            case 25:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case 26:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            case 27:
                this.f14058e.setValue(Boolean.FALSE);
                break;
            default:
                this.f14058e.setValue(Boolean.FALSE);
                break;
        }
        return Z2.y.f7513a;
    }
}
