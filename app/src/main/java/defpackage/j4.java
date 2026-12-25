package defpackage;

import android.view.ActionMode;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j4 implements jf2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public j4(kf2 kf2Var, c61 c61Var) {
        this.a = 5;
        this.b = c61Var;
    }

    @Override // defpackage.jf2
    public final void a() throws Exception {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                h4 h4Var = ((c4) obj).a;
                if (h4Var == null) {
                    ev2.r("Launcher has not been initialized");
                } else {
                    h4Var.e();
                }
                break;
            case 1:
                de2 de2Var = (de2) obj;
                de2Var.dismiss();
                de2Var.b0.e();
                break;
            case 2:
                nr5 nr5Var = (nr5) obj;
                nr5Var.e();
                nr5Var.setTag(R.id.view_tree_lifecycle_owner, null);
                nr5Var.m0.removeViewImmediate(nr5Var);
                break;
            case 3:
                ph phVar = (ph) obj;
                xw6 xw6Var = phVar.e;
                tq1 tq1Var = xw6Var.h;
                if (tq1Var != null) {
                    tq1Var.h();
                }
                xw6Var.a();
                ActionMode actionMode = phVar.h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                phVar.h = null;
                break;
            case 4:
                ((lz) obj).close();
                break;
            case 5:
                try {
                    ((uu5) ((c61) obj).get()).a.g();
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 6:
                a20 a20Var = (a20) ((b20) obj).c.getValue();
                if (a20Var != null) {
                    a20Var.close();
                }
                break;
            case 7:
                wl0 wl0Var = ((xg7) obj).c;
                if (wl0Var != null) {
                    wl0Var.a(null);
                }
                break;
            case 8:
                ((z83) obj).n(px.W);
                break;
            case 9:
                ((rb7) obj).o();
                break;
            case 10:
                ((i84) obj).d = null;
                break;
            case 11:
                w84 w84Var = (w84) obj;
                j30 j30Var = w84Var.c;
                if (j30Var != null) {
                    j30Var.b = false;
                }
                w84Var.c = null;
                break;
            case 12:
                s84 s84Var = (s84) obj;
                s84Var.f = true;
                s84Var.d = 0;
                s84Var.b.U.remove(s84Var);
                s84 s84Var2 = s84Var.e;
                if (s84Var2 != null) {
                    s84Var2.b();
                }
                s84Var.e = null;
                break;
            case 13:
                ot4 ot4Var = (ot4) obj;
                ot4Var.dismiss();
                ot4Var.c0.e();
                break;
            case 14:
                ((ob5) obj).e();
                break;
            default:
                ((jg6) ((p00) obj)).R(null);
                break;
        }
    }

    public /* synthetic */ j4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
