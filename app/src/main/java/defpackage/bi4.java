package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bi4 extends t54 implements z83 {
    public final /* synthetic */ Rect V;
    public final /* synthetic */ Matrix W;
    public final /* synthetic */ ti4 X;
    public final /* synthetic */ ji4 Y;
    public final /* synthetic */ ui4 Z;
    public final /* synthetic */ Context a0;
    public final /* synthetic */ x83 b0;
    public final /* synthetic */ oy4 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi4(Rect rect, Matrix matrix, ti4 ti4Var, ji4 ji4Var, ui4 ui4Var, Context context, x83 x83Var, oy4 oy4Var) {
        super(1);
        this.V = rect;
        this.W = matrix;
        this.X = ti4Var;
        this.Y = ji4Var;
        this.Z = ui4Var;
        this.a0 = context;
        this.b0 = x83Var;
        this.c0 = oy4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        lj2 lj2Var = (lj2) obj;
        lj2Var.getClass();
        am0 am0VarQ = lj2Var.J().q();
        Rect rect = this.V;
        long jB = e4a.b(rect.width(), rect.height());
        long jA = m6a.a(ln4.i(ht6.e(lj2Var.d())), ln4.i(ht6.b(lj2Var.d())));
        float fA = d59.a(jB, lj2Var.d());
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L);
        int i = pb6.a;
        float fE = ht6.e(jB);
        int i2 = pb6.a;
        int i3 = (int) (jFloatToRawIntBits >> 32);
        int i4 = (int) (jFloatToRawIntBits & 4294967295L);
        long jA2 = m6a.a((int) (Float.intBitsToFloat(i3) * fE), (int) (Float.intBitsToFloat(i4) * ht6.b(jB)));
        long jRound = (((long) Math.round(((lj2Var.getLayoutDirection() == d64.U ? 0.0f : (-1.0f) * 0.0f) + 1.0f) * ((((int) (jA >> 32)) - ((int) (jA2 >> 32))) / 2.0f))) << 32) | (((long) Math.round((1.0f + 0.0f) * ((((int) (jA & 4294967295L)) - ((int) (jA2 & 4294967295L))) / 2.0f))) & 4294967295L);
        Matrix matrix = this.W;
        matrix.reset();
        matrix.preTranslate((int) (jRound >> 32), (int) (jRound & 4294967295L));
        matrix.preScale(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
        ti4 ti4Var = this.X;
        boolean zRemove = ((HashSet) ti4Var.b0.U).remove(wi4.U);
        if (ti4Var.U != null && zRemove) {
            ti4Var.c();
        }
        ti4Var.k0 = k36.U;
        ti4Var.d();
        ti4Var.A0 = hu.U;
        ti4Var.n(this.Y);
        if (ti4Var.a0 != null) {
            ti4Var.a0 = null;
            ti4Var.invalidateSelf();
        }
        oy4 oy4Var = this.c0;
        ui4 ui4Var = (ui4) oy4Var.getValue();
        ui4 ui4Var2 = this.Z;
        if (ui4Var2 != ui4Var) {
            ui4 ui4Var3 = (ui4) oy4Var.getValue();
            if (ui4Var3 != null) {
                ui4Var3.b(ti4Var);
            }
            if (ui4Var2 != null) {
                ui4Var2.a(ti4Var);
            }
            oy4Var.setValue(ui4Var2);
        }
        if (ti4Var.g0) {
            ti4Var.g0 = false;
            jl1 jl1Var = ti4Var.e0;
            if (jl1Var != null) {
                jl1Var.p(false);
            }
        }
        ti4Var.h0 = false;
        ti4Var.i0 = true;
        ti4Var.c0 = false;
        if (true != ti4Var.d0) {
            ti4Var.d0 = true;
            jl1 jl1Var2 = ti4Var.e0;
            if (jl1Var2 != null) {
                jl1Var2.K = true;
            }
            ti4Var.invalidateSelf();
        }
        if (ti4Var.j0) {
            ti4Var.j0 = false;
            ti4Var.invalidateSelf();
        }
        yl4 yl4VarI = ti4Var.i();
        if (ti4Var.b(this.a0) || yl4VarI == null) {
            ti4Var.p(((Number) this.b0.c()).floatValue());
        } else {
            ti4Var.p(yl4VarI.b);
        }
        ti4Var.setBounds(0, 0, rect.width(), rect.height());
        ti4Var.f(zb.a(am0VarQ), matrix);
        return mm7.a;
    }
}
