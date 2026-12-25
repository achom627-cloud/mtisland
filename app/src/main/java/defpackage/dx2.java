package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 dx2[], still in use, count: 1, list:
  (r0v1 dx2[]) from 0x07bd: CONSTRUCTOR (r0v1 dx2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:1982) call: ft2.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dx2 {
    GREEN(hw4.c(4278211116L), hw4.c(4278211116L), hw4.c(4290703291L), hw4.c(4286634632L)),
    BLUE(hw4.c(4278215287L), hw4.c(4278215287L), hw4.c(4289523199L), hw4.c(4284536307L)),
    PURPLE(hw4.c(4283836836L), hw4.c(4283836836L), hw4.c(4293318399L), hw4.c(4292395007L)),
    PINK(hw4.c(4288485479L), hw4.c(4288485479L), hw4.c(4294957295L), hw4.c(4294946532L)),
    RED(hw4.c(4287240726L), hw4.c(4287240726L), hw4.c(4294957526L), hw4.c(4294948011L)),
    ORANGE(hw4.c(4287252992L), hw4.c(4287252992L), hw4.c(4294958274L), hw4.c(4294948733L)),
    YELLOW(hw4.c(4285550592L), hw4.c(4285550592L), hw4.c(4294960522L), hw4.c(4294953256L)),
    GREY(hw4.c(4282730310L), hw4.c(4282730310L), hw4.c(4292994017L), hw4.c(4291086277L)),
    TEAL(hw4.c(4278217322L), hw4.c(4278217322L), hw4.c(4288672232L), hw4.c(4283815884L)),
    MINT(hw4.c(4278217551L), hw4.c(4278217551L), hw4.c(4289196240L), hw4.c(4285585585L)),
    /* JADX INFO: Fake field, exist only in values array */
    LIME(hw4.c(4282541568L), hw4.c(4282541568L), hw4.c(4292146597L), hw4.c(4290241898L)),
    INDIGO(hw4.c(4282334619L), hw4.c(4282334619L), hw4.c(4292466687L), hw4.c(4290360831L)),
    LAVENDER(hw4.c(4285022860L), hw4.c(4285022860L), hw4.c(4293646591L), hw4.c(4292063231L)),
    CORAL(hw4.c(4287249199L), hw4.c(4287249199L), hw4.c(4294957264L), hw4.c(4294945173L)),
    /* JADX INFO: Fake field, exist only in values array */
    PEACH(hw4.c(4287252224L), hw4.c(4287252224L), hw4.c(4294958792L), hw4.c(4294948735L)),
    /* JADX INFO: Fake field, exist only in values array */
    BROWN(hw4.c(4284432432L), hw4.c(4284432432L), hw4.c(4293843144L), hw4.c(4291996298L)),
    SLATE(hw4.c(4282468685L), hw4.c(4282468685L), hw4.c(4292732136L), hw4.c(4290365390L)),
    CYAN(hw4.c(4278216820L), hw4.c(4278216820L), hw4.c(4289981426L), hw4.c(4285388000L)),
    /* JADX INFO: Fake field, exist only in values array */
    NAVY(hw4.c(4281354872L), hw4.c(4281354872L), hw4.c(4292403967L), hw4.c(4290037488L)),
    RASPBERRY(hw4.c(4288092749L), hw4.c(4288092749L), hw4.c(4294957283L), hw4.c(4294945732L)),
    BURGUNDY(hw4.c(4286197829L), hw4.c(4286197829L), hw4.c(4294695393L), hw4.c(4293438140L)),
    /* JADX INFO: Fake field, exist only in values array */
    PLUM(hw4.c(4285546591L), hw4.c(4285546591L), hw4.c(4294171369L), hw4.c(4292391371L)),
    GOLD(hw4.c(4285028096L), hw4.c(4285028096L), hw4.c(4294239905L), hw4.c(4292790616L)),
    /* JADX INFO: Fake field, exist only in values array */
    OLIVE(hw4.c(4283654144L), hw4.c(4283654144L), hw4.c(4293127596L), hw4.c(4291156088L)),
    /* JADX INFO: Fake field, exist only in values array */
    FOREST(hw4.c(4281425469L), hw4.c(4281425469L), hw4.c(4291685326L), hw4.c(4288467103L)),
    /* JADX INFO: Fake field, exist only in values array */
    SAGE(hw4.c(4282933837L), hw4.c(4282933837L), hw4.c(4292405463L), hw4.c(4289712302L)),
    TERRACOTTA(hw4.c(4286596399L), hw4.c(4286596399L), hw4.c(4294957513L), hw4.c(4293898129L)),
    SAND(hw4.c(4284963388L), hw4.c(4284963388L), hw4.c(4294108093L), hw4.c(4292330124L)),
    /* JADX INFO: Fake field, exist only in values array */
    TAUPE(hw4.c(4284634703L), hw4.c(4284634703L), hw4.c(4293517016L), hw4.c(4291673267L)),
    STEEL(hw4.c(4282538598L), hw4.c(4282538598L), hw4.c(4292404715L), hw4.c(4289842134L)),
    /* JADX INFO: Fake field, exist only in values array */
    DENIM(hw4.c(4281752184L), hw4.c(4281752184L), hw4.c(4292339186L), hw4.c(4289711072L)),
    MAUVE(hw4.c(4285943911L), hw4.c(4285943911L), hw4.c(4293975271L), hw4.c(4292261576L)),
    SKY(hw4.c(4280835442L), hw4.c(4280835442L), hw4.c(4292210426L), hw4.c(4289320424L)),
    /* JADX INFO: Fake field, exist only in values array */
    ICE(hw4.c(4282015592L), hw4.c(4282015592L), hw4.c(4292735218L), hw4.c(4290173663L)),
    PERIWINKLE(hw4.c(4283258773L), hw4.c(4283258773L), hw4.c(4292862719L), hw4.c(4290495743L)),
    VIOLET(hw4.c(4284826011L), hw4.c(4284826011L), hw4.c(4293516543L), hw4.c(4291671285L)),
    /* JADX INFO: Fake field, exist only in values array */
    LILAC(hw4.c(4285682047L), hw4.c(4285682047L), hw4.c(4293975541L), hw4.c(4292327647L)),
    /* JADX INFO: Fake field, exist only in values array */
    ROSE(hw4.c(4287317337L), hw4.c(4287317337L), hw4.c(4294957537L), hw4.c(4293505728L)),
    /* JADX INFO: Fake field, exist only in values array */
    BLUSH(hw4.c(4286796122L), hw4.c(4286796122L), hw4.c(4294500066L), hw4.c(4292983745L)),
    /* JADX INFO: Fake field, exist only in values array */
    APRICOT(hw4.c(4286664736L), hw4.c(4286664736L), hw4.c(4294959041L), hw4.c(4293837198L)),
    AMBER(hw4.c(4285682944L), hw4.c(4285682944L), hw4.c(4294960035L), hw4.c(4293509996L)),
    PISTACHIO(hw4.c(4283261997L), hw4.c(4283261997L), hw4.c(4292865477L), hw4.c(4290696602L)),
    /* JADX INFO: Fake field, exist only in values array */
    SEAFOAM(hw4.c(4281689177L), hw4.c(4281689177L), hw4.c(4292013285L), hw4.c(4289123014L)),
    AQUA(hw4.c(4280509291L), hw4.c(4280509291L), hw4.c(4291685872L), hw4.c(4288665051L)),
    /* JADX INFO: Fake field, exist only in values array */
    SMOKE(hw4.c(4283522144L), hw4.c(4283522144L), hw4.c(4292995049L), hw4.c(4290956753L)),
    /* JADX INFO: Fake field, exist only in values array */
    STONE(hw4.c(4284439378L), hw4.c(4284439378L), hw4.c(4293452761L), hw4.c(4291675575L));

    public static final /* synthetic */ ft2 B0;
    public final long U;
    public final long V;
    public final long W;
    public final long X;

    static {
        B0 = new ft2(dx2VarArr);
    }

    public dx2(long j, long j2, long j3, long j4) {
        super(str, i);
        this.U = j;
        this.V = j2;
        this.W = j3;
        this.X = j4;
    }

    public static dx2 valueOf(String str) {
        return (dx2) Enum.valueOf(dx2.class, str);
    }

    public static dx2[] values() {
        return (dx2[]) A0.clone();
    }

    public final long a(boolean z) {
        return z ? this.X : this.W;
    }

    public final long b(boolean z, boolean z2) {
        if (z) {
            return z2 ? this.X : this.W;
        }
        return z2 ? this.V : this.U;
    }

    public final long c(boolean z) {
        return z ? this.V : this.U;
    }
}
