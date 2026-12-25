package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fl9 implements yk9 {
    public final ArrayList a;

    public fl9(Context context, tk9 tk9Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(new cm9(context, tk9Var));
    }

    @Override // defpackage.yk9
    public final void a(i58 i58Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((yk9) obj).a(i58Var);
        }
    }
}
