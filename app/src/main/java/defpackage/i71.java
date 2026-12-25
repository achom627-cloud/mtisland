package defpackage;

import android.database.SQLException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i71 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;

    public /* synthetic */ i71(Object obj, boolean z, int i) {
        this.U = i;
        this.W = obj;
        this.V = z;
    }

    @Override // defpackage.x83
    public final Object c() {
        Object value;
        ly4 ly4VarI;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj = this.W;
        boolean z = this.V;
        switch (i) {
            case 0:
                tz6 tz6Var = ((k81) obj).h;
                do {
                    value = tz6Var.getValue();
                    ((Boolean) value).getClass();
                } while (!tz6Var.j(value, Boolean.valueOf(z)));
                return mm7Var;
            case 1:
                mm1 mm1Var = (mm1) obj;
                String str = z ? "reader" : "writer";
                StringBuilder sb = new StringBuilder();
                sb.append("Timed out attempting to acquire a " + str + " connection.");
                sb.append("\n\nWriter pool:\n");
                mm1Var.V.d(sb);
                sb.append("Reader pool:");
                sb.append('\n');
                mm1Var.U.d(sb);
                try {
                    dz9.d(sb.toString(), 5);
                    throw null;
                } catch (SQLException e) {
                    int i2 = mm1Var.a0;
                    if (i2 == 1) {
                        throw e;
                    }
                    if (i2 == 2) {
                        e.printStackTrace();
                    }
                    return mm7Var;
                }
            case 2:
                x83 x83Var = (x83) obj;
                if (z) {
                    x83Var.c();
                }
                return mm7Var;
            case 3:
                jf jfVar = (jf) obj;
                if (z && (ly4VarI = jfVar.i()) != null) {
                    ((dq6) ly4VarI).r(mm7Var);
                }
                return mm7Var;
            case 4:
                vw6 vw6Var = (vw6) obj;
                boolean z2 = !z;
                Iterator it = df1.m0(vw6Var.W).iterator();
                while (it.hasNext()) {
                    vw6Var.put(Long.valueOf(((Number) it.next()).longValue()), Boolean.valueOf(z2));
                }
                return mm7Var;
            case 5:
                ((ob5) obj).f(z);
                return mm7Var;
            default:
                dt7 dt7Var = (dt7) obj;
                if (z) {
                    dt7Var.d();
                }
                return mm7Var;
        }
    }

    public /* synthetic */ i71(boolean z, Object obj, int i) {
        this.U = i;
        this.V = z;
        this.W = obj;
    }
}
