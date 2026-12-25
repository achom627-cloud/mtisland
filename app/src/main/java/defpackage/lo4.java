package defpackage;

import android.media.session.MediaSessionManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lo4 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ ez4 a0;
    public final /* synthetic */ j26 b0;
    public final /* synthetic */ j26 c0;
    public final /* synthetic */ j26 d0;
    public final /* synthetic */ j26 e0;
    public final /* synthetic */ cv5 f0;
    public final /* synthetic */ oo4 g0;
    public final /* synthetic */ xo4 h0;
    public final /* synthetic */ pp4 i0;
    public final /* synthetic */ MediaSessionManager j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lo4(ez4 ez4Var, j26 j26Var, j26 j26Var2, j26 j26Var3, j26 j26Var4, cv5 cv5Var, oo4 oo4Var, xo4 xo4Var, pp4 pp4Var, MediaSessionManager mediaSessionManager, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = ez4Var;
        this.b0 = j26Var;
        this.c0 = j26Var2;
        this.d0 = j26Var3;
        this.e0 = j26Var4;
        this.f0 = cv5Var;
        this.g0 = oo4Var;
        this.h0 = xo4Var;
        this.i0 = pp4Var;
        this.j0 = mediaSessionManager;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((lo4) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new lo4(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, rp1Var, 0);
            default:
                return new lo4(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        ez4 ez4Var;
        j26 j26Var;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                xo4 xo4Var = this.h0;
                oo4 oo4Var = this.g0;
                j26 j26Var2 = this.e0;
                j26 j26Var3 = this.d0;
                j26 j26Var4 = this.c0;
                j26 j26Var5 = this.b0;
                ez4 ez4Var2 = this.a0;
                if (i2 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    ez4Var = ez4Var2;
                    if (cp4.z(ez4Var, j26Var5, j26Var4, j26Var3, j26Var2, this.f0, oo4Var, xo4Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    ((c91) obj).getClass();
                    ez4Var = ez4Var2;
                }
                ez4 ez4Var3 = ez4Var;
                cp4.A(oo4Var, xo4Var, this.i0, ez4Var3, this.f0, j26Var5, j26Var4, j26Var3, j26Var2, this.j0);
                return mm7Var;
            default:
                int i3 = this.Z;
                xo4 xo4Var2 = this.h0;
                oo4 oo4Var2 = this.g0;
                j26 j26Var6 = this.e0;
                j26 j26Var7 = this.d0;
                j26 j26Var8 = this.c0;
                j26 j26Var9 = this.b0;
                ez4 ez4Var4 = this.a0;
                if (i3 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    j26Var = j26Var7;
                    if (cp4.z(ez4Var4, j26Var9, j26Var8, j26Var, j26Var6, this.f0, oo4Var2, xo4Var2, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    ((c91) obj).getClass();
                    j26Var = j26Var7;
                }
                cp4.A(oo4Var2, xo4Var2, this.i0, ez4Var4, this.f0, j26Var9, j26Var8, j26Var, j26Var6, this.j0);
                return mm7Var;
        }
    }
}
