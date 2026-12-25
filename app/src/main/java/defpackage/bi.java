package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bi extends ThreadLocal {
    public final /* synthetic */ int a;

    public /* synthetic */ bi(int i) {
        this.a = i;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    di diVar = new di(choreographer, Handler.createAsync(looperMyLooper));
                    return e69.h(diVar, diVar.f0);
                }
                ev2.r("no Looper on this thread");
                return null;
            case 1:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(n18.a);
                return simpleDateFormat;
            case 2:
                return new Random();
            case 3:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return faa.g();
                }
                if (Looper.myLooper() != null) {
                    return new ii3(new Handler(Looper.myLooper()));
                }
                return null;
            case 4:
                return new PathMeasure();
            case 5:
                return new Path();
            case 6:
                return new Path();
            case 7:
                return new float[4];
            default:
                return 0L;
        }
    }
}
