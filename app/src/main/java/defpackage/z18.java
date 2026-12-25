package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z18 {
    public final m28 a;
    public final String b;
    public final Context c;
    public final ro3 d;
    public final r18 e;

    public z18(Context context, m28 m28Var, ro3 ro3Var) {
        this.b = context.getPackageName();
        this.a = m28Var;
        this.d = ro3Var;
        this.c = context;
        m28 m28Var2 = u18.a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                try {
                    if (u18.a(context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures)) {
                        this.e = new r18(context, m28Var, a28.a, new m7a(26));
                        return;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    m28Var2.b("Play Store package is not found.", new Object[0]);
                }
            } else {
                m28Var2.b("Play Store package is disabled.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            m28Var2.b("Play Store package is not found.", new Object[0]);
        }
        Object[] objArr = new Object[0];
        m28Var.getClass();
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", m28.c(m28Var.a, "Phonesky is not installed.", objArr));
        }
        this.e = null;
    }

    public static Bundle a(z18 z18Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", z18Var.b);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 6);
        int i = 0;
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putLong("cloud.prj", 393665979846L);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h28(System.currentTimeMillis()));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h28 h28Var = (h28) obj;
            Bundle bundle2 = new Bundle();
            h28Var.getClass();
            bundle2.putInt("event_type", 3);
            bundle2.putLong("event_timestamp", h28Var.a);
            arrayList2.add(bundle2);
        }
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(arrayList2));
        return bundle;
    }
}
