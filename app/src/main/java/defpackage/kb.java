package defpackage;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kb extends xl5 {
    public Context b;
    public final ArrayList c;

    public kb() {
        int i = 0;
        List listW = bt.w(new zw6[]{Build.VERSION.SDK_INT >= 37 ? new lb(1) : null, new lb(i), new jb2(fh.e), new jb2(fn1.a), new jb2(j70.a)});
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listW;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            if (((zw6) obj).d()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }
}
