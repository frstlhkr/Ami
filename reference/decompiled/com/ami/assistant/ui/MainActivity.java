package com.ami.assistant.ui;

import L0.p;
import S.C0550d;
import S.C0557g0;
import S.T;
import a0.C0619a;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.U;
import c.AbstractC0769n;
import d.AbstractC0814c;
import j.AbstractActivityC0940h;
import n3.i;
import n3.u;
import v2.V;
import v2.W;
import v2.X;
import v2.q0;
import y3.AbstractC1785z;

/* loaded from: classes.dex */
public final class MainActivity extends AbstractActivityC0940h {

    /* renamed from: E, reason: collision with root package name */
    public static final /* synthetic */ int f9049E = 0;

    /* renamed from: C, reason: collision with root package name */
    public final p f9050C = new p(u.a(q0.class), new X(this, 1), new X(this, 0), new X(this, 2));

    /* renamed from: D, reason: collision with root package name */
    public final C0557g0 f9051D = C0550d.M(null, T.f6538i);

    @Override // j.AbstractActivityC0940h, c.AbstractActivityC0767l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AbstractC0769n.a(this);
        v(getIntent());
        AbstractC0814c.a(this, new C0619a(1363192992, new V(this, 1), true));
    }

    @Override // c.AbstractActivityC0767l, android.app.Activity
    public final void onNewIntent(Intent intent) {
        i.f("intent", intent);
        super.onNewIntent(intent);
        v(intent);
    }

    @Override // j.AbstractActivityC0940h, android.app.Activity
    public final void onResume() {
        super.onResume();
        AbstractC1785z.s(U.i(this), null, null, new W(this, null), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003f, code lost:
    
        y3.AbstractC1785z.s(androidx.lifecycle.U.i(r5), null, null, new v2.T(r5, r6, null), 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if (r0.equals("com.ami.assistant.action.TALK") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        if (r0.equals("android.intent.action.VOICE_COMMAND") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r0.equals("android.intent.action.ASSIST") == false) goto L23;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(android.content.Intent r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            java.lang.String r0 = r6.getAction()
            r1 = 3
            S.g0 r2 = r5.f9051D
            r3 = 0
            if (r0 == 0) goto L4b
            int r4 = r0.hashCode()
            switch(r4) {
                case -1012176807: goto L36;
                case 1379536708: goto L27;
                case 1379741366: goto L1e;
                case 1566545774: goto L15;
                default: goto L14;
            }
        L14:
            goto L4b
        L15:
            java.lang.String r4 = "android.intent.action.ASSIST"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L3f
            goto L4b
        L1e:
            java.lang.String r4 = "com.ami.assistant.action.TALK"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L3f
            goto L4b
        L27:
            java.lang.String r4 = "com.ami.assistant.action.MEMO"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L30
            goto L4b
        L30:
            java.lang.String r0 = "memo"
            r2.setValue(r0)
            goto L4b
        L36:
            java.lang.String r4 = "android.intent.action.VOICE_COMMAND"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L3f
            goto L4b
        L3f:
            androidx.lifecycle.q r0 = androidx.lifecycle.U.i(r5)
            v2.T r4 = new v2.T
            r4.<init>(r5, r6, r3)
            y3.AbstractC1785z.s(r0, r3, r3, r4, r1)
        L4b:
            java.lang.String r0 = "route"
            java.lang.String r0 = r6.getStringExtra(r0)
            if (r0 == 0) goto L56
            r2.setValue(r0)
        L56:
            java.lang.String r0 = "resume_listening"
            r2 = 0
            boolean r6 = r6.getBooleanExtra(r0, r2)
            if (r6 == 0) goto L6b
            androidx.lifecycle.q r6 = androidx.lifecycle.U.i(r5)
            v2.U r0 = new v2.U
            r0.<init>(r5, r3)
            y3.AbstractC1785z.s(r6, r3, r3, r0, r1)
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ami.assistant.ui.MainActivity.v(android.content.Intent):void");
    }
}
