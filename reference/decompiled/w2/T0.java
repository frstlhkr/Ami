package w2;

import a3.AbstractC0644m;
import android.content.Intent;
import f.C0849a;
import java.util.ArrayList;
import m3.InterfaceC1086c;
import r2.AbstractC1305d;
import t2.EnumC1367c;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final /* synthetic */ class T0 implements InterfaceC1086c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13680d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f13681e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.Z f13682f;
    public final /* synthetic */ S.Z g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S.Z f13683h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ S.Z f13684i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f13685j;
    public final /* synthetic */ Object k;

    public /* synthetic */ T0(S.Z z4, S.Z z5, S.Z z6, S.Z z7, String str, y2.M m4, InterfaceC1783x interfaceC1783x) {
        this.f13681e = str;
        this.f13685j = m4;
        this.k = interfaceC1783x;
        this.f13682f = z4;
        this.g = z5;
        this.f13683h = z6;
        this.f13684i = z7;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        ArrayList<String> stringArrayListExtra;
        switch (this.f13680d) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                String str = this.f13681e;
                S.Z z4 = this.f13682f;
                if (booleanValue) {
                    AbstractC1305d.t((y2.M) this.f13685j, (InterfaceC1783x) this.k, str, z4, this.g, this.f13683h, this.f13684i);
                } else {
                    z4.setValue(str);
                }
                break;
            default:
                C0849a c0849a = (C0849a) obj;
                n3.i.f("res", c0849a);
                if (c0849a.f9724d == -1) {
                    Intent intent = c0849a.f9725e;
                    AbstractC1305d.m((EnumC1367c) this.f13685j, this.f13681e, this.f13682f, this.g, this.f13683h, this.f13684i, (S.Z) this.k, (intent == null || (stringArrayListExtra = intent.getStringArrayListExtra("android.speech.extra.RESULTS")) == null) ? null : (String) AbstractC0644m.r0(stringArrayListExtra));
                }
                break;
        }
        return Z2.y.f7513a;
    }

    public /* synthetic */ T0(EnumC1367c enumC1367c, String str, S.Z z4, S.Z z5, S.Z z6, S.Z z7, S.Z z8) {
        this.f13685j = enumC1367c;
        this.f13681e = str;
        this.f13682f = z4;
        this.g = z5;
        this.f13683h = z6;
        this.f13684i = z7;
        this.k = z8;
    }
}
