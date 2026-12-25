package defpackage;

import android.graphics.Rect;
import android.view.autofill.AutofillId;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qb extends rx implements j43 {
    public final ds1 U;
    public final vk6 V;
    public final uc W;
    public final z16 X;
    public final String Y;
    public final Rect Z = new Rect();
    public final AutofillId a0;
    public final mx4 b0;
    public boolean c0;

    public qb(ds1 ds1Var, vk6 vk6Var, uc ucVar, z16 z16Var, String str) {
        this.U = ds1Var;
        this.V = vk6Var;
        this.W = ucVar;
        this.X = z16Var;
        this.Y = str;
        ucVar.setImportantForAutofill(1);
        AutofillId autofillId = ucVar.getAutofillId();
        if (autofillId == null) {
            throw uq1.f("Required value was null.");
        }
        this.a0 = autofillId;
        this.b0 = new mx4();
    }

    @Override // defpackage.j43
    public final void a(b53 b53Var, b53 b53Var2) {
        u64 u64VarH;
        nk6 nk6VarW;
        u64 u64VarH2;
        nk6 nk6VarW2;
        uc ucVar = this.W;
        ds1 ds1Var = this.U;
        if (b53Var != null && (u64VarH2 = x99.h(b53Var)) != null && (nk6VarW2 = u64VarH2.w()) != null && v1a.b(nk6VarW2)) {
            ds1Var.O().notifyViewExited(ucVar, u64VarH2.V);
        }
        if (b53Var2 == null || (u64VarH = x99.h(b53Var2)) == null || (nk6VarW = u64VarH.w()) == null || !v1a.b(nk6VarW)) {
            return;
        }
        int i = u64VarH.V;
        z16 z16Var = this.X;
        u64 u64Var = (u64) z16Var.a.b(i);
        if (u64Var == null || u64Var.a0 == -4) {
            return;
        }
        cf cfVar = z16Var.c;
        int iE = z16Var.e(u64Var);
        long[] jArr = (long[]) cfVar.W;
        long j = jArr[iE];
        long j2 = jArr[iE + 1];
        ds1Var.O().notifyViewEntered(ucVar, i, new Rect((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2));
    }
}
