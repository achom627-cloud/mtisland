package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pr6 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;

    public /* synthetic */ pr6(int i, long j) {
        this.U = i;
        this.V = j;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        long j = this.V;
        l96 l96Var = (l96) obj;
        switch (i) {
            case 0:
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("DELETE FROM shortcut WHERE id= ?");
                try {
                    s96VarR0.k(1, j);
                    s96VarR0.m0();
                    return mm7Var;
                } finally {
                    s96VarR0.close();
                }
            case 1:
                l96Var.getClass();
                s96 s96VarR1 = l96Var.r0("DELETE FROM shortcut WHERE card_id= ?");
                try {
                    s96VarR1.k(1, j);
                    s96VarR1.m0();
                    return mm7Var;
                } finally {
                    s96VarR1.close();
                }
            case 2:
                l96Var.getClass();
                s96 s96VarR2 = l96Var.r0("SELECT * FROM unselectedapp WHERE card_id=?");
                try {
                    s96VarR2.k(1, j);
                    int iE = hz9.e(s96VarR2, "id");
                    int iE2 = hz9.e(s96VarR2, "package_name");
                    int iE3 = hz9.e(s96VarR2, "card_id");
                    ArrayList arrayList = new ArrayList();
                    while (s96VarR2.m0()) {
                        arrayList.add(new wn7(s96VarR2.getLong(iE), s96VarR2.getLong(iE3), s96VarR2.t(iE2)));
                    }
                    s96VarR2.close();
                    return arrayList;
                } catch (Throwable th) {
                    s96VarR2.close();
                    throw th;
                }
            case 3:
                l96Var.getClass();
                s96 s96VarR3 = l96Var.r0("DELETE FROM colorcombinationplayer WHERE id = ?");
                try {
                    s96VarR3.k(1, j);
                    s96VarR3.m0();
                    return mm7Var;
                } finally {
                    s96VarR3.close();
                }
            case 4:
                l96Var.getClass();
                s96 s96VarR4 = l96Var.r0("DELETE FROM colorcombination WHERE id = ?");
                try {
                    s96VarR4.k(1, j);
                    s96VarR4.m0();
                    return mm7Var;
                } finally {
                    s96VarR4.close();
                }
            default:
                l96Var.getClass();
                s96 s96VarR5 = l96Var.r0("DELETE FROM colorcombinationonedaynight WHERE id = ?");
                try {
                    s96VarR5.k(1, j);
                    s96VarR5.m0();
                    return mm7Var;
                } finally {
                    s96VarR5.close();
                }
        }
    }
}
