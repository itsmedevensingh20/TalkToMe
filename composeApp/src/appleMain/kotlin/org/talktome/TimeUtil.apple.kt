package org.talktome

import platform.CoreFoundation.CFAbsoluteTimeGetCurrent
import platform.CoreFoundation.kCFAbsoluteTimeIntervalSince1970

actual fun getEpochTime(): Long {

    val secondSince2001 = CFAbsoluteTimeGetCurrent()
    val secondSince1970 = secondSince2001 + kCFAbsoluteTimeIntervalSince1970
    return secondSince1970.toLong()
}