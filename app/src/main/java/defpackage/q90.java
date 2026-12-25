package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q90 {
    public static final d91 a = new d91(-1, null, null, 0);
    public static final int b = x7a.g(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int c = x7a.g(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
    public static final v2 d = new v2("BUFFERED", 2);
    public static final v2 e = new v2("SHOULD_BUFFER", 2);
    public static final v2 f = new v2("S_RESUMING_BY_RCV", 2);
    public static final v2 g = new v2("RESUMING_BY_EB", 2);
    public static final v2 h = new v2("POISONED", 2);
    public static final v2 i = new v2("DONE_RCV", 2);
    public static final v2 j = new v2("INTERRUPTED_SEND", 2);
    public static final v2 k = new v2("INTERRUPTED_RCV", 2);
    public static final v2 l = new v2("CHANNEL_CLOSED", 2);
    public static final v2 m = new v2("SUSPEND", 2);
    public static final v2 n = new v2("SUSPEND_NO_WAITER", 2);
    public static final v2 o = new v2("FAILED", 2);
    public static final v2 p = new v2("NO_RECEIVE_RESULT", 2);
    public static final v2 q = new v2("CLOSE_HANDLER_CLOSED", 2);
    public static final v2 r = new v2("CLOSE_HANDLER_INVOKED", 2);
    public static final v2 s = new v2("NO_CLOSE_CAUSE", 2);

    public static final boolean a(ul0 ul0Var, Object obj, o93 o93Var) {
        v2 v2VarP = ul0Var.p(obj, o93Var);
        if (v2VarP == null) {
            return false;
        }
        ul0Var.t(v2VarP);
        return true;
    }
}
