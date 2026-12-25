package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l6a implements f6a {
    public final ArrayList a;

    public l6a(Context context, c6a c6aVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(new d7a(context, c6aVar));
    }

    @Override // defpackage.f6a
    public final void a(cf cfVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((f6a) obj).a(cfVar);
        }
    }
}
