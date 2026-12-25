package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import android.util.Size;
import android.util.SparseBooleanArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.Surface;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gh5 implements yw6, hs7 {
    public static final eh5 Z = new eh5();
    public final /* synthetic */ int U;
    public Object V;
    public Object W;
    public Object X;
    public Object Y;

    /* JADX WARN: Multi-variable type inference failed */
    public gh5(fs3 fs3Var, Size size, CameraCharacteristics cameraCharacteristics, boolean z) {
        int iIntValue;
        v01 v01Var;
        int i;
        gr4 gr4Var;
        xs3 xs3Var;
        int i2;
        boolean z2;
        gr4 gr4Var2;
        gr4 gr4Var3;
        this.U = 10;
        saa.a();
        this.V = fs3Var;
        dl0 dl0Var = (dl0) fs3Var.c(qp7.F, null);
        if (dl0Var == null) {
            e83.x((String) fs3Var.c(m87.y, fs3Var.toString()), "Implementation is missing option unpacker for ");
            throw null;
        }
        boolean z3 = false;
        p01 p01Var = new p01(0);
        dl0Var.a(fs3Var, p01Var);
        p01Var.f();
        ic1 ic1Var = new ic1(11, false ? 1 : 0);
        this.W = ic1Var;
        Executor executor = (Executor) fs3Var.c(i04.x, faa.f());
        Objects.requireNonNull(executor);
        cz5 cz5Var = vc2.a;
        kl0 kl0Var = new kl0();
        if (vc2.a.b(LowMemoryQuirk.class) != null) {
            new ql6(executor);
        }
        kl0Var.b = cz5Var;
        kl0Var.a = cz5Var.a(IncorrectJpegMetadataQuirk.class);
        this.X = kl0Var;
        ArrayList arrayList = new ArrayList();
        if (((Integer) fs3Var.c(ks3.l, 0)).intValue() != 0) {
            arrayList.add(32);
            arrayList.add(256);
        } else {
            Integer num = (Integer) fs3Var.c(fs3.X, null);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Integer num2 = (Integer) fs3Var.c(ks3.k, null);
                if (num2 == null || num2.intValue() != 4101) {
                    iIntValue = (num2 == null || num2.intValue() != 32) ? 256 : 32;
                } else {
                    iIntValue = 4101;
                }
            }
            arrayList.add(Integer.valueOf(iIntValue));
        }
        int iT = fs3Var.t();
        if (fs3Var.c(fs3.Z, null) != null) {
            e83.s();
            throw null;
        }
        qm2 qm2Var = new qm2();
        qm2 qm2Var2 = new qm2();
        dw dwVar = new dw(size, iT, arrayList, z, qm2Var, qm2Var2);
        this.Y = dwVar;
        bj9.f("CaptureNode does not support recreation yet.", ((dw) ic1Var.X) == null && ((a16) ic1Var.V) == null);
        ic1Var.X = dwVar;
        x01 x01Var = new x01();
        boolean z4 = arrayList.size() > 1;
        if (z) {
            o83 o83Var = new o83(g5a.a(size.getWidth(), size.getHeight(), iT, 4));
            i = 1;
            v01Var = new v01(ic1Var, i);
            gr4Var = null;
            xs3Var = o83Var;
        } else {
            if (z4) {
                i2 = 1;
                z2 = false;
                gr4 gr4Var4 = new gr4(size.getWidth(), size.getHeight(), 256, 4);
                s9a.a(x01Var, gr4Var4.V);
                gr4 gr4Var5 = new gr4(size.getWidth(), size.getHeight(), 32, 4);
                s9a.a(x01Var, gr4Var5.V);
                gr4Var2 = gr4Var5;
                gr4Var3 = gr4Var4;
            } else {
                i2 = 1;
                z2 = false;
                gr4 gr4Var6 = new gr4(size.getWidth(), size.getHeight(), iT, 4);
                s9a.a(x01Var, gr4Var6.V);
                gr4Var2 = null;
                gr4Var3 = gr4Var6;
            }
            z3 = z2;
            v01Var = new v01(ic1Var, z3 ? 1 : 0);
            gr4Var = gr4Var2;
            i = i2;
            xs3Var = gr4Var3;
        }
        Surface surface = xs3Var.getSurface();
        Objects.requireNonNull(surface);
        bj9.f("The surface is already set.", dwVar.a == null ? i : z3 ? 1 : 0);
        dwVar.a = new tt3(surface, size, iT);
        ic1Var.V = new a16(xs3Var);
        xs3Var.k(new ev2(ic1Var), faa.g());
        if (z4 && gr4Var != null) {
            Surface surface2 = gr4Var.getSurface();
            bj9.f("The secondary surface is already set.", dwVar.b == null ? true : z3);
            dwVar.b = new tt3(surface2, size, iT);
            ic1Var.W = new a16(gr4Var);
            gr4Var.k(new ev2(ic1Var), faa.g());
        }
        qm2Var.b = v01Var;
        qm2Var2.b = new v01(ic1Var, 2);
    }

    public static void G(gh5 gh5Var, l06 l06Var, l06 l06Var2, int i) {
        xe2 xe2Var;
        l06 l06VarU;
        if ((i & 1) != 0) {
            l06Var = null;
        }
        if ((i & 4) != 0) {
            l06Var2 = null;
        }
        gh5Var.getClass();
        TimeZone timeZone = n18.a;
        boolean zIsShutdown = ((ThreadPoolExecutor) gh5Var.s()).isShutdown();
        synchronized (gh5Var) {
            if (l06Var2 != null) {
                try {
                    l06Var2.V.decrementAndGet();
                    if (!((ArrayDeque) gh5Var.X).remove(l06Var2)) {
                        throw new IllegalStateException("Call wasn't in-flight!");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (l06Var != null) {
                ((ArrayDeque) gh5Var.W).add(l06Var);
                o06 o06Var = l06Var.W;
                if (!o06Var.W && (l06VarU = gh5Var.u(o06Var.V.a.d)) != null) {
                    l06Var.V = l06VarU.V;
                }
            }
            if (l06Var2 != null && (zIsShutdown || ((ArrayDeque) gh5Var.X).isEmpty())) {
                ((ArrayDeque) gh5Var.Y).isEmpty();
            }
            if (zIsShutdown) {
                List listM0 = df1.m0((ArrayDeque) gh5Var.W);
                ((ArrayDeque) gh5Var.W).clear();
                xe2Var = new xe2(listM0);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayDeque) gh5Var.W).iterator();
                it.getClass();
                while (it.hasNext()) {
                    l06 l06Var3 = (l06) it.next();
                    if (((ArrayDeque) gh5Var.X).size() >= 64) {
                        break;
                    }
                    if (l06Var3.V.get() < 5) {
                        it.remove();
                        l06Var3.V.incrementAndGet();
                        arrayList.add(l06Var3);
                        ((ArrayDeque) gh5Var.X).add(l06Var3);
                    }
                }
                xe2Var = new xe2(arrayList);
            }
        }
        int size = xe2Var.a.size();
        boolean z = true;
        for (int i2 = 0; i2 < size; i2++) {
            l06 l06Var4 = (l06) xe2Var.a.get(i2);
            if (l06Var4 == l06Var) {
                z = false;
            } else {
                l06Var4.W.Y.getClass();
            }
            if (zIsShutdown) {
                l06Var4.getClass();
                InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                interruptedIOException.initCause(null);
                o06 o06Var2 = l06Var4.W;
                o06Var2.i(interruptedIOException);
                l06Var4.U.m(o06Var2, interruptedIOException);
            } else {
                ExecutorService executorServiceS = gh5Var.s();
                l06Var4.getClass();
                o06 o06Var3 = l06Var4.W;
                o06Var3.U.a.getClass();
                try {
                    try {
                        ((ThreadPoolExecutor) executorServiceS).execute(l06Var4);
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException2 = new InterruptedIOException("executor rejected");
                        interruptedIOException2.initCause(e);
                        o06 o06Var4 = l06Var4.W;
                        o06Var4.i(interruptedIOException2);
                        l06Var4.U.m(o06Var4, interruptedIOException2);
                        gh5 gh5Var2 = o06Var3.U.a;
                        gh5Var2.getClass();
                        G(gh5Var2, null, l06Var4, 3);
                    }
                } catch (Throwable th2) {
                    gh5 gh5Var3 = o06Var3.U.a;
                    gh5Var3.getClass();
                    G(gh5Var3, null, l06Var4, 3);
                    throw th2;
                }
            }
        }
        if (!z || l06Var == null) {
            return;
        }
        l06Var.W.Y.getClass();
    }

    public static void f(gh5 gh5Var, i15 i15Var) {
        gh5Var.getClass();
        i15Var.getClass();
        if (((LinkedHashSet) gh5Var.X).add(i15Var)) {
            l15 l15Var = (l15) gh5Var.W;
            l15Var.getClass();
            if (i15Var.c != null) {
                b66.m("Handler '", i15Var, "' is already registered with a dispatcher");
                return;
            }
            l15Var.f.addFirst(i15Var);
            i15Var.c = gh5Var;
            l15Var.b();
        }
    }

    public fh5 A(k87 k87Var) {
        return (fh5) ((ys) this.W).get(k87Var);
    }

    public cu7 B(pb1 pb1Var, String str) {
        cu7 cu7Var;
        cu7 cu7VarA;
        synchronized (((sv4) this.Y)) {
            try {
                cu7Var = (cu7) ((iu7) this.V).a.get(str);
                if (pb1Var.e(cu7Var)) {
                    gu7 gu7Var = (gu7) this.W;
                    if (gu7Var instanceof bb6) {
                        bb6 bb6Var = (bb6) gu7Var;
                        cu7Var.getClass();
                        ic4 ic4Var = bb6Var.d;
                        if (ic4Var != null) {
                            e26 e26Var = bb6Var.e;
                            e26Var.getClass();
                            x9a.a(cu7Var, e26Var, ic4Var);
                        }
                    }
                    cu7Var.getClass();
                } else {
                    gx4 gx4Var = new gx4((cs1) this.X);
                    gx4Var.a.put(nv9.a, str);
                    gu7 gu7Var2 = (gu7) this.W;
                    gu7Var2.getClass();
                    try {
                        try {
                            cu7VarA = gu7Var2.c(pb1Var, gx4Var);
                        } catch (AbstractMethodError unused) {
                            cu7VarA = gu7Var2.a(a7a.b(pb1Var));
                        }
                    } catch (AbstractMethodError unused2) {
                        cu7VarA = gu7Var2.b(a7a.b(pb1Var), gx4Var);
                    }
                    cu7Var = cu7VarA;
                    iu7 iu7Var = (iu7) this.V;
                    iu7Var.getClass();
                    cu7Var.getClass();
                    cu7 cu7Var2 = (cu7) iu7Var.a.put(str, cu7Var);
                    if (cu7Var2 != null) {
                        cu7Var2.b();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cu7Var;
    }

    public void C(x73 x73Var) {
        e73 e73Var = x73Var.c;
        String str = e73Var.Y;
        HashMap map = (HashMap) this.W;
        if (map.get(str) != null) {
            return;
        }
        map.put(e73Var.Y, x73Var);
        if (r73.F(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + e73Var);
        }
    }

    public void D(x73 x73Var) {
        e73 e73Var = x73Var.c;
        if (e73Var.u0) {
            ((t73) this.Y).g(e73Var);
        }
        if (((x73) ((HashMap) this.W).put(e73Var.Y, null)) != null && r73.F(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + e73Var);
        }
    }

    public boolean E(n3 n3Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.V).onActionItemClicked(w(n3Var), new dq4((Context) this.W, (g47) menuItem));
    }

    public boolean F(n3 n3Var, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.V;
        z37 z37VarW = w(n3Var);
        rs6 rs6Var = (rs6) this.Y;
        Menu pq4Var = (Menu) rs6Var.get(menu);
        if (pq4Var == null) {
            pq4Var = new pq4((Context) this.W, (wp4) menu);
            rs6Var.put(menu, pq4Var);
        }
        return callback.onCreateActionMode(z37VarW, pq4Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object H(sp1 sp1Var) throws Throwable {
        j96 j96Var;
        cz4 cz4Var;
        Throwable th;
        cz4 cz4Var2;
        ei1 ei1Var = (ei1) this.X;
        if (sp1Var instanceof j96) {
            j96Var = (j96) sp1Var;
            int i = j96Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                j96Var.a0 = i - Integer.MIN_VALUE;
            } else {
                j96Var = new j96(this, sp1Var);
            }
        } else {
            j96Var = new j96(this, sp1Var);
        }
        Object obj = j96Var.Y;
        int i2 = j96Var.a0;
        mm7 mm7Var = mm7.a;
        Object obj2 = hr1.U;
        try {
            if (i2 == 0) {
                fy9.e(obj);
                if (ei1Var.Z()) {
                    return mm7Var;
                }
                cz4Var = (ez4) this.W;
                j96Var.X = cz4Var;
                j96Var.a0 = 1;
                if (cz4Var.h(j96Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                cz4Var2 = j96Var.X;
                try {
                    fy9.e(obj);
                    ei1Var.e0(mm7Var);
                    cz4Var2.g(null);
                    return mm7Var;
                } catch (Throwable th2) {
                    th = th2;
                    cz4Var2.g(null);
                    throw th;
                }
            }
            cz4 cz4Var3 = j96Var.X;
            fy9.e(obj);
            cz4Var = cz4Var3;
            if (ei1Var.Z()) {
                cz4Var.g(null);
                return mm7Var;
            }
            j96Var.X = cz4Var;
            j96Var.a0 = 2;
            if (r(j96Var) != obj2) {
                cz4Var2 = cz4Var;
                ei1Var.e0(mm7Var);
                cz4Var2.g(null);
                return mm7Var;
            }
            return obj2;
        } catch (Throwable th3) {
            cz4 cz4Var4 = cz4Var;
            th = th3;
            cz4Var2 = cz4Var4;
            cz4Var2.g(null);
            throw th;
        }
    }

    public void I(dq5 dq5Var) {
        if (((qq5) this.W) == qq5.V) {
            c64 c64Var = (c64) this.V;
            if (c64Var == null) {
                ev2.r("layoutCoordinates not set");
                return;
            } else {
                lg9.i(dq5Var, c64Var.T(0L), new h84(22, (rq5) this.Y), true);
            }
        }
        this.W = qq5.W;
    }

    public void J(pe8 pe8Var) {
        synchronized (this.V) {
            try {
                if (((pe8) this.X) != null) {
                    return;
                }
                this.X = pe8Var;
                boolean zIsEmpty = ((HashSet) this.W).isEmpty();
                if (zIsEmpty) {
                    ((rk8) this.Y).C.b(pe8Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.es7
    public long b(hm hmVar, hm hmVar2, hm hmVar3) {
        int iB = hmVar.b();
        long jMax = 0;
        for (int i = 0; i < iB; i++) {
            jMax = Math.max(jMax, ((im) this.V).get(i).d(hmVar.a(i), hmVar2.a(i), hmVar3.a(i)));
        }
        return jMax;
    }

    public void c(e73 e73Var) {
        if (((ArrayList) this.V).contains(e73Var)) {
            e83.z(e73Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.V)) {
            ((ArrayList) this.V).add(e73Var);
        }
        e73Var.e0 = true;
    }

    @Override // defpackage.yw6
    public void cancel() throws IOException {
        ((Socket) this.V).close();
    }

    @Override // defpackage.yw6
    public ft6 d() {
        return (ia2) this.Y;
    }

    @Override // defpackage.yw6
    public ix6 e() {
        return (ja2) this.X;
    }

    public void g(k15 k15Var) {
        if (((LinkedHashSet) this.Y).add(k15Var)) {
            ((l15) this.W).a(this, k15Var, -1);
        }
    }

    public void h(wa5 wa5Var, int i) {
        if (i != 1 && i != 0) {
            ev2.g(kq5.n("Unsupported priority value: ", i));
        } else if (((LinkedHashSet) this.Y).add(wa5Var)) {
            ((l15) this.W).a(this, wa5Var, i);
        }
    }

    public w06 i() {
        cj1 cj1Var;
        Context context = (Context) this.V;
        at3 at3Var = (at3) this.W;
        xx2 xx2Var = (xx2) this.Y;
        xx2Var.getClass();
        at3 at3Var2 = new at3(at3Var.a, at3Var.b, at3Var.c, at3Var.d, at3Var.e, at3Var.f, at3Var.g, at3Var.h, at3Var.i, at3Var.j, at3Var.k, at3Var.l, at3Var.m, new zx2(n09.g(xx2Var.a)));
        g77 g77Var = new g77(new tj2(23));
        g77 g77Var2 = new g77(new nz2(8, this));
        g77 g77Var3 = new g77(new tj2(24));
        cj1 cj1Var2 = (cj1) this.X;
        if (cj1Var2 == null) {
            kr2 kr2Var = kr2.U;
            cj1Var = new cj1(kr2Var, kr2Var, kr2Var, kr2Var, kr2Var);
        } else {
            cj1Var = cj1Var2;
        }
        return new w06(new t06(context, at3Var2, g77Var, g77Var2, g77Var3, cj1Var));
    }

    public void j() {
        tt3 tt3Var;
        saa.a();
        ic1 ic1Var = (ic1) this.W;
        ic1Var.getClass();
        saa.a();
        dw dwVar = (dw) ic1Var.X;
        Objects.requireNonNull(dwVar);
        a16 a16Var = (a16) ic1Var.V;
        Objects.requireNonNull(a16Var);
        a16 a16Var2 = (a16) ic1Var.W;
        tt3 tt3Var2 = dwVar.a;
        Objects.requireNonNull(tt3Var2);
        tt3Var2.a();
        tt3 tt3Var3 = dwVar.a;
        Objects.requireNonNull(tt3Var3);
        d89.g(tt3Var3.e).a(new w01(a16Var, 0), faa.g());
        tt3 tt3Var4 = dwVar.c;
        int i = 1;
        if (tt3Var4 != null) {
            tt3Var4.a();
            d89.g(dwVar.c.e).a(new w01(null, i), faa.g());
        }
        if (dwVar.f.size() > 1 && (tt3Var = dwVar.b) != null) {
            tt3Var.a();
            d89.g(dwVar.b.e).a(new w01(a16Var2, 2), faa.g());
        }
        ((kl0) this.X).getClass();
    }

    @Override // defpackage.es7
    public hm l(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        if (((hm) this.X) == null) {
            this.X = hmVar3.c();
        }
        hm hmVar4 = (hm) this.X;
        if (hmVar4 == null) {
            oz3.i("velocityVector");
            throw null;
        }
        int iB = hmVar4.b();
        int i = 0;
        while (true) {
            hm hmVar5 = (hm) this.X;
            if (i >= iB) {
                if (hmVar5 != null) {
                    return hmVar5;
                }
                oz3.i("velocityVector");
                throw null;
            }
            if (hmVar5 == null) {
                oz3.i("velocityVector");
                throw null;
            }
            hmVar5.e(i, ((im) this.V).get(i).c(j, hmVar.a(i), hmVar2.a(i), hmVar3.a(i)));
            i++;
        }
    }

    public void m(k15 k15Var, g15 g15Var) {
        l15 l15Var = (l15) this.W;
        l15Var.getClass();
        if (l15Var.h != 0) {
            return;
        }
        i15 i15VarC = l15Var.c(-1);
        l15Var.g = i15VarC;
        l15Var.h = -1;
        l15Var.i = k15Var;
        if (g15Var != null) {
            if (i15VarC != null) {
                i15VarC.d(g15Var);
            }
            tz6 tz6Var = l15Var.a;
            n15 n15Var = new n15(g15Var);
            tz6Var.getClass();
            tz6Var.l(null, n15Var);
        }
    }

    public void n(dq5 dq5Var, boolean z) {
        rq5 rq5Var = (rq5) this.Y;
        List list = dq5Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((lq5) list.get(i)).c()) {
                I(dq5Var);
                return;
            }
        }
        c64 c64Var = (c64) this.V;
        if (c64Var == null) {
            ev2.r("layoutCoordinates not set");
            return;
        }
        lg9.i(dq5Var, c64Var.T(0L), new qp5(1, this, rq5Var), false);
        if (((qq5) this.W) == qq5.V) {
            if (z) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((lq5) list.get(i2)).a();
                }
            }
            x8a x8aVar = dq5Var.b;
            if (x8aVar != null) {
                x8aVar.V = !rq5Var.d;
            }
        }
    }

    @Override // defpackage.es7
    public hm p(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        if (((hm) this.W) == null) {
            this.W = hmVar.c();
        }
        hm hmVar4 = (hm) this.W;
        if (hmVar4 == null) {
            oz3.i("valueVector");
            throw null;
        }
        int iB = hmVar4.b();
        int i = 0;
        while (true) {
            hm hmVar5 = (hm) this.W;
            if (i >= iB) {
                if (hmVar5 != null) {
                    return hmVar5;
                }
                oz3.i("valueVector");
                throw null;
            }
            if (hmVar5 == null) {
                oz3.i("valueVector");
                throw null;
            }
            hmVar5.e(i, ((im) this.V).get(i).b(j, hmVar.a(i), hmVar2.a(i), hmVar3.a(i)));
            i++;
        }
    }

    @Override // defpackage.es7
    public hm q(hm hmVar, hm hmVar2, hm hmVar3) {
        if (((hm) this.Y) == null) {
            this.Y = hmVar3.c();
        }
        hm hmVar4 = (hm) this.Y;
        if (hmVar4 == null) {
            oz3.i("endVelocityVector");
            throw null;
        }
        int iB = hmVar4.b();
        int i = 0;
        while (true) {
            hm hmVar5 = (hm) this.Y;
            if (i >= iB) {
                if (hmVar5 != null) {
                    return hmVar5;
                }
                oz3.i("endVelocityVector");
                throw null;
            }
            if (hmVar5 == null) {
                oz3.i("endVelocityVector");
                throw null;
            }
            hmVar5.e(i, ((im) this.V).get(i).e(hmVar.a(i), hmVar2.a(i), hmVar3.a(i)));
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (r7 == r2) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object r(defpackage.sp1 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.Y
            nz1 r0 = (defpackage.nz1) r0
            boolean r1 = r7 instanceof defpackage.vy1
            if (r1 == 0) goto L17
            r1 = r7
            vy1 r1 = (defpackage.vy1) r1
            int r2 = r1.Z
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.Z = r2
            goto L1c
        L17:
            vy1 r1 = new vy1
            r1.<init>(r6, r7)
        L1c:
            java.lang.Object r7 = r1.X
            int r2 = r1.Z
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            defpackage.fy9.e(r7)
            goto L5b
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r6)
            return r3
        L33:
            defpackage.fy9.e(r7)
            goto L68
        L37:
            defpackage.fy9.e(r7)
            java.lang.Object r7 = r6.V
            java.util.List r7 = (java.util.List) r7
            hr1 r2 = defpackage.hr1.U
            if (r7 == 0) goto L5e
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L49
            goto L5e
        L49:
            ys6 r7 = r0.g()
            yy1 r5 = new yy1
            r5.<init>(r0, r6, r3)
            r1.Z = r4
            java.lang.Object r7 = r7.b(r5, r1)
            if (r7 != r2) goto L5b
            goto L67
        L5b:
            iv1 r7 = (defpackage.iv1) r7
            goto L6a
        L5e:
            r1.Z = r5
            r6 = 0
            java.lang.Object r7 = defpackage.nz1.f(r0, r6, r1)
            if (r7 != r2) goto L68
        L67:
            return r2
        L68:
            iv1 r7 = (defpackage.iv1) r7
        L6a:
            oz1 r6 = r0.a0
            r6.c(r7)
            mm7 r6 = defpackage.mm7.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh5.r(sp1):java.lang.Object");
    }

    public synchronized ExecutorService s() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (((ThreadPoolExecutor) this.V) == null) {
                this.V = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new m18(n18.b + " Dispatcher", false));
            }
            threadPoolExecutor = (ThreadPoolExecutor) this.V;
            threadPoolExecutor.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return threadPoolExecutor;
    }

    public e73 t(String str) {
        x73 x73Var = (x73) ((HashMap) this.W).get(str);
        if (x73Var != null) {
            return x73Var.c;
        }
        return null;
    }

    public String toString() {
        switch (this.U) {
            case 6:
                String string = ((Socket) this.V).toString();
                string.getClass();
                return string;
            default:
                return super.toString();
        }
    }

    public l06 u(String str) {
        Iterator it = ((ArrayDeque) this.X).iterator();
        it.getClass();
        while (it.hasNext()) {
            l06 l06Var = (l06) it.next();
            if (oz3.d(l06Var.W.V.a.d, str)) {
                return l06Var;
            }
        }
        Iterator it2 = ((ArrayDeque) this.W).iterator();
        it2.getClass();
        while (it2.hasNext()) {
            l06 l06Var2 = (l06) it2.next();
            if (oz3.d(l06Var2.W.V.a.d, str)) {
                return l06Var2;
            }
        }
        return null;
    }

    public e73 v(String str) {
        for (x73 x73Var : ((HashMap) this.W).values()) {
            if (x73Var != null) {
                e73 e73VarV = x73Var.c;
                if (!str.equals(e73VarV.Y)) {
                    e73VarV = e73VarV.n0.c.v(str);
                }
                if (e73VarV != null) {
                    return e73VarV;
                }
            }
        }
        return null;
    }

    public z37 w(n3 n3Var) {
        ArrayList arrayList = (ArrayList) this.X;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            z37 z37Var = (z37) arrayList.get(i);
            if (z37Var != null && z37Var.b == n3Var) {
                return z37Var;
            }
        }
        z37 z37Var2 = new z37((Context) this.W, n3Var);
        arrayList.add(z37Var2);
        return z37Var2;
    }

    public ArrayList x() {
        ArrayList arrayList = new ArrayList();
        for (x73 x73Var : ((HashMap) this.W).values()) {
            if (x73Var != null) {
                arrayList.add(x73Var);
            }
        }
        return arrayList;
    }

    public ArrayList y() {
        ArrayList arrayList = new ArrayList();
        for (x73 x73Var : ((HashMap) this.W).values()) {
            if (x73Var != null) {
                arrayList.add(x73Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List z() {
        ArrayList arrayList;
        if (((ArrayList) this.V).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.V)) {
            arrayList = new ArrayList((ArrayList) this.V);
        }
        return arrayList;
    }

    public /* synthetic */ gh5(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
    }

    public /* synthetic */ gh5(rk8 rk8Var) {
        this.U = 22;
        this.Y = rk8Var;
        this.V = new Object();
        this.W = new HashSet();
    }

    public gh5(xn8 xn8Var) {
        Object ah8Var;
        Object ah8Var2;
        Object ah8Var3;
        this.U = 21;
        RuntimeException runtimeException = dm8.e;
        if (runtimeException == null) {
            ah8Var = new dm8();
        } else {
            ah8Var = new ah8();
        }
        this.W = ah8Var;
        if (runtimeException == null) {
            ah8Var2 = new dm8();
        } else {
            ah8Var2 = new ah8();
        }
        this.X = ah8Var2;
        if (runtimeException == null) {
            ah8Var3 = new dm8();
        } else {
            ah8Var3 = new ah8();
        }
        this.Y = ah8Var3;
        this.V = xn8Var;
    }

    public gh5(gr1 gr1Var, ip1 ip1Var, xj1 xj1Var, ou0 ou0Var) {
        this.U = 15;
        this.V = gr1Var;
        this.W = ou0Var;
        this.X = d58.a(Integer.MAX_VALUE, null, null, 6);
        this.Y = new i36(9);
        t04 t04Var = (t04) gr1Var.g().Q(m7a.d0);
        if (t04Var != null) {
            t04Var.b0(new u45(7, ip1Var, this, xj1Var));
        }
    }

    public gh5(iu7 iu7Var, gu7 gu7Var, cs1 cs1Var) {
        this.U = 18;
        iu7Var.getClass();
        gu7Var.getClass();
        cs1Var.getClass();
        this.V = iu7Var;
        this.W = gu7Var;
        this.X = cs1Var;
        this.Y = new sv4(24);
    }

    public gh5(Socket socket) {
        this.U = 6;
        this.V = socket;
        this.W = new AtomicInteger();
        this.X = new ja2(this);
        this.Y = new ia2(this);
    }

    public gh5(rq5 rq5Var) {
        this.U = 13;
        this.Y = rq5Var;
        this.W = qq5.U;
    }

    public gh5(int i) {
        this.U = i;
        switch (i) {
            case 8:
                this.V = new ArrayList();
                this.W = new HashMap();
                this.X = new HashMap();
                break;
            default:
                this.W = new ArrayDeque();
                this.X = new ArrayDeque();
                this.Y = new ArrayDeque();
                break;
        }
    }

    public gh5(tq1 tq1Var) {
        this.U = 12;
        this.V = tq1Var;
        this.W = new l15();
        new LinkedHashSet();
        this.X = new LinkedHashSet();
        this.Y = new LinkedHashSet();
    }

    public gh5(uj0 uj0Var, lh0 lh0Var, hl0 hl0Var, e26 e26Var) {
        this.U = 3;
        uj0Var.getClass();
        lh0Var.getClass();
        hl0Var.getClass();
        e26Var.getClass();
        this.V = uj0Var;
        this.W = lh0Var;
        this.X = hl0Var;
        this.Y = e26Var;
    }

    public gh5(Typeface typeface, ir4 ir4Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.U = 11;
        this.Y = typeface;
        this.V = ir4Var;
        this.X = new jr4(1024);
        int iA = ir4Var.a(6);
        if (iA != 0) {
            int i5 = iA + ir4Var.U;
            i = ((ByteBuffer) ir4Var.X).getInt(((ByteBuffer) ir4Var.X).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.W = new char[i * 2];
        int iA2 = ir4Var.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + ir4Var.U;
            i2 = ((ByteBuffer) ir4Var.X).getInt(((ByteBuffer) ir4Var.X).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            vj7 vj7Var = new vj7(this, i7);
            hr4 hr4VarB = vj7Var.b();
            int iA3 = hr4VarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) hr4VarB.X).getInt(iA3 + hr4VarB.U) : 0, (char[]) this.W, i7 * 2);
            hr4 hr4VarB2 = vj7Var.b();
            int iA4 = hr4VarB2.a(16);
            if (iA4 != 0) {
                int i8 = iA4 + hr4VarB2.U;
                i3 = ((ByteBuffer) hr4VarB2.X).getInt(((ByteBuffer) hr4VarB2.X).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            bj9.b("invalid metadata codepoint length", i3 > 0);
            jr4 jr4Var = (jr4) this.X;
            hr4 hr4VarB3 = vj7Var.b();
            int iA5 = hr4VarB3.a(16);
            if (iA5 != 0) {
                int i9 = iA5 + hr4VarB3.U;
                i4 = ((ByteBuffer) hr4VarB3.X).getInt(((ByteBuffer) hr4VarB3.X).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            jr4Var.a(vj7Var, 0, i4 - 1);
        }
    }

    public gh5(Context context) {
        this.U = 9;
        this.V = context.getApplicationContext();
        this.W = at3.o;
        this.X = null;
        this.Y = new xx2();
    }

    public /* synthetic */ gh5(int i, boolean z) {
        this.U = i;
    }

    public gh5(ix5 ix5Var, he7 he7Var, t04 t04Var) {
        this.U = 2;
        ix5Var.getClass();
        he7Var.getClass();
        t04Var.getClass();
        this.V = ix5Var;
        this.W = he7Var;
        this.X = t04Var;
        this.Y = pz9.d(new o(this, null, 22));
    }

    public gh5(Context context, ActionMode.Callback callback) {
        this.U = 16;
        this.W = context;
        this.V = callback;
        this.X = new ArrayList();
        this.Y = new rs6(0);
    }

    public gh5(List list, ArrayList arrayList) {
        this.U = 0;
        this.V = list;
        this.X = new SparseBooleanArray();
        this.W = new ys(0);
        int size = list.size();
        int i = Integer.MIN_VALUE;
        fh5 fh5Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            fh5 fh5Var2 = (fh5) list.get(i2);
            int i3 = fh5Var2.e;
            if (i3 > i) {
                fh5Var = fh5Var2;
                i = i3;
            }
        }
        this.Y = fh5Var;
    }

    public gh5(nz1 nz1Var, List list) {
        this.U = 5;
        this.Y = nz1Var;
        this.W = new ez4();
        this.X = new ei1();
        this.V = df1.m0(list);
    }

    public gh5(im imVar) {
        this.U = 17;
        this.V = imVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public gh5(a13 a13Var) {
        this(new th7(3, a13Var));
        this.U = 17;
    }
}
