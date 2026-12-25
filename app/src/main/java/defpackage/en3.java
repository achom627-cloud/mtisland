package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class en3 implements gr1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater X;
    public static final pu Y;
    public final cn3 U;
    public mo3 V;
    public k92 W;
    private volatile /* synthetic */ int received = 0;

    static {
        sj7 sj7VarC;
        pb1 pb1VarA = m26.a(Object.class);
        try {
            sj7VarC = m26.c(Object.class);
        } catch (Throwable unused) {
            sj7VarC = null;
        }
        Y = new pu("CustomResponse", new pj7(pb1VarA, false, sj7VarC));
        X = AtomicIntegerFieldUpdater.newUpdater(en3.class, "received");
    }

    public en3(cn3 cn3Var) {
        this.U = cn3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b7, code lost:
    
        if (r8 == r5) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.pj7 r7, defpackage.sp1 r8) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en3.a(pj7, sp1):java.lang.Object");
    }

    public boolean b() {
        return false;
    }

    public final mo3 c() {
        mo3 mo3Var = this.V;
        if (mo3Var != null) {
            return mo3Var;
        }
        oz3.i("request");
        throw null;
    }

    public final k92 d() {
        k92 k92Var = this.W;
        if (k92Var != null) {
            return k92Var;
        }
        oz3.i("response");
        throw null;
    }

    @Override // defpackage.gr1
    public final xq1 g() {
        return d().g();
    }

    public final wl1 getAttributes() {
        return c().getAttributes();
    }

    public final String toString() {
        return "HttpClientCall[" + c().T() + ", " + d().c() + ']';
    }
}
