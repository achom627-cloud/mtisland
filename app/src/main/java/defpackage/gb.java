package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gb {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [gb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [kr2] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.ArrayList] */
    public gb(g77 g77Var, Context context, cw cwVar, fw3 fw3Var, wj0 wj0Var, e26 e26Var, ol0 ol0Var) throws nv3 {
        ?? arrayList;
        this.a = 1;
        fw3Var.getClass();
        this.b = g77Var;
        this.c = wj0Var;
        this.d = e26Var;
        this.e = ol0Var;
        this.f = new lh0((cj0) g77Var.getValue(), ((cj0) g77Var.getValue()).b());
        g77 g77Var2 = new g77(new xd(context, cwVar, (Object) this, fw3Var, 3));
        this.h = g77Var2;
        this.i = qr2.U;
        this.j = new Object();
        int i = 0;
        this.k = new AtomicBoolean(false);
        ArrayList arrayListA = oh0.a(((av1) g77Var2.getValue()).a());
        if (arrayListA != null) {
            arrayList = new ArrayList(ye1.r(arrayListA, 10));
            int size = arrayListA.size();
            while (i < size) {
                Object obj = arrayListA.get(i);
                i++;
                arrayList.add(((ii0) obj).a);
            }
        } else {
            arrayList = kr2.U;
        }
        e06 e06Var = ((cj0) ((g77) this.b).getValue()).b().d().b.k;
        Executor executor = cwVar.a;
        executor.getClass();
        this.g = new jl5(e06Var, l69.a(jv9.b(executor)), arrayList, context);
        l(arrayList);
    }

    public static final void a(gb gbVar, ku4 ku4Var, z35 z35Var) {
        for (ku4 ku4Var2 = ku4Var.Y; ku4Var2 != null; ku4Var2 = ku4Var2.Y) {
            if (ku4Var2 == ((v35) gbVar.c)) {
                u64 u64VarU = ((u64) gbVar.b).u();
                z35Var.q0 = u64VarU != null ? (bw3) u64VarU.z0.d : null;
                gbVar.e = z35Var;
                return;
            } else {
                if ((ku4Var2.W & 2) != 0) {
                    return;
                }
                ku4Var2.W0(z35Var);
            }
        }
    }

    public static Object c(gb gbVar, o93 o93Var, sp1 sp1Var) {
        az4 az4Var = (az4) gbVar.c;
        rp1 rp1Var = null;
        xa xaVar = new xa(gbVar, o93Var, rp1Var, 1);
        az4Var.getClass();
        Object objD = l69.d(new dr0(vy4.U, az4Var, xaVar, rp1Var, 6), sp1Var);
        return objD == hr1.U ? objD : mm7.a;
    }

    public static ku4 e(ju4 ju4Var, ku4 ku4Var) {
        ku4 ku4VarD;
        if (ju4Var instanceof qu4) {
            ku4VarD = ((qu4) ju4Var).d();
            ku4VarD.W = a45.f(ku4VarD);
        } else {
            gz gzVar = new gz();
            gzVar.W = a45.d(ju4Var);
            gzVar.i0 = ju4Var;
            gzVar.k0 = new HashSet();
            ku4VarD = gzVar;
        }
        if (ku4VarD.h0) {
            vv3.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        ku4VarD.c0 = true;
        ku4 ku4Var2 = ku4Var.Z;
        if (ku4Var2 != null) {
            ku4Var2.Y = ku4VarD;
            ku4VarD.Z = ku4Var2;
        }
        ku4Var.Z = ku4VarD;
        ku4VarD.Y = ku4Var;
        return ku4VarD;
    }

    public static ku4 f(ku4 ku4Var) {
        boolean z = ku4Var.h0;
        if (z) {
            ux4 ux4Var = a45.a;
            if (!z) {
                vv3.b("autoInvalidateRemovedNode called on unattached node");
            }
            a45.a(ku4Var, -1, 2);
            ku4Var.U0();
            ku4Var.O0();
        }
        ku4 ku4Var2 = ku4Var.Z;
        ku4 ku4Var3 = ku4Var.Y;
        if (ku4Var2 != null) {
            ku4Var2.Y = ku4Var3;
            ku4Var.Z = null;
        }
        if (ku4Var3 != null) {
            ku4Var3.Z = ku4Var2;
            ku4Var.Y = null;
        }
        ku4Var3.getClass();
        return ku4Var3;
    }

    public static void r(ju4 ju4Var, ju4 ju4Var2, ku4 ku4Var) {
        if ((ju4Var instanceof qu4) && (ju4Var2 instanceof qu4)) {
            ku4Var.getClass();
            ((qu4) ju4Var2).g(ku4Var);
            if (ku4Var.h0) {
                a45.c(ku4Var);
                return;
            } else {
                ku4Var.d0 = true;
                return;
            }
        }
        if (!(ku4Var instanceof gz)) {
            vv3.b("Unknown Modifier.Node type");
            return;
        }
        gz gzVar = (gz) ku4Var;
        if (gzVar.h0) {
            gzVar.Y0();
        }
        gzVar.i0 = ju4Var2;
        gzVar.W = a45.d(ju4Var2);
        if (gzVar.h0) {
            gzVar.X0(false);
        }
        if (ku4Var.h0) {
            a45.c(ku4Var);
        } else {
            ku4Var.d0 = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object b(Object obj, vy4 vy4Var, p93 p93Var, sp1 sp1Var) {
        za zaVar;
        ji5 ji5Var = (ji5) this.f;
        if (sp1Var instanceof za) {
            zaVar = (za) sp1Var;
            int i = zaVar.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                zaVar.Z = i - Integer.MIN_VALUE;
            } else {
                zaVar = new za(this, sp1Var);
            }
        } else {
            zaVar = new za(this, sp1Var);
        }
        Object obj2 = zaVar.X;
        int i2 = zaVar.Z;
        rp1 rp1Var = null;
        try {
            if (i2 == 0) {
                fy9.e(obj2);
                if (g().c(obj)) {
                    az4 az4Var = (az4) this.c;
                    ab abVar = new ab(this, obj, p93Var, rp1Var, 1);
                    zaVar.Z = 1;
                    az4Var.getClass();
                    Object objD = l69.d(new dr0(vy4Var, az4Var, abVar, rp1Var, 6), zaVar);
                    hr1 hr1Var = hr1.U;
                    if (objD == hr1Var) {
                        return hr1Var;
                    }
                } else if (((Boolean) ((z83) this.b).n(obj)).booleanValue()) {
                    ((ji5) this.e).setValue(obj);
                    o(obj);
                }
                return mm7.a;
            }
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj2);
            ji5Var.setValue(null);
            return mm7.a;
        } catch (Throwable th) {
            ji5Var.setValue(null);
            throw th;
        }
    }

    public LinkedHashSet d(List list) throws nv3 {
        String strA;
        g77 g77Var = (g77) this.h;
        av1 av1Var = (av1) g77Var.getValue();
        wj0 wj0Var = (wj0) this.c;
        List<String> listM0 = df1.m0(list);
        e26 e26Var = (e26) this.d;
        av1Var.getClass();
        try {
            ArrayList arrayList = new ArrayList();
            oh0 oh0VarA = av1Var.a();
            if (wj0Var != null) {
                try {
                    strA = daa.a(oh0VarA, wj0Var.b());
                } catch (IllegalStateException e) {
                    if (cba.f("CXCP", 3)) {
                        Log.d("CXCP", "Unable to get Metadata for cameraID 0 and/or 1", e);
                    }
                    strA = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : listM0) {
                    if (!oz3.d(str, strA)) {
                        av1 av1Var2 = av1Var.b;
                        ii0.a(str);
                        mi0 mi0VarM = ((oi0) new bv1(av1Var2, new v2(str, 1), e26Var).z.get()).m();
                        mi0VarM.getClass();
                        arrayList2.add(mi0VarM);
                    }
                }
                ArrayList arrayListA = wj0Var.a(arrayList2);
                int size = arrayListA.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListA.get(i);
                    i++;
                    mi0 mi0Var = (mi0) obj;
                    mi0Var.getClass();
                    String strI = mi0Var.i();
                    strI.getClass();
                    arrayList.add(strI);
                }
                listM0 = arrayList;
            }
            oh0 oh0VarA2 = ((av1) g77Var.getValue()).a();
            ArrayList arrayList3 = new ArrayList();
            for (String str2 : listM0) {
                if (oz3.d(str2, "0") || oz3.d(str2, "1")) {
                    arrayList3.add(str2);
                } else if (u9a.e(oh0VarA2, str2)) {
                    arrayList3.add(str2);
                } else if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "Camera " + str2 + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
                }
            }
            return new LinkedHashSet(arrayList3);
        } catch (IllegalStateException e2) {
            if (cba.f("CXCP", 6)) {
                Log.e("CXCP", "Error while accessing info about cameras.", e2);
            }
            throw new nv3(e2);
        }
    }

    public c92 g() {
        return (c92) ((ji5) this.g).getValue();
    }

    public Set h() {
        synchronized (this.j) {
            if (((AtomicBoolean) this.k).get()) {
                return qr2.U;
            }
            return new LinkedHashSet((Set) this.i);
        }
    }

    public oi0 i(String str) throws yk0 {
        str.getClass();
        if (((AtomicBoolean) this.k).get()) {
            throw new yk0("CameraFactory has been shut down.");
        }
        av1 av1Var = ((av1) ((g77) this.h).getValue()).b;
        ii0.a(str);
        return (oi0) new bv1(av1Var, new v2(str, 1), (e26) this.d).z.get();
    }

    public boolean j(int i) {
        return (((ku4) this.g).X & i) != 0;
    }

    public float k(float f) {
        fi5 fi5Var = (fi5) this.i;
        return xu9.b((Float.isNaN(fi5Var.i()) ? 0.0f : fi5Var.i()) + f, g().e(), g().d());
    }

    public void l(List list) throws nv3 {
        if (((AtomicBoolean) this.k).get()) {
            return;
        }
        LinkedHashSet linkedHashSetD = d(list);
        synchronized (this.j) {
            try {
                if (((AtomicBoolean) this.k).get()) {
                    return;
                }
                if (oz3.d((Set) this.i, linkedHashSetD)) {
                    return;
                }
                if (cba.f("CXCP", 3)) {
                    Log.d("CXCP", "Updated available camera list: " + ((Set) this.i) + " -> " + linkedHashSetD);
                }
                this.i = linkedHashSetD;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public float m() {
        fi5 fi5Var = (fi5) this.i;
        if (Float.isNaN(fi5Var.i())) {
            yv3.c("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return fi5Var.i();
    }

    public void n() {
        for (ku4 ku4Var = (ku4) this.g; ku4Var != null; ku4Var = ku4Var.Z) {
            ku4Var.T0();
            if (ku4Var.c0) {
                ux4 ux4Var = a45.a;
                if (!ku4Var.h0) {
                    vv3.b("autoInvalidateInsertedNode called on unattached node");
                }
                a45.a(ku4Var, -1, 1);
            }
            if (ku4Var.d0) {
                a45.c(ku4Var);
            }
            ku4Var.c0 = false;
            ku4Var.d0 = false;
        }
    }

    public void o(Object obj) {
        ((ji5) this.d).setValue(obj);
    }

    /* JADX WARN: Code duplicated, block: B:174:0x0149 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:36:0x0101  */
    /* JADX WARN: Code duplicated, block: B:37:0x0104  */
    /* JADX WARN: Code duplicated, block: B:40:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x0125  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0147  */
    /* JADX WARN: Code duplicated, block: B:72:0x0191  */
    /* JADX WARN: Code duplicated, block: B:73:0x0194  */
    /* JADX WARN: Code duplicated, block: B:75:0x0198  */
    /* JADX WARN: Code duplicated, block: B:76:0x019b  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:78:0x01a7
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public void p(int r32, defpackage.yx4 r33, defpackage.yx4 r34, defpackage.ku4 r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gb.p(int, yx4, yx4, ku4, boolean):void");
    }

    public void q() {
        o64 o64Var;
        nf5 nf5Var;
        u64 u64Var = (u64) this.b;
        z35 z35Var = (bw3) this.d;
        for (ku4 ku4Var = ((w77) this.f).Y; ku4Var != null; ku4Var = ku4Var.Y) {
            m64 m64VarC = x99.c(ku4Var);
            if (m64VarC != null) {
                z35 z35Var2 = ku4Var.b0;
                if (z35Var2 != null) {
                    o64Var = (o64) z35Var2;
                    m64 m64Var = o64Var.W0;
                    o64Var.J1(m64VarC);
                    if (m64Var != ku4Var && (nf5Var = o64Var.N0) != null) {
                        ((vg3) nf5Var).c();
                    }
                } else {
                    o64Var = new o64(u64Var, m64VarC);
                    ku4Var.W0(o64Var);
                }
                z35Var.q0 = o64Var;
                o64Var.p0 = z35Var;
                z35Var = o64Var;
            } else {
                ku4Var.W0(z35Var);
            }
        }
        u64 u64VarU = u64Var.u();
        z35Var.q0 = u64VarU != null ? (bw3) u64VarU.z0.d : null;
        this.e = z35Var;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder("[");
                ku4 ku4Var = (ku4) this.g;
                w77 w77Var = (w77) this.f;
                if (ku4Var == w77Var) {
                    sb.append("]");
                } else {
                    while (ku4Var != null && ku4Var != w77Var) {
                        sb.append(String.valueOf(ku4Var));
                        if (ku4Var.Z == w77Var) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            ku4Var = ku4Var.Z;
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public gb(u64 u64Var) {
        this.a = 2;
        this.b = u64Var;
        v35 v35Var = new v35();
        v35Var.X = -1;
        this.c = v35Var;
        bw3 bw3Var = new bw3(u64Var);
        this.d = bw3Var;
        this.e = bw3Var;
        w77 w77Var = bw3Var.W0;
        this.f = w77Var;
        this.g = w77Var;
        this.h = new yx4();
    }

    public gb(tq6 tq6Var, z83 z83Var) {
        this.a = 0;
        this.b = new g1(13);
        this.c = new az4();
        this.d = a5a.k(tq6Var);
        this.e = a5a.k(tq6Var);
        this.h = a5a.e(new va(this, 0));
        this.i = new fi5(Float.NaN);
        a5a.f(new va(this, 1), z09.b0);
        this.j = new fi5(0.0f);
        this.f = a5a.k(null);
        this.g = a5a.k(new c92(kr2.U, new float[0]));
        this.k = new cb(this);
        this.b = z83Var;
    }
}
