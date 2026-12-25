package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z53 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ z53(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        int i2 = this.d;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                return b63.b((String) obj3, (Context) obj2, List.of((w53) obj), i2);
            case 1:
                try {
                    return b63.b((String) obj3, (Context) obj2, (ArrayList) obj, i2);
                } catch (Throwable unused) {
                    return new a63(-3);
                }
            default:
                return new q49((PackageManager) obj2, (cy8) obj, hf3.a(((qe) obj3).a)).a(i2);
        }
    }
}
