package defpackage;

import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ko4 implements x83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ j26 V;
    public final /* synthetic */ j26 W;
    public final /* synthetic */ j26 X;
    public final /* synthetic */ j26 Y;
    public final /* synthetic */ cv5 Z;
    public final /* synthetic */ oo4 a0;
    public final /* synthetic */ pp4 b0;
    public final /* synthetic */ xo4 c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;

    public /* synthetic */ ko4(oo4 oo4Var, xo4 xo4Var, pp4 pp4Var, ez4 ez4Var, cv5 cv5Var, j26 j26Var, j26 j26Var2, j26 j26Var3, j26 j26Var4, MediaSessionManager mediaSessionManager) {
        this.b0 = pp4Var;
        this.Z = cv5Var;
        this.d0 = ez4Var;
        this.V = j26Var;
        this.W = j26Var2;
        this.X = j26Var3;
        this.Y = j26Var4;
        this.a0 = oo4Var;
        this.c0 = xo4Var;
        this.e0 = mediaSessionManager;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj = this.e0;
        Object obj2 = this.d0;
        switch (i) {
            case 0:
                ez4 ez4Var = (ez4) obj2;
                MediaSessionManager mediaSessionManager = (MediaSessionManager) obj;
                pp4 pp4Var = this.b0;
                if (aa9.d(pp4Var.a)) {
                    j26 j26Var = this.V;
                    j26 j26Var2 = this.W;
                    j26 j26Var3 = this.X;
                    j26 j26Var4 = this.Y;
                    cv5 cv5Var = this.Z;
                    t7a.e(cv5Var, null, null, new lo4(ez4Var, j26Var, j26Var2, j26Var3, j26Var4, cv5Var, this.a0, this.c0, pp4Var, mediaSessionManager, null, 1), 3);
                }
                break;
            default:
                j26 j26Var5 = (j26) obj2;
                co4 co4Var = (co4) obj;
                j26 j26Var6 = this.V;
                t04 t04Var = (t04) j26Var6.U;
                if (t04Var != null) {
                    t04Var.m(null);
                }
                j26 j26Var7 = this.W;
                t04 t04Var2 = (t04) j26Var7.U;
                if (t04Var2 != null) {
                    t04Var2.m(null);
                }
                j26Var6.U = null;
                j26Var7.U = null;
                j26 j26Var8 = this.X;
                List list = (List) j26Var8.U;
                j26 j26Var9 = this.Y;
                MediaController mediaController = (MediaController) j26Var9.U;
                da2 da2Var = af2.a;
                t7a.e(this.Z, yj4.a.Z, null, new tz(mediaController, this.a0, list, this.b0, co4Var, this.c0, null, 2), 2);
                j26Var9.U = null;
                j26Var8.U = kr2.U;
                j26Var5.U = null;
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ko4(j26 j26Var, j26 j26Var2, j26 j26Var3, j26 j26Var4, cv5 cv5Var, j26 j26Var5, oo4 oo4Var, pp4 pp4Var, co4 co4Var, xo4 xo4Var) {
        this.V = j26Var;
        this.W = j26Var2;
        this.X = j26Var3;
        this.Y = j26Var4;
        this.Z = cv5Var;
        this.d0 = j26Var5;
        this.a0 = oo4Var;
        this.b0 = pp4Var;
        this.e0 = co4Var;
        this.c0 = xo4Var;
    }
}
