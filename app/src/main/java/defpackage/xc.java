package defpackage;

import android.content.ClipDescription;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xc extends i36 {
    public final /* synthetic */ bd Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc(bd bdVar) {
        super(3);
        this.Z = bdVar;
    }

    @Override // defpackage.i36
    public final void D(int i, i2 i2Var, String str, Bundle bundle) {
        this.Z.e(i, i2Var, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0216  */
    /* JADX WARN: Code duplicated, block: B:107:0x0219 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x021b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0230  */
    /* JADX WARN: Code duplicated, block: B:114:0x023a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0249  */
    /* JADX WARN: Code duplicated, block: B:119:0x0265  */
    /* JADX WARN: Code duplicated, block: B:121:0x026e  */
    /* JADX WARN: Code duplicated, block: B:123:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:124:0x02be  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x02e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:141:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:143:0x0301  */
    /* JADX WARN: Code duplicated, block: B:145:0x0305  */
    /* JADX WARN: Code duplicated, block: B:146:0x0307  */
    /* JADX WARN: Code duplicated, block: B:148:0x030a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x030e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x0310  */
    /* JADX WARN: Code duplicated, block: B:152:0x0312 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0314  */
    /* JADX WARN: Code duplicated, block: B:154:0x0316  */
    /* JADX WARN: Code duplicated, block: B:157:0x0321  */
    /* JADX WARN: Code duplicated, block: B:159:0x0327  */
    /* JADX WARN: Code duplicated, block: B:162:0x0333  */
    /* JADX WARN: Code duplicated, block: B:164:0x033d  */
    /* JADX WARN: Code duplicated, block: B:167:0x034e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0381  */
    /* JADX WARN: Code duplicated, block: B:173:0x038c  */
    /* JADX WARN: Code duplicated, block: B:175:0x039c  */
    /* JADX WARN: Code duplicated, block: B:177:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:181:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:184:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:186:0x03d4 A[LOOP:3: B:183:0x03c0->B:186:0x03d4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:191:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:193:0x0401  */
    /* JADX WARN: Code duplicated, block: B:195:0x040e  */
    /* JADX WARN: Code duplicated, block: B:199:0x041f  */
    /* JADX WARN: Code duplicated, block: B:202:0x0427  */
    /* JADX WARN: Code duplicated, block: B:204:0x043f  */
    /* JADX WARN: Code duplicated, block: B:208:0x0459  */
    /* JADX WARN: Code duplicated, block: B:210:0x0469  */
    /* JADX WARN: Code duplicated, block: B:212:0x0476  */
    /* JADX WARN: Code duplicated, block: B:218:0x048e  */
    /* JADX WARN: Code duplicated, block: B:220:0x049c  */
    /* JADX WARN: Code duplicated, block: B:222:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:224:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:226:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:228:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:230:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:233:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:236:0x0511  */
    /* JADX WARN: Code duplicated, block: B:238:0x051b  */
    /* JADX WARN: Code duplicated, block: B:242:0x053a  */
    /* JADX WARN: Code duplicated, block: B:245:0x0540  */
    /* JADX WARN: Code duplicated, block: B:247:0x0544  */
    /* JADX WARN: Code duplicated, block: B:248:0x0549  */
    /* JADX WARN: Code duplicated, block: B:250:0x054d  */
    /* JADX WARN: Code duplicated, block: B:253:0x0559  */
    /* JADX WARN: Code duplicated, block: B:256:0x055f  */
    /* JADX WARN: Code duplicated, block: B:258:0x0565  */
    /* JADX WARN: Code duplicated, block: B:259:0x0569  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:261:0x0570  */
    /* JADX WARN: Code duplicated, block: B:264:0x057a  */
    /* JADX WARN: Code duplicated, block: B:267:0x0582  */
    /* JADX WARN: Code duplicated, block: B:269:0x058c  */
    /* JADX WARN: Code duplicated, block: B:271:0x0596  */
    /* JADX WARN: Code duplicated, block: B:272:0x059d  */
    /* JADX WARN: Code duplicated, block: B:276:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:278:0x05af  */
    /* JADX WARN: Code duplicated, block: B:27:0x0089  */
    /* JADX WARN: Code duplicated, block: B:281:0x05c6 A[LOOP:8: B:277:0x05ad->B:281:0x05c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:284:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:287:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:290:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:293:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:295:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:296:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:299:0x0628  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    /* JADX WARN: Code duplicated, block: B:300:0x062d  */
    /* JADX WARN: Code duplicated, block: B:303:0x0647  */
    /* JADX WARN: Code duplicated, block: B:305:0x065a  */
    /* JADX WARN: Code duplicated, block: B:307:0x0664  */
    /* JADX WARN: Code duplicated, block: B:308:0x066b  */
    /* JADX WARN: Code duplicated, block: B:311:0x067c  */
    /* JADX WARN: Code duplicated, block: B:312:0x0684  */
    /* JADX WARN: Code duplicated, block: B:315:0x068f  */
    /* JADX WARN: Code duplicated, block: B:316:0x0694  */
    /* JADX WARN: Code duplicated, block: B:319:0x069f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:322:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:325:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:328:0x06c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:335:0x06d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:339:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:342:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:346:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:349:0x0707  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:351:0x0711  */
    /* JADX WARN: Code duplicated, block: B:354:0x0727  */
    /* JADX WARN: Code duplicated, block: B:357:0x0739  */
    /* JADX WARN: Code duplicated, block: B:359:0x0743  */
    /* JADX WARN: Code duplicated, block: B:362:0x0759  */
    /* JADX WARN: Code duplicated, block: B:365:0x0770  */
    /* JADX WARN: Code duplicated, block: B:368:0x0786  */
    /* JADX WARN: Code duplicated, block: B:372:0x079c  */
    /* JADX WARN: Code duplicated, block: B:373:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:375:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:378:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:383:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:384:0x07db  */
    /* JADX WARN: Code duplicated, block: B:387:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:389:0x0804  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:398:0x0825  */
    /* JADX WARN: Code duplicated, block: B:400:0x082b  */
    /* JADX WARN: Code duplicated, block: B:408:0x0844  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:410:0x084a  */
    /* JADX WARN: Code duplicated, block: B:412:0x0854  */
    /* JADX WARN: Code duplicated, block: B:414:0x085d  */
    /* JADX WARN: Code duplicated, block: B:417:0x0861  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:420:0x087a  */
    /* JADX WARN: Code duplicated, block: B:428:0x0896  */
    /* JADX WARN: Code duplicated, block: B:431:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:434:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:436:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:437:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:440:0x08df  */
    /* JADX WARN: Code duplicated, block: B:443:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:447:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:450:0x0904  */
    /* JADX WARN: Code duplicated, block: B:453:0x0921  */
    /* JADX WARN: Code duplicated, block: B:456:0x0926  */
    /* JADX WARN: Code duplicated, block: B:459:0x0931  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:461:0x093d  */
    /* JADX WARN: Code duplicated, block: B:464:0x0943  */
    /* JADX WARN: Code duplicated, block: B:467:0x095e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:470:0x0964  */
    /* JADX WARN: Code duplicated, block: B:471:0x0971  */
    /* JADX WARN: Code duplicated, block: B:473:0x0984  */
    /* JADX WARN: Code duplicated, block: B:475:0x0988  */
    /* JADX WARN: Code duplicated, block: B:477:0x0994  */
    /* JADX WARN: Code duplicated, block: B:479:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:483:0x09b4  */
    /* JADX WARN: Code duplicated, block: B:485:0x09ba  */
    /* JADX WARN: Code duplicated, block: B:486:0x09bc  */
    /* JADX WARN: Code duplicated, block: B:488:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:490:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:494:0x09ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:497:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:499:0x0a03  */
    /* JADX WARN: Code duplicated, block: B:501:0x0a11  */
    /* JADX WARN: Code duplicated, block: B:504:0x0a16  */
    /* JADX WARN: Code duplicated, block: B:507:0x0a2b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:510:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:512:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:514:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:515:0x0a4b  */
    /* JADX WARN: Code duplicated, block: B:517:0x0a51  */
    /* JADX WARN: Code duplicated, block: B:520:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:522:0x0a62  */
    /* JADX WARN: Code duplicated, block: B:523:0x0a65  */
    /* JADX WARN: Code duplicated, block: B:527:0x0a78 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:549:0x0adf  */
    /* JADX WARN: Code duplicated, block: B:54:0x0112  */
    /* JADX WARN: Code duplicated, block: B:552:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:554:0x0b06  */
    /* JADX WARN: Code duplicated, block: B:557:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:560:0x0b3a  */
    /* JADX WARN: Code duplicated, block: B:563:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:565:0x0b68  */
    /* JADX WARN: Code duplicated, block: B:567:0x0b78  */
    /* JADX WARN: Code duplicated, block: B:571:0x0b86  */
    /* JADX WARN: Code duplicated, block: B:573:0x0b89  */
    /* JADX WARN: Code duplicated, block: B:575:0x0b9b A[LOOP:10: B:574:0x0b99->B:575:0x0b9b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:578:0x0bb0  */
    /* JADX WARN: Code duplicated, block: B:57:0x011f  */
    /* JADX WARN: Code duplicated, block: B:580:0x0bc5  */
    /* JADX WARN: Code duplicated, block: B:582:0x0bcf  */
    /* JADX WARN: Code duplicated, block: B:585:0x0c0c  */
    /* JADX WARN: Code duplicated, block: B:589:0x0c1f A[LOOP:12: B:588:0x0c1d->B:589:0x0c1f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:590:0x0c46  */
    /* JADX WARN: Code duplicated, block: B:592:0x0c4d A[LOOP:13: B:591:0x0c4b->B:592:0x0c4d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:594:0x0c7d  */
    /* JADX WARN: Code duplicated, block: B:598:0x0c99  */
    /* JADX WARN: Code duplicated, block: B:600:0x0ca3  */
    /* JADX WARN: Code duplicated, block: B:601:0x0ca9  */
    /* JADX WARN: Code duplicated, block: B:603:0x0cb6  */
    /* JADX WARN: Code duplicated, block: B:606:0x0cc3  */
    /* JADX WARN: Code duplicated, block: B:60:0x012c  */
    /* JADX WARN: Code duplicated, block: B:611:0x0ce3  */
    /* JADX WARN: Code duplicated, block: B:622:0x0cf8  */
    /* JADX WARN: Code duplicated, block: B:626:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x035a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x03b7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x03e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x041c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:643:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x0484 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x05cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x05bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x0840 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:656:0x083b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x013c  */
    /* JADX WARN: Code duplicated, block: B:661:0x0bf3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:0x09ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x014c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0155  */
    /* JADX WARN: Code duplicated, block: B:72:0x0164  */
    /* JADX WARN: Code duplicated, block: B:74:0x0167  */
    /* JADX WARN: Code duplicated, block: B:75:0x0176  */
    /* JADX WARN: Code duplicated, block: B:77:0x017d  */
    /* JADX WARN: Code duplicated, block: B:7:0x002c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0187  */
    /* JADX WARN: Code duplicated, block: B:82:0x018b  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:90:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fb  */
    /* JADX WARN: Instruction removed from duplicated block: B:622:0x0cf8, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r2v92, types: [kr2] */
    /* JADX WARN: Type inference failed for: r2v93, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v94, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v35, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v36, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v128 */
    /* JADX WARN: Type inference failed for: r4v129 */
    /* JADX WARN: Type inference failed for: r4v130 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r4v36, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r4v47, types: [u64] */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49, types: [u64] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r7v21, types: [bd] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v58, types: [bd] */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v63 */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r9v105 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35, types: [java.lang.String] */
    @Override // defpackage.i36
    public final i2 H(int i) {
        ?? Obtain;
        i2 i2Var;
        int i2;
        Bundle extras;
        i2 i2Var2;
        int i3;
        sk6 sk6VarL;
        ?? ValueOf;
        int iIntValue;
        kx4 kx4Var;
        jx4 jx4Var;
        hy6 hy6Var;
        Resources resources;
        nk6 nk6Var;
        hy4 hy4Var;
        Object objG;
        y76 y76Var;
        kx4 kx4Var2;
        hy6 hy6Var2;
        boolean zJ;
        List listI;
        int size;
        boolean z;
        int i4;
        int i5;
        int i6;
        AccessibilityNodeInfo accessibilityNodeInfo;
        nm nmVarE;
        bd bdVar;
        sk6 sk6Var;
        hy4 hy4Var2;
        jx4 jx4Var2;
        y76 y76Var2;
        nk6 nk6Var2;
        ?? r0;
        ?? r6;
        yk6 yk6Var;
        hy4 hy4Var3;
        sk6 sk6Var2;
        Object objG2;
        bg7 bg7Var;
        Object objG3;
        Boolean bool;
        y76 y76Var3;
        int i7;
        nk6 nk6Var3;
        List list;
        ?? r3;
        String str;
        int i8;
        Boolean bool2;
        Integer num;
        int iIntValue2;
        yk6 yk6Var2;
        bd bdVar2;
        boolean z2;
        ?? r7;
        sk6 sk6VarL2;
        boolean z3;
        l1 l1Var;
        i2 i2Var3;
        l1 l1Var2;
        l1 l1Var3;
        String strO;
        ArrayList arrayList;
        CharSequence charSequenceE;
        bw5 bw5Var;
        Object objG4;
        ve1 ve1Var;
        ArrayList arrayList2;
        Object objG5;
        boolean zA;
        int size2;
        int size3;
        List listI2;
        int size4;
        int i9;
        sk6 sk6Var3;
        le6 le6Var;
        le6 le6Var2;
        boolean z4;
        int iD;
        ?? r4;
        uc ucVar;
        int iD2;
        String str2;
        i2 i2Var4;
        ri riVarC;
        ri riVarC2;
        l1 l1Var4;
        l1 l1Var5;
        l1 l1Var6;
        nk6 nk6VarN;
        yk6 yk6Var3;
        List list2;
        int size5;
        kx4 kx4Var3;
        int i10;
        hy6 hy6Var3;
        ux4 ux4VarA;
        hy6 hy6Var4;
        int size6;
        int i11;
        ux4 ux4Var;
        kx4 kx4Var4;
        int[] iArr;
        int i12;
        int i13;
        ArrayList arrayList3;
        int size7;
        int i14;
        int size8;
        int i15;
        us1 us1Var;
        String strA;
        int iD3;
        Object objG6;
        boolean zU;
        d64 d64Var;
        u64 u64Var;
        e2 e2Var;
        e2 e2Var2;
        Object objG7;
        Object objG8;
        l1 l1Var7;
        be1 be1Var;
        float f;
        yk6 yk6Var4;
        float f2;
        float f3;
        float fFloatValue;
        float fFloatValue2;
        l1 l1Var8;
        ?? r9;
        List list3;
        ?? U;
        nk6 nk6VarW;
        boolean zD;
        Object objG9;
        nk6 nk6VarW2;
        l1 l1Var9;
        l1 l1Var10;
        l1 l1Var11;
        l1 l1Var12;
        ClipDescription primaryClipDescription;
        boolean zHasMimeType;
        boolean z5;
        boolean z6;
        int iD4;
        sk6 sk6VarL3;
        boolean zBooleanValue;
        nk6 nk6Var4;
        hy4 hy4Var4;
        yk6 yk6Var5;
        boolean zBooleanValue2;
        Object objG10;
        dc2 density;
        uu4 uu4Var;
        SpannableString spannableString;
        List list4;
        ArrayList arrayList4;
        SpannableString spannableString2;
        ?? arrayList5;
        ?? arrayList6;
        int size9;
        int i16;
        ?? arrayList7;
        int size10;
        int i17;
        int size11;
        int i18;
        mm mmVar;
        int i19;
        Object obj;
        int i20;
        ld4 ld4Var;
        WeakHashMap weakHashMap;
        Object ak1Var;
        mm mmVar2;
        kd4 kd4Var;
        WeakHashMap weakHashMap2;
        Object uRLSpan;
        int size12;
        int i21;
        mm mmVar3;
        oo7 oo7Var;
        WeakHashMap weakHashMap3;
        Object uRLSpan2;
        int size13;
        int i22;
        mm mmVar4;
        ts7 ts7Var;
        int i23;
        int i24;
        int size14;
        int i25;
        mm mmVar5;
        int size15;
        int i26;
        int i27;
        int i28;
        long jA;
        n63 n63Var;
        j63 j63Var;
        dc7 dc7Var;
        long j;
        ga7 ga7Var;
        cc7 cc7Var;
        cc7 mg1Var;
        SpannableString spannableString3;
        n63 n63Var2;
        int i29;
        boolean z7;
        boolean z8;
        int i30;
        int i31;
        int i32;
        sk6 sk6Var4;
        jx3 jx3VarN;
        int i33;
        ri riVar;
        uk6 uk6Var;
        boolean zD2;
        sk6 sk6Var5;
        int i34;
        int i35;
        String strD;
        Object parentForAccessibility;
        ?? r8;
        ?? r10;
        bd bdVar3 = this.Z;
        AccessibilityManager accessibilityManager = bdVar3.a0;
        uc ucVar2 = bdVar3.X;
        if (ucVar2.getComposeViewContext().d().i().h == sb4.U) {
            if (accessibilityManager.isEnabled()) {
                i2Var4 = null;
            } else {
                i2Var4 = new i2(AccessibilityNodeInfo.obtain());
            }
            r10 = bdVar3;
            i8 = i;
        } else {
            uk6 uk6Var2 = (uk6) bdVar3.n().b(i);
            if (uk6Var2 == null) {
                if (accessibilityManager.isEnabled()) {
                    i2Var4 = null;
                } else {
                    i2Var4 = new i2(AccessibilityNodeInfo.obtain());
                }
                r10 = bdVar3;
                i8 = i;
            } else {
                sk6 sk6Var6 = uk6Var2.a;
                nk6 nk6VarK = sk6Var6.k();
                u64 u64Var2 = sk6Var6.c;
                Object objG11 = nk6VarK.U.g(wk6.o);
                if (objG11 == null) {
                    objG11 = null;
                }
                boolean zD3 = oz3.d(objG11, Boolean.TRUE);
                if (!zD3) {
                    Obtain = AccessibilityNodeInfo.obtain();
                    i2Var = new i2(Obtain);
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 34) {
                        w1.l(Obtain, zD3);
                    } else {
                        extras = Obtain.getExtras();
                        if (extras != null) {
                            i2Var2 = null;
                            int i36 = extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-65);
                            if (zD3) {
                                i3 = 64;
                            } else {
                                i3 = 0;
                            }
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i36 | i3);
                        }
                        if (i == -1) {
                            parentForAccessibility = ucVar2.getParentForAccessibility();
                            if (parentForAccessibility instanceof View) {
                                r8 = (View) parentForAccessibility;
                            } else {
                                r8 = i2Var2;
                            }
                            i2Var.b = -1;
                            Obtain.setParent(r8);
                        } else {
                            sk6VarL = sk6Var6.l();
                            if (sk6VarL != null) {
                                ValueOf = Integer.valueOf(sk6VarL.f);
                            } else {
                                ValueOf = i2Var2;
                            }
                            if (ValueOf != 0) {
                                vv3.c("semanticsNode " + i + " has null parent");
                                ev2.q();
                                return null;
                            }
                            iIntValue = ValueOf.intValue();
                            if (iIntValue == ucVar2.getSemanticsOwner().a().f) {
                                iIntValue = -1;
                            }
                            i2Var.b = iIntValue;
                            Obtain.setParent(ucVar2, iIntValue);
                        }
                        i2Var.c = i;
                        Obtain.setSource(ucVar2, i);
                        Obtain.setBoundsInScreen(bdVar3.f(uk6Var2));
                        kx4Var = bd.H0;
                        jx4Var = bdVar3.D0;
                        hy6Var = bdVar3.m0;
                        resources = ucVar2.getContext().getResources();
                        i2Var.f("android.view.View");
                        nk6Var = sk6Var6.d;
                        hy4Var = nk6Var.U;
                        if (hy4Var.c(wk6.G)) {
                            i2Var.f("android.widget.EditText");
                        }
                        if (hy4Var.c(wk6.C)) {
                            i2Var.f("android.widget.TextView");
                        }
                        objG = hy4Var.g(wk6.z);
                        if (objG == null) {
                            objG = i2Var2;
                        }
                        y76Var = (y76) objG;
                        if (y76Var != null) {
                            i34 = y76Var.a;
                            if (sk6Var6.o()) {
                                hy6Var2 = hy6Var;
                                i35 = 4;
                                kx4Var2 = kx4Var;
                                if (sk6Var6.i((4 & 1) != 0 ? !sk6Var6.b : false, (4 & 2) == 0).isEmpty()) {
                                }
                            } else {
                                hy6Var2 = hy6Var;
                                i35 = 4;
                                kx4Var2 = kx4Var;
                            }
                            if (i34 == i35) {
                                Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                            } else if (i34 == 2) {
                                Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                            } else {
                                strD = r1a.d(i34);
                                if (i34 == 5 || c2a.g(sk6Var6) || nk6Var.W) {
                                    i2Var.f(strD);
                                }
                            }
                        } else {
                            kx4Var2 = kx4Var;
                            hy6Var2 = hy6Var;
                        }
                        Obtain.setPackageName(ucVar2.getContext().getPackageName());
                        Obtain.setImportantForAccessibility(wr9.h(sk6Var6));
                        if (i2 >= 34) {
                            zJ = w1.j(accessibilityManager);
                        } else {
                            zJ = true;
                        }
                        listI = sk6Var6.i((4 & 1) != 0 ? !sk6Var6.b : false, (4 & 2) == 0);
                        size = listI.size();
                        z = zJ;
                        i4 = 0;
                        i5 = 0;
                        while (i5 < size) {
                            List list5 = listI;
                            sk6Var4 = (sk6) listI.get(i5);
                            int i37 = size;
                            jx3VarN = bdVar3.n();
                            int i38 = i5;
                            i33 = sk6Var4.f;
                            if (jx3VarN.a(i33)) {
                                riVar = ucVar2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(sk6Var4.c);
                                if (i33 != -1) {
                                    if (riVar != null) {
                                        Obtain.addChild(riVar);
                                    } else {
                                        uk6Var = (uk6) bdVar3.n().b(i33);
                                        if (uk6Var != null || (sk6Var5 = uk6Var.a) == null) {
                                            zD2 = false;
                                        } else {
                                            Object objG12 = sk6Var5.k().U.g(wk6.o);
                                            if (objG12 == null) {
                                                objG12 = i2Var2;
                                            }
                                            zD2 = oz3.d(objG12, Boolean.TRUE);
                                        }
                                        if (z || !zD2) {
                                            Obtain.addChild(ucVar2, i33);
                                        }
                                    }
                                    jx4Var.f(i33, i4);
                                    i4++;
                                }
                            }
                            i5 = i38 + 1;
                            size = i37;
                            listI = list5;
                        }
                        i6 = bdVar3.e0;
                        accessibilityNodeInfo = i2Var.a;
                        if (i == i6) {
                            accessibilityNodeInfo.setAccessibilityFocused(true);
                            i2Var.a(e2.e);
                        } else {
                            accessibilityNodeInfo.setAccessibilityFocused(false);
                            i2Var.a(e2.d);
                        }
                        nmVarE = c2a.e(sk6Var6);
                        if (nmVarE != null) {
                            ucVar2.getFontFamilyResolver();
                            density = ucVar2.getDensity();
                            uu4Var = bdVar3.z0;
                            String str3 = nmVarE.V;
                            list4 = nmVarE.U;
                            spannableString = new SpannableString(str3);
                            arrayList4 = nmVarE.W;
                            if (arrayList4 != null) {
                                size15 = arrayList4.size();
                                i26 = 0;
                                while (i26 < size15) {
                                    ArrayList arrayList8 = arrayList4;
                                    mm mmVar6 = (mm) arrayList4.get(i26);
                                    int i39 = size15;
                                    px6 px6Var = (px6) mmVar6.a;
                                    int i40 = i26;
                                    i27 = mmVar6.b;
                                    i28 = mmVar6.c;
                                    bd bdVar4 = bdVar3;
                                    jA = px6Var.a.a();
                                    y76 y76Var4 = y76Var;
                                    nk6 nk6Var5 = nk6Var;
                                    long j2 = px6Var.b;
                                    n63Var = px6Var.c;
                                    j63Var = px6Var.d;
                                    dc7Var = px6Var.j;
                                    jx4 jx4Var3 = jx4Var;
                                    kf4 kf4Var = px6Var.k;
                                    sk6 sk6Var7 = sk6Var6;
                                    hy4 hy4Var5 = hy4Var;
                                    j = px6Var.l;
                                    ga7Var = px6Var.m;
                                    cc7Var = px6Var.a;
                                    AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfo;
                                    if (ef1.d(jA, cc7Var.a())) {
                                        mg1Var = cc7Var;
                                    } else if (jA != 16) {
                                        mg1Var = new mg1(jA);
                                    } else {
                                        mg1Var = bc7.a;
                                    }
                                    i5a.d(spannableString, mg1Var.a(), i27, i28);
                                    spannableString3 = spannableString;
                                    i5a.e(spannableString3, j2, density, i27, i28);
                                    if (n63Var == null || j63Var != null) {
                                        if (n63Var == null) {
                                            n63Var2 = n63.a0;
                                        } else {
                                            n63Var2 = n63Var;
                                        }
                                        if (j63Var != null) {
                                            i29 = j63Var.a;
                                        } else {
                                            i29 = 0;
                                        }
                                        if (n63Var2.compareTo(n63.X) >= 0) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (i29 == 1) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (!z8 && z7) {
                                            i30 = 3;
                                        } else if (z7) {
                                            i30 = 1;
                                        } else if (z8) {
                                            i30 = 2;
                                        } else {
                                            i30 = 0;
                                        }
                                        StyleSpan styleSpan = new StyleSpan(i30);
                                        i31 = 33;
                                        spannableString3.setSpan(styleSpan, i27, i28, 33);
                                    } else {
                                        i31 = 33;
                                    }
                                    if (ga7Var != null) {
                                        i32 = ga7Var.a;
                                        if ((i32 | 1) == i32) {
                                            spannableString3.setSpan(new UnderlineSpan(), i27, i28, i31);
                                        }
                                        if ((i32 | 2) == i32) {
                                            spannableString3.setSpan(new StrikethroughSpan(), i27, i28, i31);
                                        }
                                    }
                                    if (dc7Var != null) {
                                        spannableString3.setSpan(new ScaleXSpan(dc7Var.a), i27, i28, i31);
                                    }
                                    i5a.f(spannableString3, kf4Var, i27, i28);
                                    if (j != 16) {
                                        spannableString3.setSpan(new BackgroundColorSpan(hw4.j(j)), i27, i28, i31);
                                    }
                                    i26 = i40 + 1;
                                    spannableString = spannableString3;
                                    accessibilityNodeInfo = accessibilityNodeInfo2;
                                    arrayList4 = arrayList8;
                                    size15 = i39;
                                    bdVar3 = bdVar4;
                                    nk6Var = nk6Var5;
                                    y76Var = y76Var4;
                                    jx4Var = jx4Var3;
                                    sk6Var6 = sk6Var7;
                                    hy4Var = hy4Var5;
                                }
                            }
                            bdVar = bdVar3;
                            sk6Var = sk6Var6;
                            hy4Var2 = hy4Var;
                            jx4Var2 = jx4Var;
                            y76Var2 = y76Var;
                            nk6Var2 = nk6Var;
                            spannableString2 = spannableString;
                            r6 = accessibilityNodeInfo;
                            int length = str3.length();
                            arrayList5 = kr2.U;
                            if (list4 != null) {
                                arrayList6 = new ArrayList(list4.size());
                                size14 = list4.size();
                                while (i25 < size14) {
                                    Object obj2 = list4.get(i25);
                                    mmVar5 = (mm) obj2;
                                    if (!(mmVar5.a instanceof ts7) && om.b(0, length, mmVar5.b, mmVar5.c)) {
                                        arrayList6.add(obj2);
                                    }
                                }
                            } else {
                                arrayList6 = arrayList5;
                            }
                            size9 = arrayList6.size();
                            while (i16 < size9) {
                                mm mmVar7 = (mm) arrayList6.get(i16);
                                ts7Var = (ts7) mmVar7.a;
                                i23 = mmVar7.b;
                                i24 = mmVar7.c;
                                if (ts7Var instanceof ts7) {
                                    ev2.m();
                                    return i2Var2;
                                }
                                spannableString2.setSpan(new TtsSpan.VerbatimBuilder(ts7Var.a).build(), i23, i24, 33);
                            }
                            int length2 = str3.length();
                            if (list4 != null) {
                                arrayList7 = new ArrayList(list4.size());
                                size13 = list4.size();
                                while (i22 < size13) {
                                    Object obj3 = list4.get(i22);
                                    mmVar4 = (mm) obj3;
                                    if (!(mmVar4.a instanceof oo7) && om.b(0, length2, mmVar4.b, mmVar4.c)) {
                                        arrayList7.add(obj3);
                                    }
                                }
                            } else {
                                arrayList7 = arrayList5;
                            }
                            size10 = arrayList7.size();
                            while (i17 < size10) {
                                mm mmVar8 = (mm) arrayList7.get(i17);
                                oo7Var = (oo7) mmVar8.a;
                                int i41 = mmVar8.b;
                                int i42 = mmVar8.c;
                                weakHashMap3 = (WeakHashMap) uu4Var.V;
                                uRLSpan2 = weakHashMap3.get(oo7Var);
                                if (uRLSpan2 == null) {
                                    uRLSpan2 = new URLSpan(oo7Var.a);
                                    weakHashMap3.put(oo7Var, uRLSpan2);
                                }
                                spannableString2.setSpan((URLSpan) uRLSpan2, i41, i42, 33);
                            }
                            int length3 = str3.length();
                            if (list4 != null) {
                                arrayList5 = new ArrayList(list4.size());
                                size12 = list4.size();
                                while (i21 < size12) {
                                    Object obj4 = list4.get(i21);
                                    mmVar3 = (mm) obj4;
                                    if (!(mmVar3.a instanceof ld4) && om.b(0, length3, mmVar3.b, mmVar3.c)) {
                                        arrayList5.add(obj4);
                                    }
                                }
                            }
                            size11 = arrayList5.size();
                            while (i18 < size11) {
                                mmVar = (mm) arrayList5.get(i18);
                                i19 = mmVar.b;
                                obj = mmVar.a;
                                i20 = mmVar.c;
                                if (i19 != i20) {
                                    ld4Var = (ld4) obj;
                                    if (ld4Var instanceof kd4) {
                                        obj.getClass();
                                        kd4Var = (kd4) obj;
                                        mmVar2 = new mm(kd4Var, i19, i20);
                                        weakHashMap2 = (WeakHashMap) uu4Var.W;
                                        uRLSpan = weakHashMap2.get(mmVar2);
                                        if (uRLSpan == null) {
                                            uRLSpan = new URLSpan(kd4Var.a);
                                            weakHashMap2.put(mmVar2, uRLSpan);
                                        }
                                        spannableString2.setSpan((URLSpan) uRLSpan, i19, i20, 33);
                                    } else {
                                        weakHashMap = (WeakHashMap) uu4Var.X;
                                        ak1Var = weakHashMap.get(mmVar);
                                        if (ak1Var == null) {
                                            ak1Var = new ak1(ld4Var);
                                            weakHashMap.put(mmVar, ak1Var);
                                        }
                                        spannableString2.setSpan((ClickableSpan) ak1Var, i19, i20, 33);
                                    }
                                }
                            }
                            r0 = (SpannableString) bd.K(spannableString2);
                        } else {
                            bdVar = bdVar3;
                            sk6Var = sk6Var6;
                            hy4Var2 = hy4Var;
                            jx4Var2 = jx4Var;
                            y76Var2 = y76Var;
                            nk6Var2 = nk6Var;
                            i2Var = i2Var;
                            r0 = i2Var2;
                            r6 = accessibilityNodeInfo;
                        }
                        r6.setText(r0);
                        yk6Var = wk6.O;
                        hy4Var3 = hy4Var2;
                        if (hy4Var3.c(yk6Var)) {
                            Obtain.setContentInvalid(true);
                            objG10 = hy4Var3.g(yk6Var);
                            if (objG10 == null) {
                                objG10 = i2Var2;
                            }
                            Obtain.setError((CharSequence) objG10);
                        }
                        sk6Var2 = sk6Var;
                        r6.setStateDescription(c2a.d(sk6Var2, resources));
                        Obtain.setCheckable(c2a.c(sk6Var2));
                        objG2 = hy4Var3.g(wk6.L);
                        if (objG2 == null) {
                            objG2 = i2Var2;
                        }
                        bg7Var = (bg7) objG2;
                        if (bg7Var != null) {
                            if (bg7Var == bg7.U) {
                                r6.setChecked(true);
                            } else if (bg7Var == bg7.V) {
                                r6.setChecked(false);
                            }
                        }
                        objG3 = hy4Var3.g(wk6.K);
                        if (objG3 == null) {
                            objG3 = i2Var2;
                        }
                        bool = (Boolean) objG3;
                        if (bool != null) {
                            zBooleanValue2 = bool.booleanValue();
                            if (y76Var2 == null) {
                                y76Var3 = y76Var2;
                                i7 = 4;
                            } else {
                                y76Var3 = y76Var2;
                                i7 = 4;
                                if (y76Var3.a == 4) {
                                    Obtain.setSelected(zBooleanValue2);
                                }
                            }
                            r6.setChecked(zBooleanValue2);
                        } else {
                            y76Var3 = y76Var2;
                            i7 = 4;
                        }
                        nk6Var3 = nk6Var2;
                        if (nk6Var3.W || sk6Var2.i((4 & 1) != 0 ? !sk6Var2.b : false, (4 & 2) == 0).isEmpty()) {
                            list = (List) n1a.c(nk6Var3, wk6.a);
                            if (list != null) {
                                r3 = (String) df1.H(list);
                            } else {
                                r3 = i2Var2;
                            }
                            Obtain.setContentDescription(r3);
                        }
                        str = (String) n1a.c(nk6Var3, wk6.A);
                        if (str != null) {
                            sk6VarL3 = sk6Var2;
                            while (true) {
                                if (sk6VarL3 != null) {
                                    zBooleanValue = false;
                                    break;
                                }
                                nk6Var4 = sk6VarL3.d;
                                hy4Var4 = nk6Var4.U;
                                yk6Var5 = yr9.a;
                                if (hy4Var4.c(yk6Var5)) {
                                    zBooleanValue = ((Boolean) nk6Var4.e(yk6Var5)).booleanValue();
                                    break;
                                }
                                sk6VarL3 = sk6VarL3.l();
                            }
                            if (zBooleanValue) {
                                Obtain.setViewIdResourceName(str);
                            }
                        }
                        if (((mm7) n1a.c(nk6Var3, wk6.h)) != null) {
                            r6.setHeading(true);
                        }
                        if (((mm7) n1a.c(nk6Var3, wk6.i)) != null) {
                            Obtain.setTextEntryKey(true);
                        }
                        i8 = i;
                        if (i8 != -1) {
                            iD4 = jx4Var2.d(sk6Var2.f);
                            if (iD4 != -1) {
                                Obtain.setDrawingOrder(iD4);
                            } else {
                                Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                            }
                        }
                        Obtain.setPassword(hy4Var3.c(wk6.N));
                        Object objC = n1a.c(nk6Var3, wk6.Q);
                        bool2 = Boolean.TRUE;
                        Obtain.setEditable(oz3.d(objC, bool2));
                        num = (Integer) n1a.c(nk6Var3, wk6.R);
                        if (num != null) {
                            iIntValue2 = num.intValue();
                        } else {
                            iIntValue2 = -1;
                        }
                        Obtain.setMaxTextLength(iIntValue2);
                        Obtain.setEnabled(c2a.a(sk6Var2));
                        yk6Var2 = wk6.l;
                        Obtain.setFocusable(hy4Var3.c(yk6Var2));
                        if (Obtain.isFocusable()) {
                            Obtain.setFocused(((Boolean) nk6Var3.e(yk6Var2)).booleanValue());
                            if (Obtain.isFocused()) {
                                r6.addAction(2);
                                bd bdVar5 = bdVar;
                                bdVar5.f0 = i8;
                                bdVar2 = bdVar5;
                            } else {
                                r7 = bdVar;
                                z2 = true;
                                r6.addAction(1);
                            }
                            r6.setVisibleToUser(wr9.g(sk6Var2) ^ z2);
                            if (sk6Var2.o()) {
                                sk6VarL2 = sk6Var2.l();
                                sk6VarL2.getClass();
                            } else {
                                sk6VarL2 = sk6Var2;
                            }
                            if (sk6VarL2.m().g()) {
                                z3 = false;
                                r6.setVisibleToUser(false);
                            } else {
                                z3 = false;
                            }
                            if (((te4) n1a.c(nk6Var3, wk6.k)) != null) {
                                Obtain.setLiveRegion(2);
                            }
                            r6.setClickable(z3);
                            l1Var = (l1) n1a.c(nk6Var3, mk6.b);
                            if (l1Var != null) {
                                boolean zD4 = oz3.d(n1a.c(nk6Var3, wk6.K), bool2);
                                z5 = (y76Var3 == null && y76Var3.a == 4) || (y76Var3 != null && y76Var3.a == 3);
                                if (z5 || (z5 && !zD4)) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                r6.setClickable(z6);
                                if (c2a.a(sk6Var2) || !Obtain.isClickable()) {
                                    i2Var3 = i2Var;
                                } else {
                                    e2 e2Var3 = new e2(l1Var.a, 16);
                                    i2Var3 = i2Var;
                                    i2Var3.a(e2Var3);
                                }
                            } else {
                                i2Var3 = i2Var;
                            }
                            r6.setLongClickable(false);
                            l1Var2 = (l1) n1a.c(nk6Var3, mk6.c);
                            if (l1Var2 != null) {
                                r6.setLongClickable(true);
                                if (c2a.a(sk6Var2)) {
                                    i2Var3.a(new e2(l1Var2.a, 32));
                                }
                            }
                            l1Var3 = (l1) n1a.c(nk6Var3, mk6.q);
                            if (l1Var3 != null) {
                                i2Var3.a(new e2(l1Var3.a, 16384));
                            }
                            if (c2a.a(sk6Var2)) {
                                l1Var9 = (l1) n1a.c(nk6Var3, mk6.k);
                                if (l1Var9 != null) {
                                    i2Var3.a(new e2(l1Var9.a, 2097152));
                                }
                                l1Var10 = (l1) n1a.c(nk6Var3, mk6.p);
                                if (l1Var10 != null) {
                                    i2Var3.a(new e2(l1Var10.a, android.R.id.accessibilityActionImeEnter));
                                }
                                l1Var11 = (l1) n1a.c(nk6Var3, mk6.r);
                                if (l1Var11 != null) {
                                    i2Var3.a(new e2(l1Var11.a, ShadeBlockUserService.DISABLE_EXPAND));
                                }
                                l1Var12 = (l1) n1a.c(nk6Var3, mk6.s);
                                if (l1Var12 != null && Obtain.isFocused()) {
                                    primaryClipDescription = ((fw3) ucVar2.getClipboardManager()).l().getPrimaryClipDescription();
                                    if (primaryClipDescription != null) {
                                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                    } else {
                                        zHasMimeType = false;
                                    }
                                    if (zHasMimeType) {
                                        i2Var3.a(new e2(l1Var12.a, 32768));
                                    }
                                }
                            }
                            strO = bd.o(sk6Var2);
                            if (strO != null && strO.length() != 0) {
                                Obtain.setTextSelection(r7.m(sk6Var2), r7.l(sk6Var2));
                                l1Var8 = (l1) n1a.c(nk6Var3, mk6.j);
                                if (l1Var8 != null) {
                                    r9 = l1Var8.a;
                                } else {
                                    r9 = i2Var2;
                                }
                                i2Var3.a(new e2((String) r9, 131072));
                                r6.addAction(256);
                                r6.addAction(512);
                                r6.setMovementGranularities(11);
                                list3 = (List) n1a.c(nk6Var3, wk6.a);
                                if ((list3 != null || list3.isEmpty()) && hy4Var3.c(mk6.a) && (!hy4Var3.c(wk6.G) || oz3.d(n1a.c(nk6Var3, yk6Var2), bool2))) {
                                    U = u64Var2.u();
                                    while (true) {
                                        if (U == 0) {
                                            U = i2Var2;
                                            break;
                                        }
                                        nk6VarW2 = U.w();
                                        if (nk6VarW2 == null && nk6VarW2.W) {
                                            if (nk6VarW2.U.c(wk6.G)) {
                                                break;
                                            }
                                        }
                                        U = U.u();
                                    }
                                    if (U == 0) {
                                        r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                    } else {
                                        nk6VarW = U.w();
                                        if (nk6VarW != null) {
                                            objG9 = nk6VarW.U.g(wk6.l);
                                            if (objG9 == null) {
                                                objG9 = i2Var2;
                                            }
                                            zD = oz3.d(objG9, Boolean.TRUE);
                                        } else {
                                            zD = false;
                                        }
                                        if (zD) {
                                            r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                        }
                                    }
                                }
                            }
                            arrayList = new ArrayList();
                            arrayList.add("androidx.compose.ui.semantics.id");
                            charSequenceE = i2Var3.e();
                            if (charSequenceE != null && charSequenceE.length() != 0 && hy4Var3.c(mk6.a)) {
                                arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                            }
                            if (hy4Var3.c(wk6.A)) {
                                arrayList.add("androidx.compose.ui.semantics.testTag");
                            }
                            if (hy4Var3.c(wk6.S)) {
                                arrayList.add("androidx.compose.ui.semantics.shapeType");
                                arrayList.add("androidx.compose.ui.semantics.shapeRect");
                                arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                                arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                            }
                            Obtain.setAvailableExtraData(arrayList);
                            bw5Var = (bw5) n1a.c(nk6Var3, wk6.c);
                            if (bw5Var != null) {
                                be1Var = bw5Var.b;
                                f = bw5Var.a;
                                yk6Var4 = mk6.i;
                                if (hy4Var3.c(yk6Var4)) {
                                    i2Var3.f("android.widget.SeekBar");
                                } else {
                                    i2Var3.f("android.widget.ProgressBar");
                                }
                                if (bw5Var != bw5.d) {
                                    Obtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, be1Var.a, be1Var.b, f));
                                }
                                if (hy4Var3.c(yk6Var4) && c2a.a(sk6Var2)) {
                                    f2 = be1Var.b;
                                    f3 = be1Var.a;
                                    if (f2 < f3) {
                                        f2 = f3;
                                    }
                                    if (f < f2) {
                                        i2Var3.a(e2.f);
                                    }
                                    fFloatValue = Float.valueOf(be1Var.a).floatValue();
                                    fFloatValue2 = Float.valueOf(be1Var.b).floatValue();
                                    if (fFloatValue > fFloatValue2) {
                                        fFloatValue = fFloatValue2;
                                    }
                                    if (f > fFloatValue) {
                                        i2Var3.a(e2.g);
                                    }
                                }
                            }
                            if (c2a.a(sk6Var2)) {
                                objG8 = sk6Var2.d.U.g(mk6.i);
                                if (objG8 == null) {
                                    objG8 = i2Var2;
                                }
                                l1Var7 = (l1) objG8;
                                if (l1Var7 != null) {
                                    i2Var3.a(new e2(l1Var7.a, android.R.id.accessibilityActionSetProgress));
                                }
                            }
                            objG4 = sk6Var2.k().U.g(wk6.f);
                            if (objG4 == null) {
                                objG4 = i2Var2;
                            }
                            ve1Var = (ve1) objG4;
                            if (ve1Var != null) {
                                r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(ve1Var.a, ve1Var.b, false, 0));
                            } else {
                                arrayList2 = new ArrayList();
                                objG5 = sk6Var2.k().U.g(wk6.e);
                                if (objG5 == null) {
                                    objG5 = i2Var2;
                                }
                                if (objG5 != null) {
                                    listI2 = sk6Var2.i((4 & 1) != 0 ? !sk6Var2.b : false, (4 & 2) == 0);
                                    size4 = listI2.size();
                                    while (i9 < size4) {
                                        sk6Var3 = (sk6) listI2.get(i9);
                                        if (sk6Var3.k().U.c(wk6.K)) {
                                            arrayList2.add(sk6Var3);
                                        }
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    zA = iz8.a(arrayList2);
                                    if (zA) {
                                        size2 = 1;
                                    } else {
                                        size2 = arrayList2.size();
                                    }
                                    if (zA) {
                                        size3 = arrayList2.size();
                                    } else {
                                        size3 = 1;
                                    }
                                    r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                                }
                            }
                            iz8.e(i2Var3, sk6Var2);
                            le6Var = (le6) n1a.c(sk6Var2.n(), wk6.v);
                            l1 l1Var13 = (l1) n1a.c(sk6Var2.n(), mk6.d);
                            if (le6Var != null && l1Var13 != null) {
                                objG6 = sk6Var2.k().U.g(wk6.f);
                                if (objG6 == null) {
                                    objG6 = i2Var2;
                                }
                                if (objG6 == null) {
                                    objG7 = sk6Var2.k().U.g(wk6.e);
                                    if (objG7 == null) {
                                        objG7 = i2Var2;
                                    }
                                    if (objG7 == null) {
                                        i2Var3.f("android.widget.HorizontalScrollView");
                                    }
                                }
                                if (((Number) le6Var.b.c()).floatValue() > 0.0f) {
                                    r6.setScrollable(true);
                                }
                                if (c2a.a(sk6Var2)) {
                                    zU = bd.u(le6Var);
                                    d64Var = d64.V;
                                    if (zU) {
                                        i2Var3.a(e2.f);
                                        u64Var = u64Var2;
                                        if (u64Var.t0 == d64Var) {
                                            e2Var2 = e2.i;
                                        } else {
                                            e2Var2 = e2.k;
                                        }
                                        i2Var3.a(e2Var2);
                                    } else {
                                        u64Var = u64Var2;
                                    }
                                    if (bd.t(le6Var)) {
                                        i2Var3.a(e2.g);
                                        if (u64Var.t0 == d64Var) {
                                            e2Var = e2.k;
                                        } else {
                                            e2Var = e2.i;
                                        }
                                        i2Var3.a(e2Var);
                                    }
                                }
                            }
                            le6Var2 = (le6) n1a.c(sk6Var2.n(), wk6.w);
                            if (le6Var2 != null || l1Var13 == null) {
                                z4 = true;
                            } else {
                                Object objG13 = sk6Var2.k().U.g(wk6.f);
                                if (objG13 == null) {
                                    objG13 = i2Var2;
                                }
                                if (objG13 == null) {
                                    Object objG14 = sk6Var2.k().U.g(wk6.e);
                                    if (objG14 == null) {
                                        objG14 = i2Var2;
                                    }
                                    if (objG14 == null) {
                                        i2Var3.f("android.widget.ScrollView");
                                    }
                                }
                                z4 = true;
                                if (((Number) le6Var2.b.c()).floatValue() > 0.0f) {
                                    r6.setScrollable(true);
                                }
                                if (c2a.a(sk6Var2)) {
                                    if (bd.u(le6Var2)) {
                                        i2Var3.a(e2.f);
                                        i2Var3.a(e2.j);
                                    }
                                    if (bd.t(le6Var2)) {
                                        i2Var3.a(e2.g);
                                        i2Var3.a(e2.h);
                                    }
                                }
                            }
                            b2a.b(i2Var3, sk6Var2);
                            r6.setPaneTitle((CharSequence) n1a.c(sk6Var2.n(), wk6.d));
                            if (c2a.a(sk6Var2)) {
                                l1Var4 = (l1) n1a.c(sk6Var2.n(), mk6.t);
                                if (l1Var4 != null) {
                                    i2Var3.a(new e2(l1Var4.a, 262144));
                                }
                                l1Var5 = (l1) n1a.c(sk6Var2.n(), mk6.u);
                                if (l1Var5 != null) {
                                    i2Var3.a(new e2(l1Var5.a, 524288));
                                }
                                l1Var6 = (l1) n1a.c(sk6Var2.n(), mk6.v);
                                if (l1Var6 != null) {
                                    i2Var3.a(new e2(l1Var6.a, 1048576));
                                }
                                nk6VarN = sk6Var2.n();
                                yk6Var3 = mk6.x;
                                if (nk6VarN.U.c(yk6Var3)) {
                                    list2 = (List) sk6Var2.n().e(yk6Var3);
                                    size5 = list2.size();
                                    kx4Var3 = kx4Var2;
                                    i10 = kx4Var3.b;
                                    if (size5 < i10) {
                                        ev2.r(j33.m(i10, "Can't have more than ", " custom actions for one widget"));
                                        return i2Var2;
                                    }
                                    hy6Var3 = new hy6(0);
                                    ux4VarA = z85.a();
                                    hy6Var4 = hy6Var2;
                                    if (hy6Var4.U) {
                                        us9.b(hy6Var4);
                                    }
                                    if (e69.a(hy6Var4.X, i8, hy6Var4.V) < 0) {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        ux4Var = (ux4) hy6Var4.b(i8);
                                        kx4Var4 = new kx4();
                                        iArr = kx4Var3.a;
                                        i12 = kx4Var3.b;
                                        while (i13 < i12) {
                                            kx4Var4.a(iArr[i13]);
                                        }
                                        arrayList3 = new ArrayList();
                                        size7 = list2.size();
                                        i14 = 0;
                                        while (i14 < size7) {
                                            us1Var = (us1) list2.get(i14);
                                            ux4Var.getClass();
                                            int i43 = size7;
                                            if (ux4Var.d(us1Var.a()) >= 0) {
                                                strA = us1Var.a();
                                                iD3 = ux4Var.d(strA);
                                                if (iD3 >= 0) {
                                                    throw new NoSuchElementException("There is no key " + ((Object) strA) + " in the map");
                                                }
                                                int i44 = ux4Var.c[iD3];
                                                hy6Var3.d(i44, us1Var.a());
                                                ux4VarA.g(i44, us1Var.a());
                                                kx4Var4.e(i44);
                                                i2Var3.a(new e2(us1Var.a(), i44));
                                            } else {
                                                arrayList3.add(us1Var);
                                            }
                                            i14++;
                                            size7 = i43;
                                            ux4Var = ux4Var;
                                        }
                                        size8 = arrayList3.size();
                                        while (i15 < size8) {
                                            us1 us1Var2 = (us1) arrayList3.get(i15);
                                            int iC = kx4Var4.c(i15);
                                            hy6Var3.d(iC, us1Var2.a());
                                            ux4VarA.g(iC, us1Var2.a());
                                            i2Var3.a(new e2(us1Var2.a(), iC));
                                        }
                                    } else {
                                        size6 = list2.size();
                                        while (i11 < size6) {
                                            us1 us1Var3 = (us1) list2.get(i11);
                                            int iC2 = kx4Var3.c(i11);
                                            hy6Var3.d(iC2, us1Var3.a());
                                            ux4VarA.g(iC2, us1Var3.a());
                                            i2Var3.a(new e2(us1Var3.a(), iC2));
                                        }
                                    }
                                    r7.l0.d(i8, hy6Var3);
                                    hy6Var4.d(i8, ux4VarA);
                                }
                            }
                            r6.setScreenReaderFocusable(c2a.f(sk6Var2, resources));
                            iD = r7.v0.d(i8);
                            if (iD != -1) {
                                riVarC2 = r1a.c(ucVar2.getAndroidViewsHandler$ui(), iD);
                                if (riVarC2 != null) {
                                    r6.setTraversalBefore(riVarC2);
                                    ucVar = ucVar2;
                                } else {
                                    ucVar = ucVar2;
                                    r6.setTraversalBefore(ucVar, iD);
                                }
                                ?? r5 = i2Var2;
                                r7.e(i8, i2Var3, r7.x0, r5);
                                r4 = r5;
                            } else {
                                r4 = i2Var2;
                                ucVar = ucVar2;
                            }
                            iD2 = r7.w0.d(i8);
                            if (iD2 != -1 && (riVarC = r1a.c(ucVar.getAndroidViewsHandler$ui(), iD2)) != null) {
                                r6.setTraversalAfter(riVarC);
                                r7.e(i8, i2Var3, r7.y0, r4);
                            }
                            str2 = (String) n1a.c(sk6Var2.n(), yr9.b);
                            if (str2 != null) {
                                i2Var3.f(str2);
                            }
                            i2Var4 = i2Var3;
                            r10 = r7;
                        } else {
                            bdVar2 = bdVar;
                        }
                        z2 = true;
                        r7 = bdVar2;
                        r6.setVisibleToUser(wr9.g(sk6Var2) ^ z2);
                        if (sk6Var2.o()) {
                            sk6VarL2 = sk6Var2.l();
                            sk6VarL2.getClass();
                        } else {
                            sk6VarL2 = sk6Var2;
                        }
                        if (sk6VarL2.m().g()) {
                            z3 = false;
                            r6.setVisibleToUser(false);
                        } else {
                            z3 = false;
                        }
                        if (((te4) n1a.c(nk6Var3, wk6.k)) != null) {
                            Obtain.setLiveRegion(2);
                        }
                        r6.setClickable(z3);
                        l1Var = (l1) n1a.c(nk6Var3, mk6.b);
                        if (l1Var != null) {
                            boolean zD5 = oz3.d(n1a.c(nk6Var3, wk6.K), bool2);
                            if (y76Var3 == null) {
                            }
                            if (z5) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            r6.setClickable(z6);
                            if (c2a.a(sk6Var2)) {
                                i2Var3 = i2Var;
                            } else {
                                i2Var3 = i2Var;
                            }
                        } else {
                            i2Var3 = i2Var;
                        }
                        r6.setLongClickable(false);
                        l1Var2 = (l1) n1a.c(nk6Var3, mk6.c);
                        if (l1Var2 != null) {
                            r6.setLongClickable(true);
                            if (c2a.a(sk6Var2)) {
                                i2Var3.a(new e2(l1Var2.a, 32));
                            }
                        }
                        l1Var3 = (l1) n1a.c(nk6Var3, mk6.q);
                        if (l1Var3 != null) {
                            i2Var3.a(new e2(l1Var3.a, 16384));
                        }
                        if (c2a.a(sk6Var2)) {
                            l1Var9 = (l1) n1a.c(nk6Var3, mk6.k);
                            if (l1Var9 != null) {
                                i2Var3.a(new e2(l1Var9.a, 2097152));
                            }
                            l1Var10 = (l1) n1a.c(nk6Var3, mk6.p);
                            if (l1Var10 != null) {
                                i2Var3.a(new e2(l1Var10.a, android.R.id.accessibilityActionImeEnter));
                            }
                            l1Var11 = (l1) n1a.c(nk6Var3, mk6.r);
                            if (l1Var11 != null) {
                                i2Var3.a(new e2(l1Var11.a, ShadeBlockUserService.DISABLE_EXPAND));
                            }
                            l1Var12 = (l1) n1a.c(nk6Var3, mk6.s);
                            if (l1Var12 != null) {
                                primaryClipDescription = ((fw3) ucVar2.getClipboardManager()).l().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    i2Var3.a(new e2(l1Var12.a, 32768));
                                }
                            }
                        }
                        strO = bd.o(sk6Var2);
                        if (strO != null) {
                            Obtain.setTextSelection(r7.m(sk6Var2), r7.l(sk6Var2));
                            l1Var8 = (l1) n1a.c(nk6Var3, mk6.j);
                            if (l1Var8 != null) {
                                r9 = l1Var8.a;
                            } else {
                                r9 = i2Var2;
                            }
                            i2Var3.a(new e2((String) r9, 131072));
                            r6.addAction(256);
                            r6.addAction(512);
                            r6.setMovementGranularities(11);
                            list3 = (List) n1a.c(nk6Var3, wk6.a);
                            if (list3 != null) {
                                U = u64Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = i2Var2;
                                        break;
                                    }
                                    nk6VarW2 = U.w();
                                    if (nk6VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                } else {
                                    nk6VarW = U.w();
                                    if (nk6VarW != null) {
                                        objG9 = nk6VarW.U.g(wk6.l);
                                        if (objG9 == null) {
                                            objG9 = i2Var2;
                                        }
                                        zD = oz3.d(objG9, Boolean.TRUE);
                                    } else {
                                        zD = false;
                                    }
                                    if (zD) {
                                        r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                    }
                                }
                            } else {
                                U = u64Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = i2Var2;
                                        break;
                                    }
                                    nk6VarW2 = U.w();
                                    if (nk6VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                } else {
                                    nk6VarW = U.w();
                                    if (nk6VarW != null) {
                                        objG9 = nk6VarW.U.g(wk6.l);
                                        if (objG9 == null) {
                                            objG9 = i2Var2;
                                        }
                                        zD = oz3.d(objG9, Boolean.TRUE);
                                    } else {
                                        zD = false;
                                    }
                                    if (zD) {
                                        r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceE = i2Var3.e();
                        if (charSequenceE != null) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (hy4Var3.c(wk6.A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (hy4Var3.c(wk6.S)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        Obtain.setAvailableExtraData(arrayList);
                        bw5Var = (bw5) n1a.c(nk6Var3, wk6.c);
                        if (bw5Var != null) {
                            be1Var = bw5Var.b;
                            f = bw5Var.a;
                            yk6Var4 = mk6.i;
                            if (hy4Var3.c(yk6Var4)) {
                                i2Var3.f("android.widget.SeekBar");
                            } else {
                                i2Var3.f("android.widget.ProgressBar");
                            }
                            if (bw5Var != bw5.d) {
                                Obtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, be1Var.a, be1Var.b, f));
                            }
                            if (hy4Var3.c(yk6Var4)) {
                                f2 = be1Var.b;
                                f3 = be1Var.a;
                                if (f2 < f3) {
                                    f2 = f3;
                                }
                                if (f < f2) {
                                    i2Var3.a(e2.f);
                                }
                                fFloatValue = Float.valueOf(be1Var.a).floatValue();
                                fFloatValue2 = Float.valueOf(be1Var.b).floatValue();
                                if (fFloatValue > fFloatValue2) {
                                    fFloatValue = fFloatValue2;
                                }
                                if (f > fFloatValue) {
                                    i2Var3.a(e2.g);
                                }
                            }
                        }
                        if (c2a.a(sk6Var2)) {
                            objG8 = sk6Var2.d.U.g(mk6.i);
                            if (objG8 == null) {
                                objG8 = i2Var2;
                            }
                            l1Var7 = (l1) objG8;
                            if (l1Var7 != null) {
                                i2Var3.a(new e2(l1Var7.a, android.R.id.accessibilityActionSetProgress));
                            }
                        }
                        objG4 = sk6Var2.k().U.g(wk6.f);
                        if (objG4 == null) {
                            objG4 = i2Var2;
                        }
                        ve1Var = (ve1) objG4;
                        if (ve1Var != null) {
                            r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(ve1Var.a, ve1Var.b, false, 0));
                        } else {
                            arrayList2 = new ArrayList();
                            objG5 = sk6Var2.k().U.g(wk6.e);
                            if (objG5 == null) {
                                objG5 = i2Var2;
                            }
                            if (objG5 != null) {
                                listI2 = sk6Var2.i((4 & 1) != 0 ? !sk6Var2.b : false, (4 & 2) == 0);
                                size4 = listI2.size();
                                while (i9 < size4) {
                                    sk6Var3 = (sk6) listI2.get(i9);
                                    if (sk6Var3.k().U.c(wk6.K)) {
                                        arrayList2.add(sk6Var3);
                                    }
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                zA = iz8.a(arrayList2);
                                if (zA) {
                                    size2 = 1;
                                } else {
                                    size2 = arrayList2.size();
                                }
                                if (zA) {
                                    size3 = arrayList2.size();
                                } else {
                                    size3 = 1;
                                }
                                r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                            }
                        }
                        iz8.e(i2Var3, sk6Var2);
                        le6Var = (le6) n1a.c(sk6Var2.n(), wk6.v);
                        l1 l1Var14 = (l1) n1a.c(sk6Var2.n(), mk6.d);
                        if (le6Var != null) {
                            objG6 = sk6Var2.k().U.g(wk6.f);
                            if (objG6 == null) {
                                objG6 = i2Var2;
                            }
                            if (objG6 == null) {
                                objG7 = sk6Var2.k().U.g(wk6.e);
                                if (objG7 == null) {
                                    objG7 = i2Var2;
                                }
                                if (objG7 == null) {
                                    i2Var3.f("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) le6Var.b.c()).floatValue() > 0.0f) {
                                r6.setScrollable(true);
                            }
                            if (c2a.a(sk6Var2)) {
                                zU = bd.u(le6Var);
                                d64Var = d64.V;
                                if (zU) {
                                    i2Var3.a(e2.f);
                                    u64Var = u64Var2;
                                    if (u64Var.t0 == d64Var) {
                                        e2Var2 = e2.i;
                                    } else {
                                        e2Var2 = e2.k;
                                    }
                                    i2Var3.a(e2Var2);
                                } else {
                                    u64Var = u64Var2;
                                }
                                if (bd.t(le6Var)) {
                                    i2Var3.a(e2.g);
                                    if (u64Var.t0 == d64Var) {
                                        e2Var = e2.k;
                                    } else {
                                        e2Var = e2.i;
                                    }
                                    i2Var3.a(e2Var);
                                }
                            }
                        }
                        le6Var2 = (le6) n1a.c(sk6Var2.n(), wk6.w);
                        if (le6Var2 != null) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        b2a.b(i2Var3, sk6Var2);
                        r6.setPaneTitle((CharSequence) n1a.c(sk6Var2.n(), wk6.d));
                        if (c2a.a(sk6Var2)) {
                            l1Var4 = (l1) n1a.c(sk6Var2.n(), mk6.t);
                            if (l1Var4 != null) {
                                i2Var3.a(new e2(l1Var4.a, 262144));
                            }
                            l1Var5 = (l1) n1a.c(sk6Var2.n(), mk6.u);
                            if (l1Var5 != null) {
                                i2Var3.a(new e2(l1Var5.a, 524288));
                            }
                            l1Var6 = (l1) n1a.c(sk6Var2.n(), mk6.v);
                            if (l1Var6 != null) {
                                i2Var3.a(new e2(l1Var6.a, 1048576));
                            }
                            nk6VarN = sk6Var2.n();
                            yk6Var3 = mk6.x;
                            if (nk6VarN.U.c(yk6Var3)) {
                                list2 = (List) sk6Var2.n().e(yk6Var3);
                                size5 = list2.size();
                                kx4Var3 = kx4Var2;
                                i10 = kx4Var3.b;
                                if (size5 < i10) {
                                    ev2.r(j33.m(i10, "Can't have more than ", " custom actions for one widget"));
                                    return i2Var2;
                                }
                                hy6Var3 = new hy6(0);
                                ux4VarA = z85.a();
                                hy6Var4 = hy6Var2;
                                if (hy6Var4.U) {
                                    us9.b(hy6Var4);
                                }
                                if (e69.a(hy6Var4.X, i8, hy6Var4.V) < 0) {
                                    z4 = false;
                                }
                                if (z4) {
                                    ux4Var = (ux4) hy6Var4.b(i8);
                                    kx4Var4 = new kx4();
                                    iArr = kx4Var3.a;
                                    i12 = kx4Var3.b;
                                    while (i13 < i12) {
                                        kx4Var4.a(iArr[i13]);
                                    }
                                    arrayList3 = new ArrayList();
                                    size7 = list2.size();
                                    i14 = 0;
                                    while (i14 < size7) {
                                        us1Var = (us1) list2.get(i14);
                                        ux4Var.getClass();
                                        int i45 = size7;
                                        if (ux4Var.d(us1Var.a()) >= 0) {
                                            strA = us1Var.a();
                                            iD3 = ux4Var.d(strA);
                                            if (iD3 >= 0) {
                                                throw new NoSuchElementException("There is no key " + ((Object) strA) + " in the map");
                                            }
                                            int i46 = ux4Var.c[iD3];
                                            hy6Var3.d(i46, us1Var.a());
                                            ux4VarA.g(i46, us1Var.a());
                                            kx4Var4.e(i46);
                                            i2Var3.a(new e2(us1Var.a(), i46));
                                        } else {
                                            arrayList3.add(us1Var);
                                        }
                                        i14++;
                                        size7 = i45;
                                        ux4Var = ux4Var;
                                    }
                                    size8 = arrayList3.size();
                                    while (i15 < size8) {
                                        us1 us1Var4 = (us1) arrayList3.get(i15);
                                        int iC3 = kx4Var4.c(i15);
                                        hy6Var3.d(iC3, us1Var4.a());
                                        ux4VarA.g(iC3, us1Var4.a());
                                        i2Var3.a(new e2(us1Var4.a(), iC3));
                                    }
                                } else {
                                    size6 = list2.size();
                                    while (i11 < size6) {
                                        us1 us1Var5 = (us1) list2.get(i11);
                                        int iC4 = kx4Var3.c(i11);
                                        hy6Var3.d(iC4, us1Var5.a());
                                        ux4VarA.g(iC4, us1Var5.a());
                                        i2Var3.a(new e2(us1Var5.a(), iC4));
                                    }
                                }
                                r7.l0.d(i8, hy6Var3);
                                hy6Var4.d(i8, ux4VarA);
                            }
                        }
                        r6.setScreenReaderFocusable(c2a.f(sk6Var2, resources));
                        iD = r7.v0.d(i8);
                        if (iD != -1) {
                            riVarC2 = r1a.c(ucVar2.getAndroidViewsHandler$ui(), iD);
                            if (riVarC2 != null) {
                                r6.setTraversalBefore(riVarC2);
                                ucVar = ucVar2;
                            } else {
                                ucVar = ucVar2;
                                r6.setTraversalBefore(ucVar, iD);
                            }
                            ?? r11 = i2Var2;
                            r7.e(i8, i2Var3, r7.x0, r11);
                            r4 = r11;
                        } else {
                            r4 = i2Var2;
                            ucVar = ucVar2;
                        }
                        iD2 = r7.w0.d(i8);
                        if (iD2 != -1) {
                            r6.setTraversalAfter(riVarC);
                            r7.e(i8, i2Var3, r7.y0, r4);
                        }
                        str2 = (String) n1a.c(sk6Var2.n(), yr9.b);
                        if (str2 != null) {
                            i2Var3.f(str2);
                        }
                        i2Var4 = i2Var3;
                        r10 = r7;
                    }
                    i2Var2 = null;
                    if (i == -1) {
                        parentForAccessibility = ucVar2.getParentForAccessibility();
                        if (parentForAccessibility instanceof View) {
                            r8 = (View) parentForAccessibility;
                        } else {
                            r8 = i2Var2;
                        }
                        i2Var.b = -1;
                        Obtain.setParent(r8);
                    } else {
                        sk6VarL = sk6Var6.l();
                        if (sk6VarL != null) {
                            ValueOf = Integer.valueOf(sk6VarL.f);
                        } else {
                            ValueOf = i2Var2;
                        }
                        if (ValueOf != 0) {
                            vv3.c("semanticsNode " + i + " has null parent");
                            ev2.q();
                            return null;
                        }
                        iIntValue = ValueOf.intValue();
                        if (iIntValue == ucVar2.getSemanticsOwner().a().f) {
                            iIntValue = -1;
                        }
                        i2Var.b = iIntValue;
                        Obtain.setParent(ucVar2, iIntValue);
                    }
                    i2Var.c = i;
                    Obtain.setSource(ucVar2, i);
                    Obtain.setBoundsInScreen(bdVar3.f(uk6Var2));
                    kx4Var = bd.H0;
                    jx4Var = bdVar3.D0;
                    hy6Var = bdVar3.m0;
                    resources = ucVar2.getContext().getResources();
                    i2Var.f("android.view.View");
                    nk6Var = sk6Var6.d;
                    hy4Var = nk6Var.U;
                    if (hy4Var.c(wk6.G)) {
                        i2Var.f("android.widget.EditText");
                    }
                    if (hy4Var.c(wk6.C)) {
                        i2Var.f("android.widget.TextView");
                    }
                    objG = hy4Var.g(wk6.z);
                    if (objG == null) {
                        objG = i2Var2;
                    }
                    y76Var = (y76) objG;
                    if (y76Var != null) {
                        i34 = y76Var.a;
                        if (sk6Var6.o()) {
                            hy6Var2 = hy6Var;
                            i35 = 4;
                            kx4Var2 = kx4Var;
                            if (sk6Var6.i((4 & 1) != 0 ? !sk6Var6.b : false, (4 & 2) == 0).isEmpty()) {
                            }
                        } else {
                            hy6Var2 = hy6Var;
                            i35 = 4;
                            kx4Var2 = kx4Var;
                        }
                        if (i34 == i35) {
                            Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                        } else if (i34 == 2) {
                            Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                        } else {
                            strD = r1a.d(i34);
                            if (i34 == 5) {
                                i2Var.f(strD);
                            } else {
                                i2Var.f(strD);
                            }
                        }
                    } else {
                        kx4Var2 = kx4Var;
                        hy6Var2 = hy6Var;
                    }
                    Obtain.setPackageName(ucVar2.getContext().getPackageName());
                    Obtain.setImportantForAccessibility(wr9.h(sk6Var6));
                    if (i2 >= 34) {
                        zJ = w1.j(accessibilityManager);
                    } else {
                        zJ = true;
                    }
                    listI = sk6Var6.i((4 & 1) != 0 ? !sk6Var6.b : false, (4 & 2) == 0);
                    size = listI.size();
                    z = zJ;
                    i4 = 0;
                    i5 = 0;
                    while (i5 < size) {
                        List list6 = listI;
                        sk6Var4 = (sk6) listI.get(i5);
                        int i310 = size;
                        jx3VarN = bdVar3.n();
                        int i311 = i5;
                        i33 = sk6Var4.f;
                        if (jx3VarN.a(i33)) {
                            riVar = ucVar2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(sk6Var4.c);
                            if (i33 != -1) {
                                if (riVar != null) {
                                    Obtain.addChild(riVar);
                                } else {
                                    uk6Var = (uk6) bdVar3.n().b(i33);
                                    if (uk6Var != null) {
                                        zD2 = false;
                                    } else {
                                        zD2 = false;
                                    }
                                    if (z) {
                                        Obtain.addChild(ucVar2, i33);
                                    } else {
                                        Obtain.addChild(ucVar2, i33);
                                    }
                                }
                                jx4Var.f(i33, i4);
                                i4++;
                            }
                        }
                        i5 = i311 + 1;
                        size = i310;
                        listI = list6;
                    }
                    i6 = bdVar3.e0;
                    accessibilityNodeInfo = i2Var.a;
                    if (i == i6) {
                        accessibilityNodeInfo.setAccessibilityFocused(true);
                        i2Var.a(e2.e);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        i2Var.a(e2.d);
                    }
                    nmVarE = c2a.e(sk6Var6);
                    if (nmVarE != null) {
                        ucVar2.getFontFamilyResolver();
                        density = ucVar2.getDensity();
                        uu4Var = bdVar3.z0;
                        String str4 = nmVarE.V;
                        list4 = nmVarE.U;
                        spannableString = new SpannableString(str4);
                        arrayList4 = nmVarE.W;
                        if (arrayList4 != null) {
                            size15 = arrayList4.size();
                            i26 = 0;
                            while (i26 < size15) {
                                ArrayList arrayList9 = arrayList4;
                                mm mmVar9 = (mm) arrayList4.get(i26);
                                int i312 = size15;
                                px6 px6Var2 = (px6) mmVar9.a;
                                int i47 = i26;
                                i27 = mmVar9.b;
                                i28 = mmVar9.c;
                                bd bdVar6 = bdVar3;
                                jA = px6Var2.a.a();
                                y76 y76Var5 = y76Var;
                                nk6 nk6Var6 = nk6Var;
                                long j3 = px6Var2.b;
                                n63Var = px6Var2.c;
                                j63Var = px6Var2.d;
                                dc7Var = px6Var2.j;
                                jx4 jx4Var4 = jx4Var;
                                kf4 kf4Var2 = px6Var2.k;
                                sk6 sk6Var8 = sk6Var6;
                                hy4 hy4Var6 = hy4Var;
                                j = px6Var2.l;
                                ga7Var = px6Var2.m;
                                cc7Var = px6Var2.a;
                                AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfo;
                                if (ef1.d(jA, cc7Var.a())) {
                                    mg1Var = cc7Var;
                                } else if (jA != 16) {
                                    mg1Var = new mg1(jA);
                                } else {
                                    mg1Var = bc7.a;
                                }
                                i5a.d(spannableString, mg1Var.a(), i27, i28);
                                spannableString3 = spannableString;
                                i5a.e(spannableString3, j3, density, i27, i28);
                                if (n63Var == null) {
                                    if (n63Var == null) {
                                        n63Var2 = n63.a0;
                                    } else {
                                        n63Var2 = n63Var;
                                    }
                                    if (j63Var != null) {
                                        i29 = j63Var.a;
                                    } else {
                                        i29 = 0;
                                    }
                                    if (n63Var2.compareTo(n63.X) >= 0) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (i29 == 1) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (!z8) {
                                        if (z7) {
                                            i30 = 1;
                                        } else if (z8) {
                                            i30 = 2;
                                        } else {
                                            i30 = 0;
                                        }
                                    } else if (z7) {
                                        i30 = 1;
                                    } else if (z8) {
                                        i30 = 2;
                                    } else {
                                        i30 = 0;
                                    }
                                    StyleSpan styleSpan2 = new StyleSpan(i30);
                                    i31 = 33;
                                    spannableString3.setSpan(styleSpan2, i27, i28, 33);
                                } else {
                                    if (n63Var == null) {
                                        n63Var2 = n63.a0;
                                    } else {
                                        n63Var2 = n63Var;
                                    }
                                    if (j63Var != null) {
                                        i29 = j63Var.a;
                                    } else {
                                        i29 = 0;
                                    }
                                    if (n63Var2.compareTo(n63.X) >= 0) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (i29 == 1) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (!z8) {
                                        if (z7) {
                                            i30 = 1;
                                        } else if (z8) {
                                            i30 = 2;
                                        } else {
                                            i30 = 0;
                                        }
                                    } else if (z7) {
                                        i30 = 1;
                                    } else if (z8) {
                                        i30 = 2;
                                    } else {
                                        i30 = 0;
                                    }
                                    StyleSpan styleSpan3 = new StyleSpan(i30);
                                    i31 = 33;
                                    spannableString3.setSpan(styleSpan3, i27, i28, 33);
                                }
                                if (ga7Var != null) {
                                    i32 = ga7Var.a;
                                    if ((i32 | 1) == i32) {
                                        spannableString3.setSpan(new UnderlineSpan(), i27, i28, i31);
                                    }
                                    if ((i32 | 2) == i32) {
                                        spannableString3.setSpan(new StrikethroughSpan(), i27, i28, i31);
                                    }
                                }
                                if (dc7Var != null) {
                                    spannableString3.setSpan(new ScaleXSpan(dc7Var.a), i27, i28, i31);
                                }
                                i5a.f(spannableString3, kf4Var2, i27, i28);
                                if (j != 16) {
                                    spannableString3.setSpan(new BackgroundColorSpan(hw4.j(j)), i27, i28, i31);
                                }
                                i26 = i47 + 1;
                                spannableString = spannableString3;
                                accessibilityNodeInfo = accessibilityNodeInfo3;
                                arrayList4 = arrayList9;
                                size15 = i312;
                                bdVar3 = bdVar6;
                                nk6Var = nk6Var6;
                                y76Var = y76Var5;
                                jx4Var = jx4Var4;
                                sk6Var6 = sk6Var8;
                                hy4Var = hy4Var6;
                            }
                        }
                        bdVar = bdVar3;
                        sk6Var = sk6Var6;
                        hy4Var2 = hy4Var;
                        jx4Var2 = jx4Var;
                        y76Var2 = y76Var;
                        nk6Var2 = nk6Var;
                        spannableString2 = spannableString;
                        r6 = accessibilityNodeInfo;
                        int length4 = str4.length();
                        arrayList5 = kr2.U;
                        if (list4 != null) {
                            arrayList6 = new ArrayList(list4.size());
                            size14 = list4.size();
                            while (i25 < size14) {
                                Object obj5 = list4.get(i25);
                                mmVar5 = (mm) obj5;
                                if (!(mmVar5.a instanceof ts7)) {
                                }
                            }
                        } else {
                            arrayList6 = arrayList5;
                        }
                        size9 = arrayList6.size();
                        while (i16 < size9) {
                            mm mmVar10 = (mm) arrayList6.get(i16);
                            ts7Var = (ts7) mmVar10.a;
                            i23 = mmVar10.b;
                            i24 = mmVar10.c;
                            if (ts7Var instanceof ts7) {
                                ev2.m();
                                return i2Var2;
                            }
                            spannableString2.setSpan(new TtsSpan.VerbatimBuilder(ts7Var.a).build(), i23, i24, 33);
                        }
                        int length5 = str4.length();
                        if (list4 != null) {
                            arrayList7 = new ArrayList(list4.size());
                            size13 = list4.size();
                            while (i22 < size13) {
                                Object obj6 = list4.get(i22);
                                mmVar4 = (mm) obj6;
                                if (!(mmVar4.a instanceof oo7)) {
                                }
                            }
                        } else {
                            arrayList7 = arrayList5;
                        }
                        size10 = arrayList7.size();
                        while (i17 < size10) {
                            mm mmVar11 = (mm) arrayList7.get(i17);
                            oo7Var = (oo7) mmVar11.a;
                            int i48 = mmVar11.b;
                            int i49 = mmVar11.c;
                            weakHashMap3 = (WeakHashMap) uu4Var.V;
                            uRLSpan2 = weakHashMap3.get(oo7Var);
                            if (uRLSpan2 == null) {
                                uRLSpan2 = new URLSpan(oo7Var.a);
                                weakHashMap3.put(oo7Var, uRLSpan2);
                            }
                            spannableString2.setSpan((URLSpan) uRLSpan2, i48, i49, 33);
                        }
                        int length6 = str4.length();
                        if (list4 != null) {
                            arrayList5 = new ArrayList(list4.size());
                            size12 = list4.size();
                            while (i21 < size12) {
                                Object obj7 = list4.get(i21);
                                mmVar3 = (mm) obj7;
                                if (!(mmVar3.a instanceof ld4)) {
                                }
                            }
                        }
                        size11 = arrayList5.size();
                        while (i18 < size11) {
                            mmVar = (mm) arrayList5.get(i18);
                            i19 = mmVar.b;
                            obj = mmVar.a;
                            i20 = mmVar.c;
                            if (i19 != i20) {
                                ld4Var = (ld4) obj;
                                if (ld4Var instanceof kd4) {
                                    obj.getClass();
                                    kd4Var = (kd4) obj;
                                    mmVar2 = new mm(kd4Var, i19, i20);
                                    weakHashMap2 = (WeakHashMap) uu4Var.W;
                                    uRLSpan = weakHashMap2.get(mmVar2);
                                    if (uRLSpan == null) {
                                        uRLSpan = new URLSpan(kd4Var.a);
                                        weakHashMap2.put(mmVar2, uRLSpan);
                                    }
                                    spannableString2.setSpan((URLSpan) uRLSpan, i19, i20, 33);
                                } else {
                                    weakHashMap = (WeakHashMap) uu4Var.X;
                                    ak1Var = weakHashMap.get(mmVar);
                                    if (ak1Var == null) {
                                        ak1Var = new ak1(ld4Var);
                                        weakHashMap.put(mmVar, ak1Var);
                                    }
                                    spannableString2.setSpan((ClickableSpan) ak1Var, i19, i20, 33);
                                }
                            }
                        }
                        r0 = (SpannableString) bd.K(spannableString2);
                    } else {
                        bdVar = bdVar3;
                        sk6Var = sk6Var6;
                        hy4Var2 = hy4Var;
                        jx4Var2 = jx4Var;
                        y76Var2 = y76Var;
                        nk6Var2 = nk6Var;
                        i2Var = i2Var;
                        r0 = i2Var2;
                        r6 = accessibilityNodeInfo;
                    }
                    r6.setText(r0);
                    yk6Var = wk6.O;
                    hy4Var3 = hy4Var2;
                    if (hy4Var3.c(yk6Var)) {
                        Obtain.setContentInvalid(true);
                        objG10 = hy4Var3.g(yk6Var);
                        if (objG10 == null) {
                            objG10 = i2Var2;
                        }
                        Obtain.setError((CharSequence) objG10);
                    }
                    sk6Var2 = sk6Var;
                    r6.setStateDescription(c2a.d(sk6Var2, resources));
                    Obtain.setCheckable(c2a.c(sk6Var2));
                    objG2 = hy4Var3.g(wk6.L);
                    if (objG2 == null) {
                        objG2 = i2Var2;
                    }
                    bg7Var = (bg7) objG2;
                    if (bg7Var != null) {
                        if (bg7Var == bg7.U) {
                            r6.setChecked(true);
                        } else if (bg7Var == bg7.V) {
                            r6.setChecked(false);
                        }
                    }
                    objG3 = hy4Var3.g(wk6.K);
                    if (objG3 == null) {
                        objG3 = i2Var2;
                    }
                    bool = (Boolean) objG3;
                    if (bool != null) {
                        zBooleanValue2 = bool.booleanValue();
                        if (y76Var2 == null) {
                            y76Var3 = y76Var2;
                            i7 = 4;
                        } else {
                            y76Var3 = y76Var2;
                            i7 = 4;
                            if (y76Var3.a == 4) {
                                Obtain.setSelected(zBooleanValue2);
                            }
                        }
                        r6.setChecked(zBooleanValue2);
                    } else {
                        y76Var3 = y76Var2;
                        i7 = 4;
                    }
                    nk6Var3 = nk6Var2;
                    if (nk6Var3.W) {
                        list = (List) n1a.c(nk6Var3, wk6.a);
                        if (list != null) {
                            r3 = (String) df1.H(list);
                        } else {
                            r3 = i2Var2;
                        }
                        Obtain.setContentDescription(r3);
                    } else {
                        list = (List) n1a.c(nk6Var3, wk6.a);
                        if (list != null) {
                            r3 = (String) df1.H(list);
                        } else {
                            r3 = i2Var2;
                        }
                        Obtain.setContentDescription(r3);
                    }
                    str = (String) n1a.c(nk6Var3, wk6.A);
                    if (str != null) {
                        sk6VarL3 = sk6Var2;
                        while (true) {
                            if (sk6VarL3 != null) {
                                zBooleanValue = false;
                                break;
                            }
                            nk6Var4 = sk6VarL3.d;
                            hy4Var4 = nk6Var4.U;
                            yk6Var5 = yr9.a;
                            if (hy4Var4.c(yk6Var5)) {
                                zBooleanValue = ((Boolean) nk6Var4.e(yk6Var5)).booleanValue();
                                break;
                            }
                            sk6VarL3 = sk6VarL3.l();
                        }
                        if (zBooleanValue) {
                            Obtain.setViewIdResourceName(str);
                        }
                    }
                    if (((mm7) n1a.c(nk6Var3, wk6.h)) != null) {
                        r6.setHeading(true);
                    }
                    if (((mm7) n1a.c(nk6Var3, wk6.i)) != null) {
                        Obtain.setTextEntryKey(true);
                    }
                    i8 = i;
                    if (i8 != -1) {
                        iD4 = jx4Var2.d(sk6Var2.f);
                        if (iD4 != -1) {
                            Obtain.setDrawingOrder(iD4);
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    Obtain.setPassword(hy4Var3.c(wk6.N));
                    Object objC2 = n1a.c(nk6Var3, wk6.Q);
                    bool2 = Boolean.TRUE;
                    Obtain.setEditable(oz3.d(objC2, bool2));
                    num = (Integer) n1a.c(nk6Var3, wk6.R);
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    Obtain.setMaxTextLength(iIntValue2);
                    Obtain.setEnabled(c2a.a(sk6Var2));
                    yk6Var2 = wk6.l;
                    Obtain.setFocusable(hy4Var3.c(yk6Var2));
                    if (Obtain.isFocusable()) {
                        Obtain.setFocused(((Boolean) nk6Var3.e(yk6Var2)).booleanValue());
                        if (Obtain.isFocused()) {
                            r6.addAction(2);
                            bd bdVar7 = bdVar;
                            bdVar7.f0 = i8;
                            bdVar2 = bdVar7;
                        } else {
                            r7 = bdVar;
                            z2 = true;
                            r6.addAction(1);
                        }
                        r6.setVisibleToUser(wr9.g(sk6Var2) ^ z2);
                        if (sk6Var2.o()) {
                            sk6VarL2 = sk6Var2.l();
                            sk6VarL2.getClass();
                        } else {
                            sk6VarL2 = sk6Var2;
                        }
                        if (sk6VarL2.m().g()) {
                            z3 = false;
                            r6.setVisibleToUser(false);
                        } else {
                            z3 = false;
                        }
                        if (((te4) n1a.c(nk6Var3, wk6.k)) != null) {
                            Obtain.setLiveRegion(2);
                        }
                        r6.setClickable(z3);
                        l1Var = (l1) n1a.c(nk6Var3, mk6.b);
                        if (l1Var != null) {
                            boolean zD6 = oz3.d(n1a.c(nk6Var3, wk6.K), bool2);
                            if (y76Var3 == null) {
                            }
                            if (z5) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            r6.setClickable(z6);
                            if (c2a.a(sk6Var2)) {
                                i2Var3 = i2Var;
                            } else {
                                i2Var3 = i2Var;
                            }
                        } else {
                            i2Var3 = i2Var;
                        }
                        r6.setLongClickable(false);
                        l1Var2 = (l1) n1a.c(nk6Var3, mk6.c);
                        if (l1Var2 != null) {
                            r6.setLongClickable(true);
                            if (c2a.a(sk6Var2)) {
                                i2Var3.a(new e2(l1Var2.a, 32));
                            }
                        }
                        l1Var3 = (l1) n1a.c(nk6Var3, mk6.q);
                        if (l1Var3 != null) {
                            i2Var3.a(new e2(l1Var3.a, 16384));
                        }
                        if (c2a.a(sk6Var2)) {
                            l1Var9 = (l1) n1a.c(nk6Var3, mk6.k);
                            if (l1Var9 != null) {
                                i2Var3.a(new e2(l1Var9.a, 2097152));
                            }
                            l1Var10 = (l1) n1a.c(nk6Var3, mk6.p);
                            if (l1Var10 != null) {
                                i2Var3.a(new e2(l1Var10.a, android.R.id.accessibilityActionImeEnter));
                            }
                            l1Var11 = (l1) n1a.c(nk6Var3, mk6.r);
                            if (l1Var11 != null) {
                                i2Var3.a(new e2(l1Var11.a, ShadeBlockUserService.DISABLE_EXPAND));
                            }
                            l1Var12 = (l1) n1a.c(nk6Var3, mk6.s);
                            if (l1Var12 != null) {
                                primaryClipDescription = ((fw3) ucVar2.getClipboardManager()).l().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    i2Var3.a(new e2(l1Var12.a, 32768));
                                }
                            }
                        }
                        strO = bd.o(sk6Var2);
                        if (strO != null) {
                            Obtain.setTextSelection(r7.m(sk6Var2), r7.l(sk6Var2));
                            l1Var8 = (l1) n1a.c(nk6Var3, mk6.j);
                            if (l1Var8 != null) {
                                r9 = l1Var8.a;
                            } else {
                                r9 = i2Var2;
                            }
                            i2Var3.a(new e2((String) r9, 131072));
                            r6.addAction(256);
                            r6.addAction(512);
                            r6.setMovementGranularities(11);
                            list3 = (List) n1a.c(nk6Var3, wk6.a);
                            if (list3 != null) {
                                U = u64Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = i2Var2;
                                        break;
                                    }
                                    nk6VarW2 = U.w();
                                    if (nk6VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                } else {
                                    nk6VarW = U.w();
                                    if (nk6VarW != null) {
                                        objG9 = nk6VarW.U.g(wk6.l);
                                        if (objG9 == null) {
                                            objG9 = i2Var2;
                                        }
                                        zD = oz3.d(objG9, Boolean.TRUE);
                                    } else {
                                        zD = false;
                                    }
                                    if (zD) {
                                        r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                    }
                                }
                            } else {
                                U = u64Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = i2Var2;
                                        break;
                                    }
                                    nk6VarW2 = U.w();
                                    if (nk6VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                } else {
                                    nk6VarW = U.w();
                                    if (nk6VarW != null) {
                                        objG9 = nk6VarW.U.g(wk6.l);
                                        if (objG9 == null) {
                                            objG9 = i2Var2;
                                        }
                                        zD = oz3.d(objG9, Boolean.TRUE);
                                    } else {
                                        zD = false;
                                    }
                                    if (zD) {
                                        r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceE = i2Var3.e();
                        if (charSequenceE != null) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (hy4Var3.c(wk6.A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (hy4Var3.c(wk6.S)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        Obtain.setAvailableExtraData(arrayList);
                        bw5Var = (bw5) n1a.c(nk6Var3, wk6.c);
                        if (bw5Var != null) {
                            be1Var = bw5Var.b;
                            f = bw5Var.a;
                            yk6Var4 = mk6.i;
                            if (hy4Var3.c(yk6Var4)) {
                                i2Var3.f("android.widget.SeekBar");
                            } else {
                                i2Var3.f("android.widget.ProgressBar");
                            }
                            if (bw5Var != bw5.d) {
                                Obtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, be1Var.a, be1Var.b, f));
                            }
                            if (hy4Var3.c(yk6Var4)) {
                                f2 = be1Var.b;
                                f3 = be1Var.a;
                                if (f2 < f3) {
                                    f2 = f3;
                                }
                                if (f < f2) {
                                    i2Var3.a(e2.f);
                                }
                                fFloatValue = Float.valueOf(be1Var.a).floatValue();
                                fFloatValue2 = Float.valueOf(be1Var.b).floatValue();
                                if (fFloatValue > fFloatValue2) {
                                    fFloatValue = fFloatValue2;
                                }
                                if (f > fFloatValue) {
                                    i2Var3.a(e2.g);
                                }
                            }
                        }
                        if (c2a.a(sk6Var2)) {
                            objG8 = sk6Var2.d.U.g(mk6.i);
                            if (objG8 == null) {
                                objG8 = i2Var2;
                            }
                            l1Var7 = (l1) objG8;
                            if (l1Var7 != null) {
                                i2Var3.a(new e2(l1Var7.a, android.R.id.accessibilityActionSetProgress));
                            }
                        }
                        objG4 = sk6Var2.k().U.g(wk6.f);
                        if (objG4 == null) {
                            objG4 = i2Var2;
                        }
                        ve1Var = (ve1) objG4;
                        if (ve1Var != null) {
                            r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(ve1Var.a, ve1Var.b, false, 0));
                        } else {
                            arrayList2 = new ArrayList();
                            objG5 = sk6Var2.k().U.g(wk6.e);
                            if (objG5 == null) {
                                objG5 = i2Var2;
                            }
                            if (objG5 != null) {
                                listI2 = sk6Var2.i((4 & 1) != 0 ? !sk6Var2.b : false, (4 & 2) == 0);
                                size4 = listI2.size();
                                while (i9 < size4) {
                                    sk6Var3 = (sk6) listI2.get(i9);
                                    if (sk6Var3.k().U.c(wk6.K)) {
                                        arrayList2.add(sk6Var3);
                                    }
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                zA = iz8.a(arrayList2);
                                if (zA) {
                                    size2 = 1;
                                } else {
                                    size2 = arrayList2.size();
                                }
                                if (zA) {
                                    size3 = arrayList2.size();
                                } else {
                                    size3 = 1;
                                }
                                r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                            }
                        }
                        iz8.e(i2Var3, sk6Var2);
                        le6Var = (le6) n1a.c(sk6Var2.n(), wk6.v);
                        l1 l1Var15 = (l1) n1a.c(sk6Var2.n(), mk6.d);
                        if (le6Var != null) {
                            objG6 = sk6Var2.k().U.g(wk6.f);
                            if (objG6 == null) {
                                objG6 = i2Var2;
                            }
                            if (objG6 == null) {
                                objG7 = sk6Var2.k().U.g(wk6.e);
                                if (objG7 == null) {
                                    objG7 = i2Var2;
                                }
                                if (objG7 == null) {
                                    i2Var3.f("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) le6Var.b.c()).floatValue() > 0.0f) {
                                r6.setScrollable(true);
                            }
                            if (c2a.a(sk6Var2)) {
                                zU = bd.u(le6Var);
                                d64Var = d64.V;
                                if (zU) {
                                    i2Var3.a(e2.f);
                                    u64Var = u64Var2;
                                    if (u64Var.t0 == d64Var) {
                                        e2Var2 = e2.i;
                                    } else {
                                        e2Var2 = e2.k;
                                    }
                                    i2Var3.a(e2Var2);
                                } else {
                                    u64Var = u64Var2;
                                }
                                if (bd.t(le6Var)) {
                                    i2Var3.a(e2.g);
                                    if (u64Var.t0 == d64Var) {
                                        e2Var = e2.k;
                                    } else {
                                        e2Var = e2.i;
                                    }
                                    i2Var3.a(e2Var);
                                }
                            }
                        }
                        le6Var2 = (le6) n1a.c(sk6Var2.n(), wk6.w);
                        if (le6Var2 != null) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        b2a.b(i2Var3, sk6Var2);
                        r6.setPaneTitle((CharSequence) n1a.c(sk6Var2.n(), wk6.d));
                        if (c2a.a(sk6Var2)) {
                            l1Var4 = (l1) n1a.c(sk6Var2.n(), mk6.t);
                            if (l1Var4 != null) {
                                i2Var3.a(new e2(l1Var4.a, 262144));
                            }
                            l1Var5 = (l1) n1a.c(sk6Var2.n(), mk6.u);
                            if (l1Var5 != null) {
                                i2Var3.a(new e2(l1Var5.a, 524288));
                            }
                            l1Var6 = (l1) n1a.c(sk6Var2.n(), mk6.v);
                            if (l1Var6 != null) {
                                i2Var3.a(new e2(l1Var6.a, 1048576));
                            }
                            nk6VarN = sk6Var2.n();
                            yk6Var3 = mk6.x;
                            if (nk6VarN.U.c(yk6Var3)) {
                                list2 = (List) sk6Var2.n().e(yk6Var3);
                                size5 = list2.size();
                                kx4Var3 = kx4Var2;
                                i10 = kx4Var3.b;
                                if (size5 < i10) {
                                    ev2.r(j33.m(i10, "Can't have more than ", " custom actions for one widget"));
                                    return i2Var2;
                                }
                                hy6Var3 = new hy6(0);
                                ux4VarA = z85.a();
                                hy6Var4 = hy6Var2;
                                if (hy6Var4.U) {
                                    us9.b(hy6Var4);
                                }
                                if (e69.a(hy6Var4.X, i8, hy6Var4.V) < 0) {
                                    z4 = false;
                                }
                                if (z4) {
                                    ux4Var = (ux4) hy6Var4.b(i8);
                                    kx4Var4 = new kx4();
                                    iArr = kx4Var3.a;
                                    i12 = kx4Var3.b;
                                    while (i13 < i12) {
                                        kx4Var4.a(iArr[i13]);
                                    }
                                    arrayList3 = new ArrayList();
                                    size7 = list2.size();
                                    i14 = 0;
                                    while (i14 < size7) {
                                        us1Var = (us1) list2.get(i14);
                                        ux4Var.getClass();
                                        int i410 = size7;
                                        if (ux4Var.d(us1Var.a()) >= 0) {
                                            strA = us1Var.a();
                                            iD3 = ux4Var.d(strA);
                                            if (iD3 >= 0) {
                                                throw new NoSuchElementException("There is no key " + ((Object) strA) + " in the map");
                                            }
                                            int i411 = ux4Var.c[iD3];
                                            hy6Var3.d(i411, us1Var.a());
                                            ux4VarA.g(i411, us1Var.a());
                                            kx4Var4.e(i411);
                                            i2Var3.a(new e2(us1Var.a(), i411));
                                        } else {
                                            arrayList3.add(us1Var);
                                        }
                                        i14++;
                                        size7 = i410;
                                        ux4Var = ux4Var;
                                    }
                                    size8 = arrayList3.size();
                                    while (i15 < size8) {
                                        us1 us1Var6 = (us1) arrayList3.get(i15);
                                        int iC5 = kx4Var4.c(i15);
                                        hy6Var3.d(iC5, us1Var6.a());
                                        ux4VarA.g(iC5, us1Var6.a());
                                        i2Var3.a(new e2(us1Var6.a(), iC5));
                                    }
                                } else {
                                    size6 = list2.size();
                                    while (i11 < size6) {
                                        us1 us1Var7 = (us1) list2.get(i11);
                                        int iC6 = kx4Var3.c(i11);
                                        hy6Var3.d(iC6, us1Var7.a());
                                        ux4VarA.g(iC6, us1Var7.a());
                                        i2Var3.a(new e2(us1Var7.a(), iC6));
                                    }
                                }
                                r7.l0.d(i8, hy6Var3);
                                hy6Var4.d(i8, ux4VarA);
                            }
                        }
                        r6.setScreenReaderFocusable(c2a.f(sk6Var2, resources));
                        iD = r7.v0.d(i8);
                        if (iD != -1) {
                            riVarC2 = r1a.c(ucVar2.getAndroidViewsHandler$ui(), iD);
                            if (riVarC2 != null) {
                                r6.setTraversalBefore(riVarC2);
                                ucVar = ucVar2;
                            } else {
                                ucVar = ucVar2;
                                r6.setTraversalBefore(ucVar, iD);
                            }
                            ?? r12 = i2Var2;
                            r7.e(i8, i2Var3, r7.x0, r12);
                            r4 = r12;
                        } else {
                            r4 = i2Var2;
                            ucVar = ucVar2;
                        }
                        iD2 = r7.w0.d(i8);
                        if (iD2 != -1) {
                            r6.setTraversalAfter(riVarC);
                            r7.e(i8, i2Var3, r7.y0, r4);
                        }
                        str2 = (String) n1a.c(sk6Var2.n(), yr9.b);
                        if (str2 != null) {
                            i2Var3.f(str2);
                        }
                        i2Var4 = i2Var3;
                        r10 = r7;
                    } else {
                        bdVar2 = bdVar;
                    }
                    z2 = true;
                    r7 = bdVar2;
                    r6.setVisibleToUser(wr9.g(sk6Var2) ^ z2);
                    if (sk6Var2.o()) {
                        sk6VarL2 = sk6Var2.l();
                        sk6VarL2.getClass();
                    } else {
                        sk6VarL2 = sk6Var2;
                    }
                    if (sk6VarL2.m().g()) {
                        z3 = false;
                        r6.setVisibleToUser(false);
                    } else {
                        z3 = false;
                    }
                    if (((te4) n1a.c(nk6Var3, wk6.k)) != null) {
                        Obtain.setLiveRegion(2);
                    }
                    r6.setClickable(z3);
                    l1Var = (l1) n1a.c(nk6Var3, mk6.b);
                    if (l1Var != null) {
                        boolean zD7 = oz3.d(n1a.c(nk6Var3, wk6.K), bool2);
                        if (y76Var3 == null) {
                        }
                        if (z5) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        r6.setClickable(z6);
                        if (c2a.a(sk6Var2)) {
                            i2Var3 = i2Var;
                        } else {
                            i2Var3 = i2Var;
                        }
                    } else {
                        i2Var3 = i2Var;
                    }
                    r6.setLongClickable(false);
                    l1Var2 = (l1) n1a.c(nk6Var3, mk6.c);
                    if (l1Var2 != null) {
                        r6.setLongClickable(true);
                        if (c2a.a(sk6Var2)) {
                            i2Var3.a(new e2(l1Var2.a, 32));
                        }
                    }
                    l1Var3 = (l1) n1a.c(nk6Var3, mk6.q);
                    if (l1Var3 != null) {
                        i2Var3.a(new e2(l1Var3.a, 16384));
                    }
                    if (c2a.a(sk6Var2)) {
                        l1Var9 = (l1) n1a.c(nk6Var3, mk6.k);
                        if (l1Var9 != null) {
                            i2Var3.a(new e2(l1Var9.a, 2097152));
                        }
                        l1Var10 = (l1) n1a.c(nk6Var3, mk6.p);
                        if (l1Var10 != null) {
                            i2Var3.a(new e2(l1Var10.a, android.R.id.accessibilityActionImeEnter));
                        }
                        l1Var11 = (l1) n1a.c(nk6Var3, mk6.r);
                        if (l1Var11 != null) {
                            i2Var3.a(new e2(l1Var11.a, ShadeBlockUserService.DISABLE_EXPAND));
                        }
                        l1Var12 = (l1) n1a.c(nk6Var3, mk6.s);
                        if (l1Var12 != null) {
                            primaryClipDescription = ((fw3) ucVar2.getClipboardManager()).l().getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                i2Var3.a(new e2(l1Var12.a, 32768));
                            }
                        }
                    }
                    strO = bd.o(sk6Var2);
                    if (strO != null) {
                        Obtain.setTextSelection(r7.m(sk6Var2), r7.l(sk6Var2));
                        l1Var8 = (l1) n1a.c(nk6Var3, mk6.j);
                        if (l1Var8 != null) {
                            r9 = l1Var8.a;
                        } else {
                            r9 = i2Var2;
                        }
                        i2Var3.a(new e2((String) r9, 131072));
                        r6.addAction(256);
                        r6.addAction(512);
                        r6.setMovementGranularities(11);
                        list3 = (List) n1a.c(nk6Var3, wk6.a);
                        if (list3 != null) {
                            U = u64Var2.u();
                            while (true) {
                                if (U == 0) {
                                    U = i2Var2;
                                    break;
                                }
                                nk6VarW2 = U.w();
                                if (nk6VarW2 == null) {
                                }
                                U = U.u();
                            }
                            if (U == 0) {
                                r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                            } else {
                                nk6VarW = U.w();
                                if (nk6VarW != null) {
                                    objG9 = nk6VarW.U.g(wk6.l);
                                    if (objG9 == null) {
                                        objG9 = i2Var2;
                                    }
                                    zD = oz3.d(objG9, Boolean.TRUE);
                                } else {
                                    zD = false;
                                }
                                if (zD) {
                                    r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                }
                            }
                        } else {
                            U = u64Var2.u();
                            while (true) {
                                if (U == 0) {
                                    U = i2Var2;
                                    break;
                                }
                                nk6VarW2 = U.w();
                                if (nk6VarW2 == null) {
                                }
                                U = U.u();
                            }
                            if (U == 0) {
                                r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                            } else {
                                nk6VarW = U.w();
                                if (nk6VarW != null) {
                                    objG9 = nk6VarW.U.g(wk6.l);
                                    if (objG9 == null) {
                                        objG9 = i2Var2;
                                    }
                                    zD = oz3.d(objG9, Boolean.TRUE);
                                } else {
                                    zD = false;
                                }
                                if (zD) {
                                    r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceE = i2Var3.e();
                    if (charSequenceE != null) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (hy4Var3.c(wk6.A)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (hy4Var3.c(wk6.S)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    Obtain.setAvailableExtraData(arrayList);
                    bw5Var = (bw5) n1a.c(nk6Var3, wk6.c);
                    if (bw5Var != null) {
                        be1Var = bw5Var.b;
                        f = bw5Var.a;
                        yk6Var4 = mk6.i;
                        if (hy4Var3.c(yk6Var4)) {
                            i2Var3.f("android.widget.SeekBar");
                        } else {
                            i2Var3.f("android.widget.ProgressBar");
                        }
                        if (bw5Var != bw5.d) {
                            Obtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, be1Var.a, be1Var.b, f));
                        }
                        if (hy4Var3.c(yk6Var4)) {
                            f2 = be1Var.b;
                            f3 = be1Var.a;
                            if (f2 < f3) {
                                f2 = f3;
                            }
                            if (f < f2) {
                                i2Var3.a(e2.f);
                            }
                            fFloatValue = Float.valueOf(be1Var.a).floatValue();
                            fFloatValue2 = Float.valueOf(be1Var.b).floatValue();
                            if (fFloatValue > fFloatValue2) {
                                fFloatValue = fFloatValue2;
                            }
                            if (f > fFloatValue) {
                                i2Var3.a(e2.g);
                            }
                        }
                    }
                    if (c2a.a(sk6Var2)) {
                        objG8 = sk6Var2.d.U.g(mk6.i);
                        if (objG8 == null) {
                            objG8 = i2Var2;
                        }
                        l1Var7 = (l1) objG8;
                        if (l1Var7 != null) {
                            i2Var3.a(new e2(l1Var7.a, android.R.id.accessibilityActionSetProgress));
                        }
                    }
                    objG4 = sk6Var2.k().U.g(wk6.f);
                    if (objG4 == null) {
                        objG4 = i2Var2;
                    }
                    ve1Var = (ve1) objG4;
                    if (ve1Var != null) {
                        r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(ve1Var.a, ve1Var.b, false, 0));
                    } else {
                        arrayList2 = new ArrayList();
                        objG5 = sk6Var2.k().U.g(wk6.e);
                        if (objG5 == null) {
                            objG5 = i2Var2;
                        }
                        if (objG5 != null) {
                            listI2 = sk6Var2.i((4 & 1) != 0 ? !sk6Var2.b : false, (4 & 2) == 0);
                            size4 = listI2.size();
                            while (i9 < size4) {
                                sk6Var3 = (sk6) listI2.get(i9);
                                if (sk6Var3.k().U.c(wk6.K)) {
                                    arrayList2.add(sk6Var3);
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            zA = iz8.a(arrayList2);
                            if (zA) {
                                size2 = 1;
                            } else {
                                size2 = arrayList2.size();
                            }
                            if (zA) {
                                size3 = arrayList2.size();
                            } else {
                                size3 = 1;
                            }
                            r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                        }
                    }
                    iz8.e(i2Var3, sk6Var2);
                    le6Var = (le6) n1a.c(sk6Var2.n(), wk6.v);
                    l1 l1Var16 = (l1) n1a.c(sk6Var2.n(), mk6.d);
                    if (le6Var != null) {
                        objG6 = sk6Var2.k().U.g(wk6.f);
                        if (objG6 == null) {
                            objG6 = i2Var2;
                        }
                        if (objG6 == null) {
                            objG7 = sk6Var2.k().U.g(wk6.e);
                            if (objG7 == null) {
                                objG7 = i2Var2;
                            }
                            if (objG7 == null) {
                                i2Var3.f("android.widget.HorizontalScrollView");
                            }
                        }
                        if (((Number) le6Var.b.c()).floatValue() > 0.0f) {
                            r6.setScrollable(true);
                        }
                        if (c2a.a(sk6Var2)) {
                            zU = bd.u(le6Var);
                            d64Var = d64.V;
                            if (zU) {
                                i2Var3.a(e2.f);
                                u64Var = u64Var2;
                                if (u64Var.t0 == d64Var) {
                                    e2Var2 = e2.i;
                                } else {
                                    e2Var2 = e2.k;
                                }
                                i2Var3.a(e2Var2);
                            } else {
                                u64Var = u64Var2;
                            }
                            if (bd.t(le6Var)) {
                                i2Var3.a(e2.g);
                                if (u64Var.t0 == d64Var) {
                                    e2Var = e2.k;
                                } else {
                                    e2Var = e2.i;
                                }
                                i2Var3.a(e2Var);
                            }
                        }
                    }
                    le6Var2 = (le6) n1a.c(sk6Var2.n(), wk6.w);
                    if (le6Var2 != null) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    b2a.b(i2Var3, sk6Var2);
                    r6.setPaneTitle((CharSequence) n1a.c(sk6Var2.n(), wk6.d));
                    if (c2a.a(sk6Var2)) {
                        l1Var4 = (l1) n1a.c(sk6Var2.n(), mk6.t);
                        if (l1Var4 != null) {
                            i2Var3.a(new e2(l1Var4.a, 262144));
                        }
                        l1Var5 = (l1) n1a.c(sk6Var2.n(), mk6.u);
                        if (l1Var5 != null) {
                            i2Var3.a(new e2(l1Var5.a, 524288));
                        }
                        l1Var6 = (l1) n1a.c(sk6Var2.n(), mk6.v);
                        if (l1Var6 != null) {
                            i2Var3.a(new e2(l1Var6.a, 1048576));
                        }
                        nk6VarN = sk6Var2.n();
                        yk6Var3 = mk6.x;
                        if (nk6VarN.U.c(yk6Var3)) {
                            list2 = (List) sk6Var2.n().e(yk6Var3);
                            size5 = list2.size();
                            kx4Var3 = kx4Var2;
                            i10 = kx4Var3.b;
                            if (size5 < i10) {
                                ev2.r(j33.m(i10, "Can't have more than ", " custom actions for one widget"));
                                return i2Var2;
                            }
                            hy6Var3 = new hy6(0);
                            ux4VarA = z85.a();
                            hy6Var4 = hy6Var2;
                            if (hy6Var4.U) {
                                us9.b(hy6Var4);
                            }
                            if (e69.a(hy6Var4.X, i8, hy6Var4.V) < 0) {
                                z4 = false;
                            }
                            if (z4) {
                                ux4Var = (ux4) hy6Var4.b(i8);
                                kx4Var4 = new kx4();
                                iArr = kx4Var3.a;
                                i12 = kx4Var3.b;
                                while (i13 < i12) {
                                    kx4Var4.a(iArr[i13]);
                                }
                                arrayList3 = new ArrayList();
                                size7 = list2.size();
                                i14 = 0;
                                while (i14 < size7) {
                                    us1Var = (us1) list2.get(i14);
                                    ux4Var.getClass();
                                    int i412 = size7;
                                    if (ux4Var.d(us1Var.a()) >= 0) {
                                        strA = us1Var.a();
                                        iD3 = ux4Var.d(strA);
                                        if (iD3 >= 0) {
                                            throw new NoSuchElementException("There is no key " + ((Object) strA) + " in the map");
                                        }
                                        int i413 = ux4Var.c[iD3];
                                        hy6Var3.d(i413, us1Var.a());
                                        ux4VarA.g(i413, us1Var.a());
                                        kx4Var4.e(i413);
                                        i2Var3.a(new e2(us1Var.a(), i413));
                                    } else {
                                        arrayList3.add(us1Var);
                                    }
                                    i14++;
                                    size7 = i412;
                                    ux4Var = ux4Var;
                                }
                                size8 = arrayList3.size();
                                while (i15 < size8) {
                                    us1 us1Var8 = (us1) arrayList3.get(i15);
                                    int iC7 = kx4Var4.c(i15);
                                    hy6Var3.d(iC7, us1Var8.a());
                                    ux4VarA.g(iC7, us1Var8.a());
                                    i2Var3.a(new e2(us1Var8.a(), iC7));
                                }
                            } else {
                                size6 = list2.size();
                                while (i11 < size6) {
                                    us1 us1Var9 = (us1) list2.get(i11);
                                    int iC8 = kx4Var3.c(i11);
                                    hy6Var3.d(iC8, us1Var9.a());
                                    ux4VarA.g(iC8, us1Var9.a());
                                    i2Var3.a(new e2(us1Var9.a(), iC8));
                                }
                            }
                            r7.l0.d(i8, hy6Var3);
                            hy6Var4.d(i8, ux4VarA);
                        }
                    }
                    r6.setScreenReaderFocusable(c2a.f(sk6Var2, resources));
                    iD = r7.v0.d(i8);
                    if (iD != -1) {
                        riVarC2 = r1a.c(ucVar2.getAndroidViewsHandler$ui(), iD);
                        if (riVarC2 != null) {
                            r6.setTraversalBefore(riVarC2);
                            ucVar = ucVar2;
                        } else {
                            ucVar = ucVar2;
                            r6.setTraversalBefore(ucVar, iD);
                        }
                        ?? r13 = i2Var2;
                        r7.e(i8, i2Var3, r7.x0, r13);
                        r4 = r13;
                    } else {
                        r4 = i2Var2;
                        ucVar = ucVar2;
                    }
                    iD2 = r7.w0.d(i8);
                    if (iD2 != -1) {
                        r6.setTraversalAfter(riVarC);
                        r7.e(i8, i2Var3, r7.y0, r4);
                    }
                    str2 = (String) n1a.c(sk6Var2.n(), yr9.b);
                    if (str2 != null) {
                        i2Var3.f(str2);
                    }
                    i2Var4 = i2Var3;
                    r10 = r7;
                } else if (Build.VERSION.SDK_INT >= 34 ? w1.j(accessibilityManager) : true) {
                    Obtain = AccessibilityNodeInfo.obtain();
                    i2Var = new i2(Obtain);
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 34) {
                        w1.l(Obtain, zD3);
                    } else {
                        extras = Obtain.getExtras();
                        if (extras != null) {
                            i2Var2 = null;
                            int i313 = extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-65);
                            if (zD3) {
                                i3 = 64;
                            } else {
                                i3 = 0;
                            }
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i313 | i3);
                        }
                        if (i == -1) {
                            parentForAccessibility = ucVar2.getParentForAccessibility();
                            if (parentForAccessibility instanceof View) {
                                r8 = (View) parentForAccessibility;
                            } else {
                                r8 = i2Var2;
                            }
                            i2Var.b = -1;
                            Obtain.setParent(r8);
                        } else {
                            sk6VarL = sk6Var6.l();
                            if (sk6VarL != null) {
                                ValueOf = Integer.valueOf(sk6VarL.f);
                            } else {
                                ValueOf = i2Var2;
                            }
                            if (ValueOf != 0) {
                                vv3.c("semanticsNode " + i + " has null parent");
                                ev2.q();
                                return null;
                            }
                            iIntValue = ValueOf.intValue();
                            if (iIntValue == ucVar2.getSemanticsOwner().a().f) {
                                iIntValue = -1;
                            }
                            i2Var.b = iIntValue;
                            Obtain.setParent(ucVar2, iIntValue);
                        }
                        i2Var.c = i;
                        Obtain.setSource(ucVar2, i);
                        Obtain.setBoundsInScreen(bdVar3.f(uk6Var2));
                        kx4Var = bd.H0;
                        jx4Var = bdVar3.D0;
                        hy6Var = bdVar3.m0;
                        resources = ucVar2.getContext().getResources();
                        i2Var.f("android.view.View");
                        nk6Var = sk6Var6.d;
                        hy4Var = nk6Var.U;
                        if (hy4Var.c(wk6.G)) {
                            i2Var.f("android.widget.EditText");
                        }
                        if (hy4Var.c(wk6.C)) {
                            i2Var.f("android.widget.TextView");
                        }
                        objG = hy4Var.g(wk6.z);
                        if (objG == null) {
                            objG = i2Var2;
                        }
                        y76Var = (y76) objG;
                        if (y76Var != null) {
                            i34 = y76Var.a;
                            if (sk6Var6.o()) {
                                hy6Var2 = hy6Var;
                                i35 = 4;
                                kx4Var2 = kx4Var;
                            } else {
                                hy6Var2 = hy6Var;
                                i35 = 4;
                                kx4Var2 = kx4Var;
                                if (sk6Var6.i((4 & 1) != 0 ? !sk6Var6.b : false, (4 & 2) == 0).isEmpty()) {
                                }
                            }
                            if (i34 == i35) {
                                Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                            } else if (i34 == 2) {
                                Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                            } else {
                                strD = r1a.d(i34);
                                if (i34 == 5) {
                                    i2Var.f(strD);
                                } else {
                                    i2Var.f(strD);
                                }
                            }
                        } else {
                            kx4Var2 = kx4Var;
                            hy6Var2 = hy6Var;
                        }
                        Obtain.setPackageName(ucVar2.getContext().getPackageName());
                        Obtain.setImportantForAccessibility(wr9.h(sk6Var6));
                        if (i2 >= 34) {
                            zJ = w1.j(accessibilityManager);
                        } else {
                            zJ = true;
                        }
                        listI = sk6Var6.i((4 & 1) != 0 ? !sk6Var6.b : false, (4 & 2) == 0);
                        size = listI.size();
                        z = zJ;
                        i4 = 0;
                        i5 = 0;
                        while (i5 < size) {
                            List list7 = listI;
                            sk6Var4 = (sk6) listI.get(i5);
                            int i314 = size;
                            jx3VarN = bdVar3.n();
                            int i315 = i5;
                            i33 = sk6Var4.f;
                            if (jx3VarN.a(i33)) {
                                riVar = ucVar2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(sk6Var4.c);
                                if (i33 != -1) {
                                    if (riVar != null) {
                                        Obtain.addChild(riVar);
                                    } else {
                                        uk6Var = (uk6) bdVar3.n().b(i33);
                                        if (uk6Var != null) {
                                            zD2 = false;
                                        } else {
                                            zD2 = false;
                                        }
                                        if (z) {
                                            Obtain.addChild(ucVar2, i33);
                                        } else {
                                            Obtain.addChild(ucVar2, i33);
                                        }
                                    }
                                    jx4Var.f(i33, i4);
                                    i4++;
                                }
                            }
                            i5 = i315 + 1;
                            size = i314;
                            listI = list7;
                        }
                        i6 = bdVar3.e0;
                        accessibilityNodeInfo = i2Var.a;
                        if (i == i6) {
                            accessibilityNodeInfo.setAccessibilityFocused(true);
                            i2Var.a(e2.e);
                        } else {
                            accessibilityNodeInfo.setAccessibilityFocused(false);
                            i2Var.a(e2.d);
                        }
                        nmVarE = c2a.e(sk6Var6);
                        if (nmVarE != null) {
                            ucVar2.getFontFamilyResolver();
                            density = ucVar2.getDensity();
                            uu4Var = bdVar3.z0;
                            String str5 = nmVarE.V;
                            list4 = nmVarE.U;
                            spannableString = new SpannableString(str5);
                            arrayList4 = nmVarE.W;
                            if (arrayList4 != null) {
                                size15 = arrayList4.size();
                                i26 = 0;
                                while (i26 < size15) {
                                    ArrayList arrayList10 = arrayList4;
                                    mm mmVar12 = (mm) arrayList4.get(i26);
                                    int i316 = size15;
                                    px6 px6Var3 = (px6) mmVar12.a;
                                    int i414 = i26;
                                    i27 = mmVar12.b;
                                    i28 = mmVar12.c;
                                    bd bdVar8 = bdVar3;
                                    jA = px6Var3.a.a();
                                    y76 y76Var6 = y76Var;
                                    nk6 nk6Var7 = nk6Var;
                                    long j4 = px6Var3.b;
                                    n63Var = px6Var3.c;
                                    j63Var = px6Var3.d;
                                    dc7Var = px6Var3.j;
                                    jx4 jx4Var5 = jx4Var;
                                    kf4 kf4Var3 = px6Var3.k;
                                    sk6 sk6Var9 = sk6Var6;
                                    hy4 hy4Var7 = hy4Var;
                                    j = px6Var3.l;
                                    ga7Var = px6Var3.m;
                                    cc7Var = px6Var3.a;
                                    AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo;
                                    if (ef1.d(jA, cc7Var.a())) {
                                        mg1Var = cc7Var;
                                    } else if (jA != 16) {
                                        mg1Var = new mg1(jA);
                                    } else {
                                        mg1Var = bc7.a;
                                    }
                                    i5a.d(spannableString, mg1Var.a(), i27, i28);
                                    spannableString3 = spannableString;
                                    i5a.e(spannableString3, j4, density, i27, i28);
                                    if (n63Var == null) {
                                        if (n63Var == null) {
                                            n63Var2 = n63.a0;
                                        } else {
                                            n63Var2 = n63Var;
                                        }
                                        if (j63Var != null) {
                                            i29 = j63Var.a;
                                        } else {
                                            i29 = 0;
                                        }
                                        if (n63Var2.compareTo(n63.X) >= 0) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (i29 == 1) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (!z8) {
                                            if (z7) {
                                                i30 = 1;
                                            } else if (z8) {
                                                i30 = 2;
                                            } else {
                                                i30 = 0;
                                            }
                                        } else if (z7) {
                                            i30 = 1;
                                        } else if (z8) {
                                            i30 = 2;
                                        } else {
                                            i30 = 0;
                                        }
                                        StyleSpan styleSpan4 = new StyleSpan(i30);
                                        i31 = 33;
                                        spannableString3.setSpan(styleSpan4, i27, i28, 33);
                                    } else {
                                        if (n63Var == null) {
                                            n63Var2 = n63.a0;
                                        } else {
                                            n63Var2 = n63Var;
                                        }
                                        if (j63Var != null) {
                                            i29 = j63Var.a;
                                        } else {
                                            i29 = 0;
                                        }
                                        if (n63Var2.compareTo(n63.X) >= 0) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (i29 == 1) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        if (!z8) {
                                            if (z7) {
                                                i30 = 1;
                                            } else if (z8) {
                                                i30 = 2;
                                            } else {
                                                i30 = 0;
                                            }
                                        } else if (z7) {
                                            i30 = 1;
                                        } else if (z8) {
                                            i30 = 2;
                                        } else {
                                            i30 = 0;
                                        }
                                        StyleSpan styleSpan5 = new StyleSpan(i30);
                                        i31 = 33;
                                        spannableString3.setSpan(styleSpan5, i27, i28, 33);
                                    }
                                    if (ga7Var != null) {
                                        i32 = ga7Var.a;
                                        if ((i32 | 1) == i32) {
                                            spannableString3.setSpan(new UnderlineSpan(), i27, i28, i31);
                                        }
                                        if ((i32 | 2) == i32) {
                                            spannableString3.setSpan(new StrikethroughSpan(), i27, i28, i31);
                                        }
                                    }
                                    if (dc7Var != null) {
                                        spannableString3.setSpan(new ScaleXSpan(dc7Var.a), i27, i28, i31);
                                    }
                                    i5a.f(spannableString3, kf4Var3, i27, i28);
                                    if (j != 16) {
                                        spannableString3.setSpan(new BackgroundColorSpan(hw4.j(j)), i27, i28, i31);
                                    }
                                    i26 = i414 + 1;
                                    spannableString = spannableString3;
                                    accessibilityNodeInfo = accessibilityNodeInfo4;
                                    arrayList4 = arrayList10;
                                    size15 = i316;
                                    bdVar3 = bdVar8;
                                    nk6Var = nk6Var7;
                                    y76Var = y76Var6;
                                    jx4Var = jx4Var5;
                                    sk6Var6 = sk6Var9;
                                    hy4Var = hy4Var7;
                                }
                            }
                            bdVar = bdVar3;
                            sk6Var = sk6Var6;
                            hy4Var2 = hy4Var;
                            jx4Var2 = jx4Var;
                            y76Var2 = y76Var;
                            nk6Var2 = nk6Var;
                            spannableString2 = spannableString;
                            r6 = accessibilityNodeInfo;
                            int length7 = str5.length();
                            arrayList5 = kr2.U;
                            if (list4 != null) {
                                arrayList6 = new ArrayList(list4.size());
                                size14 = list4.size();
                                for (i25 = 0; i25 < size14; i25++) {
                                    Object obj8 = list4.get(i25);
                                    mmVar5 = (mm) obj8;
                                    if (!(mmVar5.a instanceof ts7)) {
                                    }
                                }
                            } else {
                                arrayList6 = arrayList5;
                            }
                            size9 = arrayList6.size();
                            for (i16 = 0; i16 < size9; i16++) {
                                mm mmVar13 = (mm) arrayList6.get(i16);
                                ts7Var = (ts7) mmVar13.a;
                                i23 = mmVar13.b;
                                i24 = mmVar13.c;
                                if (ts7Var instanceof ts7) {
                                    ev2.m();
                                    return i2Var2;
                                }
                                spannableString2.setSpan(new TtsSpan.VerbatimBuilder(ts7Var.a).build(), i23, i24, 33);
                            }
                            int length8 = str5.length();
                            if (list4 != null) {
                                arrayList7 = new ArrayList(list4.size());
                                size13 = list4.size();
                                for (i22 = 0; i22 < size13; i22++) {
                                    Object obj9 = list4.get(i22);
                                    mmVar4 = (mm) obj9;
                                    if (!(mmVar4.a instanceof oo7)) {
                                    }
                                }
                            } else {
                                arrayList7 = arrayList5;
                            }
                            size10 = arrayList7.size();
                            for (i17 = 0; i17 < size10; i17++) {
                                mm mmVar14 = (mm) arrayList7.get(i17);
                                oo7Var = (oo7) mmVar14.a;
                                int i415 = mmVar14.b;
                                int i416 = mmVar14.c;
                                weakHashMap3 = (WeakHashMap) uu4Var.V;
                                uRLSpan2 = weakHashMap3.get(oo7Var);
                                if (uRLSpan2 == null) {
                                    uRLSpan2 = new URLSpan(oo7Var.a);
                                    weakHashMap3.put(oo7Var, uRLSpan2);
                                }
                                spannableString2.setSpan((URLSpan) uRLSpan2, i415, i416, 33);
                            }
                            int length9 = str5.length();
                            if (list4 != null) {
                                arrayList5 = new ArrayList(list4.size());
                                size12 = list4.size();
                                for (i21 = 0; i21 < size12; i21++) {
                                    Object obj10 = list4.get(i21);
                                    mmVar3 = (mm) obj10;
                                    if (!(mmVar3.a instanceof ld4)) {
                                    }
                                }
                            }
                            size11 = arrayList5.size();
                            for (i18 = 0; i18 < size11; i18++) {
                                mmVar = (mm) arrayList5.get(i18);
                                i19 = mmVar.b;
                                obj = mmVar.a;
                                i20 = mmVar.c;
                                if (i19 != i20) {
                                    ld4Var = (ld4) obj;
                                    if (ld4Var instanceof kd4) {
                                        obj.getClass();
                                        kd4Var = (kd4) obj;
                                        mmVar2 = new mm(kd4Var, i19, i20);
                                        weakHashMap2 = (WeakHashMap) uu4Var.W;
                                        uRLSpan = weakHashMap2.get(mmVar2);
                                        if (uRLSpan == null) {
                                            uRLSpan = new URLSpan(kd4Var.a);
                                            weakHashMap2.put(mmVar2, uRLSpan);
                                        }
                                        spannableString2.setSpan((URLSpan) uRLSpan, i19, i20, 33);
                                    } else {
                                        weakHashMap = (WeakHashMap) uu4Var.X;
                                        ak1Var = weakHashMap.get(mmVar);
                                        if (ak1Var == null) {
                                            ak1Var = new ak1(ld4Var);
                                            weakHashMap.put(mmVar, ak1Var);
                                        }
                                        spannableString2.setSpan((ClickableSpan) ak1Var, i19, i20, 33);
                                    }
                                }
                            }
                            r0 = (SpannableString) bd.K(spannableString2);
                        } else {
                            bdVar = bdVar3;
                            sk6Var = sk6Var6;
                            hy4Var2 = hy4Var;
                            jx4Var2 = jx4Var;
                            y76Var2 = y76Var;
                            nk6Var2 = nk6Var;
                            i2Var = i2Var;
                            r0 = i2Var2;
                            r6 = accessibilityNodeInfo;
                        }
                        r6.setText(r0);
                        yk6Var = wk6.O;
                        hy4Var3 = hy4Var2;
                        if (hy4Var3.c(yk6Var)) {
                            Obtain.setContentInvalid(true);
                            objG10 = hy4Var3.g(yk6Var);
                            if (objG10 == null) {
                                objG10 = i2Var2;
                            }
                            Obtain.setError((CharSequence) objG10);
                        }
                        sk6Var2 = sk6Var;
                        r6.setStateDescription(c2a.d(sk6Var2, resources));
                        Obtain.setCheckable(c2a.c(sk6Var2));
                        objG2 = hy4Var3.g(wk6.L);
                        if (objG2 == null) {
                            objG2 = i2Var2;
                        }
                        bg7Var = (bg7) objG2;
                        if (bg7Var != null) {
                            if (bg7Var == bg7.U) {
                                r6.setChecked(true);
                            } else if (bg7Var == bg7.V) {
                                r6.setChecked(false);
                            }
                        }
                        objG3 = hy4Var3.g(wk6.K);
                        if (objG3 == null) {
                            objG3 = i2Var2;
                        }
                        bool = (Boolean) objG3;
                        if (bool != null) {
                            zBooleanValue2 = bool.booleanValue();
                            if (y76Var2 == null) {
                                y76Var3 = y76Var2;
                                i7 = 4;
                            } else {
                                y76Var3 = y76Var2;
                                i7 = 4;
                                if (y76Var3.a == 4) {
                                    Obtain.setSelected(zBooleanValue2);
                                }
                            }
                            r6.setChecked(zBooleanValue2);
                        } else {
                            y76Var3 = y76Var2;
                            i7 = 4;
                        }
                        nk6Var3 = nk6Var2;
                        if (nk6Var3.W) {
                            list = (List) n1a.c(nk6Var3, wk6.a);
                            if (list != null) {
                                r3 = (String) df1.H(list);
                            } else {
                                r3 = i2Var2;
                            }
                            Obtain.setContentDescription(r3);
                        } else {
                            list = (List) n1a.c(nk6Var3, wk6.a);
                            if (list != null) {
                                r3 = (String) df1.H(list);
                            } else {
                                r3 = i2Var2;
                            }
                            Obtain.setContentDescription(r3);
                        }
                        str = (String) n1a.c(nk6Var3, wk6.A);
                        if (str != null) {
                            sk6VarL3 = sk6Var2;
                            while (true) {
                                if (sk6VarL3 != null) {
                                    zBooleanValue = false;
                                    break;
                                }
                                nk6Var4 = sk6VarL3.d;
                                hy4Var4 = nk6Var4.U;
                                yk6Var5 = yr9.a;
                                if (hy4Var4.c(yk6Var5)) {
                                    zBooleanValue = ((Boolean) nk6Var4.e(yk6Var5)).booleanValue();
                                    break;
                                }
                                sk6VarL3 = sk6VarL3.l();
                            }
                            if (zBooleanValue) {
                                Obtain.setViewIdResourceName(str);
                            }
                        }
                        if (((mm7) n1a.c(nk6Var3, wk6.h)) != null) {
                            r6.setHeading(true);
                        }
                        if (((mm7) n1a.c(nk6Var3, wk6.i)) != null) {
                            Obtain.setTextEntryKey(true);
                        }
                        i8 = i;
                        if (i8 != -1) {
                            iD4 = jx4Var2.d(sk6Var2.f);
                            if (iD4 != -1) {
                                Obtain.setDrawingOrder(iD4);
                            } else {
                                Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                            }
                        }
                        Obtain.setPassword(hy4Var3.c(wk6.N));
                        Object objC3 = n1a.c(nk6Var3, wk6.Q);
                        bool2 = Boolean.TRUE;
                        Obtain.setEditable(oz3.d(objC3, bool2));
                        num = (Integer) n1a.c(nk6Var3, wk6.R);
                        if (num != null) {
                            iIntValue2 = num.intValue();
                        } else {
                            iIntValue2 = -1;
                        }
                        Obtain.setMaxTextLength(iIntValue2);
                        Obtain.setEnabled(c2a.a(sk6Var2));
                        yk6Var2 = wk6.l;
                        Obtain.setFocusable(hy4Var3.c(yk6Var2));
                        if (Obtain.isFocusable()) {
                            Obtain.setFocused(((Boolean) nk6Var3.e(yk6Var2)).booleanValue());
                            if (Obtain.isFocused()) {
                                r6.addAction(2);
                                bd bdVar9 = bdVar;
                                bdVar9.f0 = i8;
                                bdVar2 = bdVar9;
                            } else {
                                r7 = bdVar;
                                z2 = true;
                                r6.addAction(1);
                            }
                            r6.setVisibleToUser(wr9.g(sk6Var2) ^ z2);
                            if (sk6Var2.o()) {
                                sk6VarL2 = sk6Var2.l();
                                sk6VarL2.getClass();
                            } else {
                                sk6VarL2 = sk6Var2;
                            }
                            if (sk6VarL2.m().g()) {
                                z3 = false;
                                r6.setVisibleToUser(false);
                            } else {
                                z3 = false;
                            }
                            if (((te4) n1a.c(nk6Var3, wk6.k)) != null) {
                                Obtain.setLiveRegion(2);
                            }
                            r6.setClickable(z3);
                            l1Var = (l1) n1a.c(nk6Var3, mk6.b);
                            if (l1Var != null) {
                                boolean zD8 = oz3.d(n1a.c(nk6Var3, wk6.K), bool2);
                                if (y76Var3 == null) {
                                }
                                if (z5) {
                                    z6 = true;
                                } else {
                                    z6 = true;
                                }
                                r6.setClickable(z6);
                                if (c2a.a(sk6Var2)) {
                                    i2Var3 = i2Var;
                                } else {
                                    i2Var3 = i2Var;
                                }
                            } else {
                                i2Var3 = i2Var;
                            }
                            r6.setLongClickable(false);
                            l1Var2 = (l1) n1a.c(nk6Var3, mk6.c);
                            if (l1Var2 != null) {
                                r6.setLongClickable(true);
                                if (c2a.a(sk6Var2)) {
                                    i2Var3.a(new e2(l1Var2.a, 32));
                                }
                            }
                            l1Var3 = (l1) n1a.c(nk6Var3, mk6.q);
                            if (l1Var3 != null) {
                                i2Var3.a(new e2(l1Var3.a, 16384));
                            }
                            if (c2a.a(sk6Var2)) {
                                l1Var9 = (l1) n1a.c(nk6Var3, mk6.k);
                                if (l1Var9 != null) {
                                    i2Var3.a(new e2(l1Var9.a, 2097152));
                                }
                                l1Var10 = (l1) n1a.c(nk6Var3, mk6.p);
                                if (l1Var10 != null) {
                                    i2Var3.a(new e2(l1Var10.a, android.R.id.accessibilityActionImeEnter));
                                }
                                l1Var11 = (l1) n1a.c(nk6Var3, mk6.r);
                                if (l1Var11 != null) {
                                    i2Var3.a(new e2(l1Var11.a, ShadeBlockUserService.DISABLE_EXPAND));
                                }
                                l1Var12 = (l1) n1a.c(nk6Var3, mk6.s);
                                if (l1Var12 != null) {
                                    primaryClipDescription = ((fw3) ucVar2.getClipboardManager()).l().getPrimaryClipDescription();
                                    if (primaryClipDescription != null) {
                                        zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                    } else {
                                        zHasMimeType = false;
                                    }
                                    if (zHasMimeType) {
                                        i2Var3.a(new e2(l1Var12.a, 32768));
                                    }
                                }
                            }
                            strO = bd.o(sk6Var2);
                            if (strO != null) {
                                Obtain.setTextSelection(r7.m(sk6Var2), r7.l(sk6Var2));
                                l1Var8 = (l1) n1a.c(nk6Var3, mk6.j);
                                if (l1Var8 != null) {
                                    r9 = l1Var8.a;
                                } else {
                                    r9 = i2Var2;
                                }
                                i2Var3.a(new e2((String) r9, 131072));
                                r6.addAction(256);
                                r6.addAction(512);
                                r6.setMovementGranularities(11);
                                list3 = (List) n1a.c(nk6Var3, wk6.a);
                                if (list3 != null) {
                                    U = u64Var2.u();
                                    while (true) {
                                        if (U == 0) {
                                            U = i2Var2;
                                            break;
                                        }
                                        nk6VarW2 = U.w();
                                        if (nk6VarW2 == null) {
                                        }
                                        U = U.u();
                                    }
                                    if (U == 0) {
                                        r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                    } else {
                                        nk6VarW = U.w();
                                        if (nk6VarW != null) {
                                            objG9 = nk6VarW.U.g(wk6.l);
                                            if (objG9 == null) {
                                                objG9 = i2Var2;
                                            }
                                            zD = oz3.d(objG9, Boolean.TRUE);
                                        } else {
                                            zD = false;
                                        }
                                        if (zD) {
                                            r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                        }
                                    }
                                } else {
                                    U = u64Var2.u();
                                    while (true) {
                                        if (U == 0) {
                                            U = i2Var2;
                                            break;
                                        }
                                        nk6VarW2 = U.w();
                                        if (nk6VarW2 == null) {
                                        }
                                        U = U.u();
                                    }
                                    if (U == 0) {
                                        r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                    } else {
                                        nk6VarW = U.w();
                                        if (nk6VarW != null) {
                                            objG9 = nk6VarW.U.g(wk6.l);
                                            if (objG9 == null) {
                                                objG9 = i2Var2;
                                            }
                                            zD = oz3.d(objG9, Boolean.TRUE);
                                        } else {
                                            zD = false;
                                        }
                                        if (zD) {
                                            r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                        }
                                    }
                                }
                            }
                            arrayList = new ArrayList();
                            arrayList.add("androidx.compose.ui.semantics.id");
                            charSequenceE = i2Var3.e();
                            if (charSequenceE != null) {
                                arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                            }
                            if (hy4Var3.c(wk6.A)) {
                                arrayList.add("androidx.compose.ui.semantics.testTag");
                            }
                            if (hy4Var3.c(wk6.S)) {
                                arrayList.add("androidx.compose.ui.semantics.shapeType");
                                arrayList.add("androidx.compose.ui.semantics.shapeRect");
                                arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                                arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                            }
                            Obtain.setAvailableExtraData(arrayList);
                            bw5Var = (bw5) n1a.c(nk6Var3, wk6.c);
                            if (bw5Var != null) {
                                be1Var = bw5Var.b;
                                f = bw5Var.a;
                                yk6Var4 = mk6.i;
                                if (hy4Var3.c(yk6Var4)) {
                                    i2Var3.f("android.widget.SeekBar");
                                } else {
                                    i2Var3.f("android.widget.ProgressBar");
                                }
                                if (bw5Var != bw5.d) {
                                    Obtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, be1Var.a, be1Var.b, f));
                                }
                                if (hy4Var3.c(yk6Var4)) {
                                    f2 = be1Var.b;
                                    f3 = be1Var.a;
                                    if (f2 < f3) {
                                        f2 = f3;
                                    }
                                    if (f < f2) {
                                        i2Var3.a(e2.f);
                                    }
                                    fFloatValue = Float.valueOf(be1Var.a).floatValue();
                                    fFloatValue2 = Float.valueOf(be1Var.b).floatValue();
                                    if (fFloatValue > fFloatValue2) {
                                        fFloatValue = fFloatValue2;
                                    }
                                    if (f > fFloatValue) {
                                        i2Var3.a(e2.g);
                                    }
                                }
                            }
                            if (c2a.a(sk6Var2)) {
                                objG8 = sk6Var2.d.U.g(mk6.i);
                                if (objG8 == null) {
                                    objG8 = i2Var2;
                                }
                                l1Var7 = (l1) objG8;
                                if (l1Var7 != null) {
                                    i2Var3.a(new e2(l1Var7.a, android.R.id.accessibilityActionSetProgress));
                                }
                            }
                            objG4 = sk6Var2.k().U.g(wk6.f);
                            if (objG4 == null) {
                                objG4 = i2Var2;
                            }
                            ve1Var = (ve1) objG4;
                            if (ve1Var != null) {
                                r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(ve1Var.a, ve1Var.b, false, 0));
                            } else {
                                arrayList2 = new ArrayList();
                                objG5 = sk6Var2.k().U.g(wk6.e);
                                if (objG5 == null) {
                                    objG5 = i2Var2;
                                }
                                if (objG5 != null) {
                                    listI2 = sk6Var2.i((4 & 1) != 0 ? !sk6Var2.b : false, (4 & 2) == 0);
                                    size4 = listI2.size();
                                    for (i9 = 0; i9 < size4; i9++) {
                                        sk6Var3 = (sk6) listI2.get(i9);
                                        if (sk6Var3.k().U.c(wk6.K)) {
                                            arrayList2.add(sk6Var3);
                                        }
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    zA = iz8.a(arrayList2);
                                    if (zA) {
                                        size2 = 1;
                                    } else {
                                        size2 = arrayList2.size();
                                    }
                                    if (zA) {
                                        size3 = arrayList2.size();
                                    } else {
                                        size3 = 1;
                                    }
                                    r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                                }
                            }
                            iz8.e(i2Var3, sk6Var2);
                            le6Var = (le6) n1a.c(sk6Var2.n(), wk6.v);
                            l1 l1Var17 = (l1) n1a.c(sk6Var2.n(), mk6.d);
                            if (le6Var != null) {
                                objG6 = sk6Var2.k().U.g(wk6.f);
                                if (objG6 == null) {
                                    objG6 = i2Var2;
                                }
                                if (objG6 == null) {
                                    objG7 = sk6Var2.k().U.g(wk6.e);
                                    if (objG7 == null) {
                                        objG7 = i2Var2;
                                    }
                                    if (objG7 == null) {
                                        i2Var3.f("android.widget.HorizontalScrollView");
                                    }
                                }
                                if (((Number) le6Var.b.c()).floatValue() > 0.0f) {
                                    r6.setScrollable(true);
                                }
                                if (c2a.a(sk6Var2)) {
                                    zU = bd.u(le6Var);
                                    d64Var = d64.V;
                                    if (zU) {
                                        i2Var3.a(e2.f);
                                        u64Var = u64Var2;
                                        if (u64Var.t0 == d64Var) {
                                            e2Var2 = e2.i;
                                        } else {
                                            e2Var2 = e2.k;
                                        }
                                        i2Var3.a(e2Var2);
                                    } else {
                                        u64Var = u64Var2;
                                    }
                                    if (bd.t(le6Var)) {
                                        i2Var3.a(e2.g);
                                        if (u64Var.t0 == d64Var) {
                                            e2Var = e2.k;
                                        } else {
                                            e2Var = e2.i;
                                        }
                                        i2Var3.a(e2Var);
                                    }
                                }
                            }
                            le6Var2 = (le6) n1a.c(sk6Var2.n(), wk6.w);
                            if (le6Var2 != null) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            b2a.b(i2Var3, sk6Var2);
                            r6.setPaneTitle((CharSequence) n1a.c(sk6Var2.n(), wk6.d));
                            if (c2a.a(sk6Var2)) {
                                l1Var4 = (l1) n1a.c(sk6Var2.n(), mk6.t);
                                if (l1Var4 != null) {
                                    i2Var3.a(new e2(l1Var4.a, 262144));
                                }
                                l1Var5 = (l1) n1a.c(sk6Var2.n(), mk6.u);
                                if (l1Var5 != null) {
                                    i2Var3.a(new e2(l1Var5.a, 524288));
                                }
                                l1Var6 = (l1) n1a.c(sk6Var2.n(), mk6.v);
                                if (l1Var6 != null) {
                                    i2Var3.a(new e2(l1Var6.a, 1048576));
                                }
                                nk6VarN = sk6Var2.n();
                                yk6Var3 = mk6.x;
                                if (nk6VarN.U.c(yk6Var3)) {
                                    list2 = (List) sk6Var2.n().e(yk6Var3);
                                    size5 = list2.size();
                                    kx4Var3 = kx4Var2;
                                    i10 = kx4Var3.b;
                                    if (size5 < i10) {
                                        ev2.r(j33.m(i10, "Can't have more than ", " custom actions for one widget"));
                                        return i2Var2;
                                    }
                                    hy6Var3 = new hy6(0);
                                    ux4VarA = z85.a();
                                    hy6Var4 = hy6Var2;
                                    if (hy6Var4.U) {
                                        us9.b(hy6Var4);
                                    }
                                    if (e69.a(hy6Var4.X, i8, hy6Var4.V) < 0) {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        ux4Var = (ux4) hy6Var4.b(i8);
                                        kx4Var4 = new kx4();
                                        iArr = kx4Var3.a;
                                        i12 = kx4Var3.b;
                                        for (i13 = 0; i13 < i12; i13++) {
                                            kx4Var4.a(iArr[i13]);
                                        }
                                        arrayList3 = new ArrayList();
                                        size7 = list2.size();
                                        i14 = 0;
                                        while (i14 < size7) {
                                            us1Var = (us1) list2.get(i14);
                                            ux4Var.getClass();
                                            int i417 = size7;
                                            if (ux4Var.d(us1Var.a()) >= 0) {
                                                strA = us1Var.a();
                                                iD3 = ux4Var.d(strA);
                                                if (iD3 >= 0) {
                                                    throw new NoSuchElementException("There is no key " + ((Object) strA) + " in the map");
                                                }
                                                int i418 = ux4Var.c[iD3];
                                                hy6Var3.d(i418, us1Var.a());
                                                ux4VarA.g(i418, us1Var.a());
                                                kx4Var4.e(i418);
                                                i2Var3.a(new e2(us1Var.a(), i418));
                                            } else {
                                                arrayList3.add(us1Var);
                                            }
                                            i14++;
                                            size7 = i417;
                                            ux4Var = ux4Var;
                                        }
                                        size8 = arrayList3.size();
                                        for (i15 = 0; i15 < size8; i15++) {
                                            us1 us1Var10 = (us1) arrayList3.get(i15);
                                            int iC9 = kx4Var4.c(i15);
                                            hy6Var3.d(iC9, us1Var10.a());
                                            ux4VarA.g(iC9, us1Var10.a());
                                            i2Var3.a(new e2(us1Var10.a(), iC9));
                                        }
                                    } else {
                                        size6 = list2.size();
                                        for (i11 = 0; i11 < size6; i11++) {
                                            us1 us1Var11 = (us1) list2.get(i11);
                                            int iC10 = kx4Var3.c(i11);
                                            hy6Var3.d(iC10, us1Var11.a());
                                            ux4VarA.g(iC10, us1Var11.a());
                                            i2Var3.a(new e2(us1Var11.a(), iC10));
                                        }
                                    }
                                    r7.l0.d(i8, hy6Var3);
                                    hy6Var4.d(i8, ux4VarA);
                                }
                            }
                            r6.setScreenReaderFocusable(c2a.f(sk6Var2, resources));
                            iD = r7.v0.d(i8);
                            if (iD != -1) {
                                riVarC2 = r1a.c(ucVar2.getAndroidViewsHandler$ui(), iD);
                                if (riVarC2 != null) {
                                    r6.setTraversalBefore(riVarC2);
                                    ucVar = ucVar2;
                                } else {
                                    ucVar = ucVar2;
                                    r6.setTraversalBefore(ucVar, iD);
                                }
                                ?? r14 = i2Var2;
                                r7.e(i8, i2Var3, r7.x0, r14);
                                r4 = r14;
                            } else {
                                r4 = i2Var2;
                                ucVar = ucVar2;
                            }
                            iD2 = r7.w0.d(i8);
                            if (iD2 != -1) {
                                r6.setTraversalAfter(riVarC);
                                r7.e(i8, i2Var3, r7.y0, r4);
                            }
                            str2 = (String) n1a.c(sk6Var2.n(), yr9.b);
                            if (str2 != null) {
                                i2Var3.f(str2);
                            }
                            i2Var4 = i2Var3;
                            r10 = r7;
                        } else {
                            bdVar2 = bdVar;
                        }
                        z2 = true;
                        r7 = bdVar2;
                        r6.setVisibleToUser(wr9.g(sk6Var2) ^ z2);
                        if (sk6Var2.o()) {
                            sk6VarL2 = sk6Var2.l();
                            sk6VarL2.getClass();
                        } else {
                            sk6VarL2 = sk6Var2;
                        }
                        if (sk6VarL2.m().g()) {
                            z3 = false;
                            r6.setVisibleToUser(false);
                        } else {
                            z3 = false;
                        }
                        if (((te4) n1a.c(nk6Var3, wk6.k)) != null) {
                            Obtain.setLiveRegion(2);
                        }
                        r6.setClickable(z3);
                        l1Var = (l1) n1a.c(nk6Var3, mk6.b);
                        if (l1Var != null) {
                            boolean zD9 = oz3.d(n1a.c(nk6Var3, wk6.K), bool2);
                            if (y76Var3 == null) {
                            }
                            if (z5) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            r6.setClickable(z6);
                            if (c2a.a(sk6Var2)) {
                                i2Var3 = i2Var;
                            } else {
                                i2Var3 = i2Var;
                            }
                        } else {
                            i2Var3 = i2Var;
                        }
                        r6.setLongClickable(false);
                        l1Var2 = (l1) n1a.c(nk6Var3, mk6.c);
                        if (l1Var2 != null) {
                            r6.setLongClickable(true);
                            if (c2a.a(sk6Var2)) {
                                i2Var3.a(new e2(l1Var2.a, 32));
                            }
                        }
                        l1Var3 = (l1) n1a.c(nk6Var3, mk6.q);
                        if (l1Var3 != null) {
                            i2Var3.a(new e2(l1Var3.a, 16384));
                        }
                        if (c2a.a(sk6Var2)) {
                            l1Var9 = (l1) n1a.c(nk6Var3, mk6.k);
                            if (l1Var9 != null) {
                                i2Var3.a(new e2(l1Var9.a, 2097152));
                            }
                            l1Var10 = (l1) n1a.c(nk6Var3, mk6.p);
                            if (l1Var10 != null) {
                                i2Var3.a(new e2(l1Var10.a, android.R.id.accessibilityActionImeEnter));
                            }
                            l1Var11 = (l1) n1a.c(nk6Var3, mk6.r);
                            if (l1Var11 != null) {
                                i2Var3.a(new e2(l1Var11.a, ShadeBlockUserService.DISABLE_EXPAND));
                            }
                            l1Var12 = (l1) n1a.c(nk6Var3, mk6.s);
                            if (l1Var12 != null) {
                                primaryClipDescription = ((fw3) ucVar2.getClipboardManager()).l().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    i2Var3.a(new e2(l1Var12.a, 32768));
                                }
                            }
                        }
                        strO = bd.o(sk6Var2);
                        if (strO != null) {
                            Obtain.setTextSelection(r7.m(sk6Var2), r7.l(sk6Var2));
                            l1Var8 = (l1) n1a.c(nk6Var3, mk6.j);
                            if (l1Var8 != null) {
                                r9 = l1Var8.a;
                            } else {
                                r9 = i2Var2;
                            }
                            i2Var3.a(new e2((String) r9, 131072));
                            r6.addAction(256);
                            r6.addAction(512);
                            r6.setMovementGranularities(11);
                            list3 = (List) n1a.c(nk6Var3, wk6.a);
                            if (list3 != null) {
                                U = u64Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = i2Var2;
                                        break;
                                    }
                                    nk6VarW2 = U.w();
                                    if (nk6VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                } else {
                                    nk6VarW = U.w();
                                    if (nk6VarW != null) {
                                        objG9 = nk6VarW.U.g(wk6.l);
                                        if (objG9 == null) {
                                            objG9 = i2Var2;
                                        }
                                        zD = oz3.d(objG9, Boolean.TRUE);
                                    } else {
                                        zD = false;
                                    }
                                    if (zD) {
                                        r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                    }
                                }
                            } else {
                                U = u64Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = i2Var2;
                                        break;
                                    }
                                    nk6VarW2 = U.w();
                                    if (nk6VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                } else {
                                    nk6VarW = U.w();
                                    if (nk6VarW != null) {
                                        objG9 = nk6VarW.U.g(wk6.l);
                                        if (objG9 == null) {
                                            objG9 = i2Var2;
                                        }
                                        zD = oz3.d(objG9, Boolean.TRUE);
                                    } else {
                                        zD = false;
                                    }
                                    if (zD) {
                                        r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceE = i2Var3.e();
                        if (charSequenceE != null) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (hy4Var3.c(wk6.A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (hy4Var3.c(wk6.S)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        Obtain.setAvailableExtraData(arrayList);
                        bw5Var = (bw5) n1a.c(nk6Var3, wk6.c);
                        if (bw5Var != null) {
                            be1Var = bw5Var.b;
                            f = bw5Var.a;
                            yk6Var4 = mk6.i;
                            if (hy4Var3.c(yk6Var4)) {
                                i2Var3.f("android.widget.SeekBar");
                            } else {
                                i2Var3.f("android.widget.ProgressBar");
                            }
                            if (bw5Var != bw5.d) {
                                Obtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, be1Var.a, be1Var.b, f));
                            }
                            if (hy4Var3.c(yk6Var4)) {
                                f2 = be1Var.b;
                                f3 = be1Var.a;
                                if (f2 < f3) {
                                    f2 = f3;
                                }
                                if (f < f2) {
                                    i2Var3.a(e2.f);
                                }
                                fFloatValue = Float.valueOf(be1Var.a).floatValue();
                                fFloatValue2 = Float.valueOf(be1Var.b).floatValue();
                                if (fFloatValue > fFloatValue2) {
                                    fFloatValue = fFloatValue2;
                                }
                                if (f > fFloatValue) {
                                    i2Var3.a(e2.g);
                                }
                            }
                        }
                        if (c2a.a(sk6Var2)) {
                            objG8 = sk6Var2.d.U.g(mk6.i);
                            if (objG8 == null) {
                                objG8 = i2Var2;
                            }
                            l1Var7 = (l1) objG8;
                            if (l1Var7 != null) {
                                i2Var3.a(new e2(l1Var7.a, android.R.id.accessibilityActionSetProgress));
                            }
                        }
                        objG4 = sk6Var2.k().U.g(wk6.f);
                        if (objG4 == null) {
                            objG4 = i2Var2;
                        }
                        ve1Var = (ve1) objG4;
                        if (ve1Var != null) {
                            r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(ve1Var.a, ve1Var.b, false, 0));
                        } else {
                            arrayList2 = new ArrayList();
                            objG5 = sk6Var2.k().U.g(wk6.e);
                            if (objG5 == null) {
                                objG5 = i2Var2;
                            }
                            if (objG5 != null) {
                                listI2 = sk6Var2.i((4 & 1) != 0 ? !sk6Var2.b : false, (4 & 2) == 0);
                                size4 = listI2.size();
                                while (i9 < size4) {
                                    sk6Var3 = (sk6) listI2.get(i9);
                                    if (sk6Var3.k().U.c(wk6.K)) {
                                        arrayList2.add(sk6Var3);
                                    }
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                zA = iz8.a(arrayList2);
                                if (zA) {
                                    size2 = 1;
                                } else {
                                    size2 = arrayList2.size();
                                }
                                if (zA) {
                                    size3 = arrayList2.size();
                                } else {
                                    size3 = 1;
                                }
                                r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                            }
                        }
                        iz8.e(i2Var3, sk6Var2);
                        le6Var = (le6) n1a.c(sk6Var2.n(), wk6.v);
                        l1 l1Var18 = (l1) n1a.c(sk6Var2.n(), mk6.d);
                        if (le6Var != null) {
                            objG6 = sk6Var2.k().U.g(wk6.f);
                            if (objG6 == null) {
                                objG6 = i2Var2;
                            }
                            if (objG6 == null) {
                                objG7 = sk6Var2.k().U.g(wk6.e);
                                if (objG7 == null) {
                                    objG7 = i2Var2;
                                }
                                if (objG7 == null) {
                                    i2Var3.f("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) le6Var.b.c()).floatValue() > 0.0f) {
                                r6.setScrollable(true);
                            }
                            if (c2a.a(sk6Var2)) {
                                zU = bd.u(le6Var);
                                d64Var = d64.V;
                                if (zU) {
                                    i2Var3.a(e2.f);
                                    u64Var = u64Var2;
                                    if (u64Var.t0 == d64Var) {
                                        e2Var2 = e2.i;
                                    } else {
                                        e2Var2 = e2.k;
                                    }
                                    i2Var3.a(e2Var2);
                                } else {
                                    u64Var = u64Var2;
                                }
                                if (bd.t(le6Var)) {
                                    i2Var3.a(e2.g);
                                    if (u64Var.t0 == d64Var) {
                                        e2Var = e2.k;
                                    } else {
                                        e2Var = e2.i;
                                    }
                                    i2Var3.a(e2Var);
                                }
                            }
                        }
                        le6Var2 = (le6) n1a.c(sk6Var2.n(), wk6.w);
                        if (le6Var2 != null) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        b2a.b(i2Var3, sk6Var2);
                        r6.setPaneTitle((CharSequence) n1a.c(sk6Var2.n(), wk6.d));
                        if (c2a.a(sk6Var2)) {
                            l1Var4 = (l1) n1a.c(sk6Var2.n(), mk6.t);
                            if (l1Var4 != null) {
                                i2Var3.a(new e2(l1Var4.a, 262144));
                            }
                            l1Var5 = (l1) n1a.c(sk6Var2.n(), mk6.u);
                            if (l1Var5 != null) {
                                i2Var3.a(new e2(l1Var5.a, 524288));
                            }
                            l1Var6 = (l1) n1a.c(sk6Var2.n(), mk6.v);
                            if (l1Var6 != null) {
                                i2Var3.a(new e2(l1Var6.a, 1048576));
                            }
                            nk6VarN = sk6Var2.n();
                            yk6Var3 = mk6.x;
                            if (nk6VarN.U.c(yk6Var3)) {
                                list2 = (List) sk6Var2.n().e(yk6Var3);
                                size5 = list2.size();
                                kx4Var3 = kx4Var2;
                                i10 = kx4Var3.b;
                                if (size5 < i10) {
                                    ev2.r(j33.m(i10, "Can't have more than ", " custom actions for one widget"));
                                    return i2Var2;
                                }
                                hy6Var3 = new hy6(0);
                                ux4VarA = z85.a();
                                hy6Var4 = hy6Var2;
                                if (hy6Var4.U) {
                                    us9.b(hy6Var4);
                                }
                                if (e69.a(hy6Var4.X, i8, hy6Var4.V) < 0) {
                                    z4 = false;
                                }
                                if (z4) {
                                    ux4Var = (ux4) hy6Var4.b(i8);
                                    kx4Var4 = new kx4();
                                    iArr = kx4Var3.a;
                                    i12 = kx4Var3.b;
                                    while (i13 < i12) {
                                        kx4Var4.a(iArr[i13]);
                                    }
                                    arrayList3 = new ArrayList();
                                    size7 = list2.size();
                                    i14 = 0;
                                    while (i14 < size7) {
                                        us1Var = (us1) list2.get(i14);
                                        ux4Var.getClass();
                                        int i419 = size7;
                                        if (ux4Var.d(us1Var.a()) >= 0) {
                                            strA = us1Var.a();
                                            iD3 = ux4Var.d(strA);
                                            if (iD3 >= 0) {
                                                throw new NoSuchElementException("There is no key " + ((Object) strA) + " in the map");
                                            }
                                            int i4110 = ux4Var.c[iD3];
                                            hy6Var3.d(i4110, us1Var.a());
                                            ux4VarA.g(i4110, us1Var.a());
                                            kx4Var4.e(i4110);
                                            i2Var3.a(new e2(us1Var.a(), i4110));
                                        } else {
                                            arrayList3.add(us1Var);
                                        }
                                        i14++;
                                        size7 = i419;
                                        ux4Var = ux4Var;
                                    }
                                    size8 = arrayList3.size();
                                    while (i15 < size8) {
                                        us1 us1Var12 = (us1) arrayList3.get(i15);
                                        int iC11 = kx4Var4.c(i15);
                                        hy6Var3.d(iC11, us1Var12.a());
                                        ux4VarA.g(iC11, us1Var12.a());
                                        i2Var3.a(new e2(us1Var12.a(), iC11));
                                    }
                                } else {
                                    size6 = list2.size();
                                    while (i11 < size6) {
                                        us1 us1Var13 = (us1) list2.get(i11);
                                        int iC12 = kx4Var3.c(i11);
                                        hy6Var3.d(iC12, us1Var13.a());
                                        ux4VarA.g(iC12, us1Var13.a());
                                        i2Var3.a(new e2(us1Var13.a(), iC12));
                                    }
                                }
                                r7.l0.d(i8, hy6Var3);
                                hy6Var4.d(i8, ux4VarA);
                            }
                        }
                        r6.setScreenReaderFocusable(c2a.f(sk6Var2, resources));
                        iD = r7.v0.d(i8);
                        if (iD != -1) {
                            riVarC2 = r1a.c(ucVar2.getAndroidViewsHandler$ui(), iD);
                            if (riVarC2 != null) {
                                r6.setTraversalBefore(riVarC2);
                                ucVar = ucVar2;
                            } else {
                                ucVar = ucVar2;
                                r6.setTraversalBefore(ucVar, iD);
                            }
                            ?? r15 = i2Var2;
                            r7.e(i8, i2Var3, r7.x0, r15);
                            r4 = r15;
                        } else {
                            r4 = i2Var2;
                            ucVar = ucVar2;
                        }
                        iD2 = r7.w0.d(i8);
                        if (iD2 != -1) {
                            r6.setTraversalAfter(riVarC);
                            r7.e(i8, i2Var3, r7.y0, r4);
                        }
                        str2 = (String) n1a.c(sk6Var2.n(), yr9.b);
                        if (str2 != null) {
                            i2Var3.f(str2);
                        }
                        i2Var4 = i2Var3;
                        r10 = r7;
                    }
                    i2Var2 = null;
                    if (i == -1) {
                        parentForAccessibility = ucVar2.getParentForAccessibility();
                        if (parentForAccessibility instanceof View) {
                            r8 = (View) parentForAccessibility;
                        } else {
                            r8 = i2Var2;
                        }
                        i2Var.b = -1;
                        Obtain.setParent(r8);
                    } else {
                        sk6VarL = sk6Var6.l();
                        if (sk6VarL != null) {
                            ValueOf = Integer.valueOf(sk6VarL.f);
                        } else {
                            ValueOf = i2Var2;
                        }
                        if (ValueOf != 0) {
                            vv3.c("semanticsNode " + i + " has null parent");
                            ev2.q();
                            return null;
                        }
                        iIntValue = ValueOf.intValue();
                        if (iIntValue == ucVar2.getSemanticsOwner().a().f) {
                            iIntValue = -1;
                        }
                        i2Var.b = iIntValue;
                        Obtain.setParent(ucVar2, iIntValue);
                    }
                    i2Var.c = i;
                    Obtain.setSource(ucVar2, i);
                    Obtain.setBoundsInScreen(bdVar3.f(uk6Var2));
                    kx4Var = bd.H0;
                    jx4Var = bdVar3.D0;
                    hy6Var = bdVar3.m0;
                    resources = ucVar2.getContext().getResources();
                    i2Var.f("android.view.View");
                    nk6Var = sk6Var6.d;
                    hy4Var = nk6Var.U;
                    if (hy4Var.c(wk6.G)) {
                        i2Var.f("android.widget.EditText");
                    }
                    if (hy4Var.c(wk6.C)) {
                        i2Var.f("android.widget.TextView");
                    }
                    objG = hy4Var.g(wk6.z);
                    if (objG == null) {
                        objG = i2Var2;
                    }
                    y76Var = (y76) objG;
                    if (y76Var != null) {
                        i34 = y76Var.a;
                        if (sk6Var6.o()) {
                            hy6Var2 = hy6Var;
                            i35 = 4;
                            kx4Var2 = kx4Var;
                            if (sk6Var6.i((4 & 1) != 0 ? !sk6Var6.b : false, (4 & 2) == 0).isEmpty()) {
                            }
                        } else {
                            hy6Var2 = hy6Var;
                            i35 = 4;
                            kx4Var2 = kx4Var;
                        }
                        if (i34 == i35) {
                            Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                        } else if (i34 == 2) {
                            Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                        } else {
                            strD = r1a.d(i34);
                            if (i34 == 5) {
                                i2Var.f(strD);
                            } else {
                                i2Var.f(strD);
                            }
                        }
                    } else {
                        kx4Var2 = kx4Var;
                        hy6Var2 = hy6Var;
                    }
                    Obtain.setPackageName(ucVar2.getContext().getPackageName());
                    Obtain.setImportantForAccessibility(wr9.h(sk6Var6));
                    if (i2 >= 34) {
                        zJ = w1.j(accessibilityManager);
                    } else {
                        zJ = true;
                    }
                    listI = sk6Var6.i((4 & 1) != 0 ? !sk6Var6.b : false, (4 & 2) == 0);
                    size = listI.size();
                    z = zJ;
                    i4 = 0;
                    i5 = 0;
                    while (i5 < size) {
                        List list8 = listI;
                        sk6Var4 = (sk6) listI.get(i5);
                        int i317 = size;
                        jx3VarN = bdVar3.n();
                        int i318 = i5;
                        i33 = sk6Var4.f;
                        if (jx3VarN.a(i33)) {
                            riVar = ucVar2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(sk6Var4.c);
                            if (i33 != -1) {
                                if (riVar != null) {
                                    Obtain.addChild(riVar);
                                } else {
                                    uk6Var = (uk6) bdVar3.n().b(i33);
                                    if (uk6Var != null) {
                                        zD2 = false;
                                    } else {
                                        zD2 = false;
                                    }
                                    if (z) {
                                        Obtain.addChild(ucVar2, i33);
                                    } else {
                                        Obtain.addChild(ucVar2, i33);
                                    }
                                }
                                jx4Var.f(i33, i4);
                                i4++;
                            }
                        }
                        i5 = i318 + 1;
                        size = i317;
                        listI = list8;
                    }
                    i6 = bdVar3.e0;
                    accessibilityNodeInfo = i2Var.a;
                    if (i == i6) {
                        accessibilityNodeInfo.setAccessibilityFocused(true);
                        i2Var.a(e2.e);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        i2Var.a(e2.d);
                    }
                    nmVarE = c2a.e(sk6Var6);
                    if (nmVarE != null) {
                        ucVar2.getFontFamilyResolver();
                        density = ucVar2.getDensity();
                        uu4Var = bdVar3.z0;
                        String str6 = nmVarE.V;
                        list4 = nmVarE.U;
                        spannableString = new SpannableString(str6);
                        arrayList4 = nmVarE.W;
                        if (arrayList4 != null) {
                            size15 = arrayList4.size();
                            i26 = 0;
                            while (i26 < size15) {
                                ArrayList arrayList11 = arrayList4;
                                mm mmVar15 = (mm) arrayList4.get(i26);
                                int i319 = size15;
                                px6 px6Var4 = (px6) mmVar15.a;
                                int i4111 = i26;
                                i27 = mmVar15.b;
                                i28 = mmVar15.c;
                                bd bdVar10 = bdVar3;
                                jA = px6Var4.a.a();
                                y76 y76Var7 = y76Var;
                                nk6 nk6Var8 = nk6Var;
                                long j5 = px6Var4.b;
                                n63Var = px6Var4.c;
                                j63Var = px6Var4.d;
                                dc7Var = px6Var4.j;
                                jx4 jx4Var6 = jx4Var;
                                kf4 kf4Var4 = px6Var4.k;
                                sk6 sk6Var10 = sk6Var6;
                                hy4 hy4Var8 = hy4Var;
                                j = px6Var4.l;
                                ga7Var = px6Var4.m;
                                cc7Var = px6Var4.a;
                                AccessibilityNodeInfo accessibilityNodeInfo5 = accessibilityNodeInfo;
                                if (ef1.d(jA, cc7Var.a())) {
                                    mg1Var = cc7Var;
                                } else if (jA != 16) {
                                    mg1Var = new mg1(jA);
                                } else {
                                    mg1Var = bc7.a;
                                }
                                i5a.d(spannableString, mg1Var.a(), i27, i28);
                                spannableString3 = spannableString;
                                i5a.e(spannableString3, j5, density, i27, i28);
                                if (n63Var == null) {
                                    if (n63Var == null) {
                                        n63Var2 = n63.a0;
                                    } else {
                                        n63Var2 = n63Var;
                                    }
                                    if (j63Var != null) {
                                        i29 = j63Var.a;
                                    } else {
                                        i29 = 0;
                                    }
                                    if (n63Var2.compareTo(n63.X) >= 0) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (i29 == 1) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (!z8) {
                                        if (z7) {
                                            i30 = 1;
                                        } else if (z8) {
                                            i30 = 2;
                                        } else {
                                            i30 = 0;
                                        }
                                    } else if (z7) {
                                        i30 = 1;
                                    } else if (z8) {
                                        i30 = 2;
                                    } else {
                                        i30 = 0;
                                    }
                                    StyleSpan styleSpan6 = new StyleSpan(i30);
                                    i31 = 33;
                                    spannableString3.setSpan(styleSpan6, i27, i28, 33);
                                } else {
                                    if (n63Var == null) {
                                        n63Var2 = n63.a0;
                                    } else {
                                        n63Var2 = n63Var;
                                    }
                                    if (j63Var != null) {
                                        i29 = j63Var.a;
                                    } else {
                                        i29 = 0;
                                    }
                                    if (n63Var2.compareTo(n63.X) >= 0) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (i29 == 1) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (!z8) {
                                        if (z7) {
                                            i30 = 1;
                                        } else if (z8) {
                                            i30 = 2;
                                        } else {
                                            i30 = 0;
                                        }
                                    } else if (z7) {
                                        i30 = 1;
                                    } else if (z8) {
                                        i30 = 2;
                                    } else {
                                        i30 = 0;
                                    }
                                    StyleSpan styleSpan7 = new StyleSpan(i30);
                                    i31 = 33;
                                    spannableString3.setSpan(styleSpan7, i27, i28, 33);
                                }
                                if (ga7Var != null) {
                                    i32 = ga7Var.a;
                                    if ((i32 | 1) == i32) {
                                        spannableString3.setSpan(new UnderlineSpan(), i27, i28, i31);
                                    }
                                    if ((i32 | 2) == i32) {
                                        spannableString3.setSpan(new StrikethroughSpan(), i27, i28, i31);
                                    }
                                }
                                if (dc7Var != null) {
                                    spannableString3.setSpan(new ScaleXSpan(dc7Var.a), i27, i28, i31);
                                }
                                i5a.f(spannableString3, kf4Var4, i27, i28);
                                if (j != 16) {
                                    spannableString3.setSpan(new BackgroundColorSpan(hw4.j(j)), i27, i28, i31);
                                }
                                i26 = i4111 + 1;
                                spannableString = spannableString3;
                                accessibilityNodeInfo = accessibilityNodeInfo5;
                                arrayList4 = arrayList11;
                                size15 = i319;
                                bdVar3 = bdVar10;
                                nk6Var = nk6Var8;
                                y76Var = y76Var7;
                                jx4Var = jx4Var6;
                                sk6Var6 = sk6Var10;
                                hy4Var = hy4Var8;
                            }
                        }
                        bdVar = bdVar3;
                        sk6Var = sk6Var6;
                        hy4Var2 = hy4Var;
                        jx4Var2 = jx4Var;
                        y76Var2 = y76Var;
                        nk6Var2 = nk6Var;
                        spannableString2 = spannableString;
                        r6 = accessibilityNodeInfo;
                        int length10 = str6.length();
                        arrayList5 = kr2.U;
                        if (list4 != null) {
                            arrayList6 = new ArrayList(list4.size());
                            size14 = list4.size();
                            while (i25 < size14) {
                                Object obj11 = list4.get(i25);
                                mmVar5 = (mm) obj11;
                                if (!(mmVar5.a instanceof ts7)) {
                                }
                            }
                        } else {
                            arrayList6 = arrayList5;
                        }
                        size9 = arrayList6.size();
                        while (i16 < size9) {
                            mm mmVar16 = (mm) arrayList6.get(i16);
                            ts7Var = (ts7) mmVar16.a;
                            i23 = mmVar16.b;
                            i24 = mmVar16.c;
                            if (ts7Var instanceof ts7) {
                                ev2.m();
                                return i2Var2;
                            }
                            spannableString2.setSpan(new TtsSpan.VerbatimBuilder(ts7Var.a).build(), i23, i24, 33);
                        }
                        int length11 = str6.length();
                        if (list4 != null) {
                            arrayList7 = new ArrayList(list4.size());
                            size13 = list4.size();
                            while (i22 < size13) {
                                Object obj12 = list4.get(i22);
                                mmVar4 = (mm) obj12;
                                if (!(mmVar4.a instanceof oo7)) {
                                }
                            }
                        } else {
                            arrayList7 = arrayList5;
                        }
                        size10 = arrayList7.size();
                        while (i17 < size10) {
                            mm mmVar17 = (mm) arrayList7.get(i17);
                            oo7Var = (oo7) mmVar17.a;
                            int i4112 = mmVar17.b;
                            int i4113 = mmVar17.c;
                            weakHashMap3 = (WeakHashMap) uu4Var.V;
                            uRLSpan2 = weakHashMap3.get(oo7Var);
                            if (uRLSpan2 == null) {
                                uRLSpan2 = new URLSpan(oo7Var.a);
                                weakHashMap3.put(oo7Var, uRLSpan2);
                            }
                            spannableString2.setSpan((URLSpan) uRLSpan2, i4112, i4113, 33);
                        }
                        int length12 = str6.length();
                        if (list4 != null) {
                            arrayList5 = new ArrayList(list4.size());
                            size12 = list4.size();
                            while (i21 < size12) {
                                Object obj13 = list4.get(i21);
                                mmVar3 = (mm) obj13;
                                if (!(mmVar3.a instanceof ld4)) {
                                }
                            }
                        }
                        size11 = arrayList5.size();
                        while (i18 < size11) {
                            mmVar = (mm) arrayList5.get(i18);
                            i19 = mmVar.b;
                            obj = mmVar.a;
                            i20 = mmVar.c;
                            if (i19 != i20) {
                                ld4Var = (ld4) obj;
                                if (ld4Var instanceof kd4) {
                                    obj.getClass();
                                    kd4Var = (kd4) obj;
                                    mmVar2 = new mm(kd4Var, i19, i20);
                                    weakHashMap2 = (WeakHashMap) uu4Var.W;
                                    uRLSpan = weakHashMap2.get(mmVar2);
                                    if (uRLSpan == null) {
                                        uRLSpan = new URLSpan(kd4Var.a);
                                        weakHashMap2.put(mmVar2, uRLSpan);
                                    }
                                    spannableString2.setSpan((URLSpan) uRLSpan, i19, i20, 33);
                                } else {
                                    weakHashMap = (WeakHashMap) uu4Var.X;
                                    ak1Var = weakHashMap.get(mmVar);
                                    if (ak1Var == null) {
                                        ak1Var = new ak1(ld4Var);
                                        weakHashMap.put(mmVar, ak1Var);
                                    }
                                    spannableString2.setSpan((ClickableSpan) ak1Var, i19, i20, 33);
                                }
                            }
                        }
                        r0 = (SpannableString) bd.K(spannableString2);
                    } else {
                        bdVar = bdVar3;
                        sk6Var = sk6Var6;
                        hy4Var2 = hy4Var;
                        jx4Var2 = jx4Var;
                        y76Var2 = y76Var;
                        nk6Var2 = nk6Var;
                        i2Var = i2Var;
                        r0 = i2Var2;
                        r6 = accessibilityNodeInfo;
                    }
                    r6.setText(r0);
                    yk6Var = wk6.O;
                    hy4Var3 = hy4Var2;
                    if (hy4Var3.c(yk6Var)) {
                        Obtain.setContentInvalid(true);
                        objG10 = hy4Var3.g(yk6Var);
                        if (objG10 == null) {
                            objG10 = i2Var2;
                        }
                        Obtain.setError((CharSequence) objG10);
                    }
                    sk6Var2 = sk6Var;
                    r6.setStateDescription(c2a.d(sk6Var2, resources));
                    Obtain.setCheckable(c2a.c(sk6Var2));
                    objG2 = hy4Var3.g(wk6.L);
                    if (objG2 == null) {
                        objG2 = i2Var2;
                    }
                    bg7Var = (bg7) objG2;
                    if (bg7Var != null) {
                        if (bg7Var == bg7.U) {
                            r6.setChecked(true);
                        } else if (bg7Var == bg7.V) {
                            r6.setChecked(false);
                        }
                    }
                    objG3 = hy4Var3.g(wk6.K);
                    if (objG3 == null) {
                        objG3 = i2Var2;
                    }
                    bool = (Boolean) objG3;
                    if (bool != null) {
                        zBooleanValue2 = bool.booleanValue();
                        if (y76Var2 == null) {
                            y76Var3 = y76Var2;
                            i7 = 4;
                        } else {
                            y76Var3 = y76Var2;
                            i7 = 4;
                            if (y76Var3.a == 4) {
                                Obtain.setSelected(zBooleanValue2);
                            }
                        }
                        r6.setChecked(zBooleanValue2);
                    } else {
                        y76Var3 = y76Var2;
                        i7 = 4;
                    }
                    nk6Var3 = nk6Var2;
                    if (nk6Var3.W) {
                        list = (List) n1a.c(nk6Var3, wk6.a);
                        if (list != null) {
                            r3 = (String) df1.H(list);
                        } else {
                            r3 = i2Var2;
                        }
                        Obtain.setContentDescription(r3);
                    } else {
                        list = (List) n1a.c(nk6Var3, wk6.a);
                        if (list != null) {
                            r3 = (String) df1.H(list);
                        } else {
                            r3 = i2Var2;
                        }
                        Obtain.setContentDescription(r3);
                    }
                    str = (String) n1a.c(nk6Var3, wk6.A);
                    if (str != null) {
                        sk6VarL3 = sk6Var2;
                        while (true) {
                            if (sk6VarL3 != null) {
                                zBooleanValue = false;
                                break;
                            }
                            nk6Var4 = sk6VarL3.d;
                            hy4Var4 = nk6Var4.U;
                            yk6Var5 = yr9.a;
                            if (hy4Var4.c(yk6Var5)) {
                                zBooleanValue = ((Boolean) nk6Var4.e(yk6Var5)).booleanValue();
                                break;
                            }
                            sk6VarL3 = sk6VarL3.l();
                        }
                        if (zBooleanValue) {
                            Obtain.setViewIdResourceName(str);
                        }
                    }
                    if (((mm7) n1a.c(nk6Var3, wk6.h)) != null) {
                        r6.setHeading(true);
                    }
                    if (((mm7) n1a.c(nk6Var3, wk6.i)) != null) {
                        Obtain.setTextEntryKey(true);
                    }
                    i8 = i;
                    if (i8 != -1) {
                        iD4 = jx4Var2.d(sk6Var2.f);
                        if (iD4 != -1) {
                            Obtain.setDrawingOrder(iD4);
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    Obtain.setPassword(hy4Var3.c(wk6.N));
                    Object objC4 = n1a.c(nk6Var3, wk6.Q);
                    bool2 = Boolean.TRUE;
                    Obtain.setEditable(oz3.d(objC4, bool2));
                    num = (Integer) n1a.c(nk6Var3, wk6.R);
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    Obtain.setMaxTextLength(iIntValue2);
                    Obtain.setEnabled(c2a.a(sk6Var2));
                    yk6Var2 = wk6.l;
                    Obtain.setFocusable(hy4Var3.c(yk6Var2));
                    if (Obtain.isFocusable()) {
                        Obtain.setFocused(((Boolean) nk6Var3.e(yk6Var2)).booleanValue());
                        if (Obtain.isFocused()) {
                            r6.addAction(2);
                            bd bdVar11 = bdVar;
                            bdVar11.f0 = i8;
                            bdVar2 = bdVar11;
                        } else {
                            r7 = bdVar;
                            z2 = true;
                            r6.addAction(1);
                        }
                        r6.setVisibleToUser(wr9.g(sk6Var2) ^ z2);
                        if (sk6Var2.o()) {
                            sk6VarL2 = sk6Var2.l();
                            sk6VarL2.getClass();
                        } else {
                            sk6VarL2 = sk6Var2;
                        }
                        if (sk6VarL2.m().g()) {
                            z3 = false;
                            r6.setVisibleToUser(false);
                        } else {
                            z3 = false;
                        }
                        if (((te4) n1a.c(nk6Var3, wk6.k)) != null) {
                            Obtain.setLiveRegion(2);
                        }
                        r6.setClickable(z3);
                        l1Var = (l1) n1a.c(nk6Var3, mk6.b);
                        if (l1Var != null) {
                            boolean zD10 = oz3.d(n1a.c(nk6Var3, wk6.K), bool2);
                            if (y76Var3 == null) {
                            }
                            if (z5) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            r6.setClickable(z6);
                            if (c2a.a(sk6Var2)) {
                                i2Var3 = i2Var;
                            } else {
                                i2Var3 = i2Var;
                            }
                        } else {
                            i2Var3 = i2Var;
                        }
                        r6.setLongClickable(false);
                        l1Var2 = (l1) n1a.c(nk6Var3, mk6.c);
                        if (l1Var2 != null) {
                            r6.setLongClickable(true);
                            if (c2a.a(sk6Var2)) {
                                i2Var3.a(new e2(l1Var2.a, 32));
                            }
                        }
                        l1Var3 = (l1) n1a.c(nk6Var3, mk6.q);
                        if (l1Var3 != null) {
                            i2Var3.a(new e2(l1Var3.a, 16384));
                        }
                        if (c2a.a(sk6Var2)) {
                            l1Var9 = (l1) n1a.c(nk6Var3, mk6.k);
                            if (l1Var9 != null) {
                                i2Var3.a(new e2(l1Var9.a, 2097152));
                            }
                            l1Var10 = (l1) n1a.c(nk6Var3, mk6.p);
                            if (l1Var10 != null) {
                                i2Var3.a(new e2(l1Var10.a, android.R.id.accessibilityActionImeEnter));
                            }
                            l1Var11 = (l1) n1a.c(nk6Var3, mk6.r);
                            if (l1Var11 != null) {
                                i2Var3.a(new e2(l1Var11.a, ShadeBlockUserService.DISABLE_EXPAND));
                            }
                            l1Var12 = (l1) n1a.c(nk6Var3, mk6.s);
                            if (l1Var12 != null) {
                                primaryClipDescription = ((fw3) ucVar2.getClipboardManager()).l().getPrimaryClipDescription();
                                if (primaryClipDescription != null) {
                                    zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                                } else {
                                    zHasMimeType = false;
                                }
                                if (zHasMimeType) {
                                    i2Var3.a(new e2(l1Var12.a, 32768));
                                }
                            }
                        }
                        strO = bd.o(sk6Var2);
                        if (strO != null) {
                            Obtain.setTextSelection(r7.m(sk6Var2), r7.l(sk6Var2));
                            l1Var8 = (l1) n1a.c(nk6Var3, mk6.j);
                            if (l1Var8 != null) {
                                r9 = l1Var8.a;
                            } else {
                                r9 = i2Var2;
                            }
                            i2Var3.a(new e2((String) r9, 131072));
                            r6.addAction(256);
                            r6.addAction(512);
                            r6.setMovementGranularities(11);
                            list3 = (List) n1a.c(nk6Var3, wk6.a);
                            if (list3 != null) {
                                U = u64Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = i2Var2;
                                        break;
                                    }
                                    nk6VarW2 = U.w();
                                    if (nk6VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                } else {
                                    nk6VarW = U.w();
                                    if (nk6VarW != null) {
                                        objG9 = nk6VarW.U.g(wk6.l);
                                        if (objG9 == null) {
                                            objG9 = i2Var2;
                                        }
                                        zD = oz3.d(objG9, Boolean.TRUE);
                                    } else {
                                        zD = false;
                                    }
                                    if (zD) {
                                        r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                    }
                                }
                            } else {
                                U = u64Var2.u();
                                while (true) {
                                    if (U == 0) {
                                        U = i2Var2;
                                        break;
                                    }
                                    nk6VarW2 = U.w();
                                    if (nk6VarW2 == null) {
                                    }
                                    U = U.u();
                                }
                                if (U == 0) {
                                    r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                } else {
                                    nk6VarW = U.w();
                                    if (nk6VarW != null) {
                                        objG9 = nk6VarW.U.g(wk6.l);
                                        if (objG9 == null) {
                                            objG9 = i2Var2;
                                        }
                                        zD = oz3.d(objG9, Boolean.TRUE);
                                    } else {
                                        zD = false;
                                    }
                                    if (zD) {
                                        r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                    }
                                }
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceE = i2Var3.e();
                        if (charSequenceE != null) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (hy4Var3.c(wk6.A)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (hy4Var3.c(wk6.S)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        Obtain.setAvailableExtraData(arrayList);
                        bw5Var = (bw5) n1a.c(nk6Var3, wk6.c);
                        if (bw5Var != null) {
                            be1Var = bw5Var.b;
                            f = bw5Var.a;
                            yk6Var4 = mk6.i;
                            if (hy4Var3.c(yk6Var4)) {
                                i2Var3.f("android.widget.SeekBar");
                            } else {
                                i2Var3.f("android.widget.ProgressBar");
                            }
                            if (bw5Var != bw5.d) {
                                Obtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, be1Var.a, be1Var.b, f));
                            }
                            if (hy4Var3.c(yk6Var4)) {
                                f2 = be1Var.b;
                                f3 = be1Var.a;
                                if (f2 < f3) {
                                    f2 = f3;
                                }
                                if (f < f2) {
                                    i2Var3.a(e2.f);
                                }
                                fFloatValue = Float.valueOf(be1Var.a).floatValue();
                                fFloatValue2 = Float.valueOf(be1Var.b).floatValue();
                                if (fFloatValue > fFloatValue2) {
                                    fFloatValue = fFloatValue2;
                                }
                                if (f > fFloatValue) {
                                    i2Var3.a(e2.g);
                                }
                            }
                        }
                        if (c2a.a(sk6Var2)) {
                            objG8 = sk6Var2.d.U.g(mk6.i);
                            if (objG8 == null) {
                                objG8 = i2Var2;
                            }
                            l1Var7 = (l1) objG8;
                            if (l1Var7 != null) {
                                i2Var3.a(new e2(l1Var7.a, android.R.id.accessibilityActionSetProgress));
                            }
                        }
                        objG4 = sk6Var2.k().U.g(wk6.f);
                        if (objG4 == null) {
                            objG4 = i2Var2;
                        }
                        ve1Var = (ve1) objG4;
                        if (ve1Var != null) {
                            r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(ve1Var.a, ve1Var.b, false, 0));
                        } else {
                            arrayList2 = new ArrayList();
                            objG5 = sk6Var2.k().U.g(wk6.e);
                            if (objG5 == null) {
                                objG5 = i2Var2;
                            }
                            if (objG5 != null) {
                                listI2 = sk6Var2.i((4 & 1) != 0 ? !sk6Var2.b : false, (4 & 2) == 0);
                                size4 = listI2.size();
                                while (i9 < size4) {
                                    sk6Var3 = (sk6) listI2.get(i9);
                                    if (sk6Var3.k().U.c(wk6.K)) {
                                        arrayList2.add(sk6Var3);
                                    }
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                zA = iz8.a(arrayList2);
                                if (zA) {
                                    size2 = 1;
                                } else {
                                    size2 = arrayList2.size();
                                }
                                if (zA) {
                                    size3 = arrayList2.size();
                                } else {
                                    size3 = 1;
                                }
                                r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                            }
                        }
                        iz8.e(i2Var3, sk6Var2);
                        le6Var = (le6) n1a.c(sk6Var2.n(), wk6.v);
                        l1 l1Var19 = (l1) n1a.c(sk6Var2.n(), mk6.d);
                        if (le6Var != null) {
                            objG6 = sk6Var2.k().U.g(wk6.f);
                            if (objG6 == null) {
                                objG6 = i2Var2;
                            }
                            if (objG6 == null) {
                                objG7 = sk6Var2.k().U.g(wk6.e);
                                if (objG7 == null) {
                                    objG7 = i2Var2;
                                }
                                if (objG7 == null) {
                                    i2Var3.f("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) le6Var.b.c()).floatValue() > 0.0f) {
                                r6.setScrollable(true);
                            }
                            if (c2a.a(sk6Var2)) {
                                zU = bd.u(le6Var);
                                d64Var = d64.V;
                                if (zU) {
                                    i2Var3.a(e2.f);
                                    u64Var = u64Var2;
                                    if (u64Var.t0 == d64Var) {
                                        e2Var2 = e2.i;
                                    } else {
                                        e2Var2 = e2.k;
                                    }
                                    i2Var3.a(e2Var2);
                                } else {
                                    u64Var = u64Var2;
                                }
                                if (bd.t(le6Var)) {
                                    i2Var3.a(e2.g);
                                    if (u64Var.t0 == d64Var) {
                                        e2Var = e2.k;
                                    } else {
                                        e2Var = e2.i;
                                    }
                                    i2Var3.a(e2Var);
                                }
                            }
                        }
                        le6Var2 = (le6) n1a.c(sk6Var2.n(), wk6.w);
                        if (le6Var2 != null) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        b2a.b(i2Var3, sk6Var2);
                        r6.setPaneTitle((CharSequence) n1a.c(sk6Var2.n(), wk6.d));
                        if (c2a.a(sk6Var2)) {
                            l1Var4 = (l1) n1a.c(sk6Var2.n(), mk6.t);
                            if (l1Var4 != null) {
                                i2Var3.a(new e2(l1Var4.a, 262144));
                            }
                            l1Var5 = (l1) n1a.c(sk6Var2.n(), mk6.u);
                            if (l1Var5 != null) {
                                i2Var3.a(new e2(l1Var5.a, 524288));
                            }
                            l1Var6 = (l1) n1a.c(sk6Var2.n(), mk6.v);
                            if (l1Var6 != null) {
                                i2Var3.a(new e2(l1Var6.a, 1048576));
                            }
                            nk6VarN = sk6Var2.n();
                            yk6Var3 = mk6.x;
                            if (nk6VarN.U.c(yk6Var3)) {
                                list2 = (List) sk6Var2.n().e(yk6Var3);
                                size5 = list2.size();
                                kx4Var3 = kx4Var2;
                                i10 = kx4Var3.b;
                                if (size5 < i10) {
                                    ev2.r(j33.m(i10, "Can't have more than ", " custom actions for one widget"));
                                    return i2Var2;
                                }
                                hy6Var3 = new hy6(0);
                                ux4VarA = z85.a();
                                hy6Var4 = hy6Var2;
                                if (hy6Var4.U) {
                                    us9.b(hy6Var4);
                                }
                                if (e69.a(hy6Var4.X, i8, hy6Var4.V) < 0) {
                                    z4 = false;
                                }
                                if (z4) {
                                    ux4Var = (ux4) hy6Var4.b(i8);
                                    kx4Var4 = new kx4();
                                    iArr = kx4Var3.a;
                                    i12 = kx4Var3.b;
                                    while (i13 < i12) {
                                        kx4Var4.a(iArr[i13]);
                                    }
                                    arrayList3 = new ArrayList();
                                    size7 = list2.size();
                                    i14 = 0;
                                    while (i14 < size7) {
                                        us1Var = (us1) list2.get(i14);
                                        ux4Var.getClass();
                                        int i4114 = size7;
                                        if (ux4Var.d(us1Var.a()) >= 0) {
                                            strA = us1Var.a();
                                            iD3 = ux4Var.d(strA);
                                            if (iD3 >= 0) {
                                                throw new NoSuchElementException("There is no key " + ((Object) strA) + " in the map");
                                            }
                                            int i4115 = ux4Var.c[iD3];
                                            hy6Var3.d(i4115, us1Var.a());
                                            ux4VarA.g(i4115, us1Var.a());
                                            kx4Var4.e(i4115);
                                            i2Var3.a(new e2(us1Var.a(), i4115));
                                        } else {
                                            arrayList3.add(us1Var);
                                        }
                                        i14++;
                                        size7 = i4114;
                                        ux4Var = ux4Var;
                                    }
                                    size8 = arrayList3.size();
                                    while (i15 < size8) {
                                        us1 us1Var14 = (us1) arrayList3.get(i15);
                                        int iC13 = kx4Var4.c(i15);
                                        hy6Var3.d(iC13, us1Var14.a());
                                        ux4VarA.g(iC13, us1Var14.a());
                                        i2Var3.a(new e2(us1Var14.a(), iC13));
                                    }
                                } else {
                                    size6 = list2.size();
                                    while (i11 < size6) {
                                        us1 us1Var15 = (us1) list2.get(i11);
                                        int iC14 = kx4Var3.c(i11);
                                        hy6Var3.d(iC14, us1Var15.a());
                                        ux4VarA.g(iC14, us1Var15.a());
                                        i2Var3.a(new e2(us1Var15.a(), iC14));
                                    }
                                }
                                r7.l0.d(i8, hy6Var3);
                                hy6Var4.d(i8, ux4VarA);
                            }
                        }
                        r6.setScreenReaderFocusable(c2a.f(sk6Var2, resources));
                        iD = r7.v0.d(i8);
                        if (iD != -1) {
                            riVarC2 = r1a.c(ucVar2.getAndroidViewsHandler$ui(), iD);
                            if (riVarC2 != null) {
                                r6.setTraversalBefore(riVarC2);
                                ucVar = ucVar2;
                            } else {
                                ucVar = ucVar2;
                                r6.setTraversalBefore(ucVar, iD);
                            }
                            ?? r16 = i2Var2;
                            r7.e(i8, i2Var3, r7.x0, r16);
                            r4 = r16;
                        } else {
                            r4 = i2Var2;
                            ucVar = ucVar2;
                        }
                        iD2 = r7.w0.d(i8);
                        if (iD2 != -1) {
                            r6.setTraversalAfter(riVarC);
                            r7.e(i8, i2Var3, r7.y0, r4);
                        }
                        str2 = (String) n1a.c(sk6Var2.n(), yr9.b);
                        if (str2 != null) {
                            i2Var3.f(str2);
                        }
                        i2Var4 = i2Var3;
                        r10 = r7;
                    } else {
                        bdVar2 = bdVar;
                    }
                    z2 = true;
                    r7 = bdVar2;
                    r6.setVisibleToUser(wr9.g(sk6Var2) ^ z2);
                    if (sk6Var2.o()) {
                        sk6VarL2 = sk6Var2.l();
                        sk6VarL2.getClass();
                    } else {
                        sk6VarL2 = sk6Var2;
                    }
                    if (sk6VarL2.m().g()) {
                        z3 = false;
                        r6.setVisibleToUser(false);
                    } else {
                        z3 = false;
                    }
                    if (((te4) n1a.c(nk6Var3, wk6.k)) != null) {
                        Obtain.setLiveRegion(2);
                    }
                    r6.setClickable(z3);
                    l1Var = (l1) n1a.c(nk6Var3, mk6.b);
                    if (l1Var != null) {
                        boolean zD11 = oz3.d(n1a.c(nk6Var3, wk6.K), bool2);
                        if (y76Var3 == null) {
                        }
                        if (z5) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        r6.setClickable(z6);
                        if (c2a.a(sk6Var2)) {
                            i2Var3 = i2Var;
                        } else {
                            i2Var3 = i2Var;
                        }
                    } else {
                        i2Var3 = i2Var;
                    }
                    r6.setLongClickable(false);
                    l1Var2 = (l1) n1a.c(nk6Var3, mk6.c);
                    if (l1Var2 != null) {
                        r6.setLongClickable(true);
                        if (c2a.a(sk6Var2)) {
                            i2Var3.a(new e2(l1Var2.a, 32));
                        }
                    }
                    l1Var3 = (l1) n1a.c(nk6Var3, mk6.q);
                    if (l1Var3 != null) {
                        i2Var3.a(new e2(l1Var3.a, 16384));
                    }
                    if (c2a.a(sk6Var2)) {
                        l1Var9 = (l1) n1a.c(nk6Var3, mk6.k);
                        if (l1Var9 != null) {
                            i2Var3.a(new e2(l1Var9.a, 2097152));
                        }
                        l1Var10 = (l1) n1a.c(nk6Var3, mk6.p);
                        if (l1Var10 != null) {
                            i2Var3.a(new e2(l1Var10.a, android.R.id.accessibilityActionImeEnter));
                        }
                        l1Var11 = (l1) n1a.c(nk6Var3, mk6.r);
                        if (l1Var11 != null) {
                            i2Var3.a(new e2(l1Var11.a, ShadeBlockUserService.DISABLE_EXPAND));
                        }
                        l1Var12 = (l1) n1a.c(nk6Var3, mk6.s);
                        if (l1Var12 != null) {
                            primaryClipDescription = ((fw3) ucVar2.getClipboardManager()).l().getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                i2Var3.a(new e2(l1Var12.a, 32768));
                            }
                        }
                    }
                    strO = bd.o(sk6Var2);
                    if (strO != null) {
                        Obtain.setTextSelection(r7.m(sk6Var2), r7.l(sk6Var2));
                        l1Var8 = (l1) n1a.c(nk6Var3, mk6.j);
                        if (l1Var8 != null) {
                            r9 = l1Var8.a;
                        } else {
                            r9 = i2Var2;
                        }
                        i2Var3.a(new e2((String) r9, 131072));
                        r6.addAction(256);
                        r6.addAction(512);
                        r6.setMovementGranularities(11);
                        list3 = (List) n1a.c(nk6Var3, wk6.a);
                        if (list3 != null) {
                            U = u64Var2.u();
                            while (true) {
                                if (U == 0) {
                                    U = i2Var2;
                                    break;
                                }
                                nk6VarW2 = U.w();
                                if (nk6VarW2 == null) {
                                }
                                U = U.u();
                            }
                            if (U == 0) {
                                r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                            } else {
                                nk6VarW = U.w();
                                if (nk6VarW != null) {
                                    objG9 = nk6VarW.U.g(wk6.l);
                                    if (objG9 == null) {
                                        objG9 = i2Var2;
                                    }
                                    zD = oz3.d(objG9, Boolean.TRUE);
                                } else {
                                    zD = false;
                                }
                                if (zD) {
                                    r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                }
                            }
                        } else {
                            U = u64Var2.u();
                            while (true) {
                                if (U == 0) {
                                    U = i2Var2;
                                    break;
                                }
                                nk6VarW2 = U.w();
                                if (nk6VarW2 == null) {
                                }
                                U = U.u();
                            }
                            if (U == 0) {
                                r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                            } else {
                                nk6VarW = U.w();
                                if (nk6VarW != null) {
                                    objG9 = nk6VarW.U.g(wk6.l);
                                    if (objG9 == null) {
                                        objG9 = i2Var2;
                                    }
                                    zD = oz3.d(objG9, Boolean.TRUE);
                                } else {
                                    zD = false;
                                }
                                if (zD) {
                                    r6.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceE = i2Var3.e();
                    if (charSequenceE != null) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (hy4Var3.c(wk6.A)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (hy4Var3.c(wk6.S)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    Obtain.setAvailableExtraData(arrayList);
                    bw5Var = (bw5) n1a.c(nk6Var3, wk6.c);
                    if (bw5Var != null) {
                        be1Var = bw5Var.b;
                        f = bw5Var.a;
                        yk6Var4 = mk6.i;
                        if (hy4Var3.c(yk6Var4)) {
                            i2Var3.f("android.widget.SeekBar");
                        } else {
                            i2Var3.f("android.widget.ProgressBar");
                        }
                        if (bw5Var != bw5.d) {
                            Obtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, be1Var.a, be1Var.b, f));
                        }
                        if (hy4Var3.c(yk6Var4)) {
                            f2 = be1Var.b;
                            f3 = be1Var.a;
                            if (f2 < f3) {
                                f2 = f3;
                            }
                            if (f < f2) {
                                i2Var3.a(e2.f);
                            }
                            fFloatValue = Float.valueOf(be1Var.a).floatValue();
                            fFloatValue2 = Float.valueOf(be1Var.b).floatValue();
                            if (fFloatValue > fFloatValue2) {
                                fFloatValue = fFloatValue2;
                            }
                            if (f > fFloatValue) {
                                i2Var3.a(e2.g);
                            }
                        }
                    }
                    if (c2a.a(sk6Var2)) {
                        objG8 = sk6Var2.d.U.g(mk6.i);
                        if (objG8 == null) {
                            objG8 = i2Var2;
                        }
                        l1Var7 = (l1) objG8;
                        if (l1Var7 != null) {
                            i2Var3.a(new e2(l1Var7.a, android.R.id.accessibilityActionSetProgress));
                        }
                    }
                    objG4 = sk6Var2.k().U.g(wk6.f);
                    if (objG4 == null) {
                        objG4 = i2Var2;
                    }
                    ve1Var = (ve1) objG4;
                    if (ve1Var != null) {
                        r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(ve1Var.a, ve1Var.b, false, 0));
                    } else {
                        arrayList2 = new ArrayList();
                        objG5 = sk6Var2.k().U.g(wk6.e);
                        if (objG5 == null) {
                            objG5 = i2Var2;
                        }
                        if (objG5 != null) {
                            listI2 = sk6Var2.i((4 & 1) != 0 ? !sk6Var2.b : false, (4 & 2) == 0);
                            size4 = listI2.size();
                            while (i9 < size4) {
                                sk6Var3 = (sk6) listI2.get(i9);
                                if (sk6Var3.k().U.c(wk6.K)) {
                                    arrayList2.add(sk6Var3);
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            zA = iz8.a(arrayList2);
                            if (zA) {
                                size2 = 1;
                            } else {
                                size2 = arrayList2.size();
                            }
                            if (zA) {
                                size3 = arrayList2.size();
                            } else {
                                size3 = 1;
                            }
                            r6.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                        }
                    }
                    iz8.e(i2Var3, sk6Var2);
                    le6Var = (le6) n1a.c(sk6Var2.n(), wk6.v);
                    l1 l1Var110 = (l1) n1a.c(sk6Var2.n(), mk6.d);
                    if (le6Var != null) {
                        objG6 = sk6Var2.k().U.g(wk6.f);
                        if (objG6 == null) {
                            objG6 = i2Var2;
                        }
                        if (objG6 == null) {
                            objG7 = sk6Var2.k().U.g(wk6.e);
                            if (objG7 == null) {
                                objG7 = i2Var2;
                            }
                            if (objG7 == null) {
                                i2Var3.f("android.widget.HorizontalScrollView");
                            }
                        }
                        if (((Number) le6Var.b.c()).floatValue() > 0.0f) {
                            r6.setScrollable(true);
                        }
                        if (c2a.a(sk6Var2)) {
                            zU = bd.u(le6Var);
                            d64Var = d64.V;
                            if (zU) {
                                i2Var3.a(e2.f);
                                u64Var = u64Var2;
                                if (u64Var.t0 == d64Var) {
                                    e2Var2 = e2.i;
                                } else {
                                    e2Var2 = e2.k;
                                }
                                i2Var3.a(e2Var2);
                            } else {
                                u64Var = u64Var2;
                            }
                            if (bd.t(le6Var)) {
                                i2Var3.a(e2.g);
                                if (u64Var.t0 == d64Var) {
                                    e2Var = e2.k;
                                } else {
                                    e2Var = e2.i;
                                }
                                i2Var3.a(e2Var);
                            }
                        }
                    }
                    le6Var2 = (le6) n1a.c(sk6Var2.n(), wk6.w);
                    if (le6Var2 != null) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    b2a.b(i2Var3, sk6Var2);
                    r6.setPaneTitle((CharSequence) n1a.c(sk6Var2.n(), wk6.d));
                    if (c2a.a(sk6Var2)) {
                        l1Var4 = (l1) n1a.c(sk6Var2.n(), mk6.t);
                        if (l1Var4 != null) {
                            i2Var3.a(new e2(l1Var4.a, 262144));
                        }
                        l1Var5 = (l1) n1a.c(sk6Var2.n(), mk6.u);
                        if (l1Var5 != null) {
                            i2Var3.a(new e2(l1Var5.a, 524288));
                        }
                        l1Var6 = (l1) n1a.c(sk6Var2.n(), mk6.v);
                        if (l1Var6 != null) {
                            i2Var3.a(new e2(l1Var6.a, 1048576));
                        }
                        nk6VarN = sk6Var2.n();
                        yk6Var3 = mk6.x;
                        if (nk6VarN.U.c(yk6Var3)) {
                            list2 = (List) sk6Var2.n().e(yk6Var3);
                            size5 = list2.size();
                            kx4Var3 = kx4Var2;
                            i10 = kx4Var3.b;
                            if (size5 < i10) {
                                ev2.r(j33.m(i10, "Can't have more than ", " custom actions for one widget"));
                                return i2Var2;
                            }
                            hy6Var3 = new hy6(0);
                            ux4VarA = z85.a();
                            hy6Var4 = hy6Var2;
                            if (hy6Var4.U) {
                                us9.b(hy6Var4);
                            }
                            if (e69.a(hy6Var4.X, i8, hy6Var4.V) < 0) {
                                z4 = false;
                            }
                            if (z4) {
                                ux4Var = (ux4) hy6Var4.b(i8);
                                kx4Var4 = new kx4();
                                iArr = kx4Var3.a;
                                i12 = kx4Var3.b;
                                while (i13 < i12) {
                                    kx4Var4.a(iArr[i13]);
                                }
                                arrayList3 = new ArrayList();
                                size7 = list2.size();
                                i14 = 0;
                                while (i14 < size7) {
                                    us1Var = (us1) list2.get(i14);
                                    ux4Var.getClass();
                                    int i4116 = size7;
                                    if (ux4Var.d(us1Var.a()) >= 0) {
                                        strA = us1Var.a();
                                        iD3 = ux4Var.d(strA);
                                        if (iD3 >= 0) {
                                            throw new NoSuchElementException("There is no key " + ((Object) strA) + " in the map");
                                        }
                                        int i4117 = ux4Var.c[iD3];
                                        hy6Var3.d(i4117, us1Var.a());
                                        ux4VarA.g(i4117, us1Var.a());
                                        kx4Var4.e(i4117);
                                        i2Var3.a(new e2(us1Var.a(), i4117));
                                    } else {
                                        arrayList3.add(us1Var);
                                    }
                                    i14++;
                                    size7 = i4116;
                                    ux4Var = ux4Var;
                                }
                                size8 = arrayList3.size();
                                while (i15 < size8) {
                                    us1 us1Var16 = (us1) arrayList3.get(i15);
                                    int iC15 = kx4Var4.c(i15);
                                    hy6Var3.d(iC15, us1Var16.a());
                                    ux4VarA.g(iC15, us1Var16.a());
                                    i2Var3.a(new e2(us1Var16.a(), iC15));
                                }
                            } else {
                                size6 = list2.size();
                                while (i11 < size6) {
                                    us1 us1Var17 = (us1) list2.get(i11);
                                    int iC16 = kx4Var3.c(i11);
                                    hy6Var3.d(iC16, us1Var17.a());
                                    ux4VarA.g(iC16, us1Var17.a());
                                    i2Var3.a(new e2(us1Var17.a(), iC16));
                                }
                            }
                            r7.l0.d(i8, hy6Var3);
                            hy6Var4.d(i8, ux4VarA);
                        }
                    }
                    r6.setScreenReaderFocusable(c2a.f(sk6Var2, resources));
                    iD = r7.v0.d(i8);
                    if (iD != -1) {
                        riVarC2 = r1a.c(ucVar2.getAndroidViewsHandler$ui(), iD);
                        if (riVarC2 != null) {
                            r6.setTraversalBefore(riVarC2);
                            ucVar = ucVar2;
                        } else {
                            ucVar = ucVar2;
                            r6.setTraversalBefore(ucVar, iD);
                        }
                        ?? r17 = i2Var2;
                        r7.e(i8, i2Var3, r7.x0, r17);
                        r4 = r17;
                    } else {
                        r4 = i2Var2;
                        ucVar = ucVar2;
                    }
                    iD2 = r7.w0.d(i8);
                    if (iD2 != -1) {
                        r6.setTraversalAfter(riVarC);
                        r7.e(i8, i2Var3, r7.y0, r4);
                    }
                    str2 = (String) n1a.c(sk6Var2.n(), yr9.b);
                    if (str2 != null) {
                        i2Var3.f(str2);
                    }
                    i2Var4 = i2Var3;
                    r10 = r7;
                } else {
                    r10 = bdVar3;
                    i8 = i;
                    i2Var4 = null;
                }
            }
        }
        if (r10.i0) {
            if (i8 == r10.e0) {
                r10.g0 = i2Var4;
            }
            if (i8 == r10.f0) {
                r10.h0 = i2Var4;
            }
        }
        return i2Var4;
    }

    @Override // defpackage.i36
    public final i2 L(int i) {
        bd bdVar = this.Z;
        if (i != 1) {
            if (i == 2) {
                return H(bdVar.e0);
            }
            ev2.o(kq5.n("Unknown focus type: ", i));
            return null;
        }
        int i2 = bdVar.f0;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return H(i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:161:0x0271  */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:273:0x0440  */
    /* JADX WARN: Code duplicated, block: B:274:0x0442  */
    /* JADX WARN: Code duplicated, block: B:277:0x0447  */
    /* JADX WARN: Code duplicated, block: B:278:0x0449  */
    /* JADX WARN: Code duplicated, block: B:281:0x044f  */
    /* JADX WARN: Code duplicated, block: B:282:0x0451  */
    /* JADX WARN: Code duplicated, block: B:285:0x0457  */
    /* JADX WARN: Code duplicated, block: B:286:0x0459  */
    /* JADX WARN: Code duplicated, block: B:289:0x045f  */
    /* JADX WARN: Code duplicated, block: B:290:0x0461  */
    /* JADX WARN: Code duplicated, block: B:293:0x0467  */
    /* JADX WARN: Code duplicated, block: B:294:0x0469  */
    /* JADX WARN: Code duplicated, block: B:301:0x0475  */
    /* JADX WARN: Code duplicated, block: B:308:0x0481  */
    /* JADX WARN: Code duplicated, block: B:311:0x0486  */
    /* JADX WARN: Code duplicated, block: B:313:0x048e  */
    /* JADX WARN: Code duplicated, block: B:316:0x0499  */
    /* JADX WARN: Code duplicated, block: B:319:0x049e  */
    /* JADX WARN: Code duplicated, block: B:321:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:323:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:324:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:328:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:331:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:333:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:335:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:338:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:340:0x04db  */
    /* JADX WARN: Code duplicated, block: B:342:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:345:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:350:0x0515  */
    /* JADX WARN: Code duplicated, block: B:353:0x051e  */
    /* JADX WARN: Code duplicated, block: B:357:0x0525  */
    /* JADX WARN: Code duplicated, block: B:359:0x052f  */
    /* JADX WARN: Code duplicated, block: B:362:0x0534 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:402:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:405:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:408:0x05c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:410:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:411:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:413:0x05d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:414:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:417:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:419:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:426:0x0604  */
    /* JADX WARN: Code duplicated, block: B:428:0x0608  */
    /* JADX WARN: Code duplicated, block: B:430:0x0610  */
    /* JADX WARN: Code duplicated, block: B:431:0x0612  */
    /* JADX WARN: Code duplicated, block: B:433:0x0616  */
    /* JADX WARN: Code duplicated, block: B:435:0x061c  */
    /* JADX WARN: Code duplicated, block: B:436:0x061e  */
    /* JADX WARN: Code duplicated, block: B:439:0x0623  */
    /* JADX WARN: Code duplicated, block: B:506:0x0709 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:507:0x070b  */
    /* JADX WARN: Code duplicated, block: B:509:0x0719  */
    /* JADX WARN: Code duplicated, block: B:510:0x071b  */
    /* JADX WARN: Code duplicated, block: B:514:0x0721  */
    /* JADX WARN: Code duplicated, block: B:516:0x0727  */
    /* JADX WARN: Code duplicated, block: B:519:0x0735  */
    /* JADX WARN: Code duplicated, block: B:524:0x0743  */
    /* JADX WARN: Code duplicated, block: B:536:0x075a  */
    /* JADX WARN: Code duplicated, block: B:541:0x0772  */
    /* JADX WARN: Code duplicated, block: B:548:0x0784  */
    /* JADX WARN: Code duplicated, block: B:550:0x0788  */
    /* JADX WARN: Code duplicated, block: B:552:0x079a  */
    /* JADX WARN: Code duplicated, block: B:554:0x079e  */
    /* JADX WARN: Code duplicated, block: B:566:0x080b  */
    /* JADX WARN: Code duplicated, block: B:568:0x0811 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:569:0x0813  */
    /* JADX WARN: Code duplicated, block: B:570:0x0815  */
    /* JADX WARN: Code duplicated, block: B:573:0x081c  */
    /* JADX WARN: Code duplicated, block: B:574:0x0821  */
    /* JADX WARN: Code duplicated, block: B:577:0x0829  */
    /* JADX WARN: Code duplicated, block: B:579:0x0831  */
    /* JADX WARN: Code duplicated, block: B:591:0x0852 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:592:0x0854  */
    /* JADX WARN: Code duplicated, block: B:593:0x0856  */
    /* JADX WARN: Code duplicated, block: B:596:0x085a  */
    /* JADX WARN: Code duplicated, block: B:597:0x085c  */
    /* JADX WARN: Code duplicated, block: B:600:0x0870  */
    /* JADX WARN: Code duplicated, block: B:602:0x0875  */
    /* JADX WARN: Code duplicated, block: B:604:0x0885 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:606:0x0888  */
    /* JADX WARN: Code duplicated, block: B:98:0x014d  */
    /* JADX WARN: Code restructure failed: missing block: B:619:0x01c1, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x005c, please report this as an issue */
    @Override // defpackage.i36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Q(int r23, int r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instruction units count: 2308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc.Q(int, int, android.os.Bundle):boolean");
    }
}
