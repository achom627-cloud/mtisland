package defpackage;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w8 implements Runnable {
    public final /* synthetic */ int U;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.U) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 1:
                yx4 yx4Var = uc.D1;
                synchronized (yx4Var) {
                    Object[] objArr = yx4Var.a;
                    int i2 = yx4Var.b;
                    for (int i3 = 0; i3 < i2; i3++) {
                        uc ucVar = (uc) objArr[i3];
                        ucVar.post(new lc(ucVar, 2));
                    }
                }
                return;
            case 2:
            case 3:
            case 4:
            default:
                return;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
