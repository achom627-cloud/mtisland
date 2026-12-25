package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y17 extends to7 {
    public fm6 A;
    public fm6 B;
    public gm6 C;
    public final z17 q;
    public final zu7 r;
    public final fw3 s;
    public final fw3 t;
    public uu4 u;
    public kf1 v;
    public g57 w;
    public g57 x;
    public g57 y;
    public g57 z;

    public y17(oi0 oi0Var, oi0 oi0Var2, fw3 fw3Var, fw3 fw3Var2, HashSet hashSet, tp7 tp7Var) {
        super(J(hashSet));
        this.q = J(hashSet);
        this.s = fw3Var;
        this.t = fw3Var2;
        this.r = new zu7(oi0Var, oi0Var2, hashSet, tp7Var, new b66(15));
        HashSet hashSet2 = ((to7) hashSet.iterator().next()).g;
        this.g = hashSet2 != null ? new HashSet(hashSet2) : null;
    }

    public static z17 J(HashSet hashSet) {
        zx4 zx4VarE = zx4.e();
        new e11(zx4VarE, 3);
        zx4VarE.r(ks3.k, 34);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            to7 to7Var = (to7) it.next();
            if (to7Var.h.a(qp7.N)) {
                arrayList.add(to7Var.h.m());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        zx4VarE.r(z17.V, arrayList);
        zx4VarE.r(os3.q, 2);
        zx4VarE.r(qp7.S, b27.Z);
        return new z17(td5.d(zx4VarE));
    }

    public final void F() {
        gm6 gm6Var = this.C;
        if (gm6Var != null) {
            gm6Var.b();
            this.C = null;
        }
        g57 g57Var = this.w;
        if (g57Var != null) {
            g57Var.b();
            this.w = null;
        }
        g57 g57Var2 = this.x;
        if (g57Var2 != null) {
            g57Var2.b();
            this.x = null;
        }
        g57 g57Var3 = this.y;
        if (g57Var3 != null) {
            g57Var3.b();
            this.y = null;
        }
        g57 g57Var4 = this.z;
        if (g57Var4 != null) {
            g57Var4.b();
            this.z = null;
        }
        uu4 uu4Var = this.u;
        if (uu4Var != null) {
            ((qa2) uu4Var.V).a();
            saa.e(new cx6(1, uu4Var));
            this.u = null;
        }
        kf1 kf1Var = this.v;
        if (kf1Var != null) {
            ((n57) kf1Var.V).a();
            saa.e(new b0(15, kf1Var));
            this.v = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List G(String str, String str2, qp7 qp7Var, gx gxVar, gx gxVar2) {
        boolean z;
        ul2 ul2Var = gxVar.c;
        saa.a();
        zu7 zu7Var = this.r;
        if (gxVar2 == null) {
            g57 g57VarH = H(str, str2, qp7Var, gxVar, null);
            oi0 oi0VarD = d();
            Objects.requireNonNull(oi0VarD);
            uu4 uu4Var = new uu4(oi0VarD, new qa2(ul2Var));
            this.u = uu4Var;
            boolean z2 = this.k != null;
            int iZ = ((os3) this.h).z(0);
            zu7Var.getClass();
            HashMap map = new HashMap();
            for (to7 to7Var : zu7Var.U) {
                h56 h56Var = zu7Var.e0;
                oi0 oi0Var = zu7Var.Z;
                zu7 zu7Var2 = zu7Var;
                boolean z3 = z2;
                zw zwVarT = zu7Var2.t(to7Var, h56Var, oi0Var, g57VarH, iZ, z3);
                int iK = zu7Var2.Z.b().k(((os3) to7Var.h).z(0));
                yu7 yu7Var = (yu7) zu7Var2.W.get(to7Var);
                Objects.requireNonNull(yu7Var);
                yu7Var.W.W = iK;
                map.put(to7Var, zwVarT);
                zu7Var = zu7Var2;
                z2 = z3;
            }
            zu7 zu7Var3 = zu7Var;
            boolean z4 = z2;
            ArrayList arrayList = new ArrayList(map.values());
            if (g57VarH == null) {
                b66.d("Null surfaceEdge");
                return null;
            }
            qa2 qa2Var = (qa2) uu4Var.V;
            saa.a();
            cba.b("SurfaceProcessorNode", "[StreamSharing] SurfaceProcessorNode Transform (Processor=" + qa2Var + "\n   inputEdge = " + g57VarH);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cba.b("SurfaceProcessorNode", "   outputConfig = " + ((zw) obj));
            }
            uu4Var.X = new pk2();
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                int i3 = i2 + 1;
                zw zwVar = (zw) obj2;
                pk2 pk2Var = (pk2) uu4Var.X;
                Rect rect = zwVar.d;
                int i4 = zwVar.f;
                boolean z5 = zwVar.g;
                ArrayList arrayList2 = arrayList;
                Matrix matrix = new Matrix(g57VarH.b);
                RectF rectF = new RectF(rect);
                int i5 = size2;
                Size size3 = zwVar.e;
                matrix.postConcat(uh7.a(rectF, uh7.h(size3), i4, z5));
                bj9.c(uh7.d(uh7.g(i4, uh7.f(rect)), false, size3));
                HashMap map2 = map;
                Rect rect2 = new Rect(0, 0, size3.getWidth(), size3.getHeight());
                uw uwVarB = g57VarH.g.b();
                uwVarB.c = size3;
                pk2Var.put(zwVar, new g57(zwVar.b, zwVar.c, uwVarB.a(), matrix, false, rect2, g57VarH.i - i4, -1, g57VarH.e != z5));
                arrayList = arrayList2;
                size2 = i5;
                i2 = i3;
                map = map2;
            }
            HashMap map3 = map;
            qa2Var.c(g57VarH.c((oi0) uu4Var.W, true));
            for (Map.Entry entry : ((pk2) uu4Var.X).entrySet()) {
                uu4Var.w(g57VarH, entry);
                g57 g57Var = (g57) entry.getValue();
                k kVar = new k(11, uu4Var, g57VarH, entry);
                g57Var.getClass();
                saa.a();
                g57Var.a();
                g57Var.m.add(kVar);
            }
            g57VarH.o.add(new o57(0, (pk2) uu4Var.X));
            pk2 pk2Var2 = (pk2) uu4Var.X;
            HashMap map4 = new HashMap();
            for (Map.Entry entry2 : map3.entrySet()) {
                map4.put((to7) entry2.getKey(), (g57) pk2Var2.get(entry2.getValue()));
            }
            zu7Var3.y(map4, zu7Var3.w(g57VarH, z4));
            return List.of(this.A.c());
        }
        g57 g57VarH2 = H(str, str2, qp7Var, gxVar, gxVar2);
        Matrix matrix2 = this.l;
        oi0 oi0VarJ = j();
        Objects.requireNonNull(oi0VarJ);
        boolean zK = oi0VarJ.k();
        Size size4 = gxVar2.a;
        Rect rect3 = this.k;
        if (rect3 != null) {
            z = false;
        } else {
            z = false;
            rect3 = new Rect(0, 0, size4.getWidth(), size4.getHeight());
        }
        oi0 oi0VarJ2 = j();
        Objects.requireNonNull(oi0VarJ2);
        int i6 = i(oi0VarJ2, z);
        oi0 oi0VarJ3 = j();
        Objects.requireNonNull(oi0VarJ3);
        zu7 zu7Var4 = zu7Var;
        g57 g57Var2 = new g57(3, 34, gxVar2, matrix2, zK, rect3, i6, -1, n(oi0VarJ3));
        this.x = g57Var2;
        Objects.requireNonNull(j());
        this.z = g57Var2;
        fm6 fm6VarI = I(this.x, qp7Var, gxVar2);
        this.B = fm6VarI;
        gm6 gm6Var = this.C;
        if (gm6Var != null) {
            gm6Var.b();
        }
        gm6 gm6Var2 = new gm6(new x17(this, str, str2, qp7Var, gxVar, gxVar2));
        this.C = gm6Var2;
        fm6VarI.f = gm6Var2;
        g57 g57Var3 = this.z;
        this.v = new kf1(d(), j(), new nk2(ul2Var, this.s, this.t));
        boolean z6 = this.k != null;
        int iZ2 = ((os3) this.h).z(0);
        zu7Var4.getClass();
        HashMap map5 = new HashMap();
        for (to7 to7Var2 : zu7Var4.U) {
            int i7 = iZ2;
            zu7 zu7Var5 = zu7Var4;
            zw zwVarT2 = zu7Var5.t(to7Var2, zu7Var4.e0, zu7Var4.Z, g57VarH2, i7, z6);
            h56 h56Var2 = zu7Var5.f0;
            Objects.requireNonNull(h56Var2);
            oi0 oi0Var2 = zu7Var5.a0;
            Objects.requireNonNull(oi0Var2);
            g57 g57Var4 = g57Var3;
            zw zwVarT3 = zu7Var5.t(to7Var2, h56Var2, oi0Var2, g57Var4, i7, z6);
            int iK2 = zu7Var5.Z.b().k(((os3) to7Var2.h).z(0));
            yu7 yu7Var2 = (yu7) zu7Var5.W.get(to7Var2);
            Objects.requireNonNull(yu7Var2);
            yu7Var2.W.W = iK2;
            map5.put(to7Var2, new iw(zwVarT2, zwVarT3));
            zu7Var4 = zu7Var5;
            g57Var3 = g57Var4;
            iZ2 = i7;
        }
        g57 g57Var5 = g57Var3;
        zu7 zu7Var6 = zu7Var4;
        kf1 kf1Var = this.v;
        ArrayList arrayList3 = new ArrayList(map5.values());
        jw jwVar = new jw(g57VarH2, g57Var5, arrayList3);
        kf1Var.getClass();
        saa.a();
        StringBuilder sb = new StringBuilder("[StreamSharing] DualSurfaceProcessorNode Transform Processor = ");
        n57 n57Var = (n57) kf1Var.V;
        sb.append(n57Var);
        sb.append("\n   primary input = ");
        sb.append(g57VarH2);
        sb.append("\n   secondary input = ");
        sb.append(g57Var5);
        cba.b("DualSurfaceProcessorNode", sb.toString());
        int size5 = arrayList3.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj3 = arrayList3.get(i8);
            i8++;
            cba.b("SurfaceProcessorNode", "   outputConfig = " + ((iw) obj3));
        }
        kf1Var.Z = jwVar;
        kf1Var.Y = new pk2();
        jw jwVar2 = (jw) kf1Var.Z;
        g57 g57Var6 = jwVar2.a;
        g57 g57Var7 = jwVar2.b;
        ArrayList arrayList4 = jwVar2.c;
        int size6 = arrayList4.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj4 = arrayList4.get(i9);
            int i10 = i9 + 1;
            iw iwVar = (iw) obj4;
            pk2 pk2Var3 = (pk2) kf1Var.Y;
            zw zwVar2 = iwVar.a;
            Rect rect4 = zwVar2.d;
            ArrayList arrayList5 = arrayList4;
            int i11 = zwVar2.f;
            int i12 = size6;
            boolean z7 = zwVar2.g;
            HashMap map6 = map5;
            Matrix matrix3 = new Matrix(g57Var6.b);
            RectF rectF2 = new RectF(rect4);
            Size size7 = zwVar2.e;
            matrix3.postConcat(uh7.a(rectF2, uh7.h(size7), i11, z7));
            bj9.c(uh7.d(uh7.g(i11, uh7.f(rect4)), false, size7));
            Rect rect5 = new Rect(0, 0, size7.getWidth(), size7.getHeight());
            uw uwVarB2 = g57Var6.g.b();
            uwVarB2.c = size7;
            pk2Var3.put(iwVar, new g57(zwVar2.b, zwVar2.c, uwVarB2.a(), matrix3, false, rect5, g57Var6.i - i11, -1, g57Var6.e != z7));
            size6 = i12;
            map5 = map6;
            i9 = i10;
            arrayList4 = arrayList5;
        }
        HashMap map7 = map5;
        n57Var.c(g57Var6.c((oi0) kf1Var.W, true));
        n57Var.c(g57Var7.c((oi0) kf1Var.X, false));
        oi0 oi0Var3 = (oi0) kf1Var.W;
        oi0 oi0Var4 = (oi0) kf1Var.X;
        for (final Map.Entry entry3 : ((pk2) kf1Var.Y).entrySet()) {
            final kf1 kf1Var2 = kf1Var;
            final g57 g57Var8 = g57Var6;
            final g57 g57Var9 = g57Var7;
            kf1Var2.z(oi0Var3, oi0Var4, g57Var8, g57Var9, entry3);
            g57 g57Var10 = (g57) entry3.getValue();
            final oi0 oi0Var5 = oi0Var4;
            final oi0 oi0Var6 = oi0Var3;
            Runnable runnable = new Runnable() { // from class: ok2
                @Override // java.lang.Runnable
                public final void run() {
                    kf1Var2.z(oi0Var6, oi0Var5, g57Var8, g57Var9, entry3);
                }
            };
            oi0Var3 = oi0Var6;
            oi0Var4 = oi0Var5;
            g57Var10.getClass();
            saa.a();
            g57Var10.a();
            g57Var10.m.add(runnable);
            kf1Var = kf1Var2;
            g57Var6 = g57Var8;
            g57Var7 = g57Var9;
        }
        pk2 pk2Var4 = (pk2) kf1Var.Y;
        HashMap map8 = new HashMap();
        for (Map.Entry entry4 : map7.entrySet()) {
            map8.put((to7) entry4.getKey(), (g57) pk2Var4.get(entry4.getValue()));
        }
        zu7Var6.y(map8, zu7Var6.w(g57VarH2, z6));
        return List.of(this.A.c(), this.B.c());
    }

    public final g57 H(String str, String str2, qp7 qp7Var, gx gxVar, gx gxVar2) {
        Matrix matrix = this.l;
        oi0 oi0VarD = d();
        Objects.requireNonNull(oi0VarD);
        boolean zK = oi0VarD.k();
        Size size = gxVar.a;
        Rect rect = this.k;
        if (rect == null) {
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        oi0 oi0VarD2 = d();
        Objects.requireNonNull(oi0VarD2);
        int i = i(oi0VarD2, false);
        oi0 oi0VarD3 = d();
        Objects.requireNonNull(oi0VarD3);
        g57 g57Var = new g57(3, 34, gxVar, matrix, zK, rect, i, -1, n(oi0VarD3));
        this.w = g57Var;
        Objects.requireNonNull(d());
        this.y = g57Var;
        fm6 fm6VarI = I(this.w, qp7Var, gxVar);
        this.A = fm6VarI;
        gm6 gm6Var = this.C;
        if (gm6Var != null) {
            gm6Var.b();
        }
        gm6 gm6Var2 = new gm6(new x17(this, str, str2, qp7Var, gxVar, gxVar2));
        this.C = gm6Var2;
        fm6VarI.f = gm6Var2;
        return this.y;
    }

    public final fm6 I(g57 g57Var, qp7 qp7Var, gx gxVar) {
        fm6 fm6VarD = fm6.d(qp7Var, gxVar.a);
        p01 p01Var = fm6VarD.b;
        zu7 zu7Var = this.r;
        Iterator it = zu7Var.U.iterator();
        int i = -1;
        while (it.hasNext()) {
            int i2 = ((jm6) ((to7) it.next()).h.h(qp7.C)).g.c;
            List list = jm6.j;
            if (list.indexOf(Integer.valueOf(i)) < list.indexOf(Integer.valueOf(i2))) {
                i = i2;
            }
        }
        if (i != -1) {
            p01Var.c = i;
        }
        Size size = gxVar.a;
        Iterator it2 = zu7Var.U.iterator();
        while (it2.hasNext()) {
            jm6 jm6VarC = fm6.d(((to7) it2.next()).h, size).c();
            q01 q01Var = jm6VarC.g;
            p01Var.c(q01Var.d);
            List<qg0> list2 = jm6VarC.e;
            ArrayList arrayList = fm6VarD.e;
            for (qg0 qg0Var : list2) {
                p01Var.d(qg0Var);
                if (!arrayList.contains(qg0Var)) {
                    arrayList.add(qg0Var);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback : jm6VarC.d) {
                ArrayList arrayList2 = fm6VarD.d;
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraDevice.StateCallback stateCallback2 : jm6VarC.c) {
                ArrayList arrayList3 = fm6VarD.c;
                if (!arrayList3.contains(stateCallback2)) {
                    arrayList3.add(stateCallback2);
                }
            }
            p01Var.e(q01Var.b);
        }
        g57Var.getClass();
        saa.a();
        g57Var.a();
        bj9.f("Consumer can only be linked once.", !g57Var.j);
        g57Var.j = true;
        fm6VarD.b(g57Var.l, gxVar.c, -1);
        p01Var.d(zu7Var.b0);
        zl1 zl1Var = gxVar.f;
        if (zl1Var != null) {
            p01Var.e(zl1Var);
        }
        fm6VarD.h = gxVar.d;
        a(fm6VarD, gxVar);
        return fm6VarD;
    }

    @Override // defpackage.to7
    public final qp7 g(boolean z, tp7 tp7Var) {
        z17 z17Var = this.q;
        zl1 zl1VarA = tp7Var.a(z17Var.m(), 1);
        if (z) {
            zl1VarA = zl1.A(zl1VarA, z17Var.U);
        }
        if (zl1VarA == null) {
            return null;
        }
        return ((e11) l(zl1VarA)).l();
    }

    @Override // defpackage.to7
    public final Set k() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // defpackage.to7
    public final pp7 l(zl1 zl1Var) {
        return new e11(zx4.g(zl1Var), 3);
    }

    @Override // defpackage.to7
    public final void s() {
        zu7 zu7Var = this.r;
        for (to7 to7Var : zu7Var.U) {
            yu7 yu7Var = (yu7) zu7Var.W.get(to7Var);
            Objects.requireNonNull(yu7Var);
            to7Var.b(yu7Var, null, null, to7Var.g(true, zu7Var.Y));
        }
    }

    @Override // defpackage.to7
    public final void t() {
        Iterator it = this.r.U.iterator();
        while (it.hasNext()) {
            ((to7) it.next()).t();
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01df  */
    /* JADX WARN: Code duplicated, block: B:86:0x0202  */
    /* JADX WARN: Code duplicated, block: B:89:0x0209  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    @Override // defpackage.to7
    public final qp7 u(mi0 mi0Var, pp7 pp7Var) {
        qp7 qp7Var;
        qp7 qp7Var2;
        Object ul2Var;
        boolean zEquals;
        ?? r5;
        ?? r4;
        zx4 zx4VarD = pp7Var.d();
        zu7 zu7Var = this.r;
        HashSet hashSet = zu7Var.c0;
        h56 h56Var = zu7Var.e0;
        List listU = h56Var.f.u(34);
        HashSet hashSet2 = h56Var.d;
        Iterator it = hashSet2.iterator();
        while (true) {
            qp7Var = null;
            if (!it.hasNext()) {
                break;
            }
            qp7 qp7Var3 = (qp7) it.next();
            if (!((Boolean) qp7Var3.c(qp7.M, Boolean.FALSE)).booleanValue() && (qp7Var3 instanceof os3)) {
            }
        }
        List list = (List) zx4VarD.c(os3.u, null);
        if (list != null) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    listU = new ArrayList();
                    break;
                }
                Pair pair = (Pair) it2.next();
                if (((Integer) pair.first).equals(34)) {
                    listU = Arrays.asList((Size[]) pair.second);
                    break;
                }
            }
        }
        Rational rational = h56Var.c;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet3 = new HashSet();
        Iterator it3 = hashSet2.iterator();
        while (it3.hasNext()) {
            hashSet3.addAll(h56Var.c((qp7) it3.next()));
        }
        Iterator it4 = hashSet3.iterator();
        while (it4.hasNext()) {
            if (!kt.a(rational, (Size) it4.next())) {
                arrayList.addAll(h56Var.g(h56Var.b, listU, false));
                break;
            }
        }
        int size = arrayList.size();
        if (!hashSet2.isEmpty()) {
            Iterator it5 = hashSet2.iterator();
            loop9: while (true) {
                if (!it5.hasNext()) {
                    qp7Var2 = qp7Var;
                    size = 0;
                    break;
                }
                Iterator it6 = h56Var.c((qp7) it5.next()).iterator();
                boolean z = false;
                boolean z2 = false;
                while (it6.hasNext()) {
                    qp7Var2 = qp7Var;
                    boolean zA = kt.a(rational, (Size) it6.next());
                    if (zA) {
                        z = true;
                    }
                    if (z2 && zA) {
                        break loop9;
                    }
                    if (!zA) {
                        z2 = true;
                    }
                    qp7Var = qp7Var2;
                }
                qp7Var2 = qp7Var;
                if (!z) {
                    break;
                }
                qp7Var = qp7Var2;
            }
        } else {
            qp7Var2 = null;
        }
        arrayList.addAll(size, h56Var.g(rational, listU, false));
        arrayList.addAll(h56Var.f(listU, false));
        if (arrayList.isEmpty()) {
            cba.g("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(h56Var.f(listU, true));
        }
        cba.b("ResolutionsMerger", "Parent resolutions: " + arrayList);
        zx4VarD.r(os3.w, arrayList);
        fw fwVar = qp7.G;
        Iterator it7 = hashSet.iterator();
        int iMax = 0;
        while (it7.hasNext()) {
            iMax = Math.max(iMax, ((Integer) ((qp7) it7.next()).c(qp7.G, 0)).intValue());
        }
        zx4VarD.r(fwVar, Integer.valueOf(iMax));
        ArrayList arrayList2 = new ArrayList();
        Iterator it8 = hashSet.iterator();
        while (it8.hasNext()) {
            ul2 ul2Var2 = (ul2) ((qp7) it8.next()).c(ks3.m, ul2.c);
            ul2Var2.getClass();
            arrayList2.add(ul2Var2);
        }
        if (!arrayList2.isEmpty()) {
            ul2 ul2Var3 = (ul2) arrayList2.get(0);
            Integer numValueOf = Integer.valueOf(ul2Var3.a);
            int i = 1;
            ?? ValueOf = Integer.valueOf(ul2Var3.b);
            ?? r6 = numValueOf;
            while (true) {
                if (i >= arrayList2.size()) {
                    ul2Var = new ul2(r6.intValue(), ValueOf.intValue());
                    break;
                }
                ul2 ul2Var4 = (ul2) arrayList2.get(i);
                Integer numValueOf2 = Integer.valueOf(ul2Var4.a);
                if (r6.equals(0)) {
                    r5 = numValueOf2;
                } else {
                    r5 = r6;
                    if (!numValueOf2.equals(0)) {
                        if (r6.equals(2) && !numValueOf2.equals(1)) {
                            r5 = numValueOf2;
                        } else if (numValueOf2.equals(2)) {
                            boolean zEquals2 = r6.equals(1);
                            r5 = r6;
                            if (zEquals2) {
                                zEquals = r6.equals(numValueOf2);
                                r5 = r6;
                                if (!zEquals) {
                                    r5 = qp7Var2;
                                }
                            }
                        } else {
                            zEquals = r6.equals(numValueOf2);
                            r5 = r6;
                            if (!zEquals) {
                                r5 = qp7Var2;
                            }
                        }
                    }
                }
                Integer numValueOf3 = Integer.valueOf(ul2Var4.b);
                if (ValueOf.equals(0)) {
                    r4 = numValueOf3;
                } else {
                    r4 = ValueOf;
                    if (!numValueOf3.equals(0)) {
                        boolean zEquals3 = ValueOf.equals(numValueOf3);
                        r4 = ValueOf;
                        if (!zEquals3) {
                            r4 = qp7Var2;
                        }
                    }
                }
                if (r5 == 0 || r4 == 0) {
                    ul2Var = qp7Var2;
                    break;
                }
                i++;
                ValueOf = r4;
                r6 = r5;
            }
        } else {
            ul2Var = qp7Var2;
            break;
        }
        if (ul2Var == null) {
            ev2.o("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
            return qp7Var2;
        }
        zx4VarD.r(ks3.m, ul2Var);
        fw fwVar2 = qp7.I;
        Range rangeExtend = gx.h;
        Iterator it9 = hashSet.iterator();
        while (it9.hasNext()) {
            Range range = (Range) ((qp7) it9.next()).c(qp7.I, rangeExtend);
            Objects.requireNonNull(range);
            if (gx.h.equals(rangeExtend)) {
                rangeExtend = range;
            } else {
                try {
                    rangeExtend = rangeExtend.intersect(range);
                } catch (IllegalArgumentException unused) {
                    cba.b("VirtualCameraAdapter", "No intersected frame rate can be found from the target frame rate settings of the UseCases! Resolved: " + rangeExtend + " <<>> " + range);
                    rangeExtend = rangeExtend.extend(range);
                }
            }
        }
        zx4VarD.r(fwVar2, rangeExtend);
        Iterator it10 = zu7Var.U.iterator();
        while (it10.hasNext()) {
            qp7 qp7Var4 = (qp7) zu7Var.d0.get((to7) it10.next());
            Objects.requireNonNull(qp7Var4);
            if (qp7Var4.n() != 0) {
                zx4VarD.r(qp7.P, Integer.valueOf(qp7Var4.n()));
            }
            if (qp7Var4.v() != 0) {
                zx4VarD.r(qp7.O, Integer.valueOf(qp7Var4.v()));
            }
        }
        return pp7Var.l();
    }

    @Override // defpackage.to7
    public final void v() {
        Iterator it = this.r.U.iterator();
        while (it.hasNext()) {
            ((to7) it.next()).v();
        }
    }

    @Override // defpackage.to7
    public final void w() {
        Iterator it = this.r.U.iterator();
        while (it.hasNext()) {
            ((to7) it.next()).w();
        }
    }

    @Override // defpackage.to7
    public final gx x(zl1 zl1Var) {
        this.A.a(zl1Var);
        D(List.of(this.A.c()));
        uw uwVarB = this.i.b();
        uwVarB.g = zl1Var;
        return uwVarB.a();
    }

    @Override // defpackage.to7
    public final gx y(gx gxVar, gx gxVar2) {
        cba.b("StreamSharing", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + gxVar + ", secondaryStreamSpec " + gxVar2);
        D(G(f(), j() == null ? null : j().m().i(), this.h, gxVar, gxVar2));
        p();
        return gxVar;
    }

    @Override // defpackage.to7
    public final void z() {
        F();
        zu7 zu7Var = this.r;
        for (to7 to7Var : zu7Var.U) {
            yu7 yu7Var = (yu7) zu7Var.W.get(to7Var);
            Objects.requireNonNull(yu7Var);
            to7Var.C(yu7Var);
        }
    }
}
