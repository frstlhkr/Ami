package com.ami.assistant.data;

import Z1.d;
import a3.w;
import a3.x;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.CancellationSignal;
import android.os.Looper;
import c2.h;
import c2.n;
import c2.v;
import f2.InterfaceC0859a;
import f2.InterfaceC0861c;
import g2.C0892a;
import g2.C0893b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import n3.i;
import p2.C1225a;
import p2.l;

/* loaded from: classes.dex */
public abstract class AmiDatabase {
    public static final C1225a l = new C1225a();

    /* renamed from: a, reason: collision with root package name */
    public volatile C0893b f9011a;

    /* renamed from: b, reason: collision with root package name */
    public d f9012b;

    /* renamed from: c, reason: collision with root package name */
    public v f9013c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC0859a f9014d;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f9016f;

    /* renamed from: j, reason: collision with root package name */
    public final Map f9019j;
    public final LinkedHashMap k;

    /* renamed from: e, reason: collision with root package name */
    public final n f9015e = c();
    public final LinkedHashMap g = new LinkedHashMap();

    /* renamed from: h, reason: collision with root package name */
    public final ReentrantReadWriteLock f9017h = new ReentrantReadWriteLock();

    /* renamed from: i, reason: collision with root package name */
    public final ThreadLocal f9018i = new ThreadLocal();

    public AmiDatabase() {
        Map synchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        i.e("synchronizedMap(mutableMapOf())", synchronizedMap);
        this.f9019j = synchronizedMap;
        this.k = new LinkedHashMap();
    }

    public static Object n(Class cls, InterfaceC0859a interfaceC0859a) {
        if (cls.isInstance(interfaceC0859a)) {
            return interfaceC0859a;
        }
        if (interfaceC0859a instanceof c2.i) {
            return n(cls, ((c2.i) interfaceC0859a).a());
        }
        return null;
    }

    public final void a() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        a();
        a();
        C0893b s4 = g().s();
        this.f9015e.d(s4);
        if (s4.g()) {
            s4.b();
        } else {
            s4.a();
        }
    }

    public abstract n c();

    public abstract InterfaceC0859a d(h hVar);

    public abstract l e();

    public List f(LinkedHashMap linkedHashMap) {
        i.f("autoMigrationSpecs", linkedHashMap);
        return a3.v.f7629d;
    }

    public final InterfaceC0859a g() {
        InterfaceC0859a interfaceC0859a = this.f9014d;
        if (interfaceC0859a != null) {
            return interfaceC0859a;
        }
        i.i("internalOpenHelper");
        throw null;
    }

    public Set h() {
        return x.f7631d;
    }

    public Map i() {
        return w.f7630d;
    }

    public final void j() {
        g().s().d();
        if (g().s().f()) {
            return;
        }
        n nVar = this.f9015e;
        if (nVar.f8986f.compareAndSet(false, true)) {
            d dVar = nVar.f8981a.f9012b;
            if (dVar != null) {
                dVar.execute(nVar.f8990m);
            } else {
                i.i("internalQueryExecutor");
                throw null;
            }
        }
    }

    public final boolean k() {
        C0893b c0893b = this.f9011a;
        return c0893b != null && c0893b.f9984d.isOpen();
    }

    public final Cursor l(InterfaceC0861c interfaceC0861c, CancellationSignal cancellationSignal) {
        i.f("query", interfaceC0861c);
        a();
        if (!g().s().f() && this.f9018i.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
        if (cancellationSignal == null) {
            return g().s().i(interfaceC0861c);
        }
        C0893b s4 = g().s();
        s4.getClass();
        i.f("query", interfaceC0861c);
        String d4 = interfaceC0861c.d();
        String[] strArr = C0893b.f9983e;
        i.c(cancellationSignal);
        C0892a c0892a = new C0892a(0, interfaceC0861c);
        SQLiteDatabase sQLiteDatabase = s4.f9984d;
        i.f("sQLiteDatabase", sQLiteDatabase);
        i.f("sql", d4);
        Cursor rawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(c0892a, d4, strArr, null, cancellationSignal);
        i.e("sQLiteDatabase.rawQueryW…ationSignal\n            )", rawQueryWithFactory);
        return rawQueryWithFactory;
    }

    public final void m() {
        g().s().l();
    }
}
