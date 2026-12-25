package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wx {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(wx.class, "notCompletedCount$volatile");
    public final eb2[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public wx(eb2[] eb2VarArr) {
        this.a = eb2VarArr;
        this.notCompletedCount$volatile = eb2VarArr.length;
    }
}
