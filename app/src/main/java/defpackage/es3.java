package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class es3 extends to7 {
    public static final bs3 z = new bs3();
    public final int q;
    public final AtomicReference r;
    public final int s;
    public final hd6 t;
    public fm6 u;
    public gh5 v;
    public x77 w;
    public gm6 x;
    public final hu4 y;

    public es3(fs3 fs3Var) {
        super(fs3Var);
        this.r = new AtomicReference(null);
        this.s = -1;
        this.y = new hu4(this);
        fs3 fs3Var2 = (fs3) this.h;
        fw fwVar = fs3.V;
        if (fs3Var2.a(fwVar)) {
            this.q = ((Integer) fs3Var2.h(fwVar)).intValue();
        } else {
            this.q = 1;
        }
        ((Integer) fs3Var2.c(fs3.b0, 0)).getClass();
        this.t = new hd6((cs3) fs3Var2.c(fs3.c0, null));
    }

    public static boolean I(int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final void F(boolean z2) {
        x77 x77Var;
        Log.d("ImageCapture", "clearPipeline");
        saa.a();
        gm6 gm6Var = this.x;
        if (gm6Var != null) {
            gm6Var.b();
            this.x = null;
        }
        gh5 gh5Var = this.v;
        if (gh5Var != null) {
            gh5Var.j();
            this.v = null;
        }
        if (!z2 && (x77Var = this.w) != null) {
            x77Var.b();
            this.w = null;
        }
        e().a();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00de  */
    /* JADX WARN: Code duplicated, block: B:7:0x005b  */
    public final fm6 G(String str, fs3 fs3Var, gx gxVar) {
        zl1 zl1VarA;
        HashSet hashSet;
        tt3 tt3Var;
        boolean zContains;
        int i = 0;
        saa.a();
        Log.d("ImageCapture", "createPipeline(cameraId: " + str + ", streamSpec: " + gxVar + ")");
        Size size = gxVar.a;
        oi0 oi0VarD = d();
        Objects.requireNonNull(oi0VarD);
        boolean zK = oi0VarD.k() ^ true;
        CameraCharacteristics cameraCharacteristics = null;
        if (this.v != null) {
            bj9.f(null, zK);
            this.v.j();
        }
        mi0 mi0VarB = d().b();
        if ((mi0VarB instanceof s4) && (zl1VarA = ((tp7) ((s4) mi0VarB).W.c(ah0.a, tp7.a)).a(sp7.U, 1)) != null) {
            fw fwVar = os3.u;
            td5 td5Var = (td5) zl1VarA;
            if (td5Var.U.containsKey(fwVar)) {
                hashSet = new HashSet();
                hashSet.add(0);
                Iterator it = ((List) td5Var.h(fwVar)).iterator();
                while (it.hasNext()) {
                    if (((Integer) ((Pair) it.next()).first).intValue() == 4101) {
                        hashSet.add(1);
                        break;
                    }
                }
            } else {
                hashSet = null;
            }
        } else {
            hashSet = null;
        }
        if (hashSet == null) {
            hashSet = new HashSet();
            hashSet.add(0);
            if (mi0VarB != null ? mi0VarB.D().contains(4101) : false) {
                hashSet.add(1);
            }
            if (mi0VarB != null) {
                mi0 mi0Var = mi0VarB;
                if (mi0Var.x().contains(3)) {
                    zContains = mi0Var.D().contains(32);
                } else {
                    zContains = false;
                }
            } else {
                zContains = false;
            }
            if (zContains) {
                hashSet.add(2);
                hashSet.add(3);
            }
        }
        qp7 qp7Var = this.h;
        fw fwVar2 = fs3.Y;
        Integer num = (Integer) qp7Var.c(fwVar2, 0);
        num.getClass();
        boolean zContains2 = hashSet.contains(num);
        StringBuilder sb = new StringBuilder("The specified output format (");
        Integer num2 = (Integer) this.h.c(fwVar2, 0);
        num2.getClass();
        sb.append(num2.intValue());
        sb.append(") is not supported by current configuration. Supported output formats: ");
        sb.append(hashSet);
        bj9.b(sb.toString(), zContains2);
        if (((Boolean) this.h.c(fs3.d0, Boolean.FALSE)).booleanValue()) {
            fs3Var.t();
            d().q().o();
        }
        if (d() != null) {
            try {
                Object objL = d().m().l();
                if (objL instanceof CameraCharacteristics) {
                    cameraCharacteristics = (CameraCharacteristics) objL;
                }
            } catch (Exception e) {
                Log.e("ImageCapture", "getCameraCharacteristics failed", e);
            }
        }
        this.v = new gh5(fs3Var, size, cameraCharacteristics, zK);
        if (this.w == null) {
            Objects.requireNonNull((op7) this.h.c(qp7.R, new op7()));
            this.w = new x77(this.y);
        }
        x77 x77Var = this.w;
        gh5 gh5Var = this.v;
        x77Var.getClass();
        saa.a();
        x77Var.V = gh5Var;
        gh5Var.getClass();
        saa.a();
        ic1 ic1Var = (ic1) gh5Var.W;
        ic1Var.getClass();
        saa.a();
        bj9.f("The ImageReader is not initialized.", ((a16) ic1Var.V) != null);
        a16 a16Var = (a16) ic1Var.V;
        synchronized (a16Var.X) {
            a16Var.Z = x77Var;
        }
        gh5 gh5Var2 = this.v;
        fm6 fm6VarD = fm6.d((fs3) gh5Var2.V, gxVar.a);
        dw dwVar = (dw) gh5Var2.Y;
        tt3 tt3Var2 = dwVar.a;
        Objects.requireNonNull(tt3Var2);
        ul2 ul2Var = ul2.d;
        kf1 kf1VarA = ex.a(tt3Var2);
        kf1VarA.Z = ul2Var;
        fm6VarD.a.add(kf1VarA.x());
        if (dwVar.f.size() > 1 && (tt3Var = dwVar.b) != null) {
            kf1 kf1VarA2 = ex.a(tt3Var);
            kf1VarA2.Z = ul2Var;
            fm6VarD.a.add(kf1VarA2.x());
        }
        tt3 tt3Var3 = dwVar.c;
        if (tt3Var3 != null) {
            fm6VarD.i = ex.a(tt3Var3).x();
        }
        fm6VarD.h = gxVar.d;
        if (this.q == 2 && !gxVar.g) {
            e().b(fm6VarD);
        }
        zl1 zl1Var = gxVar.f;
        if (zl1Var != null) {
            fm6VarD.b.e(zl1Var);
        }
        gm6 gm6Var = this.x;
        if (gm6Var != null) {
            gm6Var.b();
        }
        gm6 gm6Var2 = new gm6(new as3(i, this));
        this.x = gm6Var2;
        fm6VarD.f = gm6Var2;
        return fm6VarD;
    }

    public final int H() {
        int iIntValue;
        synchronized (this.r) {
            iIntValue = this.s;
            if (iIntValue == -1) {
                iIntValue = ((Integer) ((fs3) this.h).c(fs3.W, 2)).intValue();
            }
        }
        return iIntValue;
    }

    @Override // defpackage.to7
    public final qp7 g(boolean z2, tp7 tp7Var) {
        z.getClass();
        fs3 fs3Var = bs3.a;
        zl1 zl1VarA = tp7Var.a(fs3Var.m(), this.q);
        if (z2) {
            zl1VarA = zl1.A(zl1VarA, fs3Var);
        }
        if (zl1VarA == null) {
            return null;
        }
        return new fs3(td5.d(((e11) l(zl1VarA)).V));
    }

    @Override // defpackage.to7
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // defpackage.to7
    public final pp7 l(zl1 zl1Var) {
        return new e11(zx4.g(zl1Var), 1);
    }

    @Override // defpackage.to7
    public final boolean m() {
        return true;
    }

    @Override // defpackage.to7
    public final void s() {
        bj9.e(d(), "Attached camera cannot be null");
        if (H() == 3) {
            oi0 oi0VarD = d();
            if ((oi0VarD != null ? oi0VarD.b().e() : -1) == 0) {
                return;
            }
            ev2.o("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    @Override // defpackage.to7
    public final void t() {
        cba.b("ImageCapture", "onCameraControlReady");
        synchronized (this.r) {
            try {
                if (this.r.get() == null) {
                    e().f(H());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e().g(this.t);
    }

    public final String toString() {
        return "ImageCapture:".concat(h());
    }

    @Override // defpackage.to7
    public final qp7 u(mi0 mi0Var, pp7 pp7Var) {
        HashSet<jh3> hashSet = this.g;
        boolean z2 = false;
        if (hashSet != null) {
            for (jh3 jh3Var : hashSet) {
            }
            pp7Var.d().r(fs3.Y, 0);
        }
        if (mi0Var.t().a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            zx4 zx4VarD = pp7Var.d();
            fw fwVar = fs3.a0;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(zx4VarD.c(fwVar, bool2))) {
                cba.g("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                cba.e("ImageCapture", "Requesting software JPEG due to device quirk.");
                pp7Var.d().r(fwVar, bool2);
            }
        }
        zx4 zx4VarD2 = pp7Var.d();
        Boolean bool3 = Boolean.TRUE;
        fw fwVar2 = fs3.a0;
        Boolean bool4 = Boolean.FALSE;
        if (bool3.equals(zx4VarD2.c(fwVar2, bool4))) {
            if (d() != null) {
                d().q().o();
            }
            Integer num = (Integer) zx4VarD2.c(fs3.X, null);
            if (num == null || num.intValue() == 256) {
                z2 = true;
            } else {
                cba.g("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z2) {
                cba.g("ImageCapture", "Unable to support software JPEG. Disabling.");
                zx4VarD2.r(fwVar2, bool4);
            }
        }
        Integer num2 = (Integer) pp7Var.d().c(fs3.X, null);
        if (num2 != null) {
            if (d() != null) {
                d().q().o();
            }
            pp7Var.d().r(ks3.k, Integer.valueOf(z2 ? 35 : num2.intValue()));
        } else {
            zx4 zx4VarD3 = pp7Var.d();
            fw fwVar3 = fs3.Y;
            if (Objects.equals(zx4VarD3.c(fwVar3, null), 2)) {
                pp7Var.d().r(ks3.k, 32);
            } else if (Objects.equals(pp7Var.d().c(fwVar3, null), 3)) {
                pp7Var.d().r(ks3.k, 32);
                pp7Var.d().r(ks3.l, 256);
            } else if (Objects.equals(pp7Var.d().c(fwVar3, null), 1)) {
                pp7Var.d().r(ks3.k, 4101);
                pp7Var.d().r(ks3.m, ul2.c);
            } else if (z2) {
                pp7Var.d().r(ks3.k, 35);
            } else {
                List list = (List) pp7Var.d().c(os3.u, null);
                if (list == null || I(256, list)) {
                    pp7Var.d().r(ks3.k, 256);
                } else if (I(35, list)) {
                    pp7Var.d().r(ks3.k, 35);
                }
            }
        }
        return pp7Var.l();
    }

    @Override // defpackage.to7
    public final void w() {
        hd6 hd6Var = this.t;
        hd6Var.b();
        hd6Var.a();
        x77 x77Var = this.w;
        if (x77Var != null) {
            x77Var.b();
        }
    }

    @Override // defpackage.to7
    public final gx x(zl1 zl1Var) {
        this.u.a(zl1Var);
        D(List.of(this.u.c()));
        uw uwVarB = this.i.b();
        uwVarB.g = zl1Var;
        return uwVarB.a();
    }

    @Override // defpackage.to7
    public final gx y(gx gxVar, gx gxVar2) {
        cba.b("ImageCapture", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + gxVar + ", secondaryStreamSpec " + gxVar2);
        fm6 fm6VarG = G(f(), (fs3) this.h, gxVar);
        this.u = fm6VarG;
        D(List.of(fm6VarG.c()));
        p();
        return gxVar;
    }

    @Override // defpackage.to7
    public final void z() {
        hd6 hd6Var = this.t;
        hd6Var.b();
        hd6Var.a();
        x77 x77Var = this.w;
        if (x77Var != null) {
            x77Var.b();
        }
        F(false);
        e().g(null);
    }
}
