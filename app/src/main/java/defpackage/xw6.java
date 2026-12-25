package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xw6 {
    public final z83 a;
    public boolean c;
    public tq1 h;
    public ww6 i;
    public final AtomicReference b = new AtomicReference(null);
    public final aw4 d = new aw4(16, this);
    public final wv5 e = new wv5(28, this);
    public final ty4 f = new ty4(new ww6[16]);
    public final Object g = new Object();
    public long j = -1;

    public xw6(z83 z83Var) {
        this.a = z83Var;
    }

    public final void a() {
        synchronized (this.g) {
            ty4 ty4Var = this.f;
            Object[] objArr = ty4Var.U;
            int i = ty4Var.W;
            for (int i2 = 0; i2 < i; i2++) {
                ww6 ww6Var = (ww6) objArr[i2];
                ww6Var.e.a();
                ww6Var.f.a();
                ww6Var.l.a();
                ww6Var.m.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[Catch: all -> 0x008e, LOOP:1: B:14:0x002d->B:26:0x0074, LOOP_END, TryCatch #0 {all -> 0x008e, blocks: (B:4:0x0007, B:8:0x0011, B:27:0x0078, B:29:0x0080, B:34:0x0090, B:31:0x0085, B:11:0x0021, B:14:0x002d, B:16:0x0041, B:18:0x004f, B:20:0x0059, B:22:0x0069, B:26:0x0074, B:35:0x0094), top: B:40:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0078 A[EDGE_INSN: B:47:0x0078->B:27:0x0078 BREAK  A[LOOP:1: B:14:0x002d->B:26:0x0074], SYNTHETIC] */
    public final void b(Object obj) {
        int i;
        synchronized (this.g) {
            try {
                ty4 ty4Var = this.f;
                int i2 = ty4Var.W;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    Object[] objArr = ty4Var.U;
                    if (i3 < i2) {
                        ww6 ww6Var = (ww6) objArr[i3];
                        ux4 ux4Var = (ux4) ww6Var.f.k(obj);
                        if (ux4Var == null) {
                            i = i3;
                        } else {
                            Object[] objArr2 = ux4Var.b;
                            int[] iArr = ux4Var.c;
                            long[] jArr = ux4Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i5 = 0;
                                while (true) {
                                    long j = jArr[i5];
                                    i = i3;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                                        for (int i7 = 0; i7 < i6; i7++) {
                                            if ((j & 255) < 128) {
                                                int i8 = (i5 << 3) + i7;
                                                Object obj2 = objArr2[i8];
                                                int i9 = iArr[i8];
                                                ww6Var.c(obj, obj2);
                                            }
                                            j >>= 8;
                                        }
                                        if (i6 != 8) {
                                            break;
                                        }
                                        if (i5 != length) {
                                            break;
                                        }
                                        i5++;
                                        i3 = i;
                                    } else if (i5 != length) {
                                        break;
                                        break;
                                    } else {
                                        i5++;
                                        i3 = i;
                                    }
                                }
                            } else {
                                i = i3;
                            }
                        }
                        if (!ww6Var.f.j()) {
                            i4++;
                        } else if (i4 > 0) {
                            Object[] objArr3 = ty4Var.U;
                            objArr3[i - i4] = objArr3[i];
                        }
                        i3 = i + 1;
                    } else {
                        int i10 = i2 - i4;
                        Arrays.fill(objArr, i10, i2, (Object) null);
                        ty4Var.W = i10;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.g) {
            z = this.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                Object obj2 = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        al1.b("Unexpected notification");
                        ev2.q();
                        return false;
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set2 = set3;
                    obj2 = objSubList;
                }
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.g) {
                ty4 ty4Var = this.f;
                Object[] objArr = ty4Var.U;
                int i = ty4Var.W;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((ww6) objArr[i2]).a(set) || z2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d8  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(Object obj, z83 z83Var, x83 x83Var) {
        ty4 ty4Var;
        Object obj2;
        ww6 ww6Var;
        boolean z;
        ww6 ww6Var2;
        long j;
        long j2;
        ww6 ww6Var3;
        dw6 ii7Var;
        long j3;
        ux4 ux4Var;
        int i;
        long j4;
        ux4 ux4Var2;
        long jA = raa.a();
        synchronized (this.g) {
            ty4Var = this.f;
            Object[] objArr = ty4Var.U;
            int i2 = ty4Var.W;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i3];
                if (((ww6) obj2).a == z83Var) {
                    break;
                } else {
                    i3++;
                }
            }
            ww6Var = (ww6) obj2;
            z = true;
            if (ww6Var == null) {
                z83Var.getClass();
                qj7.f(1, z83Var);
                ww6Var = new ww6(z83Var);
                ty4Var.c(ww6Var);
            }
            ww6Var2 = this.i;
            j = this.j;
        }
        Object obj3 = ty4Var;
        if (j != -1) {
            obj3 = ty4Var;
            if (j != jA) {
                String name = Thread.currentThread().getName();
                StringBuilder sbS = kq5.s(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
                sbS.append(jA);
                sbS.append(", name=");
                sbS.append(name);
                sbS.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
                wr5.a(sbS.toString());
                obj3 = sbS;
            }
        }
        try {
            synchronized (this.g) {
                try {
                    this.i = ww6Var;
                    this.j = jA;
                } catch (Throwable th) {
                    th = th;
                    j2 = obj3;
                }
            }
            wv5 wv5Var = this.e;
            Object obj4 = ww6Var.b;
            ux4 ux4Var3 = ww6Var.c;
            int i4 = ww6Var.d;
            ww6Var.b = obj;
            ww6Var.c = (ux4) ww6Var.f.g(obj);
            if (ww6Var.d == -1) {
                ww6Var.d = Long.hashCode(iw6.j().g());
            }
            qa3 qa3Var = ww6Var.i;
            ty4 ty4VarD = a5a.d();
            try {
                ty4VarD.c(qa3Var);
                if (wv5Var == null) {
                    x83Var.c();
                    ww6Var3 = ww6Var;
                } else {
                    dw6 dw6Var = (dw6) iw6.b.A();
                    if (dw6Var instanceof ii7) {
                        ww6Var3 = ww6Var;
                        if (((ii7) dw6Var).t == raa.a()) {
                            z83 z83Var2 = ((ii7) dw6Var).r;
                            z83 z83Var3 = ((ii7) dw6Var).s;
                            try {
                                ((ii7) dw6Var).r = iw6.k(wv5Var, z83Var2, true);
                                ((ii7) dw6Var).s = z83Var3;
                                x83Var.c();
                                ((ii7) dw6Var).r = z83Var2;
                                ((ii7) dw6Var).s = z83Var3;
                            } catch (Throwable th2) {
                                ((ii7) dw6Var).r = z83Var2;
                                ((ii7) dw6Var).s = z83Var3;
                                throw th2;
                            }
                        }
                    } else {
                        ww6Var3 = ww6Var;
                    }
                    if (dw6Var == null || (dw6Var instanceof my4)) {
                        ii7Var = new ii7(dw6Var instanceof my4 ? (my4) dw6Var : null, wv5Var, null, true, false);
                    } else {
                        ii7Var = dw6Var.u(wv5Var);
                    }
                    try {
                        dw6 dw6VarJ = ii7Var.j();
                        try {
                            x83Var.c();
                            dw6.q(dw6VarJ);
                            ii7Var.c();
                        } catch (Throwable th3) {
                            try {
                                dw6.q(dw6VarJ);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    ii7Var.c();
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                    ty4VarD.n(ty4VarD.W - 1);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                ty4VarD.n(ty4VarD.W - 1);
                ww6 ww6Var4 = ww6Var3;
                Object obj5 = ww6Var4.b;
                obj5.getClass();
                int i5 = ww6Var4.d;
                ux4 ux4Var4 = ww6Var4.c;
                if (ux4Var4 != null) {
                    try {
                        long[] jArr = ux4Var4.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j5 = jArr[i6];
                                boolean z2 = z;
                                ux4 ux4Var5 = ux4Var4;
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                                    int i8 = 0;
                                    while (i8 < i7) {
                                        if ((j5 & 255) < 128) {
                                            i = i8;
                                            int i9 = (i6 << 3) + i;
                                            j4 = j5;
                                            ux4Var2 = ux4Var5;
                                            Object obj6 = ux4Var2.b[i9];
                                            j3 = j;
                                            try {
                                                boolean z3 = ux4Var2.c[i9] != i5 ? z2 : false;
                                                if (z3) {
                                                    ww6Var4.c(obj5, obj6);
                                                }
                                                if (z3) {
                                                    ux4Var2.f(i9);
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                j2 = j3;
                                                synchronized (this.g) {
                                                    this.i = ww6Var2;
                                                    this.j = j2;
                                                }
                                                throw th;
                                            }
                                        } else {
                                            i = i8;
                                            j4 = j5;
                                            ux4Var2 = ux4Var5;
                                            j3 = j;
                                        }
                                        i8 = i + 1;
                                        long j6 = j3;
                                        ux4Var5 = ux4Var2;
                                        j5 = j4 >> 8;
                                        j = j6;
                                    }
                                    ux4Var = ux4Var5;
                                    j3 = j;
                                    if (i7 != 8) {
                                        break;
                                    }
                                } else {
                                    ux4Var = ux4Var5;
                                    j3 = j;
                                }
                                if (i6 == length) {
                                    break;
                                }
                                i6++;
                                ux4Var4 = ux4Var;
                                z = z2;
                                j = j3;
                            }
                        } else {
                            j3 = j;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        j3 = j;
                        j2 = j3;
                        synchronized (this.g) {
                            this.i = ww6Var2;
                            this.j = j2;
                            throw th;
                        }
                    }
                } else {
                    j3 = j;
                }
                ww6Var4.b = obj4;
                ww6Var4.c = ux4Var3;
                ww6Var4.d = i4;
                synchronized (this.g) {
                    this.i = ww6Var2;
                    this.j = j3;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            j2 = j;
        }
    }

    public final void e() {
        aw4 aw4Var = this.d;
        iw6.e(iw6.a);
        synchronized (iw6.c) {
            iw6.h = df1.V(iw6.h, aw4Var);
        }
        this.h = new tq1(13, aw4Var);
    }
}
