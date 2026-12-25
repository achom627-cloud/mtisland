package defpackage;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.pryshedko.mtisland.App;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o83 implements qt, aa3, p66, xs3, hf2, iw2, k47, zr, m3 {
    public Object U;

    public o83(int i) {
        switch (i) {
            case 9:
                this.U = new HashSet();
                break;
            case 11:
                this.U = (ExtraCroppingQuirk) xc2.a().b(ExtraCroppingQuirk.class);
                break;
            case 16:
                new at(0);
                this.U = new HashMap();
                break;
            case 17:
                this.U = new k6a(20);
                break;
            case 18:
                this.U = new wg4((Object) null);
                break;
            case 21:
                this.U = new LinkedHashMap();
                break;
            case 22:
                this.U = a5a.k(Boolean.FALSE);
                break;
            default:
                dl4 dl4Var = new dl4();
                this.U = dl4Var;
                if (!dl4Var.V) {
                    if (dl4Var.W) {
                        xr5.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    dl4Var.a();
                    dl4Var.W = true;
                    break;
                }
                break;
        }
    }

    public static xm6 q(us3 us3Var) {
        if (us3Var == null) {
            return null;
        }
        return new xm6(us3Var, new Size(us3Var.c(), us3Var.b()), new xg0(new jj4(null, u77.b, us3Var.w().c())));
    }

    @Override // defpackage.zr
    public Object B(xe6 xe6Var, Float f, Float f2, z83 z83Var, wv6 wv6Var) {
        float fFloatValue = f.floatValue();
        float fFloatValue2 = f2.floatValue();
        Object objB = w4a.b(xe6Var, Math.signum(fFloatValue2) * Math.abs(fFloatValue), fFloatValue, v2a.a(0.0f, fFloatValue2, 28), (yl) this.U, z83Var, wv6Var);
        return objB == hr1.U ? objB : (ul) objB;
    }

    @Override // defpackage.hf2
    public eb2 a() {
        return (fb2) this.U;
    }

    @Override // defpackage.qt
    /* JADX INFO: renamed from: apply */
    public le4 mo14apply(Object obj) {
        return d89.f(((v93) this.U).apply(obj));
    }

    @Override // defpackage.xs3
    public int b() {
        return ((x8a) this.U).b();
    }

    @Override // defpackage.xs3
    public int c() {
        return ((x8a) this.U).c();
    }

    @Override // defpackage.xs3
    public void close() {
        ((x8a) this.U).close();
    }

    @Override // defpackage.iw2
    public p06 d() throws Throwable {
        IOException iOException = null;
        while (!((d16) this.U).k.l0) {
            try {
                b96 b96VarB = ((d16) this.U).b();
                if (!b96VarB.e()) {
                    a96 a96VarG = b96VarB.g();
                    if (a96VarG.b == null && a96VarG.c == null) {
                        a96VarG = b96VarB.c();
                    }
                    b96 b96Var = a96VarG.b;
                    Throwable th = a96VarG.c;
                    if (th != null) {
                        throw th;
                    }
                    if (b96Var != null) {
                        ((d16) this.U).p.addFirst(b96Var);
                    }
                }
                return b96VarB.d();
            } catch (IOException e) {
                if (iOException == null) {
                    iOException = e;
                } else {
                    fv9.a(iOException, e);
                }
                if (e instanceof pm2) {
                    throw iOException;
                }
                if (!((d16) this.U).a(null)) {
                    throw iOException;
                }
            }
        }
        e83.i("Canceled");
        return null;
    }

    @Override // defpackage.aa3
    public /* bridge */ /* synthetic */ void e(Object obj) {
    }

    @Override // defpackage.xs3
    public us3 f() {
        return q(((x8a) this.U).f());
    }

    @Override // defpackage.xs3
    public int g() {
        return ((x8a) this.U).g();
    }

    @Override // defpackage.xs3
    public Surface getSurface() {
        return ((x8a) this.U).getSurface();
    }

    @Override // defpackage.iw2
    public d16 h() {
        return (d16) this.U;
    }

    @Override // defpackage.k47
    public String i() {
        return ((n47) this.U).V;
    }

    @Override // defpackage.xs3
    public void j() {
        ((x8a) this.U).j();
    }

    @Override // defpackage.xs3
    public void k(ws3 ws3Var, Executor executor) {
        ((x8a) this.U).k(new d11(2, this, ws3Var), executor);
    }

    @Override // defpackage.k47
    public void l(j47 j47Var) {
        n47 n47Var = (n47) this.U;
        int length = n47Var.X.length;
        for (int i = 1; i < length; i++) {
            int i2 = n47Var.X[i];
            if (i2 == 1) {
                j47Var.k(i, n47Var.Y[i]);
            } else if (i2 == 2) {
                j47Var.f(n47Var.Z[i], i);
            } else if (i2 == 3) {
                String str = n47Var.a0[i];
                str.getClass();
                j47Var.l0(str, i);
            } else if (i2 == 4) {
                byte[] bArr = n47Var.b0[i];
                bArr.getClass();
                j47Var.i0(i, bArr);
            } else if (i2 == 5) {
                j47Var.i(i);
            }
        }
    }

    @Override // defpackage.xs3
    public int m() {
        return ((x8a) this.U).m();
    }

    @Override // defpackage.xs3
    public us3 n() {
        return q(((x8a) this.U).n());
    }

    public void o(rr4 rr4Var) {
        rr4Var.getClass();
        int i = rr4Var.a;
        int i2 = rr4Var.b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.U;
        Integer numValueOf = Integer.valueOf(i);
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(i2))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i2)) + " with " + rr4Var);
        }
        treeMap2.put(Integer.valueOf(i2), rr4Var);
    }

    public pq1 p(pq1 pq1Var) {
        return pq1Var instanceof y26 ? pq1Var : new n8(-((cn4) this.U).e(), pq1Var);
    }

    public yu1 r() {
        xr xrVar = new xr((App) this.U, false);
        z09 z09Var = new z09(10);
        int i = 13;
        fa6 fa6Var = new fa6(i);
        tm9 tm9Var = new tm9(i);
        int i2 = 14;
        lo8 lo8Var = new lo8(i2);
        k6a k6aVar = new k6a(i2);
        int i3 = 23;
        return new yu1(xrVar, z09Var, fa6Var, tm9Var, lo8Var, k6aVar, new lo8(17), new fa6(20), new tm9(21), new z09(22), new cn2(i3), new ro3(i3), new sv4(26));
    }

    public void s(nf0 nf0Var) {
        if (nf0Var.b) {
            return;
        }
        p01 p01Var = (p01) this.U;
        synchronized (((ArrayList) p01Var.e)) {
            ((ArrayList) p01Var.e).remove(nf0Var);
        }
    }

    public x8a t(ds1 ds1Var, uc ucVar) {
        long j;
        boolean z;
        long jF;
        wg4 wg4Var = (wg4) this.U;
        List list = (List) ds1Var.V;
        wg4 wg4Var2 = new wg4(list.size());
        int size = list.size();
        int i = 0;
        while (i < size) {
            nq5 nq5Var = (nq5) list.get(i);
            long j2 = nq5Var.a;
            mq5 mq5Var = (mq5) wg4Var.c(j2);
            if (mq5Var == null) {
                j = nq5Var.b;
                jF = nq5Var.d;
                z = false;
            } else {
                long j3 = mq5Var.a;
                j = j3;
                z = mq5Var.c;
                jF = ucVar.F(mq5Var.b);
            }
            long j4 = nq5Var.a;
            int i2 = i;
            List list2 = list;
            int i3 = size;
            wg4Var2.e(j4, new lq5(j4, nq5Var.b, nq5Var.d, nq5Var.e, nq5Var.f, j, jF, z, nq5Var.g, nq5Var.i, nq5Var.j, nq5Var.k, nq5Var.l, nq5Var.m));
            boolean z2 = nq5Var.e;
            if (z2) {
                wg4Var.e(j2, new mq5(nq5Var.b, nq5Var.c, z2));
            } else {
                wg4Var.f(j2);
            }
            i = i2 + 1;
            list = list2;
            size = i3;
        }
        return new x8a(wg4Var2, ds1Var);
    }

    @Override // defpackage.aa3
    public void u(Throwable th) throws Exception {
        ((us3) this.U).close();
    }

    public /* synthetic */ o83(Object obj) {
        this.U = obj;
    }

    public o83(SideSheetBehavior sideSheetBehavior) {
        this.U = sideSheetBehavior;
        new b0(29, this);
    }
}
