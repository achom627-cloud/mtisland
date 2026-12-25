package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u87 implements Iterable {
    public final ArrayList U = new ArrayList();
    public final Context V;

    public u87(Context context) {
        this.V = context;
    }

    public final void b(ComponentName componentName) {
        Context context = this.V;
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        try {
            for (Intent intentE = u29.e(context, componentName); intentE != null; intentE = u29.e(context, intentE.getComponent())) {
                arrayList.add(size, intentE);
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    public final void c() {
        ArrayList arrayList = this.U;
        if (arrayList.isEmpty()) {
            ev2.r("No intents added to TaskStackBuilder; cannot startActivities");
            return;
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        this.V.startActivities(intentArr, null);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.U.iterator();
    }
}
