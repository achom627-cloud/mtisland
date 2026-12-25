package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ns5 implements v84 {
    public final int a;
    public final uu4 b;
    public final z83 c;
    public in1 d;
    public l37 e;
    public h74 f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Object j;
    public boolean k;
    public ms5 l;
    public boolean m;
    public long n;
    public long o;
    public long p = vu4.a();
    public boolean q;
    public final /* synthetic */ j30 r;

    public ns5(j30 j30Var, int i, uu4 uu4Var, z83 z83Var) {
        this.r = j30Var;
        this.a = i;
        this.b = uu4Var;
        this.c = z83Var;
    }

    @Override // defpackage.v84
    public final void a() {
        this.m = true;
    }

    public final void b() {
        h74 h74Var = this.f;
        if (h74Var != null) {
            switch (h74Var.a) {
                case 0:
                    break;
                default:
                    a74 a74VarB = h74Var.b();
                    if ((a74VarB != null ? a74VarB.f : null) != null) {
                        i74.a(h74Var.b, h74Var.c);
                    }
                    break;
            }
        }
        this.f = null;
        l37 l37Var = this.e;
        if (l37Var != null) {
            l37Var.a();
        }
        this.e = null;
        this.l = null;
    }

    public final boolean c(rg rgVar) {
        boolean zD;
        if (!this.r.b) {
            return false;
        }
        if (this.m) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                zD = d(rgVar);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            zD = d(rgVar);
        }
        Trace.setCounter("compose:lazy:prefetch:execute:item", -1L);
        return zD;
    }

    @Override // defpackage.v84
    public final void cancel() {
        if (this.h) {
            return;
        }
        this.h = true;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01f3  */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final boolean d(rg rgVar) {
        ?? r12;
        List list;
        l37 l37VarD;
        int i = this.a;
        long j = i;
        Trace.setCounter("compose:lazy:prefetch:execute:item", j);
        k84 k84Var = (k84) ((j84) this.r.c).b.c();
        if (!this.h) {
            int iA = k84Var.a();
            if (i >= 0 && i < iA) {
                Object objB = k84Var.b(i);
                Object obj = this.j;
                if (obj != null && !objB.equals(obj)) {
                    b();
                    return false;
                }
                Object objC = k84Var.c(i);
                uu4 uu4Var = this.b;
                tx txVar = (tx) uu4Var.X;
                if (uu4Var.W != objC || txVar == null) {
                    hy4 hy4Var = (hy4) uu4Var.V;
                    Object objG = hy4Var.g(objC);
                    Object obj2 = objG;
                    if (objG == null) {
                        tx txVar2 = new tx();
                        txVar2.e = -1;
                        hy4Var.m(objC, txVar2);
                        obj2 = txVar2;
                    }
                    txVar = (tx) obj2;
                    uu4Var.W = objC;
                    uu4Var.X = txVar;
                }
                e();
                long jA = rgVar.a();
                this.n = jA;
                this.p = vu4.a();
                this.o = 0L;
                Trace.setCounter("compose:lazy:prefetch:available_time_nanos", jA);
                if (!e()) {
                    if (g(this.n, txVar.a + txVar.b)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            f(objB, objC, txVar);
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                    if (!e()) {
                        return true;
                    }
                }
                if (this.f != null) {
                    if (!g(this.n, txVar.c)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:apply");
                    try {
                        h74 h74Var = this.f;
                        if (h74Var == null) {
                            throw new IllegalArgumentException("Nothing to apply!");
                        }
                        switch (h74Var.a) {
                            case 0:
                                l37VarD = h74Var.b.d(h74Var.c);
                                break;
                            default:
                                i74 i74Var = h74Var.b;
                                a74 a74VarB = h74Var.b();
                                if (a74VarB != null) {
                                    i74Var.b(a74VarB, false);
                                }
                                l37VarD = i74Var.d(h74Var.c);
                                break;
                        }
                        this.e = l37VarD;
                        this.f = null;
                        this.i = true;
                        Trace.endSection();
                        h();
                        txVar.c = tx.a(this.o, txVar.c);
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (!this.k) {
                    if (this.n <= r13) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        l37 l37Var = this.e;
                        if (l37Var == null) {
                            throw j33.d("Should precompose before resolving nested prefetch states");
                        }
                        j26 j26Var = new j26();
                        l37Var.b(new hc(12, j26Var));
                        List list2 = (List) j26Var.U;
                        this.l = list2 != null ? new ms5(this, list2) : null;
                        this.k = true;
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                ms5 ms5Var = this.l;
                if (ms5Var != null) {
                    int i2 = txVar.e;
                    boolean z = this.m;
                    List[] listArr = ms5Var.b;
                    int i3 = ms5Var.c;
                    List list3 = ms5Var.a;
                    if (i3 < list3.size()) {
                        if (ms5Var.f.h) {
                            yv3.c("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                        try {
                            int size = list3.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                ((w84) list3.get(i4)).d = i2;
                            }
                            Trace.endSection();
                            Trace.beginSection("compose:lazy:prefetch:nested");
                            while (ms5Var.c < list3.size()) {
                                try {
                                    if (listArr[ms5Var.c] == null) {
                                        if (rgVar.a() <= r13) {
                                            Trace.endSection();
                                            return true;
                                        }
                                        int i5 = ms5Var.c;
                                        w84 w84Var = (w84) list3.get(i5);
                                        z83 z83Var = w84Var.a;
                                        if (z83Var == null) {
                                            list = kr2.U;
                                        } else {
                                            u84 u84Var = new u84(w84Var, w84Var.d);
                                            z83Var.n(u84Var);
                                            ArrayList arrayList = u84Var.b;
                                            w84Var.f = arrayList.size();
                                            list = arrayList;
                                        }
                                        listArr[i5] = list;
                                    }
                                    List list4 = listArr[ms5Var.c];
                                    list4.getClass();
                                    while (ms5Var.d < list4.size()) {
                                        ns5 ns5Var = (ns5) list4.get(ms5Var.d);
                                        if (z) {
                                            ns5 ns5Var2 = ns5Var != null ? ns5Var : null;
                                            if (ns5Var2 != null) {
                                                r12 = 1;
                                                ns5Var2.m = true;
                                            } else {
                                                r12 = 1;
                                            }
                                        } else {
                                            r12 = 1;
                                        }
                                        ms5Var.e = r12;
                                        if (ns5Var.c(rgVar)) {
                                            Trace.endSection();
                                            return r12;
                                        }
                                        ms5Var.d += r12;
                                    }
                                    ms5Var.d = 0;
                                    ms5Var.c++;
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            }
                            Trace.endSection();
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                }
                ms5 ms5Var2 = this.l;
                if (ms5Var2 != null && ms5Var2.e) {
                    h();
                    Trace.setCounter("compose:lazy:prefetch:execute:item", j);
                    ms5 ms5Var3 = this.l;
                    if (ms5Var3 != null) {
                        ms5Var3.e = false;
                    }
                }
                in1 in1Var = this.d;
                if (!this.g && in1Var != null) {
                    if (!g(this.n, txVar.d)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        long j2 = in1Var.a;
                        if (this.h) {
                            yv3.a("Callers should check whether the request is still valid before calling performMeasure()");
                        }
                        if (this.g) {
                            yv3.a("Request was already measured!");
                        }
                        this.g = true;
                        l37 l37Var2 = this.e;
                        if (l37Var2 == null) {
                            throw j33.d("performComposition() must be called before performMeasure()");
                        }
                        int iC = l37Var2.c();
                        for (int i6 = 0; i6 < iC; i6++) {
                            l37Var2.d(i6, j2);
                        }
                        Trace.endSection();
                        h();
                        txVar.d = tx.a(this.o, txVar.d);
                        z83 z83Var2 = this.c;
                        if (z83Var2 != null) {
                            z83Var2.n(this);
                        }
                    } catch (Throwable th6) {
                        Trace.endSection();
                        throw th6;
                    }
                }
                ms5 ms5Var4 = this.l;
                if (this.g && this.k && ms5Var4 != null) {
                    List list5 = ms5Var4.a;
                    int size2 = list5.size();
                    int iMin = Integer.MAX_VALUE;
                    for (int i7 = 0; i7 < size2; i7++) {
                        iMin = Math.min(iMin, ((w84) list5.get(i7)).e);
                    }
                    if (iMin == Integer.MAX_VALUE) {
                        iMin = 0;
                    }
                    int i8 = txVar.e;
                    txVar.e = i8 == -1 ? iMin : ((i8 * 3) + iMin) / 4;
                    int size3 = list5.size();
                    int iMin2 = Integer.MAX_VALUE;
                    for (int i9 = 0; i9 < size3; i9++) {
                        iMin2 = Math.min(iMin2, ((w84) list5.get(i9)).f);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        iMin2 = 0;
                    }
                    if (iMin2 < iMin) {
                        txVar.d = 0L;
                    }
                }
                return false;
            }
        }
        b();
        return false;
    }

    public final boolean e() {
        h74 h74Var;
        return this.i || ((h74Var = this.f) != null && h74Var.c());
    }

    public final void f(Object obj, Object obj2, tx txVar) {
        h74 h74Var;
        h74 h74Var2 = this.f;
        int i = 0;
        if (h74Var2 == null) {
            j30 j30Var = this.r;
            n93 n93VarA = ((j84) j30Var.c).a(this.a, obj, obj2);
            i74 i74VarA = ((m37) j30Var.d).a();
            if (i74VarA.U.I()) {
                i74VarA.k(obj, n93VarA, true);
                h74Var = new h74(i74VarA, obj, 1);
            } else {
                h74Var = new h74(i74VarA, obj, i);
            }
            h74Var2 = h74Var;
            this.f = h74Var2;
            this.j = obj;
        }
        this.q = false;
        while (!h74Var2.c() && !this.q) {
            d11 d11Var = new d11(3, this, txVar);
            switch (h74Var2.a) {
                case 0:
                    break;
                default:
                    a74 a74VarB = h74Var2.b();
                    fk5 fk5Var = a74VarB != null ? a74VarB.f : null;
                    if (fk5Var == null || fk5Var.c()) {
                        break;
                    } else {
                        dw6 dw6VarD = x4a.d();
                        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                        dw6 dw6VarE = x4a.e(dw6VarD);
                        try {
                            fk5Var.e(d11Var);
                            x4a.g(dw6VarD, dw6VarE, z83VarE);
                            break;
                        } catch (Throwable th) {
                            try {
                                a74VarB.getClass();
                                throw th;
                            } catch (Throwable th2) {
                                x4a.g(dw6VarD, dw6VarE, z83VarE);
                                throw th2;
                            }
                        }
                    }
                    break;
            }
        }
        h();
        boolean z = this.q;
        long j = this.o;
        if (z) {
            txVar.b = tx.a(j, txVar.b);
        } else {
            txVar.a = tx.a(j, txVar.a);
        }
    }

    public final boolean g(long j, long j2) {
        if (this.m) {
            j2 = 0;
        }
        return j > j2;
    }

    public final void h() {
        long jC;
        long jA = vu4.a();
        long j = this.p;
        int i = vu4.b;
        long j2 = Long.MAX_VALUE;
        if (((j - 1) | 1) != Long.MAX_VALUE) {
            jC = (1 | (jA - 1)) == Long.MAX_VALUE ? v90.c(jA) : v90.d(jA, j);
        } else if (jA == j) {
            wd1 wd1Var = rk2.V;
            jC = 0;
        } else {
            jC = rk2.h(v90.c(j));
        }
        long j3 = jC >> 1;
        wd1 wd1Var2 = rk2.V;
        if ((((int) jC) & 1) == 0) {
            j2 = j3;
        } else if (j3 <= 9223372036854L) {
            j2 = j3 < -9223372036854L ? Long.MIN_VALUE : j3 * 1000000;
        }
        this.o = j2;
        long j4 = this.n - j2;
        this.n = j4;
        this.p = jA;
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", j4);
    }

    public final String toString() {
        return "HandleAndRequestImpl { index = " + this.a + ", constraints = " + this.d + ", isComposed = " + e() + ", isMeasured = " + this.g + ", isCanceled = " + this.h + " }";
    }
}
