package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yq6 {
    public final ComponentName a;
    public String c;
    public int b = 1;
    public boolean d = true;

    public yq6(ComponentName componentName) {
        this.a = componentName;
    }

    public static Bundle a(yq6 yq6Var) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("shizuku:user-service-arg-component", yq6Var.a);
        bundle.putBoolean("shizuku:user-service-arg-debuggable", false);
        bundle.putInt("shizuku:user-service-arg-version-code", yq6Var.b);
        bundle.putBoolean("shizuku:user-service-arg-daemon", yq6Var.d);
        bundle.putBoolean("shizuku:user-service-arg-use-32-bit-app-process", false);
        String str = yq6Var.c;
        Objects.requireNonNull(str, "process name suffix must not be null");
        bundle.putString("shizuku:user-service-arg-process-name", str);
        return bundle;
    }
}
