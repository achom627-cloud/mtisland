package defpackage;

import android.content.ComponentName;
import android.media.session.MediaSessionManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mp4 extends e67 implements n93 {
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ he0 a0;
    public final /* synthetic */ s33 b0;
    public final /* synthetic */ pp4 c0;
    public final /* synthetic */ MediaSessionManager d0;
    public final /* synthetic */ ComponentName e0;
    public final /* synthetic */ j26 f0;
    public final /* synthetic */ np4 g0;
    public final /* synthetic */ j26 h0;
    public final /* synthetic */ ez4 i0;
    public final /* synthetic */ gp4 j0;
    public final /* synthetic */ j26 k0;
    public final /* synthetic */ cv5 l0;
    public final /* synthetic */ j26 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp4(he0 he0Var, s33 s33Var, pp4 pp4Var, MediaSessionManager mediaSessionManager, ComponentName componentName, j26 j26Var, np4 np4Var, j26 j26Var2, ez4 ez4Var, gp4 gp4Var, j26 j26Var3, cv5 cv5Var, j26 j26Var4, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = he0Var;
        this.b0 = s33Var;
        this.c0 = pp4Var;
        this.d0 = mediaSessionManager;
        this.e0 = componentName;
        this.f0 = j26Var;
        this.g0 = np4Var;
        this.h0 = j26Var2;
        this.i0 = ez4Var;
        this.j0 = gp4Var;
        this.k0 = j26Var3;
        this.l0 = cv5Var;
        this.m0 = j26Var4;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((mp4) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        mp4 mp4Var = new mp4(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, rp1Var);
        mp4Var.Z = obj;
        return mp4Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var = (gr1) this.Z;
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            t13 t13VarH = pz9.h(new x72(this.a0, this.b0, new lu0(3, 3, null), 2), 200L);
            pp4 pp4Var = this.c0;
            vo4 vo4Var = new vo4(t13VarH, gr1Var, pp4Var, this.d0, this.e0, 1);
            jp4 jp4Var = new jp4(this.f0, this.g0, pp4Var, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0);
            this.Z = null;
            this.Y = 1;
            Object objA = vo4Var.a(jp4Var, this);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }
}
