package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ut5 implements f95 {
    public final mi0 a;
    public final ox4 b;
    public au5 c;
    public final cu5 d;
    public ba3 e;
    public boolean f = false;

    public ut5(mi0 mi0Var, ox4 ox4Var, cu5 cu5Var) {
        this.a = mi0Var;
        this.b = ox4Var;
        this.d = cu5Var;
        synchronized (this) {
            this.c = (au5) ox4Var.c();
        }
    }

    @Override // defpackage.f95
    public final void a(Object obj) {
        ni0 ni0Var = (ni0) obj;
        ni0 ni0Var2 = ni0.Y;
        int i = 0;
        au5 au5Var = au5.U;
        if (ni0Var == ni0Var2 || ni0Var == ni0.W || ni0Var == ni0.V || ni0Var == ni0.U) {
            b(au5Var);
            if (this.f) {
                this.f = false;
                ba3 ba3Var = this.e;
                if (ba3Var != null) {
                    ba3Var.cancel(false);
                    this.e = null;
                    return;
                }
                return;
            }
            return;
        }
        if ((ni0Var == ni0.Z || ni0Var == ni0.a0 || ni0Var == ni0.X) && !this.f) {
            mi0 mi0Var = this.a;
            b(au5Var);
            ArrayList arrayList = new ArrayList();
            ie0 ie0Var = new ie0();
            ie0Var.c = new j56();
            le0 le0Var = new le0(ie0Var);
            ie0Var.b = le0Var;
            ie0Var.a = uq1.class;
            try {
                tt5 tt5Var = new tt5(ie0Var, mi0Var);
                arrayList.add(tt5Var);
                mi0Var.s(faa.c(), tt5Var);
                ie0Var.a = "waitForCaptureResult";
            } catch (Exception e) {
                le0Var.c(e);
            }
            c61 c61VarI = d89.i(new ba3(le0Var), new st5(this), faa.c());
            st5 st5Var = new st5(this);
            c61 c61VarI2 = d89.i(c61VarI, new o83(st5Var), faa.c());
            this.e = c61VarI2;
            uu4 uu4Var = new uu4(this, arrayList, mi0Var);
            c61VarI2.a(new ca3(i, c61VarI2, uu4Var), faa.c());
            this.f = true;
        }
    }

    public final void b(au5 au5Var) {
        synchronized (this) {
            try {
                if (this.c.equals(au5Var)) {
                    return;
                }
                this.c = au5Var;
                cba.b("StreamStateObserver", "Update Preview stream state to " + au5Var);
                this.b.g(au5Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.f95
    public final void onError(Throwable th) {
        ba3 ba3Var = this.e;
        if (ba3Var != null) {
            ba3Var.cancel(false);
            this.e = null;
        }
        b(au5.U);
    }
}
