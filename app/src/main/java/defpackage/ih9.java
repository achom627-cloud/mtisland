package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.Image;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ih9 {
    public static boolean j = true;
    public final e00 d;
    public final rk9 e;
    public final v6a f;
    public final i58 g;
    public boolean i;
    public final AtomicInteger b = new AtomicInteger(0);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final j30 a = new j30(5);
    public final k40 h = new k40();

    public ih9(ht4 ht4Var, e00 e00Var, rk9 rk9Var, v6a v6aVar) {
        ni9.f(ht4Var, "MlKitContext can not be null");
        this.d = e00Var;
        this.e = rk9Var;
        this.f = v6aVar;
        Context contextB = ht4Var.b();
        i58 i58Var = new i58();
        i58Var.V = new AtomicLong(-1L);
        i58Var.U = new v38(contextB, v38.i, new x87("mlkit:vision"), af3.b);
        this.g = i58Var;
    }

    public final w5a a(Executor executor, final Callable callable, final zw7 zw7Var) {
        if (this.b.get() <= 0) {
            throw new IllegalStateException();
        }
        if (((w5a) zw7Var.V).e()) {
            w5a w5aVar = new w5a();
            w5aVar.i();
            return w5aVar;
        }
        final i86 i86Var = new i86(14);
        final p87 p87Var = new p87((zw7) i86Var.V);
        ho hoVar = new ho(executor, zw7Var, i86Var, p87Var);
        this.a.h(new Runnable() { // from class: hh9
            @Override // java.lang.Runnable
            public final void run() {
                ih9 ih9Var = this.U;
                zw7 zw7Var2 = zw7Var;
                i86 i86Var2 = i86Var;
                Callable callable2 = callable;
                p87 p87Var2 = p87Var;
                try {
                    if (((w5a) zw7Var2.V).e()) {
                        i86Var2.g();
                        return;
                    }
                    try {
                        AtomicBoolean atomicBoolean = ih9Var.c;
                        if (!atomicBoolean.get()) {
                            synchronized (ih9Var) {
                                ih9Var.i = ih9Var.e.a();
                            }
                            atomicBoolean.set(true);
                        }
                        if (((w5a) zw7Var2.V).e()) {
                            i86Var2.g();
                            return;
                        }
                        Object objCall = callable2.call();
                        if (((w5a) zw7Var2.V).e()) {
                            i86Var2.g();
                        } else {
                            p87Var2.a.j(objCall);
                        }
                    } catch (RuntimeException e) {
                        throw new it4("Internal error has occurred when executing ML Kit tasks", e);
                    }
                } catch (Exception e2) {
                    if (((w5a) zw7Var2.V).e()) {
                        i86Var2.g();
                    } else {
                        p87Var2.a(e2);
                    }
                }
            }
        }, hoVar);
        return p87Var.a;
    }

    public final List b(ew3 ew3Var) throws Throwable {
        ih9 ih9Var;
        ew3 ew3Var2;
        synchronized (this) {
            try {
                try {
                    k40 k40Var = this.h;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    k40Var.a(ew3Var);
                    try {
                        ArrayList arrayListB = this.e.b(ew3Var);
                        ih9Var = this;
                        ew3Var2 = ew3Var;
                        try {
                            ih9Var.c(aw9.V, jElapsedRealtime, ew3Var2, arrayListB);
                            j = false;
                            return arrayListB;
                        } catch (it4 e) {
                            e = e;
                            it4 it4Var = e;
                            ih9Var.c(it4Var.U == 14 ? aw9.W : aw9.Z, jElapsedRealtime, ew3Var2, null);
                            throw it4Var;
                        }
                    } catch (it4 e2) {
                        e = e2;
                        ih9Var = this;
                        ew3Var2 = ew3Var;
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        throw th;
    }

    public final void c(final aw9 aw9Var, long j2, final ew3 ew3Var, List list) {
        boolean z = false;
        final js8 js8Var = new js8(0);
        final js8 js8Var2 = new js8(0);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jz jzVar = (jz) it.next();
                int format = jzVar.a.getFormat();
                if (format > 4096 || format == 0) {
                    format = -1;
                }
                uw9 uw9Var = (uw9) qm8.a.get(format);
                if (uw9Var == null) {
                    uw9Var = uw9.V;
                }
                js8Var.b(uw9Var);
                ww9 ww9Var = (ww9) qm8.b.get(jzVar.a.h());
                if (ww9Var == null) {
                    ww9Var = ww9.V;
                }
                js8Var2.b(ww9Var);
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
        this.f.b(new t6a() { // from class: fa9
            @Override // defpackage.t6a
            public final cf zza() {
                int iLimit;
                ou9 ou9Var;
                ih9 ih9Var = this.a;
                long j3 = jElapsedRealtime;
                aw9 aw9Var2 = aw9Var;
                js8 js8Var3 = js8Var;
                js8 js8Var4 = js8Var2;
                ew3 ew3Var2 = ew3Var;
                kf1 kf1Var = new kf1(20, false);
                kf1 kf1Var2 = new kf1(19, false);
                kf1Var2.V = Long.valueOf(j3 & Long.MAX_VALUE);
                kf1Var2.W = aw9Var2;
                kf1Var2.X = Boolean.valueOf(ih9.j);
                Boolean bool = Boolean.TRUE;
                kf1Var2.Y = bool;
                kf1Var2.Z = bool;
                kf1Var.V = new bv9(kf1Var2);
                kf1Var.W = qm8.a(ih9Var.d);
                kf1Var.X = js8Var3.e();
                kf1Var.Y = js8Var4.e();
                int i = ew3Var2.f;
                if (i == -1) {
                    Bitmap bitmap = ew3Var2.a;
                    ni9.e(bitmap);
                    iLimit = bitmap.getAllocationByteCount();
                } else {
                    if (i == 17 || i == 842094169) {
                        ni9.e(null);
                        throw null;
                    }
                    if (i != 35) {
                        iLimit = 0;
                    } else {
                        Image.Plane[] planeArrA = ew3Var2.a();
                        ni9.e(planeArrA);
                        iLimit = (planeArrA[0].getBuffer().limit() * 3) / 2;
                    }
                }
                i58 i58Var = new i58();
                if (i == -1) {
                    ou9Var = ou9.a0;
                } else if (i == 35) {
                    ou9Var = ou9.Z;
                } else if (i == 842094169) {
                    ou9Var = ou9.Y;
                } else if (i != 16) {
                    ou9Var = i != 17 ? ou9.V : ou9.X;
                } else {
                    ou9Var = ou9.W;
                }
                i58Var.U = ou9Var;
                i58Var.V = Integer.valueOf(iLimit & Integer.MAX_VALUE);
                kf1Var.Z = new ru9(i58Var);
                xo xoVar = new xo();
                xoVar.c = ih9Var.i ? yv9.W : yv9.V;
                xoVar.d = new ax9(kf1Var);
                return new cf(xoVar, 0);
            }
        }, cw9.e0);
        kf1 kf1Var = new kf1(18, z);
        kf1Var.V = aw9Var;
        kf1Var.W = Boolean.valueOf(j);
        kf1Var.X = qm8.a(this.d);
        kf1Var.Y = js8Var.e();
        kf1Var.Z = js8Var2.e();
        final f09 f09Var = new f09(kf1Var);
        final zw7 zw7Var = new zw7(14, this);
        final v6a v6aVar = this.f;
        cw9 cw9Var = cw9.V;
        u09.U.execute(new Runnable() { // from class: r6a
            {
                cw9 cw9Var2 = cw9.V;
            }

            @Override // java.lang.Runnable
            public final void run() {
                cw9 cw9Var2 = cw9.Z1;
                v6a v6aVar2 = v6aVar;
                HashMap map = v6aVar2.j;
                if (!map.containsKey(cw9Var2)) {
                    map.put(cw9Var2, new dq8());
                }
                dq8 dq8Var = (dq8) map.get(cw9Var2);
                Long lValueOf = Long.valueOf(jElapsedRealtime);
                or8 or8Var = dq8Var.W;
                f09 f09Var2 = f09Var;
                Collection collection = (Collection) or8Var.get(f09Var2);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(lValueOf)) {
                        throw new AssertionError("New Collection violated the Collection spec");
                    }
                    or8Var.put(f09Var2, arrayList);
                } else {
                    collection.add(lValueOf);
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                if (v6aVar2.d(cw9Var2, jElapsedRealtime2)) {
                    v6aVar2.i.put(cw9Var2, Long.valueOf(jElapsedRealtime2));
                    u09.U.execute(new ca3(v6aVar2, zw7Var));
                }
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.i;
        long j3 = jCurrentTimeMillis - jElapsedRealtime;
        i58 i58Var = this.g;
        int i = true != z2 ? 24301 : 24302;
        int i2 = aw9Var.U;
        synchronized (i58Var) {
            AtomicLong atomicLong = (AtomicLong) i58Var.V;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() != -1 && jElapsedRealtime2 - ((AtomicLong) i58Var.V).get() <= 1800000) {
                return;
            }
            w5a w5aVarC = ((v38) i58Var.U).c(new w87(0, Arrays.asList(new qr4(i, i2, 0, j3, jCurrentTimeMillis, null, null, 0, -1))));
            mj3 mj3Var = new mj3(jElapsedRealtime2, i58Var);
            w5aVarC.getClass();
            w5aVarC.a(q87.a, mj3Var);
        }
    }
}
