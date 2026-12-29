package com.ami.assistant.delivery;

import D3.e;
import D3.n;
import O3.b;
import P1.AbstractC0509w;
import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import androidx.lifecycle.S;
import java.io.File;
import k1.AbstractC0982A;
import k1.y;
import k1.z;
import n3.i;
import r1.AbstractC1300a;
import r2.C1304c;
import r2.G;
import t2.EnumC1367c;
import y3.AbstractC1785z;
import y3.F;
import y3.q0;
import y3.r0;

/* loaded from: classes.dex */
public final class SpeakService extends Service {
    public static volatile boolean g;

    /* renamed from: d, reason: collision with root package name */
    public final e f9046d;

    /* renamed from: e, reason: collision with root package name */
    public q0 f9047e;

    /* renamed from: f, reason: collision with root package name */
    public AudioFocusRequest f9048f;

    public SpeakService() {
        r0 b4 = AbstractC1785z.b();
        F3.e eVar = F.f14717a;
        this.f9046d = AbstractC1785z.a(b.T(b4, n.f1764a));
    }

    public final void a() {
        q0 q0Var = this.f9047e;
        if (q0Var != null) {
            q0Var.a(null);
        }
        b.H(this).e().e();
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
        AudioFocusRequest audioFocusRequest = this.f9048f;
        if (audioFocusRequest != null) {
            ((AudioManager) getSystemService(AudioManager.class)).abandonAudioFocusRequest(audioFocusRequest);
        }
        g = false;
        y.a(this, 1);
        stopSelf();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        g = false;
        b.H(this).e().e();
        AbstractC1785z.d(this.f9046d, null);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i4, int i5) {
        String stringExtra;
        long longExtra = intent != null ? intent.getLongExtra("id", -1L) : -1L;
        String stringExtra2 = intent != null ? intent.getStringExtra("text") : null;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String str = stringExtra2;
        try {
            Notification k = C1304c.k(this, longExtra, str);
            int i6 = Build.VERSION.SDK_INT;
            int i7 = i6 >= 29 ? 2 : 0;
            if (i6 >= 34) {
                AbstractC0982A.a(this, 9002, k, i7);
            } else if (i6 >= 29) {
                z.a(this, 9002, k, i7);
            } else {
                startForeground(9002, k);
            }
            g = true;
            if (i.a(intent != null ? intent.getAction() : null, "com.ami.assistant.action.STOP_SPEAKING") || longExtra < 0) {
                a();
                return 2;
            }
            S s4 = EnumC1367c.f12250e;
            String stringExtra3 = intent != null ? intent.getStringExtra("lang") : null;
            s4.getClass();
            EnumC1367c f4 = S.f(stringExtra3);
            String str2 = (intent == null || (stringExtra = intent.getStringExtra("audio")) == null || !new File(stringExtra).exists()) ? null : stringExtra;
            q0 q0Var = this.f9047e;
            if (q0Var != null) {
                q0Var.a(null);
            }
            this.f9047e = AbstractC1785z.s(this.f9046d, null, null, new G(this, str2, str, f4, null), 3);
            return 2;
        } catch (Exception e4) {
            Log.w("AmiSpeak", "startForeground failed", e4);
            stopSelf();
            return 2;
        }
    }
}
