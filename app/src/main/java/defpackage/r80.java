package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r80 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ w80 V;

    public /* synthetic */ r80(w80 w80Var, int i) {
        this.U = i;
        this.V = w80Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        rv2 rv2Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        w80 w80Var = this.V;
        switch (i) {
            case 0:
                rv2Var = rv2.t0;
                break;
            case 1:
                rv2Var = rv2.a0;
                break;
            case 2:
                return new gn7(new r80(w80Var, 16));
            case 3:
                rv2Var = rv2.A0;
                break;
            case 4:
                rv2Var = rv2.B0;
                break;
            case 5:
                rv2Var = rv2.s0;
                break;
            case 6:
                rv2Var = rv2.V;
                break;
            case 7:
                rv2Var = rv2.u0;
                break;
            case 8:
                return new fj4(new r80(w80Var, 10));
            case 9:
                rv2Var = rv2.k0;
                break;
            case 10:
                rv2Var = rv2.X;
                break;
            case 11:
                rv2Var = rv2.Y;
                break;
            case 12:
                rv2Var = rv2.w0;
                break;
            case 13:
                rv2Var = rv2.b0;
                break;
            case 14:
                rv2Var = rv2.d0;
                break;
            case 15:
                rv2Var = rv2.l0;
                break;
            case 16:
                rv2Var = rv2.e0;
                break;
            case 17:
                rv2Var = rv2.z0;
                break;
            case 18:
                return new t20(new r80(w80Var, 17));
            case 19:
                rv2Var = rv2.m0;
                break;
            case 20:
                rv2Var = rv2.c0;
                break;
            case 21:
                rv2Var = rv2.y0;
                break;
            case 22:
                rv2Var = rv2.x0;
                break;
            case 23:
                rv2Var = rv2.i0;
                break;
            case 24:
                rv2Var = rv2.v0;
                break;
            case 25:
                Log.i("TESTING Bluetooth", "blurtooth enabled");
                rv2Var = rv2.p0;
                break;
            case 26:
                rv2Var = rv2.j0;
                break;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return new w20(w80Var.a, new r80(w80Var, 24));
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                Log.i("TESTING Bluetooth", "blurtooth disabled");
                rv2Var = rv2.q0;
                break;
            default:
                rv2Var = rv2.r0;
                break;
        }
        uq1.q(w80Var, rv2Var);
        return mm7Var;
    }
}
