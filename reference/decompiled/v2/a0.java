package v2;

import P1.AbstractC0509w;
import S.C0551d0;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import androidx.lifecycle.AbstractC0677a;
import d.C0817f;
import java.io.File;
import java.time.LocalDateTime;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import r1.AbstractC1300a;
import t2.EnumC1367c;
import w2.C1608l;
import w2.C1621r0;
import w2.c1;
import y3.AbstractC1785z;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final /* synthetic */ class a0 implements InterfaceC1084a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13145e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13146f;
    public final /* synthetic */ Object g;

    public /* synthetic */ a0(AbstractC0677a abstractC0677a, String str, Object obj, int i4) {
        this.f13144d = i4;
        this.f13146f = abstractC0677a;
        this.f13145e = str;
        this.g = obj;
    }

    @Override // m3.InterfaceC1084a
    public final Object b() {
        switch (this.f13144d) {
            case 0:
                Intent putExtra = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", (String) this.f13145e);
                n3.i.e("putExtra(...)", putExtra);
                Intent addFlags = Intent.createChooser(putExtra, null).addFlags(268435456);
                Context context = (Context) this.f13146f;
                context.startActivity(addFlags);
                new File(context.getFilesDir(), "last_crash.txt").delete();
                new File(context.getFilesDir(), "last_error.txt").delete();
                ((S.Z) this.g).setValue(null);
                break;
            case 1:
                q0 q0Var = (q0) this.f13146f;
                AbstractC1785z.s(androidx.lifecycle.U.k(q0Var), null, null, new m0(q0Var, new C1608l(q0Var, (String) this.f13145e, (C0551d0) this.g, 2), null), 3);
                break;
            case 2:
                ((S.Z) this.g).setValue(Boolean.FALSE);
                q0 q0Var2 = (q0) this.f13146f;
                String str = (String) this.f13145e;
                n3.i.f("done", str);
                AbstractC1785z.s(androidx.lifecycle.U.k(q0Var2), null, null, new f0(q0Var2, str, null), 3);
                break;
            case 3:
                ((C1507z) this.f13146f).f13275p.j(null);
                String str2 = (String) this.f13145e;
                if (str2.equals("no_engine") || v3.u.P(str2, "tts_lang:")) {
                    ((InterfaceC1086c) this.g).j("settings/language");
                }
                break;
            case 4:
                r2.F.n((S.Z) this.g, false);
                ((InterfaceC1086c) this.f13145e).j(Long.valueOf(((p2.e) this.f13146f).f11530a));
                break;
            case 5:
                D3.e eVar = (D3.e) this.f13145e;
                S.Z z4 = (S.Z) this.g;
                p2.e eVar2 = (p2.e) this.f13146f;
                if (((Boolean) z4.getValue()).booleanValue()) {
                    MediaPlayer mediaPlayer = AbstractC1300a.f11893e;
                    if (mediaPlayer != null) {
                        try {
                            mediaPlayer.stop();
                        } catch (Throwable th) {
                            AbstractC0509w.t(th);
                        }
                        try {
                            mediaPlayer.release();
                        } catch (Throwable th2) {
                            AbstractC0509w.t(th2);
                        }
                    }
                    AbstractC1300a.f11893e = null;
                    z4.setValue(Boolean.FALSE);
                } else {
                    AbstractC1785z.s(eVar, null, null, new C1621r0(eVar2, z4, null), 3);
                }
                break;
            case 6:
                ((S.Z) this.g).setValue((EnumC1367c) this.f13145e);
                ((C0817f) this.f13146f).W(new String[]{"application/zip", "application/x-zip-compressed", "application/octet-stream"});
                break;
            case 7:
                ((q0) this.f13145e).g(new C1492j((EnumC1367c) this.f13146f, 9, (y2.K) this.g));
                break;
            case 8:
                InterfaceC1783x interfaceC1783x = (InterfaceC1783x) this.f13145e;
                S.Z z5 = (S.Z) this.g;
                File file = (File) this.f13146f;
                if (((Boolean) z5.getValue()).booleanValue()) {
                    MediaPlayer mediaPlayer2 = AbstractC1300a.f11893e;
                    if (mediaPlayer2 != null) {
                        try {
                            mediaPlayer2.stop();
                        } catch (Throwable th3) {
                            AbstractC0509w.t(th3);
                        }
                        try {
                            mediaPlayer2.release();
                        } catch (Throwable th4) {
                            AbstractC0509w.t(th4);
                        }
                    }
                    AbstractC1300a.f11893e = null;
                    z5.setValue(Boolean.FALSE);
                } else {
                    AbstractC1785z.s(interfaceC1783x, null, null, new c1(file, z5, null), 3);
                }
                break;
            default:
                ((S.Z) this.g).setValue((LocalDateTime) this.f13145e);
                ((S.Z) this.f13146f).setValue(null);
                break;
        }
        return Z2.y.f7513a;
    }

    public /* synthetic */ a0(Object obj, S.Z z4, Object obj2, int i4) {
        this.f13144d = i4;
        this.f13145e = obj;
        this.g = z4;
        this.f13146f = obj2;
    }

    public /* synthetic */ a0(Object obj, Object obj2, Object obj3, int i4) {
        this.f13144d = i4;
        this.f13145e = obj;
        this.f13146f = obj2;
        this.g = obj3;
    }
}
